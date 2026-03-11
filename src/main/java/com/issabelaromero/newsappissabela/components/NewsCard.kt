package com.issabelaromero.newsappissabela.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.issabelaromero.newsappissabela.model.News

@Composable
fun NewsCard(
    news: News,
    showImage: Boolean = true
) {

    Card(
        modifier = Modifier
            .padding(8.dp)
            .width(160.dp),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        if (showImage) {

            Column {

                Image(
                    painter = painterResource(id = news.image),
                    contentDescription = news.title,
                    modifier = Modifier
                        .height(110.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)),
                    contentScale = ContentScale.Crop
                )

                Text(
                    text = news.title,
                    modifier = Modifier.padding(10.dp),
                    maxLines = 2,
                    fontSize = 14.sp
                )
            }

        } else {

            Box(
                modifier = Modifier
                    .background(Color(0xFF5A4FF3))
                    .height(110.dp)
                    .fillMaxWidth()
                    .padding(12.dp),
                contentAlignment = Alignment.BottomStart
            ) {

                Text(
                    text = news.title,
                    color = Color.White,
                    fontSize = 14.sp,
                    maxLines = 3
                )
            }
        }
    }
}