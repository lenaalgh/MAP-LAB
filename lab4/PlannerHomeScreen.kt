package sa.edu.iau.cshj.lab04.semester

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.lab04.ui.theme.Lab04AttendanceTheme

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkTaskDone: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(uiState.greeting, style = MaterialTheme.typography.headlineMedium)
        Text("${uiState.done} of ${uiState.totalStudyTasks} done")
        Button(
            onClick = onMarkTaskDone,
            enabled = uiState.done < uiState.totalStudyTasks
        ) {
            Text(if (uiState.done < uiState.totalStudyTasks) "Mark one task done" else "All done")
        }
    }
}

@Preview(showBackground = true, name = "Nothing done yet")
@Composable
private fun PlannerNothingDonePreview() {
    Lab04AttendanceTheme {
        PlannerHomeScreen(PlannerUiState(), onMarkTaskDone = {})
    }
}

@Preview(showBackground = true, name = "Everything done")
@Composable
private fun PlannerEverythingDonePreview() {
    Lab04AttendanceTheme {
        PlannerHomeScreen(PlannerUiState(done = 7), onMarkTaskDone = {})
    }
}
