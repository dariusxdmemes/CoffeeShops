package com.example.coffeeshops

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.compose.runtime.getValue
@Composable
fun PantallaComentarios(modifier: Modifier, navController: NavHostController, nombreCoffee: String?) {

    val fuenteNombreCafeteria = FontFamily(Font(R.font.aliviaregular))

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 8.dp)
    ) {
        Text(
            text = nombreCoffee?: "",
            modifier = Modifier
                .padding(10.dp),
            fontFamily = fuenteNombreCafeteria,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        ComentariosStaggeredView()


    }
}


fun listaComentarios(): List<Comentario> {
    return listOf(
        Comentario("El café tiene un sabor increíble y muy equilibrado."),
        Comentario("La atención fue rápida y muy amable."),
        Comentario("Me encantó el ambiente, muy acogedor."),
        Comentario("El lugar estaba un poco sucio."),
        Comentario("El cappuccino estaba frío cuando llegó."),
        Comentario("Los precios son razonables para la calidad que ofrecen."),
        Comentario("El servicio fue un poco lento."),
        Comentario("Las mesas son cómodas y el lugar tranquilo."),
        Comentario("El pastel estaba seco y sin sabor."),
        Comentario("Perfecto para trabajar con el portátil un rato."),
        Comentario("Demasiado ruido, difícil conversar."),
        Comentario("Los baristas saben lo que hacen, muy profesionales."),
        Comentario("El wifi no funcionaba bien."),
        Comentario("El aroma del café recién molido es una delicia."),
        Comentario("Tardaron mucho en atendernos."),
        Comentario("Los postres son deliciosos, especialmente el brownie."),
        Comentario("Muy buena relación calidad-precio."),
        Comentario("No tenían leche vegetal disponible."),
        Comentario("Definitivamente volveré, gran experiencia."),
    )
}

@Composable
fun ComentariosStaggeredView() {
    val gridState = rememberLazyStaggeredGridState()

    Column {
        LazyVerticalStaggeredGrid(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f),
            columns = StaggeredGridCells.Fixed(2),
            state = gridState,
            content = {
                items(listaComentarios()) { index ->
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondary
                        ),
                        modifier = Modifier
                            .padding(5.dp)

                    ) {
                        Text(
                            text = index.comentario,
                            fontSize = 10.sp,
                            color = Color.Black,
                            modifier = Modifier
                                .padding(5.dp)
                        )
                    }
                }
            }
        )
        val showButton by remember {
            derivedStateOf {
                gridState.firstVisibleItemIndex > 0
            }
        }
        if (showButton) {
            Button(
                onClick = {  },
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.CenterHorizontally)
            ) {
                Text(
                    text = "Add new comment"
                )
            }
        }
    }

}