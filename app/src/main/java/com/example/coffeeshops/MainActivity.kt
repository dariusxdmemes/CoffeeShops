package com.example.coffeeshops

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.coffeeshops.ui.theme.CoffeeShopsTheme


class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoffeeShopsTheme {

                var expanded by remember { mutableStateOf(false) }
                val scrollBehavior = TopAppBarDefaults.pinnedScrollBehavior(rememberTopAppBarState())

                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            ),
                            title = {
                                Text(
                                    "CoffeeShops",
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier
                                        .padding(start = 15.dp)
                                )
                            },
                            navigationIcon = {
                                IconButton(onClick = { /* hacer algo */ }) {
                                    Icon(
                                        imageVector = Icons.Filled.Menu,
                                        contentDescription = "Icono izquierda",
                                    )
                                }
                            },
                            actions = {
                                Box {
                                    IconButton(onClick = { expanded = true }) {
                                        Icon(
                                            imageVector = Icons.Filled.MoreVert,
                                            contentDescription = "Icono derecha"
                                        )
                                    }

                                    DropdownMenu(
                                        expanded = expanded,
                                        onDismissRequest = { expanded = false }
                                    ) {
                                        DropdownMenuItem(
                                            text = { Text("Opción 1") },
                                            onClick = {
                                                expanded = false
                                            }
                                        )
                                        DropdownMenuItem(
                                            text = { Text("Opción 2") },
                                            onClick = {
                                                expanded = false
                                            }
                                        )
                                    }
                                }
                    },
                            scrollBehavior = scrollBehavior,
                        )
            },
                ) { innerPadding ->
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "PantallaMain",
                        modifier = Modifier
                            .padding(innerPadding)
                    ) {
                        composable("PantallaMain") {
                            PantallaMain(
                                modifier = Modifier
                                    .fillMaxSize(),
                                navController = navController
                            )
                        }
                        composable("PantallaComentarios/{nombreCoffee}",
                            listOf(navArgument("nombreCoffee") {
                                type = NavType.StringType
                            })) {
                            backStackEntry ->
                            val nombreCoffee = backStackEntry.arguments?.getString("nombreCoffee")
                            PantallaComentarios(
                                modifier = Modifier
                                    .fillMaxSize(),
                                navController = navController,
                                nombreCoffee
                            )
                        }
                    }

                }
            }
        }
    }
}
