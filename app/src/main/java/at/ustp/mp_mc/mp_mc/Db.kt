package at.ustp.mp_mc.mp_mc

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase
import androidx.sqlite.driver.AndroidSQLiteDriver
import at.ustp.mp_mc.CollectedCardEntity
import at.ustp.mp_mc.CollectionDao

/**
 * The database object for the whole app.
 */
@Database(
    entities = [CollectedCardEntity::class], version = 3
)
abstract class AppDatabase : RoomDatabase() {
    /**
     * Get the dao for [CollectionEntity].
     */
    abstract fun collection(): CollectionDao
}

/**
 * Creates a new [AppDatabase] running within the application context.
 */
fun newAppDatabase(context: Context): AppDatabase {
    return Room.databaseBuilder<AppDatabase>(
        context.applicationContext, name = "app-db"
    ).setDriver(AndroidSQLiteDriver()).fallbackToDestructiveMigration().build()
}
