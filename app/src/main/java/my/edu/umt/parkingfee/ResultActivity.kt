package my.edu.umt.parkingfee

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.parkingfee.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // TODO 11
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)
        // TODO 15
        Log.d("LC_Result", "onCreate")

        // TODO 12
        val plate = intent.getStringExtra("plate") ?: ""
        val vehicle = intent.getStringExtra("vehicle") ?: ""
        val hours = intent.getIntExtra("hours", 0)
        val fee = intent.getDoubleExtra("fee", 0.0)



        // TODO 13
        binding.btnNew.setOnClickListener { finish() }

        // TODO 14
        binding.btnShare.setOnClickListener {
            val message = "Plate $plate parked $hours hours, fee RM %.2f".format(fee)
            val send = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, message)
            }
            startActivity(Intent.createChooser(send, "Share parking fee"))
        }
    }

    // TODO 15
    override fun onStart() {
        super.onStart()
        Log.d("LC_Result", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LC_Result", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LC_Result", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LC_Result", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LC_Result", "onDestroy")
    }
}