package com.example.autocool

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    private lateinit var txtTemperature: TextView
    private lateinit var txtHumidity: TextView
    private lateinit var switchPower: Switch
    private lateinit var txtTargetTemp: TextView
    private lateinit var txtACStatus: TextView
    private lateinit var spinnerMode: Spinner
    private lateinit var spinnerFan: Spinner
    private lateinit var btnToggleAC: Button
    private lateinit var btnTempMinus: Button
    private lateinit var btnTempPlus: Button
    private lateinit var spinnerQuickFan: Spinner

    private var targetTemp = 24
    private var isACOn = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        txtTemperature = findViewById(R.id.txtTemperature)
        txtHumidity = findViewById(R.id.txtHumidity)
        switchPower = findViewById(R.id.switchPower)
        txtTargetTemp = findViewById(R.id.txtTargetTemp)
        txtACStatus = findViewById(R.id.txtACStatus)
        spinnerMode = findViewById(R.id.spinnerMode)
        spinnerFan = findViewById(R.id.spinnerFan)
        btnToggleAC = findViewById(R.id.btnToggleAC)
        btnTempMinus = findViewById(R.id.btnTempMinus)
        btnTempPlus = findViewById(R.id.btnTempPlus)
        spinnerQuickFan = findViewById(R.id.spinnerQuickFan)

        val modeAdapter = ArrayAdapter.createFromResource(
            this,
            R.array.mode_options,
            R.layout.spinner_item
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
        spinnerMode.adapter = modeAdapter

        val fanAdapter = ArrayAdapter.createFromResource(
            this,
            R.array.fan_speed_options,
            R.layout.spinner_item
        ).also { it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item) }
        spinnerFan.adapter = fanAdapter
        spinnerQuickFan.adapter = fanAdapter

        switchPower.setOnCheckedChangeListener { _, isChecked ->
            isACOn = isChecked
            updateACState(true)
        }

        btnToggleAC.setOnClickListener {
            isACOn = !isACOn
            switchPower.isChecked = isACOn
            updateACState(true)
        }

        btnTempMinus.setOnClickListener {
            if (targetTemp > 16) {
                targetTemp--
                updateTargetTemp()
            } else {
                Toast.makeText(this, "Minimum temp is 16℃", Toast.LENGTH_SHORT).show()
            }
        }

        btnTempPlus.setOnClickListener {
            if (targetTemp < 30) {
                targetTemp++
                updateTargetTemp()
            } else {
                Toast.makeText(this, "Maximum temp is 30℃", Toast.LENGTH_SHORT).show()
            }
        }

        spinnerMode.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val mode = parent.getItemAtPosition(position).toString()
                Toast.makeText(this@DashboardActivity, "Mode: $mode", Toast.LENGTH_SHORT).show()
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        spinnerFan.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val fan = parent.getItemAtPosition(position).toString()
                Toast.makeText(this@DashboardActivity, "Fan speed: $fan", Toast.LENGTH_SHORT).show()
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        spinnerQuickFan.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val fan = parent.getItemAtPosition(position).toString()
                Toast.makeText(this@DashboardActivity, "Quick Fan: $fan", Toast.LENGTH_SHORT).show()
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        updateTargetTemp()
        updateACState(false)
    }

    private fun updateTargetTemp() {
        txtTargetTemp.text = "Target Temperature: ${targetTemp}℃"
    }

    private fun updateACState(showToast: Boolean) {
        if (isACOn) {
            txtACStatus.text = "AC Status: ON"
            btnToggleAC.text = "Turn OFF"
            if (showToast) Toast.makeText(this, "AC turned ON", Toast.LENGTH_SHORT).show()
        } else {
            txtACStatus.text = "AC Status: OFF"
            btnToggleAC.text = "Turn ON"
            if (showToast) Toast.makeText(this, "AC turned OFF", Toast.LENGTH_SHORT).show()
        }
    }
}
