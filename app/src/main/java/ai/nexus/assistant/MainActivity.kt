package ai.nexus.assistant

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var output: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = 0xFF080808.toInt(); window.navigationBarColor = 0xFF080808.toInt()
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(24, 38, 24, 24); setBackgroundColor(0xFF080808.toInt()) }
        root.addView(TextView(this).apply { text = "NEXUS AI"; textSize = 30f; gravity = Gravity.CENTER; setTextColor(-1) })
        root.addView(TextView(this).apply { text = "ТВОЙ ГОЛОСОВОЙ ПОМОЩНИК"; textSize = 11f; gravity = Gravity.CENTER; setTextColor(0xFFAAAAAA.toInt()); setPadding(0,8,0,28) })
        output = TextView(this).apply { text = "Привет! Нажми кнопку и произнеси команду.\n\nЭто стартовая версия: распознавание речи будет работать через сервис Android. Полноценный ИИ пока не подключён."; textSize = 16f; setTextColor(0xFFEAEAEA.toInt()); setPadding(18,20,18,20); setBackgroundColor(0xFF191919.toInt()) }
        root.addView(output, LinearLayout.LayoutParams(-1,0,1f))
        root.addView(Button(this).apply { text = "🎙  ГОВОРИТЬ"; setOnClickListener { listen() } }, LinearLayout.LayoutParams(-1,-2).apply { topMargin = 20 })
        root.addView(Button(this).apply { text = "НАСТРОЙКИ"; setOnClickListener { Toast.makeText(this@MainActivity, "Раздел настроек будет добавлен следующим этапом.", Toast.LENGTH_SHORT).show() } }, LinearLayout.LayoutParams(-1,-2).apply { topMargin = 10 })
        setContentView(root)
    }
    private fun listen() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply { putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM); putExtra(RecognizerIntent.EXTRA_LANGUAGE, "ru-RU"); putExtra(RecognizerIntent.EXTRA_PROMPT, "Скажите команду для NEXUS AI") }
        try { startActivityForResult(intent, 701) } catch (_: Exception) { Toast.makeText(this, "Сервис распознавания речи не найден.", Toast.LENGTH_LONG).show() }
    }
    @Deprecated("Android speech recognition activity result")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 701 && resultCode == RESULT_OK) { val phrase = data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)?.firstOrNull(); if (!phrase.isNullOrBlank()) output.text = "Ты сказал:\n$phrase\n\nРечь распознана. Подключение ИИ-ответов — следующий этап." }
    }
}
