package com.ebc.hola_mundoebc.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons

import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.outlined.ThumbUp
import androidx.compose.material.icons.rounded.DarkMode

import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview(showBackground = true)
@Composable
fun ThemeToggleIcon (
    isDark: Boolean = true,
    onToggle: () -> Unit = {},
    modifier: Modifier = Modifier
){
    IconButton(
        onClick = onToggle
    ) {
        // agregar Icono a utilizar
        Icon(
            if (isDark) Icons.Rounded.DarkMode else Icons.Rounded.LightMode,

            contentDescription = "Cambiar tema"
        )
    }
}


@Preview(showBackground = true)
@Composable
fun LikeButton(
    liked: Boolean = true,
    modifier: Modifier
) {

    var liked by remember { mutableStateOf(liked) }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = modifier
    ) {
        IconButton(
            onClick = {liked = !liked}
        ) {
            Icon(
                imageVector = if (liked) Icons.Filled.ThumbUp else Icons.Outlined.ThumbUp,
                contentDescription = "¡Me Gusta!",
                tint = if (liked) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(48.dp)
            )
        }
        Text(
            text = if (liked) "¡Me gusta!" else "¿No me gusta?",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.width(12.dp))

    }

}