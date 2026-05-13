package com.mpl.dailypulse.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Details
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshState
import com.mpl.dailypulse.articles.domain.Article
import com.mpl.dailypulse.articles.presentation.ArticleState
import com.mpl.dailypulse.articles.presentation.ArticlesViewmodel
import org.koin.androidx.compose.getViewModel

@Composable
fun ArticlesMainScreen(
    articlesViewmodel: ArticlesViewmodel = getViewModel(),
    onAboutButtonClicked: () -> Unit,
    onSourceClicked: () -> Unit
) {
    val articleState = articlesViewmodel.articleState.collectAsState()

    Column(
        modifier = Modifier.padding(8.dp)
    ){
        AppBar(onAboutButtonClicked, onSourceClicked)

        if(articleState.value.error != null)
            ErrorMessage(articleState.value.error!!)
        if(articleState.value.articles.isNotEmpty())
            ArticlesListView(articlesViewmodel, articleState)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar(
    onAboutButtonClicked: () -> Unit,
    onSourceClicked: () -> Unit
) {
    TopAppBar(
        title = { Text(text = "Articles") },
        actions = {
            IconButton(onClick = onSourceClicked) {
                Icon(
                    imageVector = Icons.Default.Menu, // You may need to import Icons.Default.Search
                    contentDescription = "Search"
                )
            }
            IconButton(onClick = onAboutButtonClicked) {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = "About Device Button"
                )
            }
        }
    )
}

@Composable
fun ArticlesListView(
    articlesViewmodel: ArticlesViewmodel,
    articleState: State<ArticleState>
) {
    SwipeRefresh(
        state = SwipeRefreshState(articleState.value.loading),
        onRefresh = { articlesViewmodel.getArticles(true) }
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(articleState.value.articles) { article ->
                ArticleItemView(article = article)
                Spacer(modifier = Modifier.height(4.dp))
                HorizontalDivider(
                    modifier = Modifier.fillMaxWidth(),
                    thickness = 2.dp,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
            }
        }
    }
}

@Composable
fun ArticleItemView(article: Article) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        AsyncImage(
            model = article.imageUrl,
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = article.title,
            style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 22.sp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = article.description
        )

        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = article.date,
            style = TextStyle(color = Color.Gray),
            modifier = Modifier.align(Alignment.End)
        )
    }
}

@Composable
fun ErrorMessage(errorMsg: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = errorMsg,
            style = TextStyle(fontSize = 28.sp, textAlign = TextAlign.Center),
        )
    }
}