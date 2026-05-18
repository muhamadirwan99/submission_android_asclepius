package com.dicoding.asclepius.ui.home

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.lifecycle.ViewModel
import com.dicoding.asclepius.data.NewsRepository
import com.dicoding.asclepius.ui.result.ResultActivity


class HomeViewModel() : ViewModel() {

    var currentImageUri: Uri? = null

    private fun analyzeImage() {
        // TODO: Menganalisa gambar yang berhasil ditampilkan.
    }

}
