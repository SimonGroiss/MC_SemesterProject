package at.ustp.mp_mc

import kotlin.String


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
                allSets.add(fromDto(setDto))
            }
            return allSets
        }

        return allSets
    }


}
