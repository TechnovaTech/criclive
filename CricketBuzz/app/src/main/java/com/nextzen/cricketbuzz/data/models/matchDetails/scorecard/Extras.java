
package com.nextzen.cricketbuzz.data.models.matchDetails.scorecard;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Extras {

    @SerializedName("byes")
    private String mByes;
    @SerializedName("legByes")
    private String mLegByes;
    @SerializedName("noBalls")
    private String mNoBalls;
    @SerializedName("penalties")
    private String mPenalties;
    @SerializedName("totalExtras")
    private String mTotalExtras;
    @SerializedName("wides")
    private String mWides;

    public String getByes() {
        return mByes;
    }

    public void setByes(String byes) {
        mByes = byes;
    }

    public String getLegByes() {
        return mLegByes;
    }

    public void setLegByes(String legByes) {
        mLegByes = legByes;
    }

    public String getNoBalls() {
        return mNoBalls;
    }

    public void setNoBalls(String noBalls) {
        mNoBalls = noBalls;
    }

    public String getPenalties() {
        return mPenalties;
    }

    public void setPenalties(String penalties) {
        mPenalties = penalties;
    }

    public String getTotalExtras() {
        return mTotalExtras;
    }

    public void setTotalExtras(String totalExtras) {
        mTotalExtras = totalExtras;
    }

    public String getWides() {
        return mWides;
    }

    public void setWides(String wides) {
        mWides = wides;
    }

}
