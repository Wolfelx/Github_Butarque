
package com.example.proyectobutarque.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.butarquecompleto.R

/**
 *   Esta sección (3) pertenece a Javier A
 *
 *
 */
@Composable
fun Seccion3() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(
                Color(0xFFF3E5F5),
                RoundedCornerShape(16.dp)
            )
            .padding(14.dp)
    ) {

        Image(
            painter = painterResource(R.drawable.vida_vecinal),
            contentDescription = "Vida vecinal",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(125.dp)
        )

        Text("Imagen: dibujo propio", fontSize = 10.sp)

        Text(
            "Vida vecinal",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "Movimientos vecinales y vida en el barrio",
            fontSize = 14.sp
        )

        Text(
            "Aquí va tu frase sobre la capa",
            fontSize = 14.sp,
            fontStyle = FontStyle.Italic,
            color = Color.Gray
        )

        Text("3 puntos en el mapa", fontSize = 14.sp)

        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF6750A4)
            )
        ) {
            Text("Ver puntos")
        }
    }
}
