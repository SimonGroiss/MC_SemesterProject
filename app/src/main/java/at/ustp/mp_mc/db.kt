package at.ustp.mp_mc
import androidx.room3.Dao
import androidx.room3.Entity
import androidx.room3.Insert
import androidx.room3.PrimaryKey
import androidx.room3.Query



/**
 * Data access object for [CollectedCardEntity].
 */
@Dao
interface CollectionDao {
    /**
     * Insert the given favorites in to the database.
     */

    @Insert
    suspend fun insertAll(collection: List<CollectedCardEntity>)

    //experiment
    @Insert
    suspend fun insert(collection: CollectedCardEntity)

    /**
     * Delete the given favorite by its id.
     */
    @Query("Delete From collection Where id = :id")
    suspend fun deleteById(id: Int)

    /**
     * Get all favorites.
     */
    @Query("Select * From collection")
    suspend fun getAll() : List<CollectedCardEntity>
}


@Entity(tableName = "collection")
data class CollectedCardEntity(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val name: String,
    val mana_cost : String?,
    val colors: String,
    val keywords: String,
    val oracle_text: String,
    val toughness: String,
    val power: String,
    //in api its called: normal
    val image_url: String
)
