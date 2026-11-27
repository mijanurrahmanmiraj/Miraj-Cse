package com.example.model

import android.net.Uri
import androidx.compose.ui.graphics.Color

enum class Language {
    BN, EN
}

enum class PortalMode(val labelBn: String, val labelEn: String) {
    STUDENT("শিক্ষার্থী", "Student"),
    TEACHER("শিক্ষক", "Teacher"),
    ADMIN("প্রশাসন", "Admin"),
    GUARDIAN("অভিভাবক", "Guardian")
}

enum class BottomTab(val labelBn: String, val labelEn: String) {
    HOME("হোম", "Home"),
    ACADEMIC("একাডেমিক", "Academic"),
    TEACHERS("শিক্ষক", "Teachers"),
    STUDENTS("শিক্ষার্থী", "Students"),
    ADMISSION_FEES("ভর্তি ও ফি", "Admission"),
    NOTICE("নোটিশ", "Notice")
}

enum class ServiceAction {
    ONLINE_ADMISSION,
    RESULT_SEARCH,
    ACADEMIC_CALENDAR,
    EXAM_ROUTINE,
    E_LIBRARY,
    FEES_PAYMENT,
    CLUBS,
    BLOOD_DONOR,
    EMERGENCY_HELPDESK
}

enum class ActiveModal {
    NONE,
    SEARCH,
    NOTIFICATIONS,
    CONTROL_PANEL,
    EDIT_HERO,
    EDIT_STATS,
    EDIT_PRINCIPAL,
    EDIT_CONTACT,
    ADMISSION_FORM,
    NOTICE_BOARD,
    STUDENT_PROFILE,
    BLOOD_CARD,
    BLOOD_DONORS,
    RESULT_SEARCH,
    ACADEMIC_CALENDAR,
    EXAM_ROUTINE,
    E_LIBRARY,
    FEES_PAYMENT,
    CLUBS,
    EMERGENCY_HELPDESK,
    FULL_PRINCIPAL_MESSAGE,
    INQUIRY_FORM
}

data class BilingualText(
    val bn: String,
    val en: String
) {
    fun get(language: Language): String = if (language == Language.BN) bn else en
}

data class HeroBannerInfo(
    val statusBadgeBn: String = "স্বীকৃতিপ্রাপ্ত শিক্ষা প্রতিষ্ঠান (১ম-১০ম শ্রেণি) • ১০০% পাশের হার",
    val statusBadgeEn: String = "Accredited Institution (Class 1–10) • 100% Pass Rate",
    val titleBn: String = "স্বাগতম মোগলবাসা কিন্ডারগার্টেন গার্ডেন স্কুল",
    val titleEn: String = "Welcome to Mogolbasa Kindergarten & Garden School",
    val taglineBn: String = "আধুনিক, নৈতিক ও সৃজনশীল শিক্ষার আলোকিত ক্যাম্পাস — প্রতিটি শিক্ষার্থীর মেধা বিকাশে প্রতিশ্রুতিবদ্ধ",
    val taglineEn: String = "A luminous campus of modern, moral & creative education — committed to nurturing every learner",
    val customBannerUri: Uri? = null
)

data class SchoolStats(
    val students: String = "1,500+",
    val teachers: String = "50+",
    val passRate: String = "100%",
    val campusAreaBn: String = "50 শতক",
    val campusAreaEn: String = "50 Decimals"
)

data class StudentProfileInfo(
    val nameBn: String = "তাহমিদুর রহমান",
    val nameEn: String = "Tahmidur Rahman",
    val classBn: String = "১০ম শ্রেণি (মাধ্যমিক শাখা)",
    val classEn: String = "Class 10 (Secondary Wing)",
    val roll: String = "104",
    val sectionBn: String = "ক শাখা (বিজ্ঞান)",
    val sectionEn: String = "Section A (Science)",
    val studentId: String = "MKGS-2026-104",
    val bloodGroup: String = "A+",
    val guardianNameBn: String = "মো: আশরাফুর রহমান",
    val guardianNameEn: String = "Md. Ashrafur Rahman",
    val emergencyPhone: String = "+880 1712-448890",
    val attendancePercent: String = "96%",
    val gpa: String = "5.00"
)

