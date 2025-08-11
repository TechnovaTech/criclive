/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 9/9/24, 11:37 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 9/9/24, 11:37 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.fragments.home_more

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.res.ResourcesCompat
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.base.BaseBottomSheetDialogFragment
import com.nextzen.cricketbuzz.data.local.SharedHelper
import com.nextzen.cricketbuzz.databinding.DialogAppThemeSettingsBinding
import com.nextzen.cricketbuzz.ui.activity.ActivitySplash

class DialogAppThemeSettings: BaseBottomSheetDialogFragment<DialogAppThemeSettingsBinding>() {

    override fun getViewBinding(inflater: LayoutInflater?, container: ViewGroup?): DialogAppThemeSettingsBinding {
       return DialogAppThemeSettingsBinding.inflate(getLayoutInflater())
    }

    override fun initView(view: View?) {
        // Dark = 1, Light = 0
        if (SharedHelper.getNightMode(requireContext()) == 0) {
            binding.tickLight.setImageDrawable(ResourcesCompat.getDrawable(requireContext().resources, R.drawable.ic_tick, null))
            binding.tickDark.setImageDrawable(ResourcesCompat.getDrawable(requireContext().resources, R.drawable.ic_theme_unselected, null))
            binding.prototypeImage.setImageDrawable(ResourcesCompat.getDrawable(requireContext().resources, R.drawable.light_theme_prototype, null))
        } else if (SharedHelper.getNightMode(requireContext()) == 1) {
            binding.tickDark.setImageDrawable(ResourcesCompat.getDrawable(requireContext().resources, R.drawable.ic_tick, null))
            binding.tickLight.setImageDrawable(ResourcesCompat.getDrawable(requireContext().resources, R.drawable.ic_theme_unselected, null))
            binding.prototypeImage.setImageDrawable(ResourcesCompat.getDrawable(requireContext().resources, R.drawable.dark_theme_prototype, null))
        }


        binding.darkThemeClickArea.setOnClickListener {
            SharedHelper.setNightMode(requireContext(), 1)
            binding.tickDark.setImageDrawable(ResourcesCompat.getDrawable(requireContext().resources, R.drawable.ic_tick, null))
            binding.tickLight.setImageDrawable(ResourcesCompat.getDrawable(requireContext().resources, R.drawable.ic_theme_unselected, null))
            binding.prototypeImage.setImageDrawable(ResourcesCompat.getDrawable(requireContext().resources, R.drawable.dark_theme_prototype, null))
        }

        binding.lightThemeClickArea.setOnClickListener {
            SharedHelper.setNightMode(requireContext(), 0)
            binding.tickLight.setImageDrawable(ResourcesCompat.getDrawable(requireContext().resources, R.drawable.ic_tick, null))
            binding.tickDark.setImageDrawable(ResourcesCompat.getDrawable(requireContext().resources, R.drawable.ic_theme_unselected, null))
            binding.prototypeImage.setImageDrawable(ResourcesCompat.getDrawable(requireContext().resources, R.drawable.light_theme_prototype, null))

        }


        binding.chooseThemeButton.setOnClickListener {

            dismiss()
            requireActivity().startActivity(Intent(requireContext(), ActivitySplash::class.java))
            requireActivity().finish()
        }



    }

}