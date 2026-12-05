package com.commit451.notifire.sample

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.util.Log
import android.view.View
import android.widget.TextView
import com.google.firebase.messaging.FirebaseMessaging

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textPayload = findViewById<TextView>(R.id.text_payload)
        val buttonPrint = findViewById<View>(R.id.button_print)
        buttonPrint.setOnClickListener {
            FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
                Log.d("notifire", "Token: ${task.result}")
            }
        }

        var string = ""
        val extras = intent.extras
        if (extras != null) {
            for (key in extras.keySet()) {
                string += "Key: $key Value: ${extras.getString(key)}\n"
            }
        }
        textPayload.text = string

    }
}
