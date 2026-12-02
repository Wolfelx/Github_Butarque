package com.example.butarquecompleto.composables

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
 * Portada de la capa Industria (sección 1): foto, nombre de la capa,
 * una frase y el botón «Ver puntos».
 *
 * Se abre desde la pantalla de inicio de la app.
 */


@Composable
fun Seccion1() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .background(
                Color(0xFFFFF8C6),
                RoundedCornerShape(16.dp)
            )
            .padding(14.dp)
    ) {

        Image(
            painter = painterResource(R.drawable.imagen_yacimientos),
            contentDescription = "Yacimientos arqueológicos",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(125.dp)
        )

        Text("Imagen: dibujo propio", fontSize = 10.sp)

        Text(
            "Yacimientos",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "Yacimientos arqueológicos y vestigios históricos",
            fontSize = 14.sp
        )

        Text(
            "Aquí va tu frase sobre la capa",
            fontSize = 14.sp,
            fontStyle = FontStyle.Italic,
            color = Color.Gray
        )

        Text("5 puntos en el mapa", fontSize = 14.sp)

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
