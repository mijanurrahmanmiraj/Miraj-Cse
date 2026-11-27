package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.*
import com.example.ui.theme.*
import com.example.viewmodel.PortalUiState
import com.example.viewmodel.PortalViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PortalModalHost(
    uiState: PortalUiState,
    viewModel: PortalViewModel,
    onPickCampusBannerPhoto: () -> Unit,
    onPickPrincipalPhoto: () -> Unit,
    onDialPhone: (String) -> Unit,
    onShowMessage: (String) -> Unit
) {
    if (uiState.activeModal == ActiveModal.NONE) return

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val isBn = uiState.isBangla

    ModalBottomSheet(
        onDismissRequest = { viewModel.closeModal() },
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 18.dp)
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (uiState.activeModal) {
                ActiveModal.SEARCH -> SearchModalContent(uiState, viewModel, onDialPhone)
                ActiveModal.NOTIFICATIONS -> NotificationsModalContent(uiState, viewModel)
                ActiveModal.CONTROL_PANEL -> ControlPanelModalContent(uiState, viewModel, onShowMessage)
                ActiveModal.EDIT_HERO -> EditHeroModalContent(uiState, viewModel, onPickCampusBannerPhoto, onShowMessage)
                ActiveModal.EDIT_STATS -> EditStatsModalContent(uiState, viewModel, onShowMessage)
                ActiveModal.EDIT_PRINCIPAL -> EditPrincipalModalContent(uiState, viewModel, onPickPrincipalPhoto, onShowMessage)
                ActiveModal.EDIT_CONTACT -> EditContactModalContent(uiState, viewModel, onShowMessage)
                ActiveModal.ADMISSION_FORM -> AdmissionFormModalContent(isBn, viewModel, onShowMessage)
                ActiveModal.NOTICE_BOARD -> NoticeBoardModalContent(uiState, viewModel, onShowMessage)
                ActiveModal.STUDENT_PROFILE -> StudentProfileModalContent(uiState, onDialPhone)
                ActiveModal.BLOOD_CARD -> BloodCardModalContent(uiState, viewModel, onDialPhone)
                ActiveModal.BLOOD_DONORS -> BloodDonorsModalContent(uiState, viewModel, onDialPhone, onShowMessage)
                ActiveModal.RESULT_SEARCH -> ResultSearchModalContent(uiState, viewModel)
                ActiveModal.ACADEMIC_CALENDAR -> AcademicCalendarModalContent(uiState)
                ActiveModal.EXAM_ROUTINE -> ExamRoutineModalContent(uiState)
                ActiveModal.E_LIBRARY -> ELibraryModalContent(uiState, onShowMessage)
                ActiveModal.FEES_PAYMENT -> FeesPaymentModalContent(uiState, viewModel, onShowMessage)
                ActiveModal.CLUBS -> ClubsModalContent(uiState, viewModel)
                ActiveModal.EMERGENCY_HELPDESK -> EmergencyHelpdeskModalContent(uiState, onDialPhone)
                ActiveModal.FULL_PRINCIPAL_MESSAGE -> FullPrincipalMessageContent(uiState)
                ActiveModal.INQUIRY_FORM -> InquiryFormModalContent(isBn, viewModel, onShowMessage)
                ActiveModal.NONE -> Unit
            }
        }
    }
}

@Composable
private fun ModalHeader(title: String, onClose: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
        IconButton(onClick = onClose) {
            Icon(Icons.Rounded.Close, contentDescription = "Close")
        }
    }
}

