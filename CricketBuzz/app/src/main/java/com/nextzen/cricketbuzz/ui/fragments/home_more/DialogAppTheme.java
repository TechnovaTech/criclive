/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/7/24, 3:37 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/7/24, 3:36 PM
 *  *********************************************************************
 *//*


package com.nextzen.cricketbuzz.ui.fragments.home_more;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.nextzen.cricketbuzz.base.BaseBottomSheetDialogFragment;
import com.nextzen.cricketbuzz.data.local.SharedHelper;
import com.nextzen.cricketbuzz.databinding.DialogAppThemeSettingsBinding;
import com.nextzen.cricketbuzz.ui.activity.ActivitySplash;

public class DialogAppTheme extends BaseBottomSheetDialogFragment<DialogAppThemeSettingsBinding> {


    @Override
    public DialogAppThemeSettingsBinding getViewBinding(LayoutInflater inflater, ViewGroup container) {
        return DialogAppThemeSettingsBinding.inflate(getLayoutInflater());
    }

    @Override
    public void initView(View view) {

        if (SharedHelper.getNightMode(requireContext()) == 1) {
            binding.lightModeSwitch.setChecked(true);
        } else if (SharedHelper.getNightMode(requireContext()) == 2) {
            binding.darkModeSwitch.setChecked(true);
        } else if (SharedHelper.getNightMode(requireContext()) == 0) {
            binding.automaticModeSwitch.setChecked(true);

            binding.darkModeSwitch.setChecked(false);
            binding.darkModeSwitch.setEnabled(false);
            binding.darkMode.setClickable(false);
            binding.darkMode.setAlpha(0.5f);

            binding.lightModeSwitch.setChecked(false);
            binding.lightModeSwitch.setEnabled(false);
            binding.lightMode.setClickable(false);
            binding.lightMode.setAlpha(0.5f);
        }

        binding.automaticModeSwitch.setOnCheckedChangeListener((compoundButton, b) -> {
            if (b){
                binding.darkModeSwitch.setChecked(false);
                binding.darkModeSwitch.setEnabled(false);
                binding.darkMode.setClickable(false);
                binding.darkMode.setAlpha(0.5f);

                binding.lightModeSwitch.setChecked(false);
                binding.lightModeSwitch.setEnabled(false);
                binding.lightMode.setClickable(false);
                binding.lightMode.setAlpha(0.5f);
                binding.automaticModeSwitch.setChecked(true);
            } else {
                binding.darkModeSwitch.setChecked(false);
                binding.darkModeSwitch.setEnabled(true);
                binding.darkMode.setClickable(true);
                binding.darkMode.setAlpha(1f);

                binding.lightModeSwitch.setChecked(false);
                binding.lightModeSwitch.setEnabled(true);
                binding.lightMode.setClickable(true);
                binding.lightMode.setAlpha(1f);
                binding.automaticModeSwitch.setChecked(false);
            }
        });

        binding.lightModeSwitch.setOnCheckedChangeListener((compoundButton, b) -> {

            if (b){
                binding.lightModeSwitch.setChecked(true);
                binding.lightModeSwitch.setEnabled(true);
                binding.lightMode.setClickable(true);
                binding.lightMode.setAlpha(1f);
                binding.darkModeSwitch.setChecked(false);
                binding.automaticModeSwitch.setChecked(false);
            } else {
                binding.lightModeSwitch.setChecked(false);
            }

        });
        binding.darkModeSwitch.setOnCheckedChangeListener((compoundButton, b) -> {

            if (b){
                binding.darkModeSwitch.setChecked(true);
                binding.darkModeSwitch.setEnabled(true);
                binding.darkMode.setClickable(true);
                binding.darkMode.setAlpha(1f);
                binding.lightModeSwitch.setChecked(false);
                binding.automaticModeSwitch.setChecked(false);
            } else {
                binding.darkModeSwitch.setChecked(false);
            }
        });

        binding.chooseThemeButton.setOnClickListener(view1 -> {
            if (binding.lightModeSwitch.isChecked()){
                SharedHelper.setNightMode(requireContext(), 1);
            } else if (binding.darkModeSwitch.isChecked()) {
                SharedHelper.setNightMode(requireContext(), 2);
            } else if (binding.automaticModeSwitch.isChecked()) {
                SharedHelper.setNightMode(requireContext(), 0);
            }
            dismiss();
            requireActivity().startActivity(new Intent(requireContext(), ActivitySplash.class));
            requireActivity().finish();
        });


    }
}
*/
