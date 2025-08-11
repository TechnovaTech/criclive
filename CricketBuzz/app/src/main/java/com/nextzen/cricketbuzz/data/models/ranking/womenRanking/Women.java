
package com.nextzen.cricketbuzz.data.models.ranking.womenRanking;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Women {

    @SerializedName("allrounder")
    private Allrounder mAllrounder;
    @SerializedName("bat")
    private Bat mBat;
    @SerializedName("bowl")
    private Bowl mBowl;

    public Allrounder getAllrounder() {
        return mAllrounder;
    }

    public void setAllrounder(Allrounder allrounder) {
        mAllrounder = allrounder;
    }

    public Bat getBat() {
        return mBat;
    }

    public void setBat(Bat bat) {
        mBat = bat;
    }

    public Bowl getBowl() {
        return mBowl;
    }

    public void setBowl(Bowl bowl) {
        mBowl = bowl;
    }

}
