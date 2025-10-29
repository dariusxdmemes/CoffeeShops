package com.example.coffeeshops

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.TextButton
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun PantallaMain(modifier: Modifier, navController: NavHostController) {

    val listaImagenes = getImagenes()

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        LazyColumn {
            items(listaImagenes) { imagen ->
                CrearCardCafeteria(
                    imagen.rutaImagen,
                    imagen.descripImagen,
                    imagen.nombreCafeteria,
                    imagen.localizacionCafeteria,
                    navController
                    )
            }
        }
    }
}

@Composable
fun CrearCardCafeteria(rutaImagen: Int, descripImagen: String, nombreCefeteria: String, localizacion: String, navController: NavHostController) {

    val fuenteNombreCafeteria = FontFamily(Font(R.font.aliviaregular))

    var ratingState by remember {
        mutableIntStateOf(0)
    }

    Card(
        modifier = Modifier
            .padding(15.dp),
        shape = RoundedCornerShape(5.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondary
        ),
        onClick = {
            navController.navigate("PantallaComentarios/$nombreCefeteria")
        }
    ) {
        Column {
            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp),
                painter = painterResource(rutaImagen),
                contentDescription = descripImagen,
                contentScale = ContentScale.Crop
            )
            Text(
                modifier = Modifier
                    .padding(10.dp),
                text = nombreCefeteria,
                fontFamily = fuenteNombreCafeteria,
                fontSize = 24.sp,
                color = MaterialTheme.colorScheme.tertiary
            )

            RatingBarEstrellas(
                modifier = Modifier
                    .padding(8.dp),
                rating = ratingState,
                onRatingChanged = {
                    newRating -> ratingState = newRating
                }
            )

            Spacer(
                modifier = Modifier
                    .size(10.dp)
            )
            Text(
                modifier = Modifier
                    .padding(8.dp),
                text = localizacion,
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.tertiary
            )
            HorizontalDivider()
            Spacer(
                modifier = Modifier
                    .size(5.dp)
            )
            TextButton(
                onClick = { },
            ) {
                Text(
                    modifier = Modifier,
                    text = "RESERVE"
                )
            }
        }
    }
    Spacer(
        modifier = Modifier
            .size(10.dp)
    )
}

@Composable
fun getImagenes(): List<ImagenCafeteria> {
   return listOf(
        ImagenCafeteria(
            "atticoCafe",
            "primera imagen",
            R.drawable.images,
            "Antico Caffé Greco",
            "St. Italy, Rome"
        ),
        ImagenCafeteria(
            "coffeeRoom",
            "segunda imagen",
            R.drawable.images1,
            "Coffee Room",
            "St. Germany, Berlin"
        ),
        ImagenCafeteria(
            "coffeeIbiza",
            "tercera imagen",
            R.drawable.images2,
            "Coffee Ibiza",
            "St. Colon, Madrid"
        ),
        ImagenCafeteria(
            "puddingCoffeeShop",
            "cuarta imagen",
            R.drawable.images3,
            "Pudding Coffee Shop",
            "St. Diagonal, Barcelona"
        ),
        ImagenCafeteria(
            "lexpress",
            "quinta imagen",
            R.drawable.images4,
            "L' Express",
            "St. Picadilly Circus, London"
        ),
       ImagenCafeteria(
           "cofeeCorner",
           "sexta imagen",
           R.drawable.images5,
           "Coffee Corner",
           "St. Angel Guimerà, Valencia"
       ),
       ImagenCafeteria(
           "sweetCup",
           "septima imagen",
           R.drawable.images6,
           "Sweet Cup",
           "St. Kinkerstraat, Amsterdam"
       )
    )
}

@Composable
fun RatingBarEstrellas (
    modifier: Modifier=Modifier,
    rating: Int=0,
    stars: Int=5,
    starsColor: Color = Color.Gray,
    onRatingChanged: (Int) -> Unit = {}
){
    Row(modifier=modifier){
        for (i in 1..stars) {
            val icon = if (i <= rating) {
                Icons.Filled.Star
            } else {
                Icons.Filled.Close
            }
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = starsColor,
                modifier = Modifier
                    .clickable {
                        onRatingChanged(i)
                    }
                    .padding(end = 8.dp, start = 8.dp)
            )
        }
    }
}