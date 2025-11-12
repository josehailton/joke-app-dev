package co.tiagoaguiar.tutorial.jokerappdev.presentation

import android.graphics.Color
import co.tiagoaguiar.tutorial.jokerappdev.data.CategoryRemoteDataSource
import co.tiagoaguiar.tutorial.jokerappdev.data.ListCategoryCallback
import co.tiagoaguiar.tutorial.jokerappdev.model.Category
import co.tiagoaguiar.tutorial.jokerappdev.util.TranslatorHelper
import co.tiagoaguiar.tutorial.jokerappdev.view.HomeFragment

class HomePresenter(
    private val view: HomeFragment,
    private val dataSource: CategoryRemoteDataSource = CategoryRemoteDataSource()
) : ListCategoryCallback {

    fun findAllCategories() {
        view.showProgress()

        TranslatorHelper.initialize(
            onReady = {
                dataSource.findAllCategories(this)
            },
            onError = {
                view.showFailure("Falha ao preparar tradutor offline: $it")
                view.hideProgress()
            }
        )
    }

    override fun onSuccess(response: List<String>) {
        val start = 40
        val end = 190
        val diff = (end - start) / response.size

        val categories = mutableListOf<Category>()

        response.mapIndexed { index, englishName ->
            val hsv = floatArrayOf(
                start + (diff * index).toFloat(), // H, matiz
                100.0f, // S, saturação
                100.0f // V, valor
            )


            TranslatorHelper.translate(englishName) { translated ->
                categories.add(Category(translated, Color.HSVToColor(hsv).toLong()))

                if (categories.size == response.size) {
                    view.showCategories(categories)
                }
            }
        }
    }


    override fun onComplete() {
        view.hideProgress()
    }

    override fun onError(message: String) {
        view.showFailure(message)
    }

}