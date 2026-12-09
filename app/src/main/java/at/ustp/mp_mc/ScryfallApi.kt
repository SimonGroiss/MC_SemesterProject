package at.ustp.mp_mc

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


data class CardDto(
    val name: String,
    val mana_cost: String?,
    val colors: List<String>?,
    val keywords: List<String>?,
    val oracle_text: String?,
    val toughness: String?,
    val power: String?,
    val image_uris: ImageUrisDto?
)
data class SetDto(
    val id : String,
    val name : String,
    val code : String,
    val icon_svg_uri : String,
    val search_uri : String,
    val set_type : String,
    val card_count : Int
)
data class ImageUrisDto(
    val normal: String?
)

data class SetsResponse(
    val data: List<SetDto>
)

data class CardSearchResponse(
    val data: List<CardDto>
)




/**
 * Communication methods for the 'Und?' API.
 * Intended for use against 'https://und.rbrullo.media.ustp.at/api/v2'.
 */
interface ScryfallApi {
    /**
     * Get the menu for a specific date.
     * @param date The date for which to get the menu. Must be in format
     * `YYYY-MM-DD`.
     */
    @GET("cards/random")
    suspend fun getRandomCard(
        @Query("q") query: String
    ): Response<CardDto>

    @GET("cards/search")
    suspend fun getCardsFromSet(
        @Query("q") query: String
    ): Response<CardSearchResponse>

    @GET("sets")
    suspend fun getAllSets(): Response<SetsResponse>
}