@Composable
private fun SearchModalContent(
    uiState: PortalUiState,
    viewModel: PortalViewModel,
    onDialPhone: (String) -> Unit
) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    val q = uiState.searchQuery.trim().lowercase()

    ModalHeader(if (isBn) "পোর্টাল অনুসন্ধান" else "Search Campus Portal") { viewModel.closeModal() }

    OutlinedTextField(
        value = uiState.searchQuery,
        onValueChange = { viewModel.updateSearchQuery(it) },
        placeholder = { Text(if (isBn) "নোটিশ, শিক্ষক, সেবা বা বই খুঁজুন..." else "Search notices, teachers, services, books...") },
        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("search_input_field")
    )

    val matchedServices = viewModel.essentialServices.filter {
        q.isEmpty() || it.titleBn.lowercase().contains(q) || it.titleEn.lowercase().contains(q)
    }.take(4)

    val matchedNotices = uiState.notices.filter {
        q.isEmpty() || it.titleBn.lowercase().contains(q) || it.titleEn.lowercase().contains(q)
    }.take(3)

    val matchedTeachers = uiState.teachers.filter {
        q.isEmpty() || it.nameBn.lowercase().contains(q) || it.nameEn.lowercase().contains(q) || it.subjectBn.lowercase().contains(q)
    }.take(3)

    Text(if (isBn) "সেবাসমূহ" else "Services", style = MaterialTheme.typography.labelLarge, color = ext.mutedText)
    matchedServices.forEach { svc ->
        ListItem(
            headlineContent = { Text(if (isBn) svc.titleBn else svc.titleEn, fontWeight = FontWeight.SemiBold) },
            supportingContent = { Text(if (isBn) svc.subtitleBn else svc.subtitleEn) },
            leadingContent = { Icon(Icons.Rounded.ArrowForward, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .clickable { viewModel.openService(svc.action) }
        )
    }

    if (matchedNotices.isNotEmpty()) {
        Text(if (isBn) "নোটিশ" else "Notices", style = MaterialTheme.typography.labelLarge, color = ext.mutedText)
        matchedNotices.forEach { n ->
            ListItem(
                headlineContent = { Text(if (isBn) n.titleBn else n.titleEn, fontWeight = FontWeight.SemiBold) },
                supportingContent = { Text(if (isBn) n.dateBn else n.dateEn) },
                leadingContent = { Icon(Icons.Rounded.Campaign, contentDescription = null, tint = ext.orangeAction) },
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { viewModel.openModal(ActiveModal.NOTICE_BOARD) }
            )
        }
    }

    if (matchedTeachers.isNotEmpty()) {
        Text(if (isBn) "শিক্ষকমণ্ডলী" else "Teachers", style = MaterialTheme.typography.labelLarge, color = ext.mutedText)
        matchedTeachers.forEach { t ->
            ListItem(
                headlineContent = { Text(if (isBn) t.nameBn else t.nameEn, fontWeight = FontWeight.SemiBold) },
                supportingContent = { Text(if (isBn) t.subjectBn else t.subjectEn) },
                trailingContent = {
                    IconButton(onClick = { onDialPhone(t.phone) }) {
                        Icon(Icons.Rounded.Phone, contentDescription = "Call")
                    }
                }
            )
        }
    }
}

@Composable
private fun NotificationsModalContent(uiState: PortalUiState, viewModel: PortalViewModel) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    ModalHeader(if (isBn) "নোটিফিকেশন (${uiState.unreadCount} অপঠিত)" else "Notifications (${uiState.unreadCount} unread)") {
        viewModel.closeModal()
    }

    if (uiState.unreadCount > 0) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = { viewModel.markAllNotificationsRead() }) {
                Icon(Icons.Rounded.DoneAll, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(5.dp))
                Text(if (isBn) "সব পঠিত হিসেবে চিহ্নিত করুন" else "Mark all as read")
            }
        }
    }

    uiState.notifications.forEach { item ->
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = if (item.isUnread) ext.softBlueCard else ext.subtleSurface,
            border = BorderStroke(1.dp, if (item.isUnread) ext.softBlueBorder else ext.cardBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(if (item.isUnread) ext.orangeAction else ext.mutedText.copy(alpha = 0.4f))
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isBn) item.titleBn else item.titleEn,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = if (item.isUnread) FontWeight.Bold else FontWeight.Normal
                    )
                    Text(
                        text = if (isBn) item.timeBn else item.timeEn,
                        style = MaterialTheme.typography.labelSmall,
                        color = ext.mutedText
                    )
                }
            }
        }
    }
}

@Composable
private fun ControlPanelModalContent(
    uiState: PortalUiState,
    viewModel: PortalViewModel,
    onShowMessage: (String) -> Unit
) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    ModalHeader(if (isBn) "পোর্টাল কন্ট্রোল ও এডিট প্যানেল" else "Portal Control & Edit Panel") {
        viewModel.closeModal()
    }

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = if (uiState.isControlMode) ext.emeraldTint else ext.subtleSurface,
        border = BorderStroke(1.dp, if (uiState.isControlMode) ext.emerald else ext.cardBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isBn) "অ্যাডমিন এডিট মোড" else "Admin Edit Mode",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (uiState.isControlMode) {
                        if (isBn) "সক্রিয় — ব্যানার, সংখ্যা ও বাণী এডিট করা যাবে" else "Active — Banner, stats & messages editable"
                    } else {
                        if (isBn) "নিরাপদ মোড — পরিবর্তন করতে আনলক করুন" else "Locked — Unlock to modify portal info"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = ext.mutedText
                )
            }
            Switch(
                checked = uiState.isControlMode,
                onCheckedChange = {
                    viewModel.toggleControlMode()
                    onShowMessage(
                        if (!uiState.isControlMode) {
                            if (isBn) "কন্ট্রোল মোড আনলক করা হয়েছে" else "Control mode unlocked"
                        } else {
                            if (isBn) "কন্ট্রোল মোড লক করা হয়েছে" else "Control mode locked"
                        }
                    )
                }
            )
        }
    }

    ControlActionItem(
        icon = Icons.Rounded.Image,
        title = if (isBn) "হিরো ব্যানার ও শিরোনাম এডিট" else "Edit Hero Banner & Title",
        onClick = { viewModel.openModal(ActiveModal.EDIT_HERO) }
    )
    ControlActionItem(
        icon = Icons.Rounded.Analytics,
        title = if (isBn) "মূল পরিসংখ্যান সংখ্যা এডিট" else "Edit Key Statistics Numbers",
        onClick = { viewModel.openModal(ActiveModal.EDIT_STATS) }
    )
    ControlActionItem(
        icon = Icons.Rounded.RecordVoiceOver,
        title = if (isBn) "পরিচালক মহোদয়ের বাণী ও ছবি এডিট" else "Edit Principal Message & Photo",
        onClick = { viewModel.openModal(ActiveModal.EDIT_PRINCIPAL) }
    )
    ControlActionItem(
        icon = Icons.Rounded.LocationOn,
        title = if (isBn) "ক্যাম্পাস যোগাযোগ ও ঠিকানা এডিট" else "Edit Campus Contact & Hours",
        onClick = { viewModel.openModal(ActiveModal.EDIT_CONTACT) }
    )
}

