package co.tiagoaguiar.tutorial.jokerappdev.presentation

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
        val categories = mutableListOf<Category>()

        response.forEach { englishName ->
            TranslatorHelper.translate(englishName) { translated ->
                categories.add(Category(translated, 0xFFFF000)) // cor padrão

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