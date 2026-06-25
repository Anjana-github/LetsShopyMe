package com.example.letsshopyme

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.FragmentContainerView
import androidx.navigation.fragment.NavHostFragment
import dagger.hilt.android.AndroidEntryPoint

/**
 * STEP 1: This is the ONLY Activity in the entire app ("Single
 * Activity, Multiple Fragments" architecture). @AndroidEntryPoint
 * makes this Activity (and everything launched from it) eligible
 * for Hilt dependency injection.
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 2: A single full-screen container that NavHostFragment
        // will use to swap Home / Detail / Cart Fragments in and out.
        val container = FragmentContainerView(this).apply {
            id = NAV_HOST_CONTAINER_ID
        }
        setContentView(container)

        // STEP 3: Only set up the NavHostFragment once, on first
        // creation — otherwise rotation would duplicate the nav graph.
        if (savedInstanceState == null) {
            val navHostFragment = NavHostFragment.create(R.navigation.nav_graph)
            supportFragmentManager.beginTransaction()
                .replace(NAV_HOST_CONTAINER_ID, navHostFragment)
                .setPrimaryNavigationFragment(navHostFragment)
                .commitNow()
        }
    }

    companion object {
        private const val NAV_HOST_CONTAINER_ID = 2001
    }
}
