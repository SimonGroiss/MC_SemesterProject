package at.ustp.mp_mc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import at.ustp.mp_mc.Repos.CardRepo
import at.ustp.mp_mc.Repos.CollectionRepo
import at.ustp.mp_mc.Repos.SetRepo
import at.ustp.mp_mc.Screens.MainScreen
import at.ustp.mp_mc.common.theme.MPMCSampleTheme
import at.ustp.mp_mc.mp_mc.newAppDatabase
import coil3.ImageLoader
import coil3.network.okhttp.OkHttpNetworkFetcherFactory
import coil3.svg.SvgDecoder
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {

        val imageLoader = ImageLoader.Builder(this)
            .components {
                add(
                    OkHttpNetworkFetcherFactory(
                        OkHttpClient.Builder()
                            .addInterceptor { chain ->
                                val request = chain.request()
                                    .newBuilder()
                                    .header(
                                        "User-Agent",
                                        "MTGCardCollector/1.0 (Student Project)"
                                    )
                                    .build()

                                chain.proceed(request)
                            }
                            .build()
                    )
                )
                add(SvgDecoder.Factory())
            }
            .build()

        val client = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request()
                    .newBuilder()
                    .header(
                        "User-Agent",
                        "MTGCardCollector/1.0 (Student Project)"
                    )
                    .header(
                        "Accept",
                        "application/json"
                    )
                    .build()

                chain.proceed(request)
            }
            .build()

        super.onCreate(savedInstanceState)

        val undRetrofit = Retrofit.Builder()
            .baseUrl("https://api.scryfall.com/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val ScryfallApi = undRetrofit.create(ScryfallApi::class.java)


        val db = newAppDatabase(this)
        // ((var FRepo = FavoriteRepo(db.favorites())
        var CRepo = CardRepo(ScryfallApi)
        var ColRepo = CollectionRepo(db.collection())
        var SRepo = SetRepo(ScryfallApi)
        // Instantiate dependencies
        val mainVmFactory = MainViewModel.Companion.Factory(CRepo,ColRepo,SRepo)
        enableEdgeToEdge()
        setContent {
            MPMCSampleTheme {
                MainScreen(vmFactory = mainVmFactory, imageLoader = imageLoader)
            }
        }
    }
}