
package com.ankitos.family

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private val navy = Color.rgb(12, 22, 40)
    private val card = Color.rgb(27, 42, 62)
    private val white = Color.WHITE
    private val muted = Color.LTGRAY

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scroll = ScrollView(this)
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(22, 35, 22, 30)
        layout.setBackgroundColor(navy)

        scroll.addView(layout)

        val title = TextView(this)
        title.text = "ANKIT OS"
        title.textSize = 30f
        title.setTextColor(white)
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "FAMILY MANAGEMENT SYSTEM"
        subtitle.textSize = 13f
        subtitle.setTextColor(muted)
        subtitle.gravity = Gravity.CENTER
        layout.addView(subtitle)

        addSpace(layout, 25)

        addHeading(layout, "Welcome, Admin")
        addText(layout, "Your family dashboard")

        addSpace(layout, 18)

        addCard(layout, "Family Members", "Manage family profiles")
        addCard(layout, "Daily Tasks", "View and manage daily work")
        addCard(layout, "Family Expenses", "Track household expenses")
        addCard(layout, "Study Manager", "Manage study goals")
        addCard(layout, "Family Calendar", "Important dates and events")
        addCard(layout, "Private Notes", "Save your personal notes")

        addSpace(layout, 25)
        addText(layout, "ANKIT OS  •  Family Edition")

        setContentView(scroll)
    }

    private fun addHeading(layout: LinearLayout, value: String) {
        val text = TextView(this)
        text.text = value
        text.textSize = 23f
        text.setTextColor(white)
        layout.addView(text)
    }

    private fun addText(layout: LinearLayout, value: String) {
        val text = TextView(this)
        text.text = value
        text.textSize = 14f
        text.setTextColor(muted)
        layout.addView(text)
    }

    private fun addCard(
        layout: LinearLayout,
        heading: String,
        detail: String
    ) {
        val box = LinearLayout(this)
        box.orientation = LinearLayout.VERTICAL
        box.setPadding(20, 18, 20, 18)
        box.setBackgroundColor(card)

        val title = TextView(this)
        title.text = heading
        title.textSize = 19f
        title.setTextColor(white)

        val description = TextView(this)
        description.text = detail
        description.textSize = 13f
        description.setTextColor(muted)

        box.addView(title)
        box.addView(description)

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 10, 0, 10)
        layout.addView(box, params)

        box.setOnClickListener {
            Toast.makeText(
                this,
                "$heading - Coming Soon",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun addSpace(layout: LinearLayout, height: Int) {
        val space = TextView(this)
        space.height = height
        layout.addView(space)
    }
}
