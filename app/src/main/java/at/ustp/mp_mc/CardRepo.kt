package at.ustp.mp_mc

import android.util.Log
import java.time.LocalDate
import java.time.format.DateTimeFormatter

class CardRepo(val api: ScryfallApi) {

    fun toList(data: String): List<String> {
        if (data.isEmpty()) return emptyList()
        else return data.split("|")
    }

    fun fromDto(dto: CardDto): Card {
        return Card(
            name = dto.name,
            mana_cost = dto.mana_cost,
            colors = dto.colors ?: emptyList(),
            keywords = dto.keywords ?: emptyList(),
            oracle_text = dto.oracle_text ?: "",
            toughness = dto.toughness ?: "",
            power = dto.power ?: "",
            image_url = dto.image_uris?.normal ?: ""
        )
    }
    /**
     * Gets today's dishes served at the mensa.
     * @return The dishes, or null if they could not be fetched.
     */
    suspend fun getRandomCards(count : Int, set:String): List<Card>? {
        val cards = mutableListOf<Card>()
        repeat(count) {
            val response = api.getRandomCard("set:"+set)
            if (!response.isSuccessful) {
                return null
            }
            
            val dto = response.body() ?: return null

            cards.add(fromDto(dto))
        }
            return cards

    }
    /*suspend fun getRandomCards(): List<Card>? {
        val response = api.getRandomCard()
        if (!response.isSuccessful) return null

        val dto = response.body() ?: return null
        Log.d("Scryfall", response.body().toString())
        return listOf(fromDto(dto))
    }*/


}