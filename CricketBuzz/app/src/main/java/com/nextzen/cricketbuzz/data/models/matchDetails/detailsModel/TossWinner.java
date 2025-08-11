
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class TossWinner {

    @SerializedName("bat_first")
    private BatFirst mBatFirst;
    @SerializedName("bowl_first")
    private BowlFirst mBowlFirst;

    public BatFirst getBatFirst() {
        return mBatFirst;
    }

    public void setBatFirst(BatFirst batFirst) {
        mBatFirst = batFirst;
    }

    public BowlFirst getBowlFirst() {
        return mBowlFirst;
    }

    public void setBowlFirst(BowlFirst bowlFirst) {
        mBowlFirst = bowlFirst;
    }

}
