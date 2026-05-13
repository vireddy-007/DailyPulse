package com.mpl.dailypulse.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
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
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.SwipeRefreshState
import com.mpl.dailypulse.sources.domain.SourceData
import com.mpl.dailypulse.sources.presentation.SourceState
import com.mpl.dailypulse.sources.presentation.SourceViewmodel
import org.koin.androidx.compose.getViewModel

@Composable
fun SourceScreen(
    sourceViewmodel: SourceViewmodel = getViewModel(),
    onUpButtonClicked:() -> Unit
) {
    val sourceState = sourceViewmodel.sourceState.collectAsState()

    Column {
        SourceScreenToolBar(onUpButtonClicked)

        if(sourceState.value.error != null)
            SourceErrorMessage(sourceState.value.error!!)
        if(sourceState.value.sourceList.isNotEmpty())
            SourceListView(sourceViewmodel, sourceState)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SourceScreenToolBar(onUpButtonClicked:() -> Unit) {
    TopAppBar(
        title = { Text("Source Screen") },
        navigationIcon = {
            IconButton(onClick = onUpButtonClicked) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Source Screen Button"
                )
            }
        }
    )
}

@Composable
fun SourceListView(
    sourceViewmodel: SourceViewmodel,
    sourceState: State<SourceState>
) {
    SwipeRefresh(
        state = SwipeRefreshState(sourceState.value.loading),
        onRefresh = { sourceViewmodel.getSources(true) }
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(sourceState.value.sourceList) { source ->
                SourceItemView(source = source)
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
fun SourceItemView(source: SourceData) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = source.name,
            style = TextStyle(fontWeight = FontWeight.Bold, fontSize = 22.sp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = source.description
        )

        Spacer(modifier = Modifier.height(4.dp))

        val annotatedString = buildAnnotatedString {
            append("Source URL: ")
            withLink(
                LinkAnnotation.Url(
                    url = source.url,
                    styles = TextLinkStyles(
                        style = SpanStyle(
                            color = Color.Blue,
                            textDecoration = TextDecoration.Underline
                        )
                    )
                )
            ) {
                append(source.url)
            }
        }

        Text(
            text = annotatedString,
            style = TextStyle(color = Color.Gray)
        )
    }
}

@Composable
fun SourceErrorMessage(errorMsg: String) {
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