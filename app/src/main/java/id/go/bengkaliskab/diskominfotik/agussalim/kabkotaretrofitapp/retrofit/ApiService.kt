package id.go.bengkaliskab.diskominfotik.agussalim.kabkotaretrofitapp.retrofit

import id.go.bengkaliskab.diskominfotik.agussalim.kabkotaretrofitapp.response.KabKotaResponse
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    @GET("api/read_kabkota.php")
    fun getListUsers(): Call<KabKotaResponse>
}
