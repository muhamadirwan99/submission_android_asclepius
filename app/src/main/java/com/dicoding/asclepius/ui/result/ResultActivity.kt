package com.dicoding.asclepius.ui.result

import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.dicoding.asclepius.databinding.ActivityResultBinding
import java.text.NumberFormat

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val imageUri = intent.getStringExtra(EXTRA_IMAGE_URI)
        val resultLabel = intent.getStringExtra(EXTRA_RESULT_LABEL)
        val resultScore = intent.getFloatExtra(EXTRA_RESULT_SCORE, 0f)

        if (imageUri != null) {
            binding.resultImage.setImageURI(Uri.parse(imageUri))
        }
        binding.resultText.text = resultLabel
        binding.resultScore.text = NumberFormat.getPercentInstance().format(resultScore)
    }

    companion object {
        const val EXTRA_IMAGE_URI = "imageUri"
        const val EXTRA_RESULT_LABEL = "resultLabel"
        const val EXTRA_RESULT_SCORE = "resultScore"
    }
}
