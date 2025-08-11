
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class SpinnerStats {

    @SerializedName("economy")
    private String mEconomy;
    @SerializedName("overs")
    private String mOvers;
    @SerializedName("runs")
    private String mRuns;
    @SerializedName("wickets")
    private String mWickets;
    @SerializedName("wickets_percentage")
    private String mWicketsPercentage;

    public String getEconomy() {
        return mEconomy;
    }

    public void setEconomy(String economy) {
        mEconomy = economy;
    }

    public String getOvers() {
        return mOvers;
    }

    public void setOvers(String overs) {
        mOvers = overs;
    }

    public String getRuns() {
        return mRuns;
    }

    public void setRuns(String runs) {
        mRuns = runs;
    }

    public String getWickets() {
        return mWickets;
    }

    public void setWickets(String wickets) {
        mWickets = wickets;
    }

    public String getWicketsPercentage() {
        return mWicketsPercentage;
    }

    public void setWicketsPercentage(String wicketsPercentage) {
        mWicketsPercentage = wicketsPercentage;
    }

}
