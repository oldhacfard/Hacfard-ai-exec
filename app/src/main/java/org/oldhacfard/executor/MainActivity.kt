package org.oldhacfard.executor

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.widget.*

class MainActivity : Activity() {
    private external fun runLuau(source: String): String
    companion object { init { System.loadLibrary("oldhacfard") } }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(12,12,12)
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(18,24,18,18); setBackgroundColor(Color.rgb(12,12,12)) }
        root.addView(TextView(this).apply { text = "OLDHACFARD AI EXECUTOR"; textSize = 21f; setTextColor(Color.WHITE) })
        root.addView(TextView(this).apply { text = "Luau Studio • C++20 • Made by oldhacfard"; setTextColor(Color.LTGRAY) })
        val editor = EditText(this).apply { setText("print(\"test\")"); setTextColor(Color.WHITE); textSize = 15f; minLines = 12; gravity = android.view.Gravity.TOP; typeface = android.graphics.Typeface.MONOSPACE; setBackgroundColor(Color.rgb(25,25,25)) }
        root.addView(editor, LinearLayout.LayoutParams(-1,0,1f))
        val run = Button(this).apply { text = "RUN LOCAL LUAU TEST" }
        val console = TextView(this).apply { text = "Console ready — local sandbox only"; setTextColor(Color.LTGRAY); typeface = android.graphics.Typeface.MONOSPACE }
        root.addView(run); root.addView(console)
        run.setOnClickListener { console.text = runLuau(editor.text.toString()) }
        setContentView(root)
    }
}
