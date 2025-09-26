package com.example.unitconverter

import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity


class ConverterActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_converter)

        setupUI()
    }

    private fun setupUI() {
        val textUnit = findViewById<TextView>( R.id.textUnit)
        val spinnerFrom = findViewById<Spinner>(R.id.spinnerFrom)
        val spinnerTo = findViewById<Spinner>(R.id.spinnerTo)
        val inputValue = findViewById<EditText>(R.id.inputValue)
        val btnConvert = findViewById<Button>(R.id.btnConvert)
        val textResult = findViewById<TextView>(R.id.textResult)

        val category = intent.getStringExtra("CATEGORY")

        val units = getUnitsForCategory(category)
        if (units.isEmpty()) {
            Toast.makeText(this, "Invalid category", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
        textUnit.text = category

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, units)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFrom.adapter = adapter
        spinnerTo.adapter = adapter

        btnConvert.setOnClickListener {
            val input = inputValue.text.toString()
            if (input.isEmpty()) {
                Toast.makeText(this, "Утгаа оруулна уу", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val value = input.toDouble()
            val fromUnit = spinnerFrom.selectedItem.toString()
            val toUnit = spinnerTo.selectedItem.toString()

            val result = convertValue(category, fromUnit, toUnit, value)

            textResult.text = "Үр дүн: $result"
        }
    }

    private fun getUnitsForCategory(category: String?): Array<String> {
        return when (category) {
            "Урт" -> resources.getStringArray(R.array.length_units)
            "Масс" -> resources.getStringArray(R.array.mass_units)
            "Хугацаа" -> resources.getStringArray(R.array.time_units)
            "Температур" -> resources.getStringArray(R.array.temperature_units)
            "Цахилгаан гүйдэл" -> resources.getStringArray(R.array.current_units)
            "Гэрлийн хүч" -> resources.getStringArray(R.array.luminous_units)
            "Бодисын хэмжээ" -> resources.getStringArray(R.array.substance_units)
            else -> emptyArray()
        }
    }

    private fun convertValue(category: String?, from: String, to: String, value: Double): Double {
        return when (category) {

            // ------------------ Урт ------------------
            "Урт" -> {
                val toMeter = when (from) {
                    "метр (m)" -> 1.0
                    "километр (km)" -> 1000.0
                    "сантиметр (cm)" -> 0.01
                    "миллиметр (mm)" -> 0.001
                    "микрометр (µm)" -> 1e-6
                    "нанометр (nm)" -> 1e-9
                    "майл (mile)" -> 1609.34
                    "ярд (yard)" -> 0.9144
                    "фут (ft)" -> 0.3048
                    "инч (inch)" -> 0.0254
                    "гэрлийн жил (ly)" -> 9.461e15
                    else -> 1.0
                }
                val fromMeter = when (to) {
                    "метр (m)" -> 1.0
                    "километр (km)" -> 1 / 1000.0
                    "сантиметр (cm)" -> 100.0
                    "миллиметр (mm)" -> 1000.0
                    "микрометр (µm)" -> 1e6
                    "нанометр (nm)" -> 1e9
                    "майл (mile)" -> 1 / 1609.34
                    "ярд (yard)" -> 1 / 0.9144
                    "фут (ft)" -> 1 / 0.3048
                    "инч (inch)" -> 1 / 0.0254
                    "гэрлийн жил (ly)" -> 1 / 9.461e15
                    else -> 1.0
                }
                value * toMeter * fromMeter
            }

            // ------------------ Масс ------------------
            "Масс" -> {
                val toKg = when (from) {
                    "килограмм (kg)" -> 1.0
                    "грамм (g)" -> 0.001
                    "миллиграмм (mg)" -> 1e-6
                    "метр тон (t)" -> 1000.0
                    "лонг тон" -> 1016.05
                    "шорт тон" -> 907.185
                    "фунт (lb)" -> 0.453592
                    "унци (oz)" -> 0.0283495
                    "карат (ct)" -> 0.0002
                    "атом масс нэгж (amu)" -> 1.660539e-27
                    else -> 1.0
                }
                val fromKg = when (to) {
                    "килограмм (kg)" -> 1.0
                    "грамм (g)" -> 1000.0
                    "миллиграмм (mg)" -> 1e6
                    "метр тон (t)" -> 0.001
                    "лонг тон" -> 1 / 1016.05
                    "шорт тон" -> 1 / 907.185
                    "фунт (lb)" -> 1 / 0.453592
                    "унци (oz)" -> 1 / 0.0283495
                    "карат (ct)" -> 5000.0
                    "атом масс нэгж (amu)" -> 1 / 1.660539e-27
                    else -> 1.0
                }
                value * toKg * fromKg
            }

            // ------------------ Хугацаа ------------------
            "Хугацаа" -> {
                val toSecond = when (from) {
                    "секунд (s)" -> 1.0
                    "миллисекунд (ms)" -> 1e-3
                    "микросекунд (µs)" -> 1e-6
                    "наносекунд (ns)" -> 1e-9
                    "пикосекунд (ps)" -> 1e-12
                    "минут (min)" -> 60.0
                    "цаг (h)" -> 3600.0
                    "өдөр" -> 86400.0
                    "долоо хоног" -> 604800.0
                    "сар" -> 2.628e6
                    "жил" -> 3.154e7
                    else -> 1.0
                }
                val fromSecond = when (to) {
                    "секунд (s)" -> 1.0
                    "миллисекунд (ms)" -> 1000.0
                    "микросекунд (µs)" -> 1e6
                    "наносекунд (ns)" -> 1e9
                    "пикосекунд (ps)" -> 1e12
                    "минут (min)" -> 1 / 60.0
                    "цаг (h)" -> 1 / 3600.0
                    "өдөр" -> 1 / 86400.0
                    "долоо хоног" -> 1 / 604800.0
                    "сар" -> 1 / 2.628e6
                    "жил" -> 1 / 3.154e7
                    else -> 1.0
                }
                value * toSecond * fromSecond
            }

            // ------------------ Температур ------------------
            "Температур" -> {
                val inCelsius = when (from) {
                    "Цельс (°C)" -> value
                    "Кельвин (K)" -> value - 273.15
                    "Фаренгейт (°F)" -> (value - 32) * 5 / 9
                    else -> value
                }
                when (to) {
                    "Цельс (°C)" -> inCelsius
                    "Кельвин (K)" -> inCelsius + 273.15
                    "Фаренгейт (°F)" -> inCelsius * 9 / 5 + 32
                    else -> inCelsius
                }
            }

            // ------------------ Цахилгаан гүйдэл ------------------
            "Цахилгаан гүйдэл" -> {
                val toAmp = when (from) {
                    "ампер (A)" -> 1.0
                    "миллиампер (mA)" -> 0.001
                    "микроампер (µA)" -> 1e-6
                    "килоампер (kA)" -> 1000.0
                    else -> 1.0
                }
                val fromAmp = when (to) {
                    "ампер (A)" -> 1.0
                    "миллиампер (mA)" -> 1000.0
                    "микроампер (µA)" -> 1e6
                    "килоампер (kA)" -> 0.001
                    else -> 1.0
                }
                value * toAmp * fromAmp
            }

            // ------------------ Гэрлийн хүч ------------------
            "Гэрлийн хүч" -> {
                val toCandela = when (from) {
                    "кандела (cd)" -> 1.0
                    "люмен (lm)" -> 1.0 // *Нэгжийн хувьд ялгаатай ойлголт, гэхдээ жишээнд шууд 1:1 гэж үзэв*
                    "люкс (lx)" -> 1.0 // *Үнэн зөв бол гадаргуугийн талбайтай хамаарна*
                    else -> 1.0
                }
                val fromCandela = when (to) {
                    "кандела (cd)" -> 1.0
                    "люмен (lm)" -> 1.0
                    "люкс (lx)" -> 1.0
                    else -> 1.0
                }
                value * toCandela * fromCandela
            }

            // ------------------ Бодисын хэмжээ ------------------
            "Бодисын хэмжээ" -> {
                val toMol = when (from) {
                    "моль (mol)" -> 1.0
                    "миллимоль (mmol)" -> 1e-3
                    "микромоль (µmol)" -> 1e-6
                    "атомын нэгж" -> 1.660539e-24 // ойролцоогоор
                    else -> 1.0
                }
                val fromMol = when (to) {
                    "моль (mol)" -> 1.0
                    "миллимоль (mmol)" -> 1000.0
                    "микромоль (µmol)" -> 1e6
                    "атомын нэгж" -> 1 / 1.660539e-24
                    else -> 1.0
                }
                value * toMol * fromMol
            }

            else -> value
        }
    }

}
