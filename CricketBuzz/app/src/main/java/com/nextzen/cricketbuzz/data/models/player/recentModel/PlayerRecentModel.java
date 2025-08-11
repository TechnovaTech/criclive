
package com.nextzen.cricketbuzz.data.models.player.recentModel;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class PlayerRecentModel {

    @SerializedName("all")
    private List<Matches> mAll;
    @SerializedName("odi")
    private List<Matches> mOdi;
    @SerializedName("t20")
    private List<Matches> mT20;
    @SerializedName("t20Domestic")
    private List<Matches> mT20Domestic;
    @SerializedName("test")
    private List<Matches> mTest;

    public List<Matches> getAll() {
        return mAll;
    }

    public void setAll(List<Matches> all) {
        mAll = all;
    }

    public List<Matches> getOdi() {
        return mOdi;
    }

    public void setOdi(List<Matches> odi) {
        mOdi = odi;
    }

    public List<Matches> getT20() {
        return mT20;
    }

    public void setT20(List<Matches> t20) {
        mT20 = t20;
    }

    public List<Matches> getT20Domestic() {
        return mT20Domestic;
    }

    public void setT20Domestic(List<Matches> t20Domestic) {
        mT20Domestic = t20Domestic;
    }

    public List<Matches> getTest() {
        return mTest;
    }

    public void setTest(List<Matches> test) {
        mTest = test;
    }

}
