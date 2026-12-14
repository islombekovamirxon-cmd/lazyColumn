package com.example.lazycolumn_amirxon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lazycolumn_amirxon.item.ColumnItem
import com.example.lazycolumn_amirxon.model.Animal
import com.example.lazycolumn_amirxon.ui.theme.LazyColumn_AmirxonTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Screen()
        }
    }
}

///LazyColumn and LazyRow
@Composable
fun Screen() {
    val animalList = listOf(
        Animal("Panda", R.drawable.kungfupanda),
        Animal("Fox", R.drawable.fox),
        Animal("Zebra", R.drawable.zebra),
        Animal("Raccon", R.drawable.raccon),
        Animal("Tiger", R.drawable.tiger),
        Animal("Gaguaruuu", R.drawable.gaguar)
    )
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(animalList.size) { index ->
//            Box(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .clip(RoundedCornerShape(16.dp))
//                    .background(Color.DarkGray)
//                    .padding(16.dp), contentAlignment = Alignment.CenterStart
//            ) {
//                Text(
//                    "${index + 1} Button", fontSize = 24.sp, fontWeight = FontWeight.Bold
//                )
//            }
            ColumnItem(
                animalList[index].name,
                animalList[index].image
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun ShowScreen() {
    Screen()
}