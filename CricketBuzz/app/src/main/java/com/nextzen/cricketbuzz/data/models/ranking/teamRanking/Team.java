
package com.nextzen.cricketbuzz.data.models.ranking.teamRanking;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Team {

    @SerializedName("matchType")
    private String mMatchType;
    @SerializedName("rank")
    private List<Rank> mRank;

    public String getMatchType() {
        return mMatchType;
    }

    public void setMatchType(String matchType) {
        mMatchType = matchType;
    }

    public List<Rank> getRank() {
        return mRank;
    }

    public void setRank(List<Rank> rank) {
        mRank = rank;
    }

}
