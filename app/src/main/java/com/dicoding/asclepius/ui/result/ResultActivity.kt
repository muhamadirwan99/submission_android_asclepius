package com.dicoding.asclepius.ui.result

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.dicoding.asclepius.R
import com.dicoding.asclepius.databinding.ActivityResultBinding
import com.dicoding.asclepius.ui.ViewModelFactory
import java.text.NumberFormat

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding
    private val viewModel: ResultViewModel by viewModels {
        ViewModelFactory.getInstance(this)
    }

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
        val historyId = intent.getIntExtra(EXTRA_HISTORY_ID, -1)

        if (imageUri != null) {
            binding.resultImage.setImageURI(imageUri.toUri())
        }

        binding.resultText.text = resultLabel
        binding.resultScore.text = NumberFormat.getPercentInstance().format(resultScore)

        binding.topToolbar.apply {
            setNavigationOnClickListener { finish() }
            if (historyId != -1) {
                inflateMenu(R.menu.result_menu)
                setOnMenuItemClickListener { menuItem ->
                    when (menuItem.itemId) {
                        R.id.action_delete -> {
                            viewModel.deleteHistoryById(historyId)
                            Toast.makeText(this@ResultActivity, "Successfully deleted history", Toast.LENGTH_SHORT).show()
                            finish()
                            true
                        }
                        else -> false
                    }
                }
            }
        }
    }

    companion object {
        const val EXTRA_IMAGE_URI = "imageUri"
        const val EXTRA_RESULT_LABEL = "resultLabel"
        const val EXTRA_RESULT_SCORE = "resultScore"
        const val EXTRA_HISTORY_ID = "historyId"
    }
}
