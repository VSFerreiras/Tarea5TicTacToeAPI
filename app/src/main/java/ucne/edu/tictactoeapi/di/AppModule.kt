package ucne.edu.tictactoeapi.di

import android.app.Application
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import ucne.edu.tictactoeapi.data.local.TicTacToeDatabase
import ucne.edu.tictactoeapi.data.remote.ApiService
import ucne.edu.tictactoeapi.data.repository.TicTacToeRepositoryImpl
import ucne.edu.tictactoeapi.domain.repository.TicTacToeRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideTicTacToeDatabase(app: Application): TicTacToeDatabase {
        return Room.databaseBuilder(
            app,
            TicTacToeDatabase::class.java,
            "tictactoe_db"
        ).build()
    }

    @Provides
    @Singleton
    fun providePartidaDao(db: TicTacToeDatabase) = db.partidaDao

    @Provides
    @Singleton
    fun provideMovimientoDao(db: TicTacToeDatabase) = db.movimientoDao

    @Provides
    @Singleton
    fun provideApiService(): ApiService {
        return Retrofit.Builder()
            .baseUrl("https://gestionhuacalesapi.azurewebsites.net/")
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    @Provides
    @Singleton
    fun provideTicTacToeRepository(
        partidaDao: ucne.edu.tictactoeapi.data.local.PartidaDao,
        movimientoDao: ucne.edu.tictactoeapi.data.local.MovimientoDao,
        api: ApiService
    ): TicTacToeRepository {
        return TicTacToeRepositoryImpl(
            partidaDao = partidaDao,
            movimientoDao = movimientoDao,
            apiService = api
        )
    }
}