package ipca.example.newsapp.ui.components

import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun MyBottomBar(navController: NavController) {
    BottomAppBar {
        NavigationBarItem(
            selected = navController.currentDestination?.route == "gloves",
            onClick = { navController.navigate("gloves") },
            icon = {},
            label = { Text("Luvas") },
            alwaysShowLabel = true
        )
        NavigationBarItem(
            selected = navController.currentDestination?.route == "knives",
            onClick = { navController.navigate("knives") },
            icon = {},
            label = { Text("Facas") },
            alwaysShowLabel = true
        )
    }
}
