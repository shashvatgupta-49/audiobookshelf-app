package com.audiobookshelf.app.publish

import android.content.Context
import android.net.Uri
import com.audiobookshelf.app.data.Book
import com.audiobookshelf.app.data.LibraryItem
import com.audiobookshelf.app.data.Podcast
import com.audiobookshelf.app.data.PodcastEpisode
import com.google.android.engage.audio.datamodel.PodcastEpisodeEntity
import com.google.android.engage.audio.datamodel.PodcastSeriesEntity
import com.google.android.engage.books.datamodel.AudiobookEntity
import com.google.android.engage.common.datamodel.Image

object ItemToEntityConverter {

    fun convertToAudiobook(context: Context, item: LibraryItem): AudiobookEntity {
        val book = item.media as Book
        val metadata = book.metadata
        val coverUri = item.getCoverUri()

        return AudiobookEntity.Builder()
            .setEntityId(item.id)
            .setName(metadata.title)
            .addPosterImage(
                Image.Builder()
                    .setImageUri(coverUri)
                    .setAccessibilityText(metadata.title)
                    .build()
            )
            .addAuthors((metadata.getAuthorDisplayName()?.map { it } ?: listOf("Unknown")) as List<String?>)
            .setDurationMillis((book.duration?.times(1000)?.toLong()) ?: 0L)
            .setActionLinkUri(Uri.parse("audiobookshelf://libraryItem/${item.id}"))
            .build()
    }

    fun convertToPodcastSeries(context: Context, item: LibraryItem): PodcastSeriesEntity {
        val podcast = item.media as Podcast
        val metadata = podcast.metadata
        val coverUri = item.getCoverUri()

        return PodcastSeriesEntity.Builder()
            .setEntityId(item.id)
            .setName(metadata.title)
            .addPosterImage(
                Image.Builder()
                    .setImageUri(coverUri)
                    .setAccessibilityText(metadata.title)
                    .build()
            )
            .setDescription(metadata.getAuthorDisplayName() ?: "")
            .setInfoPageUri(Uri.parse("audiobookshelf://libraryItem/${item.id}"))
            .build()
    }

    fun convertToPodcastEpisode(context: Context, item: LibraryItem, episode: PodcastEpisode): PodcastEpisodeEntity {
        val podcast = item.media as Podcast
        val metadata = podcast.metadata
        val coverUri = item.getCoverUri()

        return PodcastEpisodeEntity.Builder()
            .setEntityId(episode.id)
            .setName(episode.title ?: "")
            .addPosterImage(
                Image.Builder()
                    .setImageUri(coverUri)
                    .setAccessibilityText(episode.title ?: "")
                    .build()
            )
            .setPodcastSeriesTitle(metadata.title)
            .setProductionName(metadata.getAuthorDisplayName() ?: "Unknown")
            .setPublishDateEpochMillis(episode.publishedAt ?: 0L)
            .setDurationMillis(episode.duration?.times(1000)?.toLong() ?: 0L)
            .setPlayBackUri(Uri.parse("audiobookshelf://libraryItem/${item.id}/episode/${episode.id}"))
            .setInfoPageUri(Uri.parse("audiobookshelf://libraryItem/${item.id}/episode/${episode.id}"))
            .build()
    }
}
