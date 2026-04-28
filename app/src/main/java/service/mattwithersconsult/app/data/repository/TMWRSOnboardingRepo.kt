package service.mattwithersconsult.app.data.repository

import service.mattwithersconsult.app.data.datastore.TMWRSOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class TMWRSOnboardingRepo(
    private val tmwrsOnboardingStoreManager: TMWRSOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return tmwrsOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            tmwrsOnboardingStoreManager.setOnboardedState(state)
        }
    }
}