package id.my.osa.wisataku.presentation.favorite

import androidx.test.core.app.ApplicationProvider
import id.my.osa.wisataku.WisatakuApp
import id.my.osa.wisataku.data.local.FakeLocalDataSource
import id.my.osa.wisataku.data.repository.DestinationRepositoryImpl
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33], application = WisatakuApp::class)
class FavoriteViewModelTest {

    private lateinit var viewModel: FavoriteViewModel
    private lateinit var app: WisatakuApp
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        app = ApplicationProvider.getApplicationContext()
        val localDataSource = FakeLocalDataSource()
        app.repository = DestinationRepositoryImpl(localDataSource)
        viewModel = FavoriteViewModel(app)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state has no favorites`() = runTest {
        advanceUntilIdle()
        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertTrue(state.favorites.isEmpty())
    }

    @Test
    fun `adding favorite shows in favorites list`() = runTest {
        app.repository.toggleFavorite("1")
        advanceUntilIdle()
        val state = viewModel.uiState.value
        assertEquals(1, state.favorites.size)
        assertEquals("Pantai Kuta", state.favorites[0].name)
    }

    @Test
    fun `removing favorite removes from favorites list`() = runTest {
        app.repository.toggleFavorite("1")
        advanceUntilIdle()
        app.repository.toggleFavorite("1")
        advanceUntilIdle()
        val state = viewModel.uiState.value
        assertTrue(state.favorites.isEmpty())
    }

    @Test
    fun `multiple favorites are shown`() = runTest {
        app.repository.toggleFavorite("1")
        app.repository.toggleFavorite("2")
        app.repository.toggleFavorite("3")
        advanceUntilIdle()
        val state = viewModel.uiState.value
        assertEquals(3, state.favorites.size)
    }

    @Test
    fun `remove favorite from viewmodel works`() = runTest {
        app.repository.toggleFavorite("1")
        advanceUntilIdle()
        viewModel.removeFavorite("1")
        advanceUntilIdle()
        val state = viewModel.uiState.value
        assertTrue(state.favorites.isEmpty())
    }
}
