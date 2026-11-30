
package com.ankitos.family

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(28, 40, 28, 28)
        layout.setBackgroundColor(Color.rgb(12, 22, 40))

        val title = TextView(this)
        title.text = "ANKIT OS"
        title.textSize = 30f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Family Management System"
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER
        layout.addView(subtitle)

        val sections = listOf(
            "Family Members",
            "Daily Tasks",
            "Family Expenses",
            "Study Manager",
            "Family Calendar",
            "Private Notes"
        )

        for (item in sections) {
            val text = TextView(this)
            text.text = "   $item   →"
            text.textSize = 19f
            text.setTextColor(Color.WHITE)
            text.setPadding(16, 22, 16, 22)
            layout.addView(text)
        }

        setContentView(layout)
    }
}
