package co.tiagoaguiar.tutorial.jokerappdev.presentation

import co.tiagoaguiar.tutorial.jokerappdev.data.JokeCallback
import co.tiagoaguiar.tutorial.jokerappdev.data.JokeRemoteDataSource
import co.tiagoaguiar.tutorial.jokerappdev.model.Joke
import co.tiagoaguiar.tutorial.jokerappdev.util.TranslatorHelper
import co.tiagoaguiar.tutorial.jokerappdev.view.JokeFragment

class JokePresenter(
    private val view: JokeFragment,
    private val dataSource: JokeRemoteDataSource = JokeRemoteDataSource()
) : JokeCallback {

    fun findBy(categoryName: String) {
        view.showProgress()

        TranslatorHelper.initialize(
            onReady = {
                dataSource.findBy(categoryName, this)
            },
            onError = {
                view.showFailure("Falha ao preparar tradutor offline: $it")
                view.hideProgress()
            }
        )
    }

    override fun onSuccess(response: Joke) {
        TranslatorHelper.translate(response.text) { tranlated ->
            response.text = tranlated
            view.showJoke(response)
        }

    }

    override fun onError(message: String) {
        view.showFailure(message)
    }

    override fun onComplete() {
        view.hideProgress()
    }


}