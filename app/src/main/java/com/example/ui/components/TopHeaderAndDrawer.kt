package com.example.ui.components

import androidx.compose.animation.animateColorAsState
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
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.*
import com.example.ui.theme.LocalPortalColors
import com.example.viewmodel.PortalUiState

@Composable
fun PortalTopHeader(
    uiState: PortalUiState,
    onMenuClick: () -> Unit,
    onProfileClick: () -> Unit,
    onSearchClick: () -> Unit,
    onThemeToggle: () -> Unit,
    onLockToggle: () -> Unit,
    onControlClick: () -> Unit,
    onLanguageToggle: () -> Unit,
    onNotificationsClick: () -> Unit,
    onSelectPortalMode: (PortalMode) -> Unit
) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla

    Surface(
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 3.dp,
        tonalElevation = 0.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
        ) {
            // Primary Top Bar Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onMenuClick,
                    modifier = Modifier
                        .size(44.dp)
                        .minimumInteractiveComponentSize()
                        .testTag("drawer_menu_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Menu,
                        contentDescription = if (isBn) "মেনু ড্রয়ার" else "Menu drawer",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }

                // School emblem/logo
                Image(
                    painter = painterResource(id = R.drawable.img_school_icon_fg),
                    contentDescription = if (isBn) "স্কুল লোগো" else "School emblem",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .border(1.5.dp, ext.cardBorder, CircleShape)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isBn) "মোগলবাসা স্কুল" else "Mogolbasa School",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = if (isBn) "স্মার্ট ক্যাম্পাস পোর্টাল" else "Smart Campus Portal",
                        style = MaterialTheme.typography.labelSmall,
                        color = ext.mutedText,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Search Icon
                IconButton(
                    onClick = onSearchClick,
                    modifier = Modifier
                        .size(40.dp)
                        .minimumInteractiveComponentSize()
                        .testTag("top_search_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = if (isBn) "খুঁজুন" else "Search",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }

                // Dark / Light Theme Toggle
                IconButton(
                    onClick = onThemeToggle,
                    modifier = Modifier
                        .size(40.dp)
                        .minimumInteractiveComponentSize()
                        .testTag("theme_toggle_button")
                ) {
                    Icon(
                        imageVector = if (uiState.isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                        contentDescription = if (isBn) "থিম পরিবর্তন" else "Toggle theme",
                        tint = if (uiState.isDarkTheme) ext.goldAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }

                // Notification Bell with Unread Badge
                Box(contentAlignment = Alignment.Center) {
                    IconButton(
                        onClick = onNotificationsClick,
                        modifier = Modifier
                            .size(40.dp)
                            .minimumInteractiveComponentSize()
                            .testTag("notifications_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Notifications,
                            contentDescription = if (isBn) "নোটিফিকেশন" else "Notifications",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(21.dp)
                        )
                    }
                    if (uiState.unreadCount > 0) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(top = 5.dp, end = 5.dp)
                                .defaultMinSize(minWidth = 17.dp, minHeight = 17.dp)
                                .clip(CircleShape)
                                .background(ext.orangeAction)
                                .padding(horizontal = 4.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = uiState.unreadCount.toString(),
                                color = Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                lineHeight = 11.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.width(4.dp))

                // User Profile Avatar
                Image(
                    painter = painterResource(id = R.drawable.img_student_avatar),
                    contentDescription = if (isBn) "ব্যবহারকারীর প্রোফাইল" else "User profile avatar",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .border(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f), CircleShape)
                        .clickable(onClick = onProfileClick)
                        .testTag("top_profile_avatar")
                )
            }

            HorizontalDivider(color = ext.cardBorder.copy(alpha = 0.7f), thickness = 0.75.dp)

            // Action Utility Strip (Lock/Admin + কন্ট্রোল pill + ENG toggle + Portal Mode switcher)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 12.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Lock/Admin Icon Button
                Surface(
                    shape = CircleShape,
                    color = if (uiState.isControlMode) ext.emeraldTint else ext.subtleSurface,
                    border = BorderStroke(1.dp, if (uiState.isControlMode) ext.emerald else ext.cardBorder),
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onLockToggle)
                        .testTag("lock_admin_button")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (uiState.isControlMode) Icons.Rounded.LockOpen else Icons.Rounded.Lock,
                            contentDescription = if (isBn) "অ্যাডমিন লক" else "Admin lock",
                            tint = if (uiState.isControlMode) ext.emerald else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                // "কন্ট্রোল" (Control) Pill Button
                Surface(
                    shape = RoundedCornerShape(50),
                    color = if (uiState.isControlMode) ext.navyAction else ext.subtleSurface,
                    border = BorderStroke(1.dp, if (uiState.isControlMode) ext.navyAction else ext.cardBorder),
                    modifier = Modifier
                        .height(34.dp)
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onControlClick)
                        .testTag("control_pill_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 11.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Tune,
                            contentDescription = null,
                            tint = if (uiState.isControlMode) Color.White else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = if (isBn) "কন্ট্রোল" else "Control",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = if (uiState.isControlMode) Color.White else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                // "ENG" / "বাংলা" Language Switcher Button
                Surface(
                    shape = RoundedCornerShape(50),
                    color = ext.softBlueCard,
                    border = BorderStroke(1.dp, ext.softBlueBorder),
                    modifier = Modifier
                        .height(34.dp)
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onLanguageToggle)
                        .testTag("language_toggle_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 11.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Translate,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = if (isBn) "ENG" else "বাংলা",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                VerticalDivider(
                    modifier = Modifier.height(20.dp),
                    thickness = 1.dp,
                    color = ext.cardBorder
                )

                // Portal Mode Switcher Label + Pills
                Text(
                    text = if (isBn) "পোর্টাল মোড:" else "Portal Mode:",
                    style = MaterialTheme.typography.labelMedium,
                    color = ext.mutedText,
                    fontWeight = FontWeight.SemiBold
                )

                PortalMode.entries.forEach { mode ->
                    val selected = uiState.portalMode == mode
                    val bgColor by animateColorAsState(
                        targetValue = if (selected) ext.navyAction else ext.subtleSurface,
                        label = "mode_bg"
                    )
                    val textColor by animateColorAsState(
                        targetValue = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        label = "mode_fg"
                    )
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = bgColor,
                        border = BorderStroke(
                            1.dp,
                            if (selected) ext.navyAction else ext.cardBorder
                        ),
                        modifier = Modifier
                            .height(34.dp)
                            .clip(RoundedCornerShape(50))
                            .clickable { onSelectPortalMode(mode) }
                            .testTag("portal_mode_${mode.name.lowercase()}")
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (isBn) mode.labelBn else mode.labelEn,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                color = textColor,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun PortalBottomBar(
    selectedTab: BottomTab,
    isBangla: Boolean,
    onSelectTab: (BottomTab) -> Unit
) {
    val ext = LocalPortalColors.current

    Surface(
        color = ext.navBarBackground,
        shadowElevation = 10.dp,
        border = BorderStroke(0.75.dp, ext.cardBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 4.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BottomTab.entries.forEach { tab ->
                val isSelected = tab == selectedTab
                val (activeIcon, inactiveIcon) = bottomTabIcons(tab)
                val pillColor by animateColorAsState(
                    targetValue = if (isSelected) ext.activeNavPill else Color.Transparent,
                    label = "nav_pill"
                )
                val tintColor by animateColorAsState(
                    targetValue = if (isSelected) MaterialTheme.colorScheme.primary else ext.mutedText,
                    label = "nav_tint"
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .defaultMinSize(minHeight = 48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onSelectTab(tab) }
                        .padding(vertical = 3.dp)
                        .testTag("bottom_tab_${tab.name.lowercase()}"),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(pillColor)
                            .padding(horizontal = 11.dp, vertical = 4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isSelected) activeIcon else inactiveIcon,
                            contentDescription = if (isBangla) tab.labelBn else tab.labelEn,
                            tint = tintColor,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = if (isBangla) tab.labelBn else tab.labelEn,
                        fontSize = 10.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = tintColor,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

private fun bottomTabIcons(tab: BottomTab): Pair<ImageVector, ImageVector> = when (tab) {
    BottomTab.HOME -> Icons.Rounded.Home to Icons.Outlined.Home
    BottomTab.ACADEMIC -> Icons.Rounded.MenuBook to Icons.Outlined.MenuBook
    BottomTab.TEACHERS -> Icons.Rounded.School to Icons.Outlined.School
    BottomTab.STUDENTS -> Icons.Rounded.Groups to Icons.Outlined.Groups
    BottomTab.ADMISSION_FEES -> Icons.Rounded.Payments to Icons.Outlined.Payments
    BottomTab.NOTICE -> Icons.Rounded.Campaign to Icons.Outlined.Campaign
}

@Composable
fun PortalNavigationDrawerContent(
    uiState: PortalUiState,
    onSelectTab: (BottomTab) -> Unit,
    onOpenModal: (ActiveModal) -> Unit,
    onToggleLanguage: () -> Unit,
    onToggleTheme: () -> Unit,
    onCloseDrawer: () -> Unit
) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla

    ModalDrawerSheet(
        drawerContainerColor = MaterialTheme.colorScheme.surface,
        modifier = Modifier.widthIn(max = 310.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .verticalScroll(rememberScrollState())
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Drawer Header
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = ext.navyAction,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_school_icon_fg),
                        contentDescription = null,
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                    )
                    Column {
                        Text(
                            text = if (isBn) "মোগলবাসা স্কুল পোর্টাল" else "Mogolbasa School Portal",
                            style = MaterialTheme.typography.titleSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isBn) "মোড: ${uiState.portalMode.labelBn}" else "Mode: ${uiState.portalMode.labelEn}",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = if (isBn) "প্রধান নেভিগেশন" else "Main Navigation",
                style = MaterialTheme.typography.labelMedium,
                color = ext.mutedText,
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            BottomTab.entries.forEach { tab ->
                val icon = bottomTabIcons(tab).first
                NavigationDrawerItem(
                    label = { Text(if (isBn) tab.labelBn else tab.labelEn) },
                    selected = uiState.selectedTab == tab,
                    onClick = {
                        onSelectTab(tab)
                        onCloseDrawer()
                    },
                    icon = { Icon(icon, contentDescription = null) },
                    modifier = Modifier.height(48.dp)
                )
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp), color = ext.cardBorder)

            Text(
                text = if (isBn) "দ্রুত সেবা" else "Quick Services",
                style = MaterialTheme.typography.labelMedium,
                color = ext.mutedText,
                modifier = Modifier.padding(horizontal = 8.dp)
            )

            NavigationDrawerItem(
                label = { Text(if (isBn) "অনলাইন ভর্তি আবেদন" else "Online Admission") },
                selected = false,
                onClick = {
                    onCloseDrawer()
                    onOpenModal(ActiveModal.ADMISSION_FORM)
                },
                icon = { Icon(Icons.Rounded.AppRegistration, contentDescription = null) }
            )
            NavigationDrawerItem(
                label = { Text(if (isBn) "ফলাফল অনুসন্ধান" else "Result Search") },
                selected = false,
                onClick = {
                    onCloseDrawer()
                    onOpenModal(ActiveModal.RESULT_SEARCH)
                },
                icon = { Icon(Icons.Rounded.FactCheck, contentDescription = null) }
            )
            NavigationDrawerItem(
                label = { Text(if (isBn) "রক্তদাতা খুঁজুন (২৪/৭)" else "Blood Donor (24/7)") },
                selected = false,
                onClick = {
                    onCloseDrawer()
                    onOpenModal(ActiveModal.BLOOD_DONORS)
                },
                icon = { Icon(Icons.Rounded.Bloodtype, contentDescription = null) }
            )
            NavigationDrawerItem(
                label = { Text(if (isBn) "কন্ট্রোল ও এডিট প্যানেল" else "Control & Edit Panel") },
                selected = false,
                onClick = {
                    onCloseDrawer()
                    onOpenModal(ActiveModal.CONTROL_PANEL)
                },
                icon = { Icon(Icons.Rounded.AdminPanelSettings, contentDescription = null) }
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp), color = ext.cardBorder)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onToggleLanguage,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (isBn) "ENG" else "বাংলা")
                }
                OutlinedButton(
                    onClick = onToggleTheme,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = if (uiState.isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(if (uiState.isDarkTheme) "Light" else "Dark")
                }
            }
        }
    }
}
