package com.bitcode.a05_02_2026_fragments_revisedversion

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var fragmentFirst: FragmentFirst
    private lateinit var fragmentSecond: FragmentSecond

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        fragmentFirst = supportFragmentManager.findFragmentById(R.id.fragmentFirst) as FragmentFirst
        fragmentSecond =
            supportFragmentManager.findFragmentById(R.id.fragmentSecond) as FragmentSecond
    }

    fun setDataToFragmentFirst(text: String) {
        fragmentFirst.view?.findViewById<TextView>(R.id.txtCity)?.text = text
    }

    fun setDataToFragmentSecond(text: String) {
        fragmentSecond.view?.findViewById<TextView>(R.id.txtName)?.text = text
    }
}