package com.example.kalavidara_balaga.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kalavidara_balaga.model.Troupe
import com.example.kalavidara_balaga.repository.TroupeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TroupeViewModel(private val repository: TroupeRepository = TroupeRepository()) : ViewModel() {
    private val _troupes = MutableStateFlow<List<Troupe>>(emptyList())
    val troupes: StateFlow<List<Troupe>> = _troupes.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadTroupes()
    }

    fun loadTroupes() {
        viewModelScope.launch {
            _isLoading.value = true
            _troupes.value = repository.getTroupes()
            _isLoading.value = false
        }
    }

    fun getFilteredTroupes(district: String, artType: String): List<Troupe> {
        return _troupes.value.filter {
            (district.isEmpty() || it.district.contains(district, ignoreCase = true)) &&
            (artType.isEmpty() || it.artForm.contains(artType, ignoreCase = true) || it.name.contains(artType, ignoreCase = true))
        }
    }

    fun registerTroupe(troupe: Troupe) {
        viewModelScope.launch {
            repository.addTroupe(troupe)
            loadTroupes() // Refresh list
        }
    }
}
