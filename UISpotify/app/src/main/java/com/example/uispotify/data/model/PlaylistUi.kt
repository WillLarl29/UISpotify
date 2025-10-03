package com.example.uispotify.data.model

data class PlaylistUi(
    val title: String,
    val subtitle: String,
    val coverUrl: String,
    val tracks: List<Track>
)