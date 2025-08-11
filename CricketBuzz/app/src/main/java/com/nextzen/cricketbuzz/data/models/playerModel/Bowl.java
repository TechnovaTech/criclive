
package com.nextzen.cricketbuzz.data.models.playerModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Bowl {

    @SerializedName("odiRank")
    private String mOdiRank;
    @SerializedName("t20Rank")
    private String mT20Rank;
    @SerializedName("testRank")
    private String mTestRank;

    public String getOdiRank() {
        return mOdiRank;
    }

    public void setOdiRank(String odiRank) {
        mOdiRank = odiRank;
    }

    public String getT20Rank() {
        return mT20Rank;
    }

    public void setT20Rank(String t20Rank) {
        mT20Rank = t20Rank;
    }

    public String getTestRank() {
        return mTestRank;
    }

    public void setTestRank(String testRank) {
        mTestRank = testRank;
    }

}
