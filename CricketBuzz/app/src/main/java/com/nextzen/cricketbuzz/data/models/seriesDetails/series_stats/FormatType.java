
package com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class FormatType {

    @SerializedName("Batting")
    private Batting mBatting;
    @SerializedName("Bowling")
    private Bowling mBowling;
    @SerializedName("fielding")
    private Fielding mFielding;
    @SerializedName("topGuns")
    private TopGuns mTopGuns;

    public Batting getBatting() {
        return mBatting;
    }

    public void setBatting(Batting batting) {
        mBatting = batting;
    }

    public Bowling getBowling() {
        return mBowling;
    }

    public void setBowling(Bowling bowling) {
        mBowling = bowling;
    }

    public Fielding getFielding() {
        return mFielding;
    }

    public void setFielding(Fielding fielding) {
        mFielding = fielding;
    }

    public TopGuns getTopGuns() {
        return mTopGuns;
    }

    public void setTopGuns(TopGuns topGuns) {
        mTopGuns = topGuns;
    }

}
