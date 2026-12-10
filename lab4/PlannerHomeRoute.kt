package sa.edu.iau.cshj.lab04.semester

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun PlannerHomeRoute(modifier: Modifier = Modifier) {
    var uiState by remember {
        mutableStateOf(PlannerUiState(done = 3))
    }

    PlannerHomeScreen(
        uiState = uiState,
        onMarkTaskDone = {
            if (uiState.done < uiState.totalStudyTasks) {
                uiState = uiState.copy(done = uiState.done + 1)
            }
        },
        modifier = modifier
    )
}
