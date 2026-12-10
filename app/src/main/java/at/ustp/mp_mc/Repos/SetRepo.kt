package at.ustp.mp_mc.Repos

import android.util.Log
import at.ustp.mp_mc.Entities.Set
import at.ustp.mp_mc.ScryfallApi
import at.ustp.mp_mc.SetDto

enum class allowedSetTypes {
    core,
    expansion
}
class SetRepo(val api: ScryfallApi) {


    fun fromDto(dto: SetDto): Set {
        return Set(
            id = dto.id,
            name = dto.name,
            set_code = dto.code,
            icon_uri = dto.icon_svg_uri,
            search_uri = dto.search_uri,
            set_type = dto.set_type,
            card_count = dto.card_count
        )
    }
    suspend fun getAllSets() : List<Set>{
        val allSets = mutableListOf<Set>()
        val response = api.getAllSets()
        if(response.isSuccessful){
            val body = response.body() ?: return emptyList()

            body.data.forEach { setDto ->
                if(setDto.set_type in allowedSetTypes.values().map { it.toString() }){
                    allSets.add(fromDto(setDto))
                }


            }


            Log.d("Scryfall", allSets.toString())
            return allSets
        }

        return allSets
    }


}
