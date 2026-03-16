package com.audiobookshelf.app.publish

import android.content.Context
import com.audiobookshelf.app.data.ItemInProgress
import com.audiobookshelf.app.data.LibraryItem
import com.google.android.engage.common.datamodel.ContinuationCluster
import com.google.android.engage.common.datamodel.RecommendationCluster
import com.google.android.engage.service.PublishContinuationClusterRequest
import com.google.android.engage.service.PublishRecommendationClustersRequest

class ClusterRequestFactory(private val context: Context) {

    fun constructRecommendationClustersRequest(items: List<LibraryItem>): PublishRecommendationClustersRequest {
        val recommendationClusterBuilder = RecommendationCluster.Builder()
            .setTitle("Personalized Discovery")

        for (item in items) {
            if (item.mediaType == "podcast") {
                recommendationClusterBuilder.addEntity(ItemToEntityConverter.convertToPodcastSeries(context, item))
            } else {
                recommendationClusterBuilder.addEntity(ItemToEntityConverter.convertToAudiobook(context, item))
            }
        }

        return PublishRecommendationClustersRequest.Builder()
            .addRecommendationCluster(recommendationClusterBuilder.build())
            .build()
    }

    fun constructContinuationClusterRequest(itemsInProgress: List<ItemInProgress>): PublishContinuationClusterRequest {
        val continuationClusterBuilder = ContinuationCluster.Builder()

        for (itemInProgress in itemsInProgress) {
            val item = itemInProgress.libraryItemWrapper
            if (item is LibraryItem) {
                if (itemInProgress.episode != null) {
                    continuationClusterBuilder.addEntity(
                        ItemToEntityConverter.convertToPodcastEpisode(context, item, itemInProgress.episode)
                    )
                } else if (item.mediaType == "book") {
                    continuationClusterBuilder.addEntity(
                        ItemToEntityConverter.convertToAudiobook(context, item)
                    )
                }
            }
        }

        return PublishContinuationClusterRequest.Builder()
            .setContinuationCluster(continuationClusterBuilder.build())
            .build()
    }
}
