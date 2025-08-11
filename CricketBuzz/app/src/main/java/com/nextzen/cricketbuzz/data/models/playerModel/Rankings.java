
package com.nextzen.cricketbuzz.data.models.playerModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Rankings {

    @SerializedName("all")
    private All mAll;
    @SerializedName("bat")
    private Bat mBat;
    @SerializedName("bowl")
    private Bowl mBowl;

    public All getAll() {
        return mAll;
    }

    public void setAll(All all) {
        mAll = all;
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
