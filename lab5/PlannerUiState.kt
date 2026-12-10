package sa.edu.iau.cshj.lab05.semester

data class PlannerUiState(
    val greeting: String = "Study Planner",
    val tasks: List<String> = emptyList()
)

data class TaskDetailUiState(
    val title: String = ""
)
