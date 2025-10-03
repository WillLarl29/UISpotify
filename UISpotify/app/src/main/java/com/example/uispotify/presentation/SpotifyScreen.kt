package com.example.uispotify.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.rounded.LibraryMusic
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import coil.compose.rememberAsyncImagePainter
import com.example.uispotify.data.model.PlaylistUi
import com.example.uispotify.data.model.Track


@Composable
fun SpotifyScreen(){
    val scheme = darkColorScheme(
        primary = Color(0xFF1B8954),
        background = Color(0xFF121212),
        surface = Color(0xFF121212)
    )
    MaterialTheme(colorScheme = scheme) {
        OnePlaylistScreen(
            playlist = demoLinkinPark(),
            onPlay = {},
            onTrackClick = {}
        )
    }
}
private fun demoLinkinPark() = PlaylistUi(
    "Best of Linkin Park",
    "Legendary hits from Linkin Park",
    "https://i.scdn.co/image/ab6761610000e5eb8f6f78c2d2d7e6c7f624f0d0", // portada
    listOf(
        Track("In the End", "Linkin Park", "https://cdn-images.dzcdn.net/images/cover/6354cc821b38c3094137d488f92f4297/0x1900-000000-80-0-0.jpg"),
        Track("Numb", "Linkin Park", "https://cdn-images.dzcdn.net/images/cover/b3b122c4a71ddcae575bcbbbff785fcb/0x1900-000000-80-0-0.jpg"),
        Track("Crawling", "Linkin Park", "https://cdn-images.dzcdn.net/images/cover/97c1918368d8ed3b0bea34d0785d4db0/1900x1900-000000-81-0-0.jpg"),
        Track("Somewhere I Belong", "Linkin Park", "https://cdn-images.dzcdn.net/images/cover/60edd94332c8fbd8b0f48f7bfd5fe6b8/1900x1900-000000-81-0-0.jpg"),
        Track("Breaking the Habit", "Linkin Park", "https://cdn-images.dzcdn.net/images/cover/dd544365c4cf143f0c2935683e43efd7/0x1900-000000-80-0-0.jpg"),
        Track("Papercut", "Linkin Park", "https://i1.sndcdn.com/artworks-yHWo687QxW32z26x-n4S1iw-t500x500.jpg"),
        Track("One Step Closer", "Linkin Park", "https://i1.sndcdn.com/artworks-9eQqPZcoAdcwI6km-rMw0zw-t500x500.jpg")
    )
)



@Composable
fun SpotifyScreenOne() {
    val scheme = darkColorScheme(
        primary = Color(0xFF1DB954),
        background = Color(0xFF121212),
        surface = Color(0xFF121212)
    )
    MaterialTheme(colorScheme = scheme) {
        OnePlaylistScreen(
            playlist = demoLinkinPark(),
            onPlay = { /* TODO reproducir */ },
            onTrackClick = { /* TODO abrir detalle */ }
        )
    }
}

@Composable
fun OnePlaylistScreen(
    playlist: PlaylistUi,
    onPlay: () -> Unit,
    onTrackClick: (Track) -> Unit,
    modifier: Modifier = Modifier
) {
    val scroll = rememberScrollState()
    Box(
        modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
    ) {
        Column(Modifier.verticalScroll(scroll)) {

            // Portada + degradado + textos
            Box {
                AsyncImage(
                    model = playlist.coverUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(260.dp)
                )
                Box(
                    Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color(0xCC121212)),
                                startY = 120f
                            )
                        )
                )
                Column(
                    Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Text(playlist.title, color = Color.White, fontSize = 32.sp, fontWeight = FontWeight.ExtraBold)
                    Spacer(Modifier.height(6.dp))
                    Text(playlist.subtitle, color = Color(0xFFB3B3B3), fontSize = 12.sp)
                }
            }

            // Acciones + botón play
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.FavoriteBorder, null, tint = Color.White)
                    Spacer(Modifier.width(16.dp))
                    Icon(Icons.Outlined.Download, null, tint = Color.White)
                    Spacer(Modifier.width(16.dp))
                    Icon(Icons.Outlined.Share, null, tint = Color.White)
                }
                Box(
                    Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF1DB954))
                        .clickable { onPlay() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Rounded.PlayArrow, "Play", tint = Color.Black)
                }
            }

            // Lista de tracks
            playlist.tracks.forEachIndexed { i, t ->
                TrackRow(number = i + 1, track = t, onClick = { onTrackClick(t) })
            }
            Spacer(Modifier.height(90.dp))
        }

        // Mini player fijo abajo
        MiniPlayerBar(
            title = "Dreamer",
            artist = "Martin Garrix",
            onTap = { /* TODO abrir player */ },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            imagePainter = rememberAsyncImagePainter("https://i.scdn.co/image/ab67616d0000b273b800b91af812df0ce0dd2883")
        )
    }
}

@Composable
private fun TrackRow(number: Int, track: Track, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("$number", color = Color(0xFFB3B3B3), modifier = Modifier.width(24.dp))
        AsyncImage(
            model = track.coverUrl, contentDescription = null, contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(6.dp))
        )
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(track.title, color = Color.White, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(track.artist, color = Color(0xFFB3B3B3), fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Icon(Icons.Outlined.MoreVert, null, tint = Color(0xFFB3B3B3))
    }
}

@Composable
private fun MiniPlayerBar(title: String, artist: String, onTap: () -> Unit, modifier: Modifier = Modifier,
                          imagePainter: Painter
) {
    Row(
        modifier
            .background(Color(0xFF1F1F1F))
            .clickable { onTap() }
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = imagePainter,
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            contentScale = ContentScale.Crop
        )
        Spacer(Modifier.width(10.dp))
        Column(Modifier.weight(1f)) {
            Text(title, color = Color.White, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(artist, color = Color(0xFFB3B3B3), fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Icon(Icons.Rounded.PlayArrow, null, tint = Color.White)
    }
}