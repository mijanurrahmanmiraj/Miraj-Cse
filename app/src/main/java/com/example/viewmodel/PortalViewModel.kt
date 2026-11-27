package com.example.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import com.example.model.*
import com.example.ui.theme.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class PortalUiState(
    val language: Language = Language.BN,
    val isDarkTheme: Boolean = false,
    val isControlMode: Boolean = false,
    val portalMode: PortalMode = PortalMode.STUDENT,
    val selectedTab: BottomTab = BottomTab.HOME,
    val activeModal: ActiveModal = ActiveModal.NONE,
    val heroInfo: HeroBannerInfo = HeroBannerInfo(),
    val stats: SchoolStats = SchoolStats(),
    val studentProfile: StudentProfileInfo = StudentProfileInfo(),
    val principalInfo: PrincipalInfo = PrincipalInfo(),
    val developerInfo: DeveloperInfo = DeveloperInfo(),
    val contactInfo: ContactInfo = ContactInfo(),
    val notifications: List<NotificationEntry> = defaultNotifications(),
    val notices: List<NoticeItem> = defaultNotices(),
    val teachers: List<TeacherItem> = defaultTeachers(),
    val studentsDirectory: List<StudentDirectoryItem> = defaultStudents(),
    val bloodDonors: List<BloodDonorItem> = defaultBloodDonors(),
    val examRoutines: List<ExamRoutineItem> = defaultExamRoutines(),
    val academicEvents: List<AcademicEventItem> = defaultAcademicEvents(),
    val feeRecords: List<FeeRecordItem> = defaultFeeRecords(),
    val libraryBooks: List<LibraryBookItem> = defaultLibraryBooks(),
    val clubs: List<ClubItem> = defaultClubs(),
    val searchQuery: String = "",
    val selectedNoticeFilter: String = "ALL",
    val selectedTeacherDept: String = "ALL",
    val selectedBloodGroupFilter: String = "ALL",
    val lastResultLookup: ResultLookupOutcome? = null,
    val lastSubmittedMessage: String? = null
) {
    val unreadCount: Int get() = notifications.count { it.isUnread }
    val isBangla: Boolean get() = language == Language.BN
}

class PortalViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PortalUiState())
    val uiState: StateFlow<PortalUiState> = _uiState.asStateFlow()

    val essentialServices: List<ServiceCardModel> = listOf(
        ServiceCardModel(
            action = ServiceAction.ONLINE_ADMISSION,
            titleBn = "অনলাইন ভর্তি",
            titleEn = "Online Admission",
            subtitleBn = "নতুন শ্রেণিতে আবেদন ফরম",
            subtitleEn = "New class admission form",
            badgeText = "Open",
            badgeColor = EmeraldGreen,
            iconBgColor = BurntOrangeLight,
            iconTintColor = BurntOrange
        ),
        ServiceCardModel(
            action = ServiceAction.RESULT_SEARCH,
            titleBn = "ফলাফল অনুসন্ধান",
            titleEn = "Result Search",
            subtitleBn = "রোল ও শ্রেণি দিয়ে মার্কশিট",
            subtitleEn = "Search grades by roll",
            badgeText = "Live",
            badgeColor = IndigoAccent,
            iconBgColor = SoftIndigoTint,
            iconTintColor = IndigoAccent
        ),
        ServiceCardModel(
            action = ServiceAction.ACADEMIC_CALENDAR,
            titleBn = "একাডেমিক ক্যালেন্ডার",
            titleEn = "Academic Calendar",
            subtitleBn = "ছুটি ও পরীক্ষার বার্ষিক সূচি",
            subtitleEn = "Holidays & annual schedule",
            badgeText = null,
            badgeColor = TealAccent,
            iconBgColor = SoftTealTint,
            iconTintColor = TealAccent
        ),
        ServiceCardModel(
            action = ServiceAction.EXAM_ROUTINE,
            titleBn = "পরীক্ষার রুটিন",
            titleEn = "Exam Routine",
            subtitleBn = "অর্ধবার্ষিক ও বার্ষিক সূচি",
            subtitleEn = "Midterm & final schedule",
            badgeText = "Updated",
            badgeColor = AmberAccent,
            iconBgColor = SoftAmberTint,
            iconTintColor = AmberAccent
        ),
        ServiceCardModel(
            action = ServiceAction.E_LIBRARY,
            titleBn = "ই-লাইব্রেরি পোর্টাল",
            titleEn = "E-Library Portal",
            subtitleBn = "ডিজিটাল পাঠ্যবই ও নোটস",
            subtitleEn = "Digital textbooks & notes",
            badgeText = null,
            badgeColor = PurpleAccent,
            iconBgColor = SoftPurpleTint,
            iconTintColor = PurpleAccent
        ),
        ServiceCardModel(
            action = ServiceAction.FEES_PAYMENT,
            titleBn = "ফি ও বেতন বিবরণী",
            titleEn = "Fees & Payment",
            subtitleBn = "মাসিক বেতন ও রশিদ যাচাই",
            subtitleEn = "Monthly tuition & receipts",
            badgeText = null,
            badgeColor = EmeraldGreen,
            iconBgColor = EmeraldTint,
            iconTintColor = EmeraldGreen
        ),
        ServiceCardModel(
            action = ServiceAction.CLUBS,
            titleBn = "ক্লাব ও সহশিক্ষা",
            titleEn = "Clubs & Co-curricular",
            subtitleBn = "বিজ্ঞান, বিতর্ক ও স্কাউট",
            subtitleEn = "Science, debate & scouts",
            badgeText = "12 Active",
            badgeColor = TealAccent,
            iconBgColor = SoftBlueTint,
            iconTintColor = DeepNavy
        ),
        ServiceCardModel(
            action = ServiceAction.BLOOD_DONOR,
            titleBn = "রক্তদাতা খুঁজুন",
            titleEn = "Find Blood Donor",
            subtitleBn = "জরুরি ক্যাম্পাস ব্লাড ব্যাংক",
            subtitleEn = "Emergency campus blood bank",
            badgeText = "24/7",
            badgeColor = RoseAccent,
            iconBgColor = SoftRoseTint,
            iconTintColor = RoseAccent
        ),
        ServiceCardModel(
            action = ServiceAction.EMERGENCY_HELPDESK,
            titleBn = "জরুরি হেল্পডেস্ক",
            titleEn = "Emergency Helpdesk",
            subtitleBn = "তাৎক্ষণিক ক্যাম্পাস সহায়তা",
            subtitleEn = "Instant campus assistance",
            badgeText = "24/7",
            badgeColor = BurntOrange,
            iconBgColor = BurntOrangeLight,
            iconTintColor = BurntOrange
        )
    )

    fun toggleLanguage() {
        _uiState.update { state ->
            state.copy(language = if (state.language == Language.BN) Language.EN else Language.BN)
        }
    }

    fun toggleTheme() {
        _uiState.update { it.copy(isDarkTheme = !it.isDarkTheme) }
    }

    fun toggleControlMode() {
        _uiState.update { it.copy(isControlMode = !it.isControlMode) }
    }

    fun selectPortalMode(mode: PortalMode) {
        _uiState.update { it.copy(portalMode = mode) }
    }

    fun selectBottomTab(tab: BottomTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun openModal(modal: ActiveModal) {
        _uiState.update { it.copy(activeModal = modal) }
    }

    fun closeModal() {
        _uiState.update { it.copy(activeModal = ActiveModal.NONE) }
    }

    fun openService(action: ServiceAction) {
        val modal = when (action) {
            ServiceAction.ONLINE_ADMISSION -> ActiveModal.ADMISSION_FORM
            ServiceAction.RESULT_SEARCH -> ActiveModal.RESULT_SEARCH
            ServiceAction.ACADEMIC_CALENDAR -> ActiveModal.ACADEMIC_CALENDAR
            ServiceAction.EXAM_ROUTINE -> ActiveModal.EXAM_ROUTINE
            ServiceAction.E_LIBRARY -> ActiveModal.E_LIBRARY
            ServiceAction.FEES_PAYMENT -> ActiveModal.FEES_PAYMENT
            ServiceAction.CLUBS -> ActiveModal.CLUBS
            ServiceAction.BLOOD_DONOR -> ActiveModal.BLOOD_DONORS
            ServiceAction.EMERGENCY_HELPDESK -> ActiveModal.EMERGENCY_HELPDESK
        }
        openModal(modal)
    }

    fun markAllNotificationsRead() {
        _uiState.update { state ->
            state.copy(notifications = state.notifications.map { it.copy(isUnread = false) })
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun updateNoticeFilter(category: String) {
        _uiState.update { it.copy(selectedNoticeFilter = category) }
    }

    fun updateTeacherDept(dept: String) {
        _uiState.update { it.copy(selectedTeacherDept = dept) }
    }

    fun updateBloodGroupFilter(group: String) {
        _uiState.update { it.copy(selectedBloodGroupFilter = group) }
    }

    fun updateHeroInfo(
        statusBadgeBn: String,
        statusBadgeEn: String,
        titleBn: String,
        titleEn: String,
        taglineBn: String,
        taglineEn: String
    ) {
        _uiState.update { state ->
            state.copy(
                heroInfo = state.heroInfo.copy(
                    statusBadgeBn = statusBadgeBn.ifBlank { state.heroInfo.statusBadgeBn },
                    statusBadgeEn = statusBadgeEn.ifBlank { state.heroInfo.statusBadgeEn },
                    titleBn = titleBn.ifBlank { state.heroInfo.titleBn },
                    titleEn = titleEn.ifBlank { state.heroInfo.titleEn },
                    taglineBn = taglineBn.ifBlank { state.heroInfo.taglineBn },
                    taglineEn = taglineEn.ifBlank { state.heroInfo.taglineEn }
                ),
                activeModal = ActiveModal.NONE
            )
        }
    }

    fun updateStats(students: String, teachers: String, passRate: String, campusAreaBn: String) {
        _uiState.update { state ->
            state.copy(
                stats = state.stats.copy(
                    students = students.ifBlank { state.stats.students },
                    teachers = teachers.ifBlank { state.stats.teachers },
                    passRate = passRate.ifBlank { state.stats.passRate },
                    campusAreaBn = campusAreaBn.ifBlank { state.stats.campusAreaBn },
                    campusAreaEn = campusAreaBn.ifBlank { state.stats.campusAreaEn }
                ),
                activeModal = ActiveModal.NONE
            )
        }
    }

    fun updatePrincipalInfo(nameBn: String, designationBn: String, quoteBn: String) {
        _uiState.update { state ->
            state.copy(
                principalInfo = state.principalInfo.copy(
                    nameBn = nameBn.ifBlank { state.principalInfo.nameBn },
                    designationBn = designationBn.ifBlank { state.principalInfo.designationBn },
                    quoteBn = quoteBn.ifBlank { state.principalInfo.quoteBn }
                ),
                activeModal = ActiveModal.NONE
            )
        }
    }

    fun updatePrincipalPhoto(uri: Uri?) {
        _uiState.update { state ->
            state.copy(principalInfo = state.principalInfo.copy(customPhotoUri = uri))
        }
    }

    fun updateCampusBannerPhoto(uri: Uri?) {
        _uiState.update { state ->
            state.copy(heroInfo = state.heroInfo.copy(customBannerUri = uri))
        }
    }

    fun updateContactInfo(
        addressBn: String,
        officePhone: String,
        hotline: String,
        emergencyHelpline: String,
        email: String,
        hoursBn: String
    ) {
        _uiState.update { state ->
            state.copy(
                contactInfo = state.contactInfo.copy(
                    addressBn = addressBn.ifBlank { state.contactInfo.addressBn },
                    officePhone = officePhone.ifBlank { state.contactInfo.officePhone },
                    hotline = hotline.ifBlank { state.contactInfo.hotline },
                    emergencyHelpline = emergencyHelpline.ifBlank { state.contactInfo.emergencyHelpline },
                    email = email.ifBlank { state.contactInfo.email },
                    hoursBn = hoursBn.ifBlank { state.contactInfo.hoursBn }
                ),
                activeModal = ActiveModal.NONE
            )
        }
    }

    fun lookupResult(rollInput: String, classInput: String) {
        val trimmedRoll = rollInput.trim()
        val matched = _uiState.value.studentsDirectory.find { it.roll == trimmedRoll }
        val outcome = if (matched != null) {
            ResultLookupOutcome(
                found = true,
                studentNameBn = matched.nameBn,
                studentNameEn = matched.nameEn,
                classLabel = classInput.ifBlank { matched.classBn },
                roll = matched.roll,
                gpa = matched.gpa,
                grade = if (matched.gpa == "5.00") "A+" else "A",
                statusBn = "উত্তীর্ণ (মেধা তালিকা)",
                statusEn = "Passed (Merit List)"
            )
        } else if (trimmedRoll.isNotEmpty()) {
            ResultLookupOutcome(
                found = true,
                studentNameBn = "নমুনা শিক্ষার্থী #$trimmedRoll",
                studentNameEn = "Student Roll #$trimmedRoll",
                classLabel = classInput,
                roll = trimmedRoll,
                gpa = "4.85",
                grade = "A",
                statusBn = "উত্তীর্ণ",
                statusEn = "Passed"
            )
        } else {
            ResultLookupOutcome(found = false)
        }
        _uiState.update { it.copy(lastResultLookup = outcome) }
    }

    fun payFee(feeId: String) {
        _uiState.update { state ->
            state.copy(
                feeRecords = state.feeRecords.map { fee ->
                    if (fee.id == feeId) fee.copy(isPaid = true) else fee
                }
            )
        }
    }

    fun toggleClubMembership(clubId: String) {
        _uiState.update { state ->
            state.copy(
                clubs = state.clubs.map { club ->
                    if (club.id == clubId) {
                        val nextJoined = !club.joined
                        club.copy(
                            joined = nextJoined,
                            membersCount = if (nextJoined) club.membersCount + 1 else (club.membersCount - 1).coerceAtLeast(0)
                        )
                    } else club
                }
            )
        }
    }

    fun registerBloodDonor(name: String, bloodGroup: String, phone: String, area: String) {
        if (name.isBlank() || phone.isBlank()) return
        val newDonor = BloodDonorItem(
            id = "donor_${System.currentTimeMillis()}",
            nameBn = name.trim(),
            nameEn = name.trim(),
            bloodGroup = bloodGroup,
            roleBn = "নিবন্ধিত স্বেচ্ছাসেবী",
            roleEn = "Registered Volunteer",
            areaBn = area.ifBlank { "মোগলবাসা ক্যাম্পাস" },
            areaEn = area.ifBlank { "Mogolbasa Campus" },
            phone = phone.trim(),
            available = true
        )
        _uiState.update { state ->
            state.copy(bloodDonors = listOf(newDonor) + state.bloodDonors)
        }
    }

    fun addNotice(titleBn: String, bodyBn: String, categoryBn: String, isUrgent: Boolean) {
        if (titleBn.isBlank()) return
        val newNotice = NoticeItem(
            id = "notice_${System.currentTimeMillis()}",
            titleBn = titleBn.trim(),
            titleEn = titleBn.trim(),
            bodyBn = bodyBn.ifBlank { titleBn.trim() },
            bodyEn = bodyBn.ifBlank { titleBn.trim() },
            dateBn = "আজ",
            dateEn = "Today",
            categoryBn = categoryBn,
            categoryEn = categoryBn,
            isUrgent = isUrgent
        )
        _uiState.update { state ->
            state.copy(
                notices = listOf(newNotice) + state.notices,
                notifications = listOf(
                    NotificationEntry(
                        id = "notif_${System.currentTimeMillis()}",
                        titleBn = "নতুন নোটিশ: ${titleBn.trim()}",
                        titleEn = "New Notice: ${titleBn.trim()}",
                        timeBn = "এইমাত্র",
                        timeEn = "Just now",
                        isUnread = true
                    )
                ) + state.notifications
            )
        }
    }

    fun submitInquiry(senderName: String, message: String) {
        _uiState.update {
            it.copy(
                lastSubmittedMessage = senderName,
                activeModal = ActiveModal.NONE
            )
        }
    }
}

private fun defaultNotifications() = listOf(
    NotificationEntry(
        id = "n1",
        titleBn = "২০২৬ শিক্ষাবর্ষের বার্ষিক পরীক্ষার রুটিন প্রকাশিত হয়েছে",
        titleEn = "Annual Examination 2026 routine has been published",
        timeBn = "১০ মিনিট আগে",
        timeEn = "10 mins ago",
        isUnread = true
    ),
    NotificationEntry(
        id = "n2",
        titleBn = "নতুন ভর্তি আবেদন (১ম - ৯ম শ্রেণি) চলমান রয়েছে",
        titleEn = "New Admission applications (Class 1–9) are open",
        timeBn = "১ ঘণ্টা আগে",
        timeEn = "1 hour ago",
        isUnread = true
    ),
    NotificationEntry(
        id = "n3",
        titleBn = "আগামী বৃহস্পতিবার বিজ্ঞান ও রোবটিক্স মেলা অনুষ্ঠিত হবে",
        titleEn = "Science & Robotics Fair will be held next Thursday",
        timeBn = "গতকাল",
        timeEn = "Yesterday",
        isUnread = true
    )
)

private fun defaultNotices() = listOf(
    NoticeItem(
        id = "not1",
        titleBn = "বার্ষিক পরীক্ষা ২০২৬-এর চূড়ান্ত সময়সূচি প্রকাশ",
        titleEn = "Final Schedule for Annual Examination 2026",
        bodyBn = "আগামী ১ ডিসেম্বর থেকে ১ম–১০ম শ্রেণির বার্ষিক পরীক্ষা শুরু হবে। সকল শিক্ষার্থীকে প্রবেশপত্র ও আইডি কার্ড সঙ্গে আনার জন্য নির্দেশ দেওয়া হলো।",
        bodyEn = "Annual exams for Classes 1–10 begin December 1. All students must carry their admit card and school ID.",
        dateBn = "২৭ নভেম্বর, ২০২৬",
        dateEn = "27 Nov, 2026",
        categoryBn = "পরীক্ষা",
        categoryEn = "Exam",
        isUrgent = true
    ),
    NoticeItem(
        id = "not2",
        titleBn = "নতুন শিক্ষাবর্ষে ভর্তি আবেদন সংক্রান্ত জরুরি বিজ্ঞপ্তি",
        titleEn = "Urgent Admission Notice for Upcoming Academic Year",
        bodyBn = "প্লে/নার্সারি থেকে ৯ম শ্রেণি পর্যন্ত অনলাইন ও অফলাইন ভর্তি ফরম বিতরণ শুরু হয়েছে।",
        bodyEn = "Online and campus admission forms from Nursery to Class 9 are now open.",
        dateBn = "২৪ নভেম্বর, ২০২৬",
        dateEn = "24 Nov, 2026",
        categoryBn = "ভর্তি",
        categoryEn = "Admission",
        isUrgent = false
    ),
    NoticeItem(
        id = "not3",
        titleBn = "বিজ্ঞান ও প্রযুক্তি ক্লাবের আন্তঃশ্রেণি কুইজ প্রতিযোগিতা",
        titleEn = "Inter-Class Science & Tech Club Quiz Competition",
        bodyBn = "আগ্রহী শিক্ষার্থীদের আগামী বুধবারের মধ্যে শ্রেণি শিক্ষকের নিকট নাম নিবন্ধন করতে অনুরোধ করা যাচ্ছে।",
        bodyEn = "Interested students are requested to register with their class teacher by Wednesday.",
        dateBn = "২০ নভেম্বর, ২০২৬",
        dateEn = "20 Nov, 2026",
        categoryBn = "সহশিক্ষা",
        categoryEn = "Events",
        isUrgent = false
    ),
    NoticeItem(
        id = "not4",
        titleBn = "শীতকালীন পোশাক ও সময়সূচি পরিবর্তন প্রসঙ্গে",
        titleEn = "Winter Uniform & School Timing Guidelines",
        bodyBn = "আগামী সপ্তাহ থেকে প্রাত্যহিক সমাবেশ সকাল ৯:০০ টায় অনুষ্ঠিত হবে এবং শীতকালীন নেভি-ব্লু সোয়েটার বাধ্যতামূলক।",
        bodyEn = "Morning assembly begins at 9:00 AM starting next week; navy-blue school sweaters are mandatory.",
        dateBn = "১৫ নভেম্বর, ২০২৬",
        dateEn = "15 Nov, 2026",
        categoryBn = "প্রশাসন",
        categoryEn = "Admin",
        isUrgent = false
    )
)

private fun defaultTeachers() = listOf(
    TeacherItem("t1", "মো: আলম মিয়া", "Md. Alam Mia", "বাংলা ও প্রশাসন", "Bangla & Admin", "M.A, B.Ed", "প্রশাসন", "Admin", "+880 1711-112233"),
    TeacherItem("t2", "ফারহানা আক্তার", "Farhana Akter", "ইংরেজি সাহিত্য", "English Literature", "M.A in English", "ভাষা", "Language", "+880 1712-334455"),
    TeacherItem("t3", "মো: রফিকুল ইসলাম", "Md. Rafiqul Islam", "উচ্চতর গণিত", "Higher Mathematics", "M.Sc in Math", "বিজ্ঞান", "Science", "+880 1713-556677"),
    TeacherItem("t4", "সাবরিনা সুলতানা", "Sabrina Sultana", "পদার্থ ও রসায়ন", "Physics & Chemistry", "M.Sc in Physics", "বিজ্ঞান", "Science", "+880 1714-778899"),
    TeacherItem("t5", "তানভীর আহমেদ", "Tanvir Ahmed", "তথ্য ও যোগাযোগ প্রযুক্তি", "ICT & Coding", "B.Sc in CSE", "প্রযুক্তি", "Tech", "+880 1715-990011"),
    TeacherItem("t6", "নাজমুন নাহার", "Najmun Nahar", "প্রাথমিক ও কিন্ডারগার্টেন", "Primary & Kindergarten", "B.Ed, M.S.S", "প্রাথমিক", "Primary", "+880 1716-223344")
)

private fun defaultStudents() = listOf(
    StudentDirectoryItem("s1", "তাহমিদুর রহমান", "Tahmidur Rahman", "১০ম শ্রেণি", "Class 10", "104", "A+", "5.00"),
    StudentDirectoryItem("s2", "নুসরাত জাহান মিম", "Nusrat Jahan Mim", "১০ম শ্রেণি", "Class 10", "101", "O+", "5.00"),
    StudentDirectoryItem("s3", "সাদমান সাকিব", "Sadman Sakib", "৯ম শ্রেণি", "Class 9", "205", "B+", "4.92"),
    StudentDirectoryItem("s4", "আরিফা তাসনিম", "Arifa Tasnim", "৮ম শ্রেণি", "Class 8", "302", "AB+", "4.95"),
    StudentDirectoryItem("s5", "রাইয়ান করিম", "Raiyan Karim", "৭ম শ্রেণি", "Class 7", "408", "O-", "4.88")
)

private fun defaultBloodDonors() = listOf(
    BloodDonorItem("b1", "তাহমিদুর রহমান", "Tahmidur Rahman", "A+", "শিক্ষার্থী (১০ম শ্রেণি)", "Student (Class 10)", "মোগলবাসা সদর", "Mogolbasa Sadar", "+880 1712-448890", true),
    BloodDonorItem("b2", "তানভীর আহমেদ", "Tanvir Ahmed", "O+", "সহকারী শিক্ষক (আইসিটি)", "Asst. Teacher (ICT)", "ক্যাম্পাস কোয়ার্টার", "Campus Quarter", "+880 1715-990011", true),
    BloodDonorItem("b3", "মো: রফিকুল ইসলাম", "Md. Rafiqul Islam", "B+", "সিনিয়র শিক্ষক (গণিত)", "Senior Teacher (Math)", "মোগলবাসা বাজার", "Mogolbasa Bazar", "+880 1713-556677", true),
    BloodDonorItem("b4", "মাহমুদুল হাসান", "Mahmudul Hasan", "AB+", "প্রাক্তন শিক্ষার্থী", "Alumni Member", "কলেজ মোড়", "College More", "+880 1819-456789", true),
    BloodDonorItem("b5", "সুমাইয়া খানম", "Sumaiya Khanam", "O-", "অভিভাবক প্রতিনিধি", "Guardian Representative", "কুড়িগ্রাম সদর", "Kurigram Sadar", "+880 1911-332211", true)
)

private fun defaultExamRoutines() = listOf(
    ExamRoutineItem("বাংলা ১ম পত্র", "Bangla 1st Paper", "০১ ডিসেম্বর, ২০২৬", "01 Dec, 2026", "সকাল ১০:০০ – দুপুর ১:০০", "10:00 AM – 1:00 PM", "ভবন-ক, কক্ষ ১০১", "Building A, Room 101"),
    ExamRoutineItem("ইংরেজি ১ম পত্র", "English 1st Paper", "০৩ ডিসেম্বর, ২০২৬", "03 Dec, 2026", "সকাল ১০:০০ – দুপুর ১:০০", "10:00 AM – 1:00 PM", "ভবন-ক, কক্ষ ১০১", "Building A, Room 101"),
    ExamRoutineItem("সাধারণ গণিত", "General Mathematics", "০৬ ডিসেম্বর, ২০২৬", "06 Dec, 2026", "সকাল ১০:০০ – দুপুর ১:০০", "10:00 AM – 1:00 PM", "ভবন-খ, কক্ষ ২০৩", "Building B, Room 203"),
    ExamRoutineItem("বিজ্ঞান ও প্রযুক্তি", "Science & ICT", "০৯ ডিসেম্বর, ২০২৬", "09 Dec, 2026", "সকাল ১০:০০ – দুপুর ১২:৩০", "10:00 AM – 12:30 PM", "বিজ্ঞান ল্যাব হল", "Science Lab Hall")
)

private fun defaultAcademicEvents() = listOf(
    AcademicEventItem("বার্ষিক পরীক্ষা শুরু", "Annual Exam Begins", "০১ ডিসেম্বর", "01 December", "পরীক্ষা", "Exam"),
    AcademicEventItem("বিজয় দিবস উদযাপন ও সাংস্কৃতিক অনুষ্ঠান", "Victory Day Celebration & Cultural Fest", "১৬ ডিসেম্বর", "16 December", "জাতীয় দিবস", "National Day"),
    AcademicEventItem("বার্ষিক ফলাফল প্রকাশ ও পুরস্কার বিতরণ", "Annual Result & Prize Giving", "২৮ ডিসেম্বর", "28 December", "ফলাফল", "Result"),
    AcademicEventItem("নতুন শিক্ষাবর্ষ ও বই উৎসব", "New Academic Year & Book Festival", "০১ জানুয়ারি", "01 January", "উৎসব", "Festival")
)

private fun defaultFeeRecords() = listOf(
    FeeRecordItem("f1", "নভেম্বর ২০২৬ মাসিক বেতন", "November 2026 Tuition Fee", "৳ ১,২০০", "১০ নভেম্বর", "10 Nov", true),
    FeeRecordItem("f2", "বার্ষিক পরীক্ষা ফি ২০২৬", "Annual Exam Fee 2026", "৳ ৬৫০", "৩০ নভেম্বর", "30 Nov", false),
    FeeRecordItem("f3", "বিজ্ঞান ও কম্পিউটার ল্যাব ফি", "Science & Computer Lab Fee", "৳ ৪০০", "০৫ ডিসেম্বর", "05 Dec", false)
)

private fun defaultLibraryBooks() = listOf(
    LibraryBookItem("l1", "মাধ্যমিক গণিত সহায়ক ও সৃজনশীল", "Secondary Math & Creative Guide", "ড. কায়সার আহমেদ", "Dr. Kaysar Ahmed", "গণিত", "Mathematics", true),
    LibraryBookItem("l2", "বাংলা ব্যাকরণ ও নির্মিতি (৯ম-১০ম)", "Bangla Grammar & Composition", "মুনীর চৌধুরী ও মোফাজ্জল", "Munier Chowdhury", "বাংলা", "Bangla", true),
    LibraryBookItem("l3", "বিজ্ঞান ও রোবটিক্সের হাতেখড়ি", "Introduction to Science & Robotics", "তানভীর আহমেদ", "Tanvir Ahmed", "প্রযুক্তি", "Tech", true),
    LibraryBookItem("l4", "ইংরেজি গ্রামার ও রাইটিং মাস্টার", "English Grammar & Writing Master", "রেমন্ড মারফি", "Raymond Murphy", "ইংরেজি", "English", false)
)

private fun defaultClubs() = listOf(
    ClubItem("c1", "বিজ্ঞান ও রোবটিক্স ক্লাব", "Science & Robotics Club", "প্রতি মঙ্গল ও বৃহস্পতিবার • দুপুর ২:৩০", "Tue & Thu • 2:30 PM", 64, true),
    ClubItem("c2", "বিতর্ক ও সাহিত্য সংসদ", "Debate & Literary Society", "প্রতি বুধবার • দুপুর ২:০০", "Wed • 2:00 PM", 48, false),
    ClubItem("c3", "স্কাউট ও গার্লস গাইড দল", "Scout & Girls Guide Troop", "প্রতি শনিবার • সকাল ৮:৩০", "Sat • 8:30 AM", 82, false),
    ClubItem("c4", "বাগান ও পরিবেশ ক্লাব", "Garden & Eco Club", "প্রতি সোমবার • বিকাল ৩:০০", "Mon • 3:00 PM", 53, true)
)
