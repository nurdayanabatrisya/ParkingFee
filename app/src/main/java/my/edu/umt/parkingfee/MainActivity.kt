package my.edu.umt.parkingfee

import android.os.Bundle
import android.util.Log
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import my.edu.umt.parkingfee.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // TODO 1
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        // TODO 9
        Log.d("LC_Main", "onCreate")
        showCount()
        binding.btnCalculate.setOnClickListener { onCalculate() }
    }

    private fun onCalculate() {
        // TODO 2
        val plateInput = binding.editPlate.text.toString().trim()
        if (plateInput.isEmpty()) {
            binding.textError.text = "Please enter plate number."
            return
        }

        // TODO 3
        val hours = binding.editHours.text.toString().toIntOrNull()
        if (hours == null || hours !in 1..24) {
            binding.textError.text = "Hours must be 1 to 24."
            return
        }

        // TODO 4


        // TODO 5
        viewModel.count++
        showCount()

        // TODO 6

    }

    private fun showCount() {
        // TODO 7
        binding.textCount.text = "Calculations today: ${viewModel.count}"
    }

    private fun calculateFee(hours: Int, isCar: Boolean): Double {
        // TODO 8

    }

    // TODO 9
    override fun onStart() {
        super.onStart()
        Log.d("LC_Main", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LC_Main", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LC_Main", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LC_Main", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LC_Main", "onDestroy")
    }
}