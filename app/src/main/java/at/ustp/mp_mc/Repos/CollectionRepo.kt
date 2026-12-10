package at.ustp.mp_mc.Repos

import at.ustp.mp_mc.CollectedCardEntity
import at.ustp.mp_mc.CollectionDao
import at.ustp.mp_mc.Entities.Card
import at.ustp.mp_mc.Entities.CollectedCard

class CollectionRepo(var dao: CollectionDao) {

    private val _collection = mutableListOf<CollectedCardEntity>()

    suspend fun getCollection(): List<CollectedCard> {
        return dao.getAll().map{fromEntity(it)}
    }

    fun fromList(list: List<String>): String {
        return list.joinToString("|")
    }



    fun toList(data: String): List<String> {
        if (data.isEmpty()) return emptyList()
        else return data.split("|")
    }


    private fun toEntity(collection: CollectedCard): CollectedCardEntity {
        return CollectedCardEntity(
            id = collection.id,
            name = collection.card.name,
            mana_cost = collection.card.mana_cost,
            colors = fromList(collection.card.colors),
            keywords = fromList(collection.card.keywords),
            oracle_text = collection.card.oracle_text,
            toughness = collection.card.toughness,
            power = collection.card.power,
            //in api its called: normal
            image_url = collection.card.image_url

        )
    }
    private fun fromEntity(entity: CollectedCardEntity): CollectedCard {
        return CollectedCard(
            id = entity.id, card = Card(
                name = entity.name,
                mana_cost = entity.mana_cost,
                colors = toList(entity.colors),
                keywords = toList(entity.keywords),
                oracle_text = entity.oracle_text,
                toughness = entity.toughness,
                power = entity.power,
                //in api its called: normal
                image_url = entity.image_url

            )
        )
    }

    suspend fun addCard(c: Card): List<CollectedCard> {
        dao.insert(toEntity(
            CollectedCard(
                id = 0, c
            )
        ))
        return dao.getAll().map{fromEntity(it)}
    }
    suspend fun deleteCardFromCollection(id: Int): List<CollectedCard> {
        dao.deleteById(id)
        return dao.getAll().map{fromEntity(it)}
    }
}