data class PrincipalInfo(
    val nameBn: String = "মো: আলম মিয়া",
    val nameEn: String = "Md. Alam Mia",
    val designationBn: String = "অধ্যক্ষ ও পরিচালক • এম.এ, বি.এড (প্রথম শ্রেণি)",
    val designationEn: String = "Principal & Director • M.A, B.Ed (First Class)",
    val quoteBn: String = "“শিক্ষা শুধু পাঠ্যবই মুখস্থ করা নয়, বরং চরিত্র গঠন, মানবিক মূল্যবোধ ও প্রযুক্তিনির্ভর দক্ষতা অর্জনের মাধ্যমে আগামীর যোগ্য নাগরিক হয়ে ওঠা।”",
    val quoteEn: String = "“Education is not merely memorizing textbooks; it is building character, humane values, and future-ready skills to shape responsible citizens.”",
    val fullMessageBn: String = "প্রিয় শিক্ষার্থী, সম্মানিত অভিভাবক ও শুভানুধ্যায়ী,\n\nমোগলবাসা কিন্ডারগার্টেন গার্ডেন স্কুলে আপনাদের সকলকে জানাই আন্তরিক শুভেচ্ছা ও অভিনন্দন। প্রতিষ্ঠালগ্ন থেকেই আমাদের বিদ্যালয় ১ম থেকে ১০ম শ্রেণি পর্যন্ত গুণগত, আনন্দময় ও নৈতিক শিক্ষা নিশ্চিত করে আসছে। অভিজ্ঞ শিক্ষকবৃন্দের নিবিড় তত্ত্বাবধান, স্মার্ট ক্লাসরুম, বিজ্ঞান ও কম্পিউটার ল্যাব এবং সহশিক্ষা কার্যক্রমের সমন্বয়ে আমরা প্রতি বছর শতভাগ পাশের হার ধরে রেখেছি।\n\nডিজিটাল এই পোর্টালের মাধ্যমে শিক্ষার্থী ও অভিভাবকগণ ঘরে বসেই ভর্তি আবেদন, পরীক্ষার রুটিন, ফলাফল, ফি বিবরণী ও জরুরি নোটিশ সহজে জানতে পারবেন। আসুন, সকলে মিলে একটি আলোকিত প্রজন্ম গড়ে তুলি।",
    val fullMessageEn: String = "Dear Students, Respected Guardians, and Well-Wishers,\n\nWarmest greetings from Mogolbasa Kindergarten & Garden School. Since our founding, our institution has been dedicated to delivering joyful, high-quality, and value-driven education from Class 1 through Class 10. With close mentorship from dedicated teachers, modern labs, and vibrant co-curricular programs, we proudly uphold a 100% board pass rate.\n\nThrough this digital campus portal, students and parents can seamlessly access online admissions, exam routines, live results, fee statements, and official notices from anywhere. Together, let us inspire the next generation of bright minds.",
    val customPhotoUri: Uri? = null
)

data class DeveloperInfo(
    val nameBn: String = "মোগলবাসা ডিজিটাল ল্যাব ও মিজানুর রহমান",
    val nameEn: String = "Mogolbasa Digital Lab & Mijanur Rahman",
    val roleBn: String = "লিড অ্যান্ড্রয়েড ও পোর্টাল আর্কিটেক্ট",
    val roleEn: String = "Lead Android & Portal Architect",
    val version: String = "v2.4.0 (Build 2026.11)",
    val descriptionBn: String = "দ্রুতগতির মোবাইল-ফার্স্ট ক্যাম্পাস ব্যবস্থাপনা, লাইভ নোটিশ, ভর্তি ও ব্লাড ডোনার নেটওয়ার্কের জন্য নির্মিত অফিশিয়াল স্কুল পোর্টাল।",
    val descriptionEn: String = "Official mobile-first campus portal engineered for fast admissions, live notices, academic tracking, and blood donor support.",
    val departmentBn: String = "ক্যাম্পাস আইটি ও ডিজিটাল সিস্টেমস বিভাগ",
    val departmentEn: String = "Campus IT & Digital Systems Department",
    val supportEmail: String = "tech@mogolbasaschool.edu.bd"
)

