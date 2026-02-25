    package kz.stierlitz.assignment2

    import android.os.Bundle
    import androidx.activity.ComponentActivity
    import androidx.activity.SystemBarStyle
    import androidx.activity.compose.setContent
    import androidx.activity.enableEdgeToEdge
    import androidx.compose.ui.graphics.Color
    import androidx.compose.ui.graphics.toArgb
    import androidx.lifecycle.viewmodel.compose.viewModel
    import androidx.navigation.compose.NavHost
    import androidx.navigation.compose.composable
    import androidx.navigation.compose.rememberNavController
    import kz.stierlitz.assignment2.models.mockHotel
    import kz.stierlitz.assignment2.ui.navigation.SharedNavigationViewModel
    import kz.stierlitz.assignment2.ui.screens.booking.BookingScreen
    import kz.stierlitz.assignment2.ui.screens.hotel.HotelDetailScreen
    import kz.stierlitz.assignment2.ui.screens.rooms.RoomDetailScreen
    import kz.stierlitz.assignment2.ui.screens.success.PaymentSuccessScreen
    import kz.stierlitz.assignment2.ui.theme.Assignment2Theme

    class MainActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            enableEdgeToEdge(
                statusBarStyle = SystemBarStyle.light(
                    Color.Transparent.toArgb(),
                    Color.Transparent.toArgb()
                ),
                navigationBarStyle = SystemBarStyle.light(
                    Color.Transparent.toArgb(),
                    Color.Transparent.toArgb()
                )
            )
            setContent {
                Assignment2Theme {
                    val navController = rememberNavController()
                    val sharedViewModel: SharedNavigationViewModel = viewModel()

                    NavHost(
                        navController = navController,
                        startDestination = "hotel_detail",
                    ) {
                        composable("hotel_detail") {
                            HotelDetailScreen(onNavigateToRooms = {
                                sharedViewModel.setHotel(mockHotel)
                                navController.navigate("room_detail")
                            }
                            )
                        }
                        composable("room_detail") {
                            val hotel = sharedViewModel.selectedHotel
                            if (hotel != null) {
                                RoomDetailScreen(
                                    sharedViewModel = sharedViewModel,
                                    onBackClick = { navController.popBackStack() },
                                    onNavigateToBooking = {
                                    navController.navigate("booking_detail")
                                }
                                )
                            }
                        }
                        composable("booking_detail") {
                            BookingScreen(
                                onBackClick = { navController.popBackStack() },
                                sharedViewModel = sharedViewModel,
                                onNavigateToSuccess = {
                                //sharedViewModel.setHotel(mockHotel)
                                navController.navigate("payment_success_detail")
                            }
                            )
                        }
                        composable("payment_success_detail") {
                            PaymentSuccessScreen(
                                onBackClick = { navController.popBackStack() },
                                onNavigateToHotel = {
                                    navController.navigate("hotel_detail")
                                }
                            )
                        }
                    }
                }
            }
        }
    }