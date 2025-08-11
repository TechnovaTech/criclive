
package com.nextzen.cricketbuzz.data.models.ranking.womenRanking;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Allrounder {

    @SerializedName("gender")
    private String mGender;
    @SerializedName("matchType")
    private String mMatchType;
    @SerializedName("rank")
    private List<Rank> mRank;

    public String getGender() {
        return mGender;
    }

    public void setGender(String gender) {
        mGender = gender;
    }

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
