package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.*
import com.example.ui.theme.*
import com.example.viewmodel.PortalUiState

@Composable
fun AcademicTabScreen(
    uiState: PortalUiState,
    onOpenModal: (ActiveModal) -> Unit
) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 840.dp)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = if (isBn) "একাডেমিক পোর্টাল" else "Academic Portal",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        // Quick Academic Action Cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            QuickTabActionCard(
                title = if (isBn) "ফলাফল অনুসন্ধান" else "Result Search",
                subtitle = "Live",
                icon = Icons.Rounded.FactCheck,
                tint = IndigoAccent,
                bg = SoftIndigoTint,
                onClick = { onOpenModal(ActiveModal.RESULT_SEARCH) },
                modifier = Modifier.weight(1f)
            )
            QuickTabActionCard(
                title = if (isBn) "ই-লাইব্রেরি" else "E-Library",
                subtitle = "${uiState.libraryBooks.size} Books",
                icon = Icons.Rounded.AutoStories,
                tint = PurpleAccent,
                bg = SoftPurpleTint,
                onClick = { onOpenModal(ActiveModal.E_LIBRARY) },
                modifier = Modifier.weight(1f)
            )
        }

        // Exam Routine Section
        SectionHeaderWithAction(
            title = if (isBn) "পরীক্ষার রুটিন" else "Exam Routine",
            actionLabel = if (isBn) "সব দেখুন" else "View All",
            onAction = { onOpenModal(ActiveModal.EXAM_ROUTINE) }
        )

        uiState.examRoutines.forEach { exam ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, ext.cardBorder),
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(SoftAmberTint),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EventNote,
                            contentDescription = null,
                            tint = AmberAccent
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isBn) exam.subjectBn else exam.subjectEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isBn) "${exam.dateBn} • ${exam.timeBn}" else "${exam.dateEn} • ${exam.timeEn}",
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.mutedText
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = ext.softBlueCard
                    ) {
                        Text(
                            text = if (isBn) exam.roomBn else exam.roomEn,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }

        // Academic Calendar Events
        SectionHeaderWithAction(
            title = if (isBn) "একাডেমিক ক্যালেন্ডার" else "Academic Calendar",
            actionLabel = if (isBn) "বিস্তারিত" else "Details",
            onAction = { onOpenModal(ActiveModal.ACADEMIC_CALENDAR) }
        )

        uiState.academicEvents.forEach { event ->
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, ext.cardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = SoftTealTint
                    ) {
                        Text(
                            text = if (isBn) event.dateBn else event.dateEn,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = TealAccent,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isBn) event.titleBn else event.titleEn,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = if (isBn) event.typeBn else event.typeEn,
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.mutedText
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun TeachersTabScreen(
    uiState: PortalUiState,
    onSelectDept: (String) -> Unit,
    onDialPhone: (String) -> Unit
) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    val departments = listOf("ALL", "প্রশাসন", "বিজ্ঞান", "ভাষা", "প্রযুক্তি", "প্রাথমিক")

    val filtered = if (uiState.selectedTeacherDept == "ALL") {
        uiState.teachers
    } else {
        uiState.teachers.filter { it.departmentBn == uiState.selectedTeacherDept }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 840.dp)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = if (isBn) "নিবেদিত শিক্ষকমণ্ডলী" else "Dedicated Faculty Directory",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            departments.forEach { dept ->
                val selected = uiState.selectedTeacherDept == dept
                FilterChip(
                    selected = selected,
                    onClick = { onSelectDept(dept) },
                    label = {
                        Text(
                            text = if (dept == "ALL") {
                                if (isBn) "সকল বিভাগ" else "All Depts"
                            } else dept
                        )
                    }
                )
            }
        }

        filtered.forEach { teacher ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, ext.cardBorder),
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(ext.softBlueCard),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = (if (isBn) teacher.nameBn else teacher.nameEn).take(1),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isBn) teacher.nameBn else teacher.nameEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isBn) teacher.subjectBn else teacher.subjectEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = "${teacher.qualification} • ${if (isBn) teacher.departmentBn else teacher.departmentEn}",
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.mutedText
                        )
                    }
                    IconButton(
                        onClick = { onDialPhone(teacher.phone) },
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(ext.emeraldTint)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Phone,
                            contentDescription = if (isBn) "কল করুন" else "Call",
                            tint = ext.emerald,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StudentsTabScreen(
    uiState: PortalUiState,
    onOpenModal: (ActiveModal) -> Unit,
    onToggleClub: (String) -> Unit
) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 840.dp)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = if (isBn) "শিক্ষার্থী ও ক্যাম্পাস জীবন" else "Students & Campus Life",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        // Featured Student & Blood Action Cards
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            QuickTabActionCard(
                title = if (isBn) "আইডি ও প্রোফাইল" else "ID & Profile",
                subtitle = uiState.studentProfile.studentId,
                icon = Icons.Rounded.Badge,
                tint = DeepNavy,
                bg = SoftBlueTint,
                onClick = { onOpenModal(ActiveModal.STUDENT_PROFILE) },
                modifier = Modifier.weight(1f)
            )
            QuickTabActionCard(
                title = if (isBn) "রক্তদাতা নেটওয়ার্ক" else "Blood Donors",
                subtitle = "${uiState.bloodDonors.size} Active",
                icon = Icons.Rounded.Bloodtype,
                tint = RoseAccent,
                bg = SoftRoseTint,
                onClick = { onOpenModal(ActiveModal.BLOOD_DONORS) },
                modifier = Modifier.weight(1f)
            )
        }

        Text(
            text = if (isBn) "মেধাবী শিক্ষার্থী তালিকা" else "Student Merit Directory",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        uiState.studentsDirectory.forEach { student ->
            Surface(
                shape = RoundedCornerShape(15.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, ext.cardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = ext.softBlueCard
                    ) {
                        Text(
                            text = "#${student.roll}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isBn) student.nameBn else student.nameEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${if (isBn) student.classBn else student.classEn} • GPA ${student.gpa}",
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.mutedText
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = ext.softRoseCard
                    ) {
                        Text(
                            text = student.bloodGroup,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = ext.roseAccent,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }

        SectionHeaderWithAction(
            title = if (isBn) "ক্লাব ও সহশিক্ষা" else "Clubs & Co-curricular",
            actionLabel = if (isBn) "সব ক্লাব" else "All Clubs",
            onAction = { onOpenModal(ActiveModal.CLUBS) }
        )

        uiState.clubs.forEach { club ->
            Surface(
                shape = RoundedCornerShape(15.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, ext.cardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isBn) club.nameBn else club.nameEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${if (isBn) club.scheduleBn else club.scheduleEn} • ${club.membersCount} ${if (isBn) "সদস্য" else "members"}",
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.mutedText
                        )
                    }
                    OutlinedButton(
                        onClick = { onToggleClub(club.id) },
                        shape = RoundedCornerShape(50),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = if (club.joined) {
                                if (isBn) "যুক্ত আছেন" else "Joined"
                            } else {
                                if (isBn) "যোগ দিন" else "Join"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AdmissionFeesTabScreen(
    uiState: PortalUiState,
    onOpenModal: (ActiveModal) -> Unit,
    onPayFee: (String) -> Unit
) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 840.dp)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = if (isBn) "ভর্তি ও ফি বিবরণী" else "Admission & Fee Ledger",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        // Admission Banner Card
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = ext.navyAction,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(50),
                    color = EmeraldGreen
                ) {
                    Text(
                        text = if (isBn) "ভর্তি চলছে • শিক্ষাবর্ষ ২০২৬-২৭" else "Admissions Open • Session 2026-27",
                        color = Color.White,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = if (isBn) "প্লে থেকে ৯ম শ্রেণিতে অনলাইন ভর্তি আবেদন" else "Online Admission Application (Play – Class 9)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Button(
                    onClick = { onOpenModal(ActiveModal.ADMISSION_FORM) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ext.orangeAction,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.defaultMinSize(minHeight = 44.dp)
                ) {
                    Icon(Icons.Rounded.AppRegistration, contentDescription = null, modifier = Modifier.size(17.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(if (isBn) "ভর্তি ফরম পূরণ করুন" else "Fill Admission Form", fontWeight = FontWeight.Bold)
                }
            }
        }

        Text(
            text = if (isBn) "শিক্ষার্থীর ফি ও বেতন বিবরণী" else "Student Tuition & Fee Statement",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        uiState.feeRecords.forEach { fee ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, ext.cardBorder),
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (fee.isPaid) ext.emeraldTint else BurntOrangeLight),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (fee.isPaid) Icons.Rounded.CheckCircle else Icons.Rounded.ReceiptLong,
                            contentDescription = null,
                            tint = if (fee.isPaid) ext.emerald else BurntOrange
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isBn) fee.titleBn else fee.titleEn,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${fee.amount} • ${if (isBn) "শেষ তারিখ: ${fee.dueDateBn}" else "Due: ${fee.dueDateEn}"}",
                            style = MaterialTheme.typography.bodySmall,
                            color = ext.mutedText
                        )
                    }
                    if (fee.isPaid) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = ext.emeraldTint
                        ) {
                            Text(
                                text = if (isBn) "পরিশোধিত" else "Paid",
                                color = ext.emerald,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                            )
                        }
                    } else {
                        Button(
                            onClick = { onPayFee(fee.id) },
                            colors = ButtonDefaults.buttonColors(containerColor = ext.orangeAction),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = if (isBn) "পরিশোধ" else "Pay Now",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun NoticeTabScreen(
    uiState: PortalUiState,
    onFilterSelect: (String) -> Unit,
    onAddNoticeClick: () -> Unit
) {
    val ext = LocalPortalColors.current
    val isBn = uiState.isBangla
    val categories = listOf("ALL", "পরীক্ষা", "ভর্তি", "সহশিক্ষা", "প্রশাসন")
    val filtered = if (uiState.selectedNoticeFilter == "ALL") {
        uiState.notices
    } else {
        uiState.notices.filter { it.categoryBn == uiState.selectedNoticeFilter }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 840.dp)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (isBn) "অফিশিয়াল নোটিশ বোর্ড" else "Official Notice Board",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            if (uiState.isControlMode || uiState.portalMode == PortalMode.ADMIN) {
                FilledTonalButton(onClick = onAddNoticeClick) {
                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(if (isBn) "নতুন নোটিশ" else "New Notice")
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { cat ->
                FilterChip(
                    selected = uiState.selectedNoticeFilter == cat,
                    onClick = { onFilterSelect(cat) },
                    label = {
                        Text(
                            if (cat == "ALL") {
                                if (isBn) "সকল নোটিশ" else "All Notices"
                            } else cat
                        )
                    }
                )
            }
        }

        filtered.forEach { notice ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(
                    1.dp,
                    if (notice.isUrgent) ext.orangeAction.copy(alpha = 0.45f) else ext.cardBorder
                ),
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (notice.isUrgent) BurntOrangeLight else ext.softBlueCard
                        ) {
                            Text(
                                text = if (isBn) notice.categoryBn else notice.categoryEn,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (notice.isUrgent) ext.orangeAction else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                            )
                        }
                        Text(
                            text = if (isBn) notice.dateBn else notice.dateEn,
                            style = MaterialTheme.typography.labelSmall,
                            color = ext.mutedText
                        )
                    }
                    Text(
                        text = if (isBn) notice.titleBn else notice.titleEn,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isBn) notice.bodyBn else notice.bodyEn,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickTabActionCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    bg: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ext = LocalPortalColors.current
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, ext.cardBorder),
        shadowElevation = 2.dp,
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(11.dp))
                    .background(bg),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(21.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = tint,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun SectionHeaderWithAction(
    title: String,
    actionLabel: String,
    onAction: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        TextButton(onClick = onAction) {
            Text(actionLabel, fontWeight = FontWeight.Bold)
        }
    }
}
