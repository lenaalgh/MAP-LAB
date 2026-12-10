package sa.edu.iau.cshj.lab05.semester

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.lab05.ui.theme.Lab05CoursesTheme

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onTaskClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(uiState.greeting, style = MaterialTheme.typography.headlineMedium)
        Text("${uiState.tasks.size} study tasks")
        uiState.tasks.forEach { title ->
            Button(onClick = { onTaskClick(title) }) { Text(title) }
        }
    }
}

@Composable
fun PlannerHomeRoute(
    onTaskClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    PlannerHomeScreen(
        uiState = PlannerUiState(
            greeting = "Today I'm studying",
            tasks = listOf("Review CSC 402", "Finish Lab 5 report", "Read navigation notes")
        ),
        onTaskClick = onTaskClick,
        modifier = modifier
    )
}

@Composable
fun TaskDetailScreen(
    uiState: TaskDetailUiState,
    onShareClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(uiState.title, style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onShareClick) { Text("Share") }
        OutlinedButton(onClick = onBackClick) { Text("Back") }
    }
}

@Composable
fun TaskDetailRoute(
    title: String,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    TaskDetailScreen(
        uiState = TaskDetailUiState(title),
        onShareClick = {
            val send = Intent(Intent.ACTION_SEND).apply {
                putExtra(Intent.EXTRA_TEXT, "Today I'm studying: $title")
                type = "text/plain"
            }
            context.startActivity(Intent.createChooser(send, "Share via"))
        },
        onBackClick = onBackClick,
        modifier = modifier
    )
}

@Preview(showBackground = true, name = "Task detail — Lab 5 report")
@Composable
private fun TaskDetailReportPreview() {
    Lab05CoursesTheme {
        TaskDetailScreen(TaskDetailUiState("Finish Lab 5 report"), {}, {})
    }
}

@Preview(showBackground = true, name = "Task detail — Read notes")
@Composable
private fun TaskDetailNotesPreview() {
    Lab05CoursesTheme {
        TaskDetailScreen(TaskDetailUiState("Read navigation notes"), {}, {})
    }
}
