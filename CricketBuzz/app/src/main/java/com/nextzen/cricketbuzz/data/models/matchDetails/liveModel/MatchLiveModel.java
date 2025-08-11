
package com.nextzen.cricketbuzz.data.models.matchDetails.liveModel;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class MatchLiveModel {

    @SerializedName("last12Balls")
    private List<Last12Ball> mLast12Balls;
    @SerializedName("miniScore")
    private MiniScoreCard mMiniScoreCard;

    public List<Last12Ball> getLast12Balls() {
        return mLast12Balls;
    }

    public void setLast12Balls(List<Last12Ball> last12Balls) {
        mLast12Balls = last12Balls;
    }

    public MiniScoreCard getMiniScoreCard() {
        return mMiniScoreCard;
    }

    public void setMiniScoreCard(MiniScoreCard miniScoreCard) {
        mMiniScoreCard = miniScoreCard;
    }

}
