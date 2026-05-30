package id.my.osa.wisataku.presentation.list

import android.app.Application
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
class ListViewModelTest {

    private lateinit var viewModel: ListViewModel
    private lateinit var app: WisatakuApp
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        app = ApplicationProvider.getApplicationContext()
        val localDataSource = FakeLocalDataSource()
        app.repository = DestinationRepositoryImpl(localDataSource)
        viewModel = ListViewModel(app)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state should have all destinations`() = runTest {
        advanceUntilIdle()
        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertEquals(12, state.destinations.size)
    }

    @Test
    fun `search query filters destinations correctly`() = runTest {
        advanceUntilIdle()
        viewModel.onSearchQueryChanged("Bromo")
        advanceUntilIdle()
        val state = viewModel.uiState.value
        assertEquals(1, state.destinations.size)
        assertEquals("Gunung Bromo", state.destinations[0].name)
    }

    @Test
    fun `empty search query shows all destinations`() = runTest {
        advanceUntilIdle()
        viewModel.onSearchQueryChanged("Bromo")
        advanceUntilIdle()
        viewModel.onSearchQueryChanged("")
        advanceUntilIdle()
        val state = viewModel.uiState.value
        assertEquals(12, state.destinations.size)
    }

    @Test
    fun `search with no match returns empty list`() = runTest {
        advanceUntilIdle()
        viewModel.onSearchQueryChanged("XYZ123")
        advanceUntilIdle()
        val state = viewModel.uiState.value
        assertTrue(state.destinations.isEmpty())
    }

    @Test
    fun `toggle favorite updates destination`() = runTest {
        advanceUntilIdle()
        val initialFavorite = viewModel.uiState.value.destinations[0].isFavorite
        viewModel.toggleFavorite("1")
        advanceUntilIdle()
        val updatedFavorite = viewModel.uiState.value.destinations[0].isFavorite
        assertEquals(!initialFavorite, updatedFavorite)
    }

    @Test
    fun `search query is preserved in state`() = runTest {
        viewModel.onSearchQueryChanged("Bali")
        assertEquals("Bali", viewModel.searchQuery.value)
    }
}
