package com.farasatnovruzov.memejoy.meme_gallery.presentation

import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.farasatnovruzov.memejoy.core.presentation.MemeTemplate
import memejoy.app.shared.generated.resources.Res
import memejoy.app.shared.generated.resources.meme_templates
import org.jetbrains.compose.resources.stringResource


@Composable
fun MemeGalleryScreen(
    onMemeTemplateSelected: (MemeTemplate) -> Unit
){

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(
                            Res.string.meme_templates
                        )
                    )
                }
            )
        }
    ) {innerPadding->

//        LazyVerticalStaggeredGrid(
//           columns = StaggeredGridCells.Adaptive(150.dp)
//        )
    }
}