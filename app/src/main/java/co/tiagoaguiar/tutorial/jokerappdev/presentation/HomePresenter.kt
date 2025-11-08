package co.tiagoaguiar.tutorial.jokerappdev.presentation

import android.os.Handler
import android.os.Looper
import co.tiagoaguiar.tutorial.jokerappdev.model.Category
import co.tiagoaguiar.tutorial.jokerappdev.view.CategoryItem
import co.tiagoaguiar.tutorial.jokerappdev.view.HomeFragment

class HomePresenter(private val view: HomeFragment) {

    fun findAllCategories() {
        view.showProgress()
        fakeRequest()
    }

    fun onSuccess(response: List<Category>) {
        val categories = response.map { category ->
            CategoryItem(category)
        }

        view.showCategories(categories)
    }

    fun onComplete() {
        view.hideProgress()
    }

    fun onError(message: String) {
        view.showFailure(message)
    }

    private fun fakeRequest() {
        Handler(Looper.getMainLooper()).postDelayed({
            val response = arrayListOf(
                Category("Categoria 1", 0xFFF0000),
                Category("Categoria 2", 0xFFFBB06),
                Category("Categoria 3", 0xFFFAA02),
                Category("Categoria 4", 0xFFFCC00),

                )

            onSuccess(response)
            // onError("Falha na conexão. Tente novamente mais tarde!")

            onComplete()
        }, 4000)
    }

}