package sa.edu.iau.cshj.lab04.ui.attendance

data class AttendanceUiState(
    val sessionTitle: String = "",
    val checkedInCount: Int = 0,
    val isCheckedIn: Boolean = false
)
