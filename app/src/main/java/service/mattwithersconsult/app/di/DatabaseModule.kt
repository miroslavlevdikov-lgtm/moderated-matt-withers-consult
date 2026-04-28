package service.mattwithersconsult.app.di

import androidx.room.Room
import service.mattwithersconsult.app.data.database.TMWRSDatabase
import org.koin.dsl.module

private const val DB_NAME = "tmwrs_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = TMWRSDatabase::class.java,
        name = DB_NAME
        ).build()
    }

    single { get<TMWRSDatabase>().bookingDao()}

}