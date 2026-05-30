package id.my.osa.wisataku.presentation.detail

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
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33], application = WisatakuApp::class)
class DetailViewModelTest {

    private lateinit var viewModel: DetailViewModel
    private lateinit var app: WisatakuApp
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        app = ApplicationProvider.getApplicationContext()
        val localDataSource = FakeLocalDataSource()
        app.repository = DestinationRepositoryImpl(localDataSource)
        viewModel = DetailViewModel(app)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `load destination by id returns correct destination`() = runTest {
        viewModel.loadDestination("1")
        advanceUntilIdle()
        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNotNull(state.destination)
        assertEquals("Pantai Kuta", state.destination?.name)
        assertEquals("Bali", state.destination?.location)
    }

    @Test
    fun `load destination with invalid id returns null`() = runTest {
        viewModel.loadDestination("999")
        advanceUntilIdle()
        val state = viewModel.uiState.value
        assertFalse(state.isLoading)
        assertNull(state.destination)
    }

    @Test
    fun `initial state is loading`() {
        val state = viewModel.uiState.value
        assertTrue(state.isLoading)
        assertNull(state.destination)
    }

    @Test
    fun `toggle favorite updates destination favorite status`() = runTest {
        viewModel.loadDestination("1")
        advanceUntilIdle()
        val initialFavorite = viewModel.uiState.value.destination?.isFavorite ?: false
        viewModel.toggleFavorite()
        advanceUntilIdle()
        val updatedFavorite = viewModel.uiState.value.destination?.isFavorite ?: false
        assertEquals(!initialFavorite, updatedFavorite)
    }

    @Test
    fun `load destination preserves other fields`() = runTest {
        viewModel.loadDestination("2")
        advanceUntilIdle()
        val destination = viewModel.uiState.value.destination
        assertNotNull(destination)
        assertEquals("Candi Borobudur", destination?.name)
        assertEquals("Jawa Tengah", destination?.location)
        assertEquals("Budaya", destination?.category)
        assertEquals(4.8f, destination?.rating ?: 0f, 0.01f)
    }
}
