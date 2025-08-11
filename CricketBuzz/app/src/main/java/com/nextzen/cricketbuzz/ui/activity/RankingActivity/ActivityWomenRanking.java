/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/13/24, 4:32 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/13/24, 4:32 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.activity.RankingActivity;

import android.annotation.SuppressLint;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.nextzen.cricketbuzz.R;
import com.nextzen.cricketbuzz.base.BaseActivity;
import com.nextzen.cricketbuzz.databinding.ActivityRankingBinding;
import com.nextzen.cricketbuzz.shared.Constants;
import com.nextzen.cricketbuzz.ui.fragments.ranking.women.WomenRankingFragment;
import com.nextzen.cricketbuzz.ui.fragments.ranking.women.WomenTeamRankingFragment;
import com.google.android.material.tabs.TabLayoutMediator;

public class ActivityWomenRanking extends BaseActivity<ActivityRankingBinding> {

    ViewPagerFragmentAdapter adapter;

    String[] titles = new String[]{"Team", "Batter", "Bowler", "All Rounder"};

    @Override
    public ActivityRankingBinding getViewBinding() {
        setDarkLightStatsBarItem();
        return ActivityRankingBinding.inflate(getLayoutInflater());
    }

    @SuppressLint("SetTextI18n")
    @Override
    public void initView() {
        binding.rankingsToolbar.sectionName.setText("Women's Ranking");
        binding.rankingsToolbar.sectionName.setTextColor(getResources().getColor(R.color.primary_text));
        binding.rankingsToolbar.sectionName.setVisibility(View.VISIBLE);
        binding.rankingsToolbar.backBtnMode.setVisibility(View.VISIBLE);

        adapter = new ViewPagerFragmentAdapter(this);
        binding.rankingsViewpager.setAdapter(adapter);
        binding.rankingsViewpager.setSaveEnabled(true);
        binding.rankingsViewpager.setCurrentItem(0);
        binding.rankingsViewpager.setOffscreenPageLimit(4);

        new TabLayoutMediator(binding.tabLayout, binding.rankingsViewpager, (tab, position) -> tab.setText(titles[position])).attach();
        binding.bannerAds.setPlacementId(Constants.HOME_BANNER_AD_ID);
        binding.rankingsToolbar.backBtnMode.setOnClickListener(view -> {
            getOnBackPressedDispatcher().onBackPressed();
            finish();
        });

    }


    private class ViewPagerFragmentAdapter extends FragmentStateAdapter {

        public ViewPagerFragmentAdapter(@NonNull FragmentActivity fragmentActivity) {
            super(fragmentActivity);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            switch (position) {
                case 0:
                    return new WomenTeamRankingFragment();
                case 1:
                    return new WomenRankingFragment(1);
                case 2:
                    return new WomenRankingFragment(2);
                case 3:
                    return new WomenRankingFragment(3);
            }
            return new WomenTeamRankingFragment();
        }

        @Override
        public int getItemCount() {
            return titles.length;
        }
    }
}
