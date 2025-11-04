package com.example.day01_activitylifecycle

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log

class MainActivity : AppCompatActivity() {
    private val  TAG = "LifeCycleDemo"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        Log.d(TAG, "onCreate called")
    }

    override fun onStart() {
        Log.d(TAG,"onStart called")
        super.onStart()
    }

    override fun onResume() {
        Log.d(TAG,"onResume called")
        super.onResume()
    }

    override fun onPause() {
        Log.d(TAG,"onPause called")
        super.onPause()
    }
    override fun onStop() {
        Log.d(TAG,"onStop called")
        super.onStop()
    }
    override fun onRestart() {
        Log.d(TAG,"onRestart called")
        super.onRestart()
    }

    override fun onDestroy() {
        Log.d(TAG,"onDestroy called")
        super.onDestroy()
    }
}