data class ContactInfo(
    val addressBn: String = "মোগলবাসা বাজার রোড, সদর, কুড়িগ্রাম - ৫৬০০",
    val addressEn: String = "Mogolbasa Bazar Road, Sadar, Kurigram - 5600",
    val officePhone: String = "+880 1711-002233",
    val hotline: String = "16245",
    val emergencyHelpline: String = "+880 1819-998877",
    val email: String = "info@mogolbasaschool.edu.bd",
    val hoursBn: String = "শনিবার – বৃহস্পতিবার; সকাল ৯:০০ – বিকাল ৪:০০",
    val hoursEn: String = "Saturday – Thursday; 9:00 AM – 4:00 PM"
)

data class ServiceCardModel(
    val action: ServiceAction,
    val titleBn: String,
    val titleEn: String,
    val subtitleBn: String,
    val subtitleEn: String,
    val badgeText: String?,
    val badgeColor: Color,
    val iconBgColor: Color,
    val iconTintColor: Color
)

data class NoticeItem(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val bodyBn: String,
    val bodyEn: String,
    val dateBn: String,
    val dateEn: String,
    val categoryBn: String,
    val categoryEn: String,
    val isUrgent: Boolean = false
)

data class NotificationEntry(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val timeBn: String,
    val timeEn: String,
    val isUnread: Boolean = true
)

data class TeacherItem(
    val id: String,
    val nameBn: String,
    val nameEn: String,
    val subjectBn: String,
    val subjectEn: String,
    val qualification: String,
    val departmentBn: String,
    val departmentEn: String,
    val phone: String
)

data class BloodDonorItem(
    val id: String,
    val nameBn: String,
    val nameEn: String,
    val bloodGroup: String,
    val roleBn: String,
    val roleEn: String,
    val areaBn: String,
    val areaEn: String,
    val phone: String,
    val available: Boolean = true
)

data class ExamRoutineItem(
    val subjectBn: String,
    val subjectEn: String,
    val dateBn: String,
    val dateEn: String,
    val timeBn: String,
    val timeEn: String,
    val roomBn: String,
    val roomEn: String
)

data class AcademicEventItem(
    val titleBn: String,
    val titleEn: String,
    val dateBn: String,
    val dateEn: String,
    val typeBn: String,
    val typeEn: String
)

data class FeeRecordItem(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val amount: String,
    val dueDateBn: String,
    val dueDateEn: String,
    val isPaid: Boolean
)

data class LibraryBookItem(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val authorBn: String,
    val authorEn: String,
    val categoryBn: String,
    val categoryEn: String,
    val isAvailable: Boolean = true
)

data class ClubItem(
    val id: String,
    val nameBn: String,
    val nameEn: String,
    val scheduleBn: String,
    val scheduleEn: String,
    val membersCount: Int,
    val joined: Boolean = false
)

data class StudentDirectoryItem(
    val id: String,
    val nameBn: String,
    val nameEn: String,
    val classBn: String,
    val classEn: String,
    val roll: String,
    val bloodGroup: String,
    val gpa: String
)

data class ResultLookupOutcome(
    val found: Boolean,
    val studentNameBn: String = "",
    val studentNameEn: String = "",
    val classLabel: String = "",
    val roll: String = "",
    val gpa: String = "",
    val grade: String = "",
    val statusBn: String = "",
    val statusEn: String = ""
)
