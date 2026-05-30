package id.my.osa.wisataku.presentation.navigation

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import id.my.osa.wisataku.presentation.about.AboutScreen
import id.my.osa.wisataku.presentation.detail.DetailScreen
import id.my.osa.wisataku.presentation.favorite.FavoriteScreen
import id.my.osa.wisataku.presentation.list.ListScreen

data class BottomNavItem(
    val route: NavKey,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val contentDescription: String = label
)

val bottomNavItems = listOf(
    BottomNavItem(
        route = ListRoute,
        label = "List",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    BottomNavItem(
        route = FavoriteRoute,
        label = "Favorit",
        selectedIcon = Icons.Filled.Favorite,
        unselectedIcon = Icons.Outlined.FavoriteBorder
    ),
    BottomNavItem(
        route = AboutRoute,
        label = "Saya",
        selectedIcon = Icons.Filled.Person,
        unselectedIcon = Icons.Outlined.Person,
        contentDescription = "about_page"
    )
)

@Composable
fun WisatakuNavGraph() {
    val backStack = rememberNavBackStack(ListRoute)
    var currentRoute by remember { mutableStateOf<NavKey>(ListRoute) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                bottomNavItems.forEach { item ->
                    val isSelected = currentRoute == item.route
                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            if (currentRoute != item.route) {
                                backStack.clear()
                                backStack.add(item.route)
                                currentRoute = item.route
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = item.contentDescription
                            )
                        },
                        label = { Text(item.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            modifier = Modifier
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding),
            entryProvider = entryProvider {
                entry<ListRoute> {
                    ListScreen(
                        onDestinationClick = { id ->
                            backStack.add(DetailRoute(id))
                        }
                    )
                }
                entry<FavoriteRoute> {
                    FavoriteScreen(
                        onDestinationClick = { id ->
                            backStack.add(DetailRoute(id))
                        }
                    )
                }
                entry<AboutRoute> {
                    AboutScreen()
                }
                entry<DetailRoute> { key ->
                    DetailScreen(
                        destinationId = key.destinationId,
                        onBackClick = { backStack.removeLastOrNull() }
                    )
                }
            }
        )
    }
}
