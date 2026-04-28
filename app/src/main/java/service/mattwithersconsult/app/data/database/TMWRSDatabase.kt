package service.mattwithersconsult.app.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import service.mattwithersconsult.app.data.dao.BookingDao
import service.mattwithersconsult.app.data.database.converter.Converters
import service.mattwithersconsult.app.data.entity.BookingEntity

@Database(
    entities = [BookingEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class TMWRSDatabase : RoomDatabase() {

    abstract fun bookingDao(): BookingDao
}

