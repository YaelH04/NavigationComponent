package com.yael.navegacionfragmentosapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Encuentra el BottomNavigationView
        val bottomNavView = findViewById<BottomNavigationView>(R.id.bottom_nav_view)

        // Encuentra el NavHostFragment
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment

        // Obtiene el NavController desde el NavHostFragment
        val navController = navHostFragment.navController

        // Conecta el menú (BottomNavigationView) con el NavController
        bottomNavView.setupWithNavController(navController)
    }
}