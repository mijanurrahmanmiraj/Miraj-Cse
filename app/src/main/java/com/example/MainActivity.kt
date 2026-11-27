package com.example

import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.ActiveModal
import com.example.model.BottomTab
import com.example.ui.components.*
import com.example.ui.screens.*
import com.example.ui.theme.SchoolPortalTheme
import com.example.viewmodel.PortalViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SchoolPortalApp()
        }
    }
}

@Composable
fun SchoolPortalApp(viewModel: PortalViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    // Photo Pickers (Zero-permission Android Photo Picker)
    val principalPhotoPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            viewModel.updatePrincipalPhoto(uri)
            scope.launch {
                snackbarHostState.showSnackbar(
                    if (uiState.isBangla) "পরিচালকের ছবি আপডেট করা হয়েছে" else "Principal photo updated"
                )
            }
        }
    }

    val campusBannerPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            viewModel.updateCampusBannerPhoto(uri)
            scope.launch {
                snackbarHostState.showSnackbar(
                    if (uiState.isBangla) "ক্যাম্পাস ব্যানার ছবি আপডেট করা হয়েছে" else "Campus banner photo updated"
                )
            }
        }
    }

    BackHandler(enabled = uiState.selectedTab != BottomTab.HOME) {
        viewModel.selectBottomTab(BottomTab.HOME)
    }

    fun showToastMessage(msg: String) {
        scope.launch {
            snackbarHostState.showSnackbar(msg)
        }
    }

    fun dialPhone(phone: String) {
        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${phone.trim()}"))
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            showToastMessage(if (uiState.isBangla) "কল ডায়ালার পাওয়া যায়নি" else "Phone dialer unavailable")
        }
    }

    fun openMap(address: String) {
        val uri = Uri.parse("geo:0,0?q=${Uri.encode(address)}")
        val intent = Intent(Intent.ACTION_VIEW, uri)
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            val webIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://maps.google.com/?q=${Uri.encode(address)}")
            )
            try {
                context.startActivity(webIntent)
            } catch (_: ActivityNotFoundException) {
                showToastMessage(if (uiState.isBangla) "ম্যাপ অ্যাপ পাওয়া যায়নি" else "Maps app unavailable")
            }
        }
    }

    fun sendEmail(email: String) {
        val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:$email")).apply {
            putExtra(Intent.EXTRA_SUBJECT, "School Portal Inquiry - Mogolbasa Kindergarten & Garden School")
        }
        try {
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            showToastMessage(if (uiState.isBangla) "ইমেইল অ্যাপ পাওয়া যায়নি" else "Email app unavailable")
        }
    }

    fun copyDeveloperInfo() {
        val dev = uiState.developerInfo
        val text = buildString {
            appendLine(if (uiState.isBangla) dev.nameBn else dev.nameEn)
            appendLine("${if (uiState.isBangla) dev.roleBn else dev.roleEn} | ${dev.version}")
            appendLine(if (uiState.isBangla) dev.departmentBn else dev.departmentEn)
            append(dev.supportEmail)
        }
        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        clipboard.setPrimaryClip(ClipData.newPlainText("Developer Info", text))
        showToastMessage(
            if (uiState.isBangla) "ডেভেলপার পরিচিতি ক্লিপবোর্ডে কপি করা হয়েছে!" else "Developer info copied to clipboard!"
        )
    }

    SchoolPortalTheme(
        darkTheme = uiState.isDarkTheme,
        isBangla = uiState.isBangla
    ) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                PortalNavigationDrawerContent(
                    uiState = uiState,
                    onSelectTab = { viewModel.selectBottomTab(it) },
                    onOpenModal = { viewModel.openModal(it) },
                    onToggleLanguage = { viewModel.toggleLanguage() },
                    onToggleTheme = { viewModel.toggleTheme() },
                    onCloseDrawer = { scope.launch { drawerState.close() } }
                )
            }
        ) {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                topBar = {
                    PortalTopHeader(
                        uiState = uiState,
                        onMenuClick = { scope.launch { drawerState.open() } },
                        onProfileClick = { viewModel.openModal(ActiveModal.STUDENT_PROFILE) },
                        onSearchClick = { viewModel.openModal(ActiveModal.SEARCH) },
                        onThemeToggle = { viewModel.toggleTheme() },
                        onLockToggle = {
                            viewModel.toggleControlMode()
                            showToastMessage(
                                if (!uiState.isControlMode) {
                                    if (uiState.isBangla) "অ্যাডমিন কন্ট্রোল আনলক করা হয়েছে" else "Admin controls unlocked"
                                } else {
                                    if (uiState.isBangla) "অ্যাডমিন কন্ট্রোল লক করা হয়েছে" else "Admin controls locked"
                                }
                            )
                        },
                        onControlClick = { viewModel.openModal(ActiveModal.CONTROL_PANEL) },
                        onLanguageToggle = { viewModel.toggleLanguage() },
                        onNotificationsClick = { viewModel.openModal(ActiveModal.NOTIFICATIONS) },
                        onSelectPortalMode = { viewModel.selectPortalMode(it) }
                    )
                },
                bottomBar = {
                    PortalBottomBar(
                        selectedTab = uiState.selectedTab,
                        isBangla = uiState.isBangla,
                        onSelectTab = { viewModel.selectBottomTab(it) }
                    )
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.background)
                        .padding(innerPadding)
                ) {
                    Crossfade(
                        targetState = uiState.selectedTab,
                        label = "tab_crossfade"
                    ) { tab ->
                        val scrollState = rememberScrollState()
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(scrollState),
                            contentAlignment = Alignment.TopCenter
                        ) {
                            when (tab) {
                                BottomTab.HOME -> HomeDashboardContent(
                                    uiState = uiState,
                                    services = viewModel.essentialServices,
                                    onOpenModal = { viewModel.openModal(it) },
                                    onOpenService = { viewModel.openService(it) },
                                    onSelectTab = { viewModel.selectBottomTab(it) },
                                    onUploadPrincipalPhoto = {
                                        principalPhotoPicker.launch(
                                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                        )
                                    },
                                    onCopyDeveloperInfo = { copyDeveloperInfo() },
                                    onOpenMap = { openMap(it) },
                                    onDialPhone = { dialPhone(it) },
                                    onSendEmail = { sendEmail(it) }
                                )

                                BottomTab.ACADEMIC -> AcademicTabScreen(
                                    uiState = uiState,
                                    onOpenModal = { viewModel.openModal(it) }
                                )

                                BottomTab.TEACHERS -> TeachersTabScreen(
                                    uiState = uiState,
                                    onSelectDept = { viewModel.updateTeacherDept(it) },
                                    onDialPhone = { dialPhone(it) }
                                )

                                BottomTab.STUDENTS -> StudentsTabScreen(
                                    uiState = uiState,
                                    onOpenModal = { viewModel.openModal(it) },
                                    onToggleClub = { viewModel.toggleClubMembership(it) }
                                )

                                BottomTab.ADMISSION_FEES -> AdmissionFeesTabScreen(
                                    uiState = uiState,
                                    onOpenModal = { viewModel.openModal(it) },
                                    onPayFee = { feeId ->
                                        viewModel.payFee(feeId)
                                        showToastMessage(
                                            if (uiState.isBangla) "ফি পরিশোধ সফল হয়েছে!" else "Fee payment successful!"
                                        )
                                    }
                                )

                                BottomTab.NOTICE -> NoticeTabScreen(
                                    uiState = uiState,
                                    onFilterSelect = { viewModel.updateNoticeFilter(it) },
                                    onAddNoticeClick = { viewModel.openModal(ActiveModal.NOTICE_BOARD) }
                                )
                            }
                        }
                    }
                }
            }
        }

        PortalModalHost(
            uiState = uiState,
            viewModel = viewModel,
            onPickCampusBannerPhoto = {
                campusBannerPicker.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                )
            },
            onPickPrincipalPhoto = {
                principalPhotoPicker.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                )
            },
            onDialPhone = { dialPhone(it) },
            onShowMessage = { showToastMessage(it) }
        )
    }
}
