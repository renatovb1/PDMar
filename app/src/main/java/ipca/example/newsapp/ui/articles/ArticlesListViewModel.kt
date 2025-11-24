// ArticlesListViewModel.kt
package ipca.example.newsapp.ui.articles

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import ipca.example.newsapp.models.Article
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import okhttp3.*
import org.json.JSONArray
import java.io.IOException

data class ArticlesListState(
    val articles: List<Article> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

class ArticlesListViewModel : ViewModel() {

    var uiState = mutableStateOf(ArticlesListState())
        private set

    fun fetchArticles(source: String) {
        uiState.value = uiState.value.copy(isLoading = true)

        val request = Request.Builder()
            .url("https://raw.githubusercontent.com/ByMykel/CSGO-API/main/public/api/en/skins.json")
            .build()

        OkHttpClient().newCall(request).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) {
                uiState.value = uiState.value.copy(isLoading = false, error = e.message)
            }

            override fun onResponse(call: Call, response: Response) {
                response.use {
                    if (!response.isSuccessful) {
                        uiState.value = uiState.value.copy(isLoading = false, error = "HTTP ${response.code}")
                        return
                    }

                    val body = response.body?.string() ?: "[]"
                    val arr = JSONArray(body)
                    val wantCategory = if (source == "gloves") "Gloves" else "Knives"

                    val list = ArrayList<Article>()
                    val maxItems = 15
                    var added = 0

                    for (i in 0 until arr.length()) {
                        val skin = arr.getJSONObject(i)

                        val categoryName = skin.optJSONObject("category")?.optString("name")
                        if (categoryName != wantCategory) continue

                        val name  = skin.optString("name")
                        val image = skin.optString("image")

                        list.add(
                            Article(
                                title = name,
                                urlToImage = image,
                                description = "",
                                url = null
                            )
                        )
                        added++
                        if (added >= maxItems) break
                    }

                    uiState.value = uiState.value.copy(isLoading = false, articles = list)
                }
            }
        })
    }
}
