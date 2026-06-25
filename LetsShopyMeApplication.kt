package com.example.letsshopyme

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * STEP 1: This is the Application class for the whole app.
 *
 * The @HiltAndroidApp annotation is what bootstraps Hilt's dependency
 * injection container for the entire app lifecycle. Every Activity,
 * Fragment, and ViewModel that wants injected dependencies (like our
 * Retrofit service or Repository) relies on this class existing and
 * being registered in AndroidManifest.xml (android:name=".LetsShopyMeApplication").
 *
 * We don't need to write any other code here — Hilt generates the
 * dependency graph behind the scenes based on our @Module classes.
 */
@HiltAndroidApp
class LetsShopyMeApplication : Application()
