package edu.cnm.deepdive.handsolitaire.app.controller

import android.os.Bundle
import androidx.preference.PreferenceFragmentCompat
import edu.cnm.deepdive.handsolitaire.R

class SettingsFragment : PreferenceFragmentCompat() {

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.preferences, rootKey)
    }

}
