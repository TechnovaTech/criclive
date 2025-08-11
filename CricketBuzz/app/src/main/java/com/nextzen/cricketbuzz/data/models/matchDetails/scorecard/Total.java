
package com.nextzen.cricketbuzz.data.models.matchDetails.scorecard;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Total {

    @SerializedName("overs")
    private String mOvers;
    @SerializedName("runRate")
    private String mRunRate;
    @SerializedName("runsScored")
    private String mRunsScored;
    @SerializedName("wickets")
    private String mWickets;

    public String getOvers() {
        return mOvers;
    }

    public void setOvers(String overs) {
        mOvers = overs;
    }

    public String getRunRate() {
        return mRunRate;
    }

    public void setRunRate(String runRate) {
        mRunRate = runRate;
    }

    public String getRunsScored() {
        return mRunsScored;
    }

    public void setRunsScored(String runsScored) {
        mRunsScored = runsScored;
    }

    public String getWickets() {
        return mWickets;
    }

    public void setWickets(String wickets) {
        mWickets = wickets;
    }

}
