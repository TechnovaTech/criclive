
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import com.google.gson.annotations.SerializedName;

import javax.annotation.Generated;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class BattingSecond {

    @SerializedName("awayData")
    private AwayData mAwayData;
    @SerializedName("homeData")
    private HomeData mHomeData;

    public AwayData getAwayData() {
        return mAwayData;
    }

    public void setAwayData(AwayData awayData) {
        mAwayData = awayData;
    }

    public HomeData getHomeData() {
        return mHomeData;
    }

    public void setHomeData(HomeData homeData) {
        mHomeData = homeData;
    }

}