@Composable
private fun ControlActionItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    onClick: () -> Unit
) {
    val ext = LocalPortalColors.current
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, ext.cardBorder),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
            Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = ext.mutedText)
        }
    }
}

@Composable
private fun EditHeroModalContent(
    uiState: PortalUiState,
    viewModel: PortalViewModel,
    onPickCampusBannerPhoto: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val isBn = uiState.isBangla
    var badgeBn by remember { mutableStateOf(uiState.heroInfo.statusBadgeBn) }
    var titleBn by remember { mutableStateOf(uiState.heroInfo.titleBn) }
    var taglineBn by remember { mutableStateOf(uiState.heroInfo.taglineBn) }

    ModalHeader(if (isBn) "হিরো ব্যানার এডিট করুন" else "Edit Hero Banner") { viewModel.closeModal() }

    OutlinedButton(
        onClick = onPickCampusBannerPhoto,
        modifier = Modifier.fillMaxWidth()
    ) {
        Icon(Icons.Rounded.AddPhotoAlternate, contentDescription = null)
        Spacer(Modifier.width(8.dp))
        Text(if (isBn) "গ্যালারি থেকে নতুন ক্যাম্পাস ছবি নির্বাচন করুন" else "Choose Campus Photo from Gallery")
    }

    OutlinedTextField(
        value = badgeBn,
        onValueChange = { badgeBn = it },
        label = { Text(if (isBn) "সবুজ ব্যাজ টেক্সট" else "Status Badge Text") },
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = titleBn,
        onValueChange = { titleBn = it },
        label = { Text(if (isBn) "স্কুলের শিরোনাম" else "School Title") },
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = taglineBn,
        onValueChange = { taglineBn = it },
        label = { Text(if (isBn) "ট্যাগলাইন" else "Tagline") },
        modifier = Modifier.fillMaxWidth()
    )

    Button(
        onClick = {
            viewModel.updateHeroInfo(badgeBn, badgeBn, titleBn, titleBn, taglineBn, taglineBn)
            onShowMessage(if (isBn) "হিরো ব্যানার আপডেট করা হয়েছে" else "Hero banner updated")
        },
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 48.dp)
    ) {
        Text(if (isBn) "সংরক্ষণ করুন" else "Save Changes", fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun EditStatsModalContent(
    uiState: PortalUiState,
    viewModel: PortalViewModel,
    onShowMessage: (String) -> Unit
) {
    val isBn = uiState.isBangla
    var students by remember { mutableStateOf(uiState.stats.students) }
    var teachers by remember { mutableStateOf(uiState.stats.teachers) }
    var passRate by remember { mutableStateOf(uiState.stats.passRate) }
    var campusArea by remember { mutableStateOf(uiState.stats.campusAreaBn) }

    ModalHeader(if (isBn) "পরিসংখ্যান সংখ্যা এডিট" else "Edit Key Statistics") { viewModel.closeModal() }

    OutlinedTextField(value = students, onValueChange = { students = it }, label = { Text(if (isBn) "মোট শিক্ষার্থী" else "Total Students") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = teachers, onValueChange = { teachers = it }, label = { Text(if (isBn) "নিবেদিত শিক্ষকবৃন্দ" else "Dedicated Teachers") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = passRate, onValueChange = { passRate = it }, label = { Text(if (isBn) "বোর্ড পাশের হার" else "Board Pass Rate") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = campusArea, onValueChange = { campusArea = it }, label = { Text(if (isBn) "ক্যাম্পাস আয়তন" else "Campus Area") }, modifier = Modifier.fillMaxWidth())

    Button(
        onClick = {
            viewModel.updateStats(students, teachers, passRate, campusArea)
            onShowMessage(if (isBn) "পরিসংখ্যান আপডেট সম্পন্ন" else "Statistics updated")
        },
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 48.dp)
            .testTag("save_stats_button")
    ) {
        Text(if (isBn) "আপডেট করুন" else "Update Numbers", fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun EditPrincipalModalContent(
    uiState: PortalUiState,
    viewModel: PortalViewModel,
    onPickPrincipalPhoto: () -> Unit,
    onShowMessage: (String) -> Unit
) {
    val isBn = uiState.isBangla
    var name by remember { mutableStateOf(uiState.principalInfo.nameBn) }
    var designation by remember { mutableStateOf(uiState.principalInfo.designationBn) }
    var quote by remember { mutableStateOf(uiState.principalInfo.quoteBn) }

    ModalHeader(if (isBn) "পরিচালক মহোদয়ের তথ্য এডিট" else "Edit Principal Info") { viewModel.closeModal() }

    OutlinedButton(onClick = onPickPrincipalPhoto, modifier = Modifier.fillMaxWidth()) {
        Icon(Icons.Rounded.AddAPhoto, contentDescription = null)
        Spacer(Modifier.width(8.dp))
        Text(if (isBn) "নতুন ছবি আপলোড করুন" else "Upload New Portrait")
    }

    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text(if (isBn) "নাম" else "Name") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = designation, onValueChange = { designation = it }, label = { Text(if (isBn) "পদবি ও যোগ্যতা" else "Designation & Degrees") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = quote, onValueChange = { quote = it }, label = { Text(if (isBn) "উদ্ধৃতি / বাণী" else "Quote") }, minLines = 3, modifier = Modifier.fillMaxWidth())

    Button(
        onClick = {
            viewModel.updatePrincipalInfo(name, designation, quote)
            onShowMessage(if (isBn) "বাণী আপডেট করা হয়েছে" else "Principal message updated")
        },
        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)
    ) {
        Text(if (isBn) "সংরক্ষণ করুন" else "Save", fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun EditContactModalContent(
    uiState: PortalUiState,
    viewModel: PortalViewModel,
    onShowMessage: (String) -> Unit
) {
    val isBn = uiState.isBangla
    var address by remember { mutableStateOf(uiState.contactInfo.addressBn) }
    var phone by remember { mutableStateOf(uiState.contactInfo.officePhone) }
    var hotline by remember { mutableStateOf(uiState.contactInfo.hotline) }
    var emergency by remember { mutableStateOf(uiState.contactInfo.emergencyHelpline) }
    var email by remember { mutableStateOf(uiState.contactInfo.email) }
    var hours by remember { mutableStateOf(uiState.contactInfo.hoursBn) }

    ModalHeader(if (isBn) "যোগাযোগ তথ্য এডিট" else "Edit Contact Info") { viewModel.closeModal() }

    OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text(if (isBn) "ঠিকানা" else "Address") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text(if (isBn) "অফিস ফোন" else "Office Phone") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = hotline, onValueChange = { hotline = it }, label = { Text(if (isBn) "হটলাইন" else "Hotline") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = emergency, onValueChange = { emergency = it }, label = { Text(if (isBn) "জরুরি হেল্পলাইন" else "Emergency Helpline") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = hours, onValueChange = { hours = it }, label = { Text(if (isBn) "অফিস সময়" else "Office Hours") }, modifier = Modifier.fillMaxWidth())

    Button(
        onClick = {
            viewModel.updateContactInfo(address, phone, hotline, emergency, email, hours)
            onShowMessage(if (isBn) "যোগাযোগ তথ্য সংরক্ষিত হয়েছে" else "Contact info saved")
        },
        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)
    ) {
        Text(if (isBn) "সংরক্ষণ করুন" else "Save", fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun AdmissionFormModalContent(
    isBn: Boolean,
    viewModel: PortalViewModel,
    onShowMessage: (String) -> Unit
) {
    val ext = LocalPortalColors.current
    var studentName by remember { mutableStateOf("") }
    var guardianName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var selectedClass by remember { mutableStateOf(if (isBn) "৬ষ্ঠ শ্রেণি" else "Class 6") }
    var submittedRef by remember { mutableStateOf<String?>(null) }

    val classOptions = if (isBn) {
        listOf("নার্সারি", "১ম শ্রেণি", "৩য় শ্রেণি", "৬ষ্ঠ শ্রেণি", "৮ম শ্রেণি", "৯ম শ্রেণি")
    } else {
        listOf("Nursery", "Class 1", "Class 3", "Class 6", "Class 8", "Class 9")
    }

    ModalHeader(if (isBn) "অনলাইন ভর্তি আবেদন ফরম" else "Online Admission Form") { viewModel.closeModal() }

    if (submittedRef != null) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = ext.emeraldTint,
            border = BorderStroke(1.dp, ext.emerald.copy(alpha = 0.4f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = ext.emerald)
                    Text(
                        text = if (isBn) "আবেদন সফলভাবে গৃহীত হয়েছে!" else "Application Submitted Successfully!",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = ext.emerald
                    )
                }
                Text(
                    text = if (isBn) "ট্র্যাকিং নম্বর: $submittedRef • শীঘ্রই ভর্তি অফিস থেকে যোগাযোগ করা হবে।" else "Tracking ID: $submittedRef • Admissions office will contact you soon.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }

    OutlinedTextField(
        value = studentName,
        onValueChange = { studentName = it },
        label = { Text(if (isBn) "শিক্ষার্থীর পূর্ণ নাম *" else "Student Full Name *") },
        modifier = Modifier.fillMaxWidth()
    )

    Text(if (isBn) "ভর্তিচ্ছু শ্রেণি নির্বাচন করুন:" else "Select Applying Class:", style = MaterialTheme.typography.labelMedium)
    Row(
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        classOptions.forEach { cls ->
            FilterChip(selected = selectedClass == cls, onClick = { selectedClass = cls }, label = { Text(cls) })
        }
    }

    OutlinedTextField(
        value = guardianName,
        onValueChange = { guardianName = it },
        label = { Text(if (isBn) "অভিভাবকের নাম *" else "Guardian Name *") },
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = phone,
        onValueChange = { phone = it },
        label = { Text(if (isBn) "যোগাযোগের মোবাইল নম্বর *" else "Contact Mobile Number *") },
        modifier = Modifier.fillMaxWidth()
    )

    Button(
        onClick = {
            if (studentName.isNotBlank() && phone.isNotBlank()) {
                submittedRef = "ADM-2026-${(1000..9999).random()}"
                onShowMessage(if (isBn) "ভর্তি আবেদন জমা হয়েছে!" else "Admission application submitted!")
            } else {
                onShowMessage(if (isBn) "অনুগ্রহ করে নাম ও মোবাইল নম্বর দিন" else "Please enter name and mobile number")
            }
        },
        colors = ButtonDefaults.buttonColors(containerColor = ext.orangeAction, contentColor = Color.White),
        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)
    ) {
        Text(if (isBn) "আবেদন জমা দিন" else "Submit Application", fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun NoticeBoardModalContent(
    uiState: PortalUiState,
    viewModel: PortalViewModel,
    onShowMessage: (String) -> Unit
) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    var showComposer by remember { mutableStateOf(false) }
    var newTitle by remember { mutableStateOf("") }
    var newBody by remember { mutableStateOf("") }

    ModalHeader(if (isBn) "নোটিশ বোর্ড" else "Notice Board") { viewModel.closeModal() }

    if (uiState.isControlMode || uiState.portalMode == PortalMode.ADMIN) {
        OutlinedButton(onClick = { showComposer = !showComposer }, modifier = Modifier.fillMaxWidth()) {
            Icon(Icons.Rounded.Add, contentDescription = null)
            Spacer(Modifier.width(6.dp))
            Text(if (isBn) "নতুন নোটিশ প্রকাশ করুন" else "Publish New Notice")
        }
    }

    if (showComposer) {
        OutlinedTextField(value = newTitle, onValueChange = { newTitle = it }, label = { Text(if (isBn) "শিরোনাম" else "Title") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = newBody, onValueChange = { newBody = it }, label = { Text(if (isBn) "বিস্তারিত" else "Details") }, modifier = Modifier.fillMaxWidth())
        Button(
            onClick = {
                viewModel.addNotice(newTitle, newBody, if (isBn) "প্রশাসন" else "Admin", true)
                newTitle = ""
                newBody = ""
                showComposer = false
                onShowMessage(if (isBn) "নতুন নোটিশ প্রকাশিত হয়েছে" else "New notice published")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isBn) "প্রকাশ করুন" else "Publish")
        }
    }

    uiState.notices.forEach { notice ->
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = ext.subtleSurface,
            border = BorderStroke(1.dp, ext.cardBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(if (isBn) notice.categoryBn else notice.categoryEn, style = MaterialTheme.typography.labelSmall, color = ext.orangeAction, fontWeight = FontWeight.Bold)
                    Text(if (isBn) notice.dateBn else notice.dateEn, style = MaterialTheme.typography.labelSmall, color = ext.mutedText)
                }
                Text(if (isBn) notice.titleBn else notice.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(if (isBn) notice.bodyBn else notice.bodyEn, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun StudentProfileModalContent(uiState: PortalUiState, onDialPhone: (String) -> Unit) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    val p = uiState.studentProfile

    Text(
        text = if (isBn) "ডিজিটাল শিক্ষার্থী আইডি কার্ড" else "Digital Student ID Card",
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold
    )

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = ext.navyAction,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                Image(
                    painter = painterResource(id = R.drawable.img_student_avatar),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(68.dp).clip(CircleShape).border(2.dp, Color.White, CircleShape)
                )
                Column {
                    Text(if (isBn) p.nameBn else p.nameEn, style = MaterialTheme.typography.titleMedium, color = Color.White, fontWeight = FontWeight.Bold)
                    Text(if (isBn) p.classBn else p.classEn, style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.85f))
                    Text("ID: ${p.studentId} • Roll: ${p.roll}", style = MaterialTheme.typography.labelSmall, color = ext.goldAccent, fontWeight = FontWeight.Bold)
                }
            }
            HorizontalDivider(color = Color.White.copy(alpha = 0.2f))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                MetricPill(if (isBn) "উপস্থিতি" else "Attendance", p.attendancePercent)
                MetricPill("GPA", p.gpa)
                MetricPill(if (isBn) "রক্তের গ্রুপ" else "Blood", p.bloodGroup)
            }
        }
    }

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = ext.subtleSurface,
        border = BorderStroke(1.dp, ext.cardBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
                Text(if (isBn) "অভিভাবক: ${p.guardianNameBn}" else "Guardian: ${p.guardianNameEn}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(p.emergencyPhone, style = MaterialTheme.typography.bodySmall, color = ext.mutedText)
            }
            FilledTonalButton(onClick = { onDialPhone(p.emergencyPhone) }) {
                Icon(Icons.Rounded.Phone, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(5.dp))
                Text(if (isBn) "কল" else "Call")
            }
        }
    }
}

@Composable
private fun MetricPill(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Text(label, color = Color.White.copy(alpha = 0.75f), fontSize = 11.sp)
    }
}

@Composable
private fun BloodCardModalContent(
    uiState: PortalUiState,
    viewModel: PortalViewModel,
    onDialPhone: (String) -> Unit
) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    val p = uiState.studentProfile

    ModalHeader(if (isBn) "শিক্ষার্থী ব্লাড ও মেডিক্যাল কার্ড" else "Student Blood & Medical Card") { viewModel.closeModal() }

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = ext.softRoseCard,
        border = BorderStroke(1.dp, ext.roseAccent.copy(alpha = 0.3f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(
                    modifier = Modifier.size(56.dp).clip(RoundedCornerShape(14.dp)).background(ext.roseAccent),
                    contentAlignment = Alignment.Center
                ) {
                    Text(p.bloodGroup, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                }
                Column {
                    Text(if (isBn) p.nameBn else p.nameEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(if (isBn) "মেডিক্যাল ফিটনেস: স্বাভাবিক • অ্যালার্জি: নেই" else "Medical Status: Fit • Allergies: None", style = MaterialTheme.typography.bodySmall)
                }
            }
            Text(
                text = if (isBn) "জরুরি অভিভাবক যোগাযোগ: ${p.emergencyPhone}" else "Emergency Guardian Contact: ${p.emergencyPhone}",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { onDialPhone(p.emergencyPhone) },
                    colors = ButtonDefaults.buttonColors(containerColor = ext.roseAccent),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (isBn) "জরুরি কল" else "Emergency Call", color = Color.White)
                }
                OutlinedButton(
                    onClick = { viewModel.openModal(ActiveModal.BLOOD_DONORS) },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (isBn) "রক্তদাতা দেখুন" else "View Donors")
                }
            }
        }
    }
}

@Composable
private fun BloodDonorsModalContent(
    uiState: PortalUiState,
    viewModel: PortalViewModel,
    onDialPhone: (String) -> Unit,
    onShowMessage: (String) -> Unit
) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    val groups = listOf("ALL", "A+", "O+", "B+", "AB+", "O-")
    var showRegisterForm by remember { mutableStateOf(false) }
    var donorName by remember { mutableStateOf("") }
    var donorPhone by remember { mutableStateOf("") }
    var donorGroup by remember { mutableStateOf("A+") }

    ModalHeader(if (isBn) "রক্তদাতা খুঁজুন (২৪/৭)" else "Find Blood Donor (24/7)") { viewModel.closeModal() }

    Row(
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        groups.forEach { grp ->
            FilterChip(
                selected = uiState.selectedBloodGroupFilter == grp,
                onClick = { viewModel.updateBloodGroupFilter(grp) },
                label = { Text(if (grp == "ALL") (if (isBn) "সকল গ্রুপ" else "All") else grp) }
            )
        }
    }

    OutlinedButton(onClick = { showRegisterForm = !showRegisterForm }, modifier = Modifier.fillMaxWidth()) {
        Icon(Icons.Rounded.VolunteerActivism, contentDescription = null)
        Spacer(Modifier.width(6.dp))
        Text(if (isBn) "রক্তদাতা হিসেবে নিবন্ধন করুন" else "Register as Blood Donor")
    }

    if (showRegisterForm) {
        OutlinedTextField(value = donorName, onValueChange = { donorName = it }, label = { Text(if (isBn) "আপনার নাম" else "Your Name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = donorPhone, onValueChange = { donorPhone = it }, label = { Text(if (isBn) "মোবাইল নম্বর" else "Phone Number") }, modifier = Modifier.fillMaxWidth())
        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            groups.drop(1).forEach { g ->
                FilterChip(selected = donorGroup == g, onClick = { donorGroup = g }, label = { Text(g) })
            }
        }
        Button(
            onClick = {
                if (donorName.isNotBlank() && donorPhone.isNotBlank()) {
                    viewModel.registerBloodDonor(donorName, donorGroup, donorPhone, "")
                    donorName = ""
                    donorPhone = ""
                    showRegisterForm = false
                    onShowMessage(if (isBn) "রক্তদাতা তালিকায় যুক্ত হয়েছে!" else "Added to Blood Donor directory!")
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = ext.roseAccent),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isBn) "নিবন্ধন সম্পন্ন করুন" else "Complete Registration", color = Color.White)
        }
    }

    val donors = if (uiState.selectedBloodGroupFilter == "ALL") {
        uiState.bloodDonors
    } else {
        uiState.bloodDonors.filter { it.bloodGroup == uiState.selectedBloodGroupFilter }
    }

    donors.forEach { donor ->
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = ext.subtleSurface,
            border = BorderStroke(1.dp, ext.cardBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(
                    modifier = Modifier.size(44.dp).clip(RoundedCornerShape(12.dp)).background(ext.softRoseCard),
                    contentAlignment = Alignment.Center
                ) {
                    Text(donor.bloodGroup, color = ext.roseAccent, fontWeight = FontWeight.ExtraBold)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(if (isBn) donor.nameBn else donor.nameEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text("${if (isBn) donor.roleBn else donor.roleEn} • ${if (isBn) donor.areaBn else donor.areaEn}", style = MaterialTheme.typography.bodySmall, color = ext.mutedText)
                }
                IconButton(
                    onClick = { onDialPhone(donor.phone) },
                    modifier = Modifier.size(40.dp).clip(CircleShape).background(ext.emeraldTint)
                ) {
                    Icon(Icons.Rounded.Phone, contentDescription = "Call", tint = ext.emerald, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

@Composable
private fun ResultSearchModalContent(uiState: PortalUiState, viewModel: PortalViewModel) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    var rollInput by remember { mutableStateOf("104") }
    var classInput by remember { mutableStateOf(if (isBn) "১০ম শ্রেণি" else "Class 10") }

    ModalHeader(if (isBn) "ফলাফল অনুসন্ধান (Live)" else "Live Result Search") { viewModel.closeModal() }

    OutlinedTextField(
        value = rollInput,
        onValueChange = { rollInput = it },
        label = { Text(if (isBn) "রোল নম্বর (যেমন: 104, 101, 205)" else "Roll Number (e.g. 104, 101, 205)") },
        modifier = Modifier.fillMaxWidth()
    )
    OutlinedTextField(
        value = classInput,
        onValueChange = { classInput = it },
        label = { Text(if (isBn) "শ্রেণি" else "Class") },
        modifier = Modifier.fillMaxWidth()
    )
    Button(
        onClick = { viewModel.lookupResult(rollInput, classInput) },
        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)
    ) {
        Icon(Icons.Rounded.Search, contentDescription = null)
        Spacer(Modifier.width(6.dp))
        Text(if (isBn) "ফলাফল দেখুন" else "Search Result", fontWeight = FontWeight.Bold)
    }

    uiState.lastResultLookup?.let { res ->
        if (res.found) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = ext.emeraldTint,
                border = BorderStroke(1.dp, ext.emerald.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(if (isBn) res.studentNameBn else res.studentNameEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("${res.classLabel} • Roll: ${res.roll}", style = MaterialTheme.typography.bodySmall)
                    Text("GPA: ${res.gpa} (${res.grade}) • ${if (isBn) res.statusBn else res.statusEn}", style = MaterialTheme.typography.titleSmall, color = ext.emerald, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun AcademicCalendarModalContent(uiState: PortalUiState) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    Text(if (isBn) "একাডেমিক ক্যালেন্ডার ২০২৬" else "Academic Calendar 2026", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    uiState.academicEvents.forEach { ev ->
        Surface(shape = RoundedCornerShape(14.dp), color = ext.subtleSurface, border = BorderStroke(1.dp, ext.cardBorder), modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = RoundedCornerShape(8.dp), color = SoftTealTint) {
                    Text(if (isBn) ev.dateBn else ev.dateEn, color = TealAccent, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, modifier = Modifier.padding(8.dp))
                }
                Column {
                    Text(if (isBn) ev.titleBn else ev.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text(if (isBn) ev.typeBn else ev.typeEn, style = MaterialTheme.typography.bodySmall, color = ext.mutedText)
                }
            }
        }
    }
}

@Composable
private fun ExamRoutineModalContent(uiState: PortalUiState) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    Text(if (isBn) "বার্ষিক পরীক্ষার রুটিন (আপডেটেড)" else "Annual Exam Routine (Updated)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    uiState.examRoutines.forEach { ex ->
        Surface(shape = RoundedCornerShape(14.dp), color = ext.subtleSurface, border = BorderStroke(1.dp, ext.cardBorder), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(if (isBn) ex.subjectBn else ex.subjectEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text("${if (isBn) ex.dateBn else ex.dateEn} • ${if (isBn) ex.timeBn else ex.timeEn}", style = MaterialTheme.typography.bodySmall)
                Text(if (isBn) ex.roomBn else ex.roomEn, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
private fun ELibraryModalContent(uiState: PortalUiState, onShowMessage: (String) -> Unit) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    Text(if (isBn) "ই-লাইব্রেরি পোর্টাল" else "E-Library Portal", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    uiState.libraryBooks.forEach { book ->
        Surface(shape = RoundedCornerShape(14.dp), color = ext.subtleSurface, border = BorderStroke(1.dp, ext.cardBorder), modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Icon(Icons.Rounded.MenuBook, contentDescription = null, tint = PurpleAccent)
                Column(modifier = Modifier.weight(1f)) {
                    Text(if (isBn) book.titleBn else book.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text("${if (isBn) book.authorBn else book.authorEn} • ${if (isBn) book.categoryBn else book.categoryEn}", style = MaterialTheme.typography.bodySmall, color = ext.mutedText)
                }
                TextButton(onClick = { onShowMessage(if (isBn) "বইটি রিডারে খোলা হচ্ছে..." else "Opening e-book...") }) {
                    Text(if (isBn) "পড়ুন" else "Read")
                }
            }
        }
    }
}

@Composable
private fun FeesPaymentModalContent(
    uiState: PortalUiState,
    viewModel: PortalViewModel,
    onShowMessage: (String) -> Unit
) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    ModalHeader(if (isBn) "ফি ও বেতন বিবরণী" else "Fees & Payment") { viewModel.closeModal() }

    uiState.feeRecords.forEach { fee ->
        Surface(shape = RoundedCornerShape(14.dp), color = ext.subtleSurface, border = BorderStroke(1.dp, ext.cardBorder), modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(if (isBn) fee.titleBn else fee.titleEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text("${fee.amount} • ${if (isBn) fee.dueDateBn else fee.dueDateEn}", style = MaterialTheme.typography.bodySmall, color = ext.mutedText)
                }
                if (fee.isPaid) {
                    Text(if (isBn) "পরিশোধিত" else "Paid", color = ext.emerald, fontWeight = FontWeight.Bold)
                } else {
                    Button(
                        onClick = {
                            viewModel.payFee(fee.id)
                            onShowMessage(if (isBn) "ফি পরিশোধ সফল হয়েছে!" else "Fee payment successful!")
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = ext.orangeAction)
                    ) {
                        Text(if (isBn) "পরিশোধ" else "Pay", color = Color.White)
                    }
                }
            }
        }
    }
}

@Composable
private fun ClubsModalContent(uiState: PortalUiState, viewModel: PortalViewModel) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    ModalHeader(if (isBn) "ক্লাব ও সহশিক্ষা (১২টি সক্রিয়)" else "Clubs & Co-curricular (12 Active)") { viewModel.closeModal() }

    uiState.clubs.forEach { club ->
        Surface(shape = RoundedCornerShape(14.dp), color = ext.subtleSurface, border = BorderStroke(1.dp, ext.cardBorder), modifier = Modifier.fillMaxWidth()) {
            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(if (isBn) club.nameBn else club.nameEn, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text("${if (isBn) club.scheduleBn else club.scheduleEn} • ${club.membersCount}", style = MaterialTheme.typography.bodySmall, color = ext.mutedText)
                }
                OutlinedButton(onClick = { viewModel.toggleClubMembership(club.id) }) {
                    Text(if (club.joined) (if (isBn) "যুক্ত" else "Joined") else (if (isBn) "যোগ দিন" else "Join"))
                }
            }
        }
    }
}

@Composable
private fun EmergencyHelpdeskModalContent(uiState: PortalUiState, onDialPhone: (String) -> Unit) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    val c = uiState.contactInfo
    Text(if (isBn) "জরুরি হেল্পডেস্ক (২৪/৭)" else "Emergency Helpdesk (24/7)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)

    listOf(
        Triple(if (isBn) "ক্যাম্পাস জরুরি হেল্পলাইন" else "Campus Emergency Helpline", c.emergencyHelpline, ext.roseAccent),
        Triple(if (isBn) "স্কুল হটলাইন" else "School Hotline", c.hotline, MaterialTheme.colorScheme.primary),
        Triple(if (isBn) "অফিস ডেস্ক" else "Main Office Desk", c.officePhone, ext.emerald)
    ).forEach { (label, number, color) ->
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = ext.subtleSurface,
            border = BorderStroke(1.dp, ext.cardBorder),
            modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).clickable { onDialPhone(number) }
        ) {
            Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text(label, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text(number, style = MaterialTheme.typography.bodyMedium, color = color, fontWeight = FontWeight.Bold)
                }
                Icon(Icons.Rounded.PhoneInTalk, contentDescription = "Call", tint = color)
            }
        }
    }
}

@Composable
private fun FullPrincipalMessageContent(uiState: PortalUiState) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    val p = uiState.principalInfo

    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        if (p.customPhotoUri != null) {
            AsyncImage(model = p.customPhotoUri, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.size(60.dp).clip(CircleShape))
        } else {
            Image(painter = painterResource(id = R.drawable.img_principal_portrait), contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.size(60.dp).clip(CircleShape))
        }
        Column {
            Text(if (isBn) p.nameBn else p.nameEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(if (isBn) p.designationBn else p.designationEn, style = MaterialTheme.typography.bodySmall, color = ext.mutedText)
        }
    }
    HorizontalDivider(color = ext.cardBorder)
    Text(
        text = if (isBn) p.fullMessageBn else p.fullMessageEn,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSurface
    )
}

@Composable
private fun InquiryFormModalContent(
    isBn: Boolean,
    viewModel: PortalViewModel,
    onShowMessage: (String) -> Unit
) {
    val ext = LocalPortalColors.current
    var senderName by remember { mutableStateOf("") }
    var senderPhone by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    ModalHeader(if (isBn) "বার্তা / তথ্য জিজ্ঞাসা পাঠান" else "Send Message / Inquiry") { viewModel.closeModal() }

    OutlinedTextField(value = senderName, onValueChange = { senderName = it }, label = { Text(if (isBn) "আপনার নাম *" else "Your Name *") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = senderPhone, onValueChange = { senderPhone = it }, label = { Text(if (isBn) "মোবাইল / ইমেইল" else "Mobile / Email") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(value = message, onValueChange = { message = it }, label = { Text(if (isBn) "আপনার বার্তা বা প্রশ্ন *" else "Your Message or Question *") }, minLines = 3, modifier = Modifier.fillMaxWidth())

    Button(
        onClick = {
            if (senderName.isNotBlank() && message.isNotBlank()) {
                viewModel.submitInquiry(senderName, message)
                onShowMessage(if (isBn) "আপনার বার্তা সফলভাবে পাঠানো হয়েছে!" else "Your inquiry has been sent!")
            } else {
                onShowMessage(if (isBn) "নাম ও বার্তা পূরণ করুন" else "Please fill in name and message")
            }
        },
        colors = ButtonDefaults.buttonColors(containerColor = ext.orangeAction, contentColor = Color.White),
        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)
    ) {
        Icon(Icons.Rounded.Send, contentDescription = null, modifier = Modifier.size(17.dp))
        Spacer(Modifier.width(8.dp))
        Text(if (isBn) "বার্তা পাঠান" else "Send Inquiry", fontWeight = FontWeight.Bold)
    }
}
