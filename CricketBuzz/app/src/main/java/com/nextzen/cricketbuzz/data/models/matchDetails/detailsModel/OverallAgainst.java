
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class OverallAgainst {

    @SerializedName("id")
    private String mId;
    @SerializedName("lost")
    private String mLost;
    @SerializedName("matches_played")
    private String mMatchesPlayed;
    @SerializedName("name")
    private String mName;
    @SerializedName("noresult")
    private String mNoresult;
    @SerializedName("short_name")
    private String mShortName;
    @SerializedName("tied")
    private String mTied;
    @SerializedName("win_percentage")
    private String mWinPercentage;
    @SerializedName("won")
    private String mWon;

    public String getId() {
        return mId;
    }

    public void setId(String id) {
        mId = id;
    }

    public String getLost() {
        return mLost;
    }

    public void setLost(String lost) {
        mLost = lost;
    }

    public String getMatchesPlayed() {
        return mMatchesPlayed;
    }

    public void setMatchesPlayed(String matchesPlayed) {
        mMatchesPlayed = matchesPlayed;
    }

    public String getName() {
        return mName;
    }

    public void setName(String name) {
        mName = name;
    }

    public String getNoresult() {
        return mNoresult;
    }

    public void setNoresult(String noresult) {
        mNoresult = noresult;
    }

    public String getShortName() {
        return mShortName;
    }

    public void setShortName(String shortName) {
        mShortName = shortName;
    }

    public String getTied() {
        return mTied;
    }

    public void setTied(String tied) {
        mTied = tied;
    }

    public String getWinPercentage() {
        return mWinPercentage;
    }

    public void setWinPercentage(String winPercentage) {
        mWinPercentage = winPercentage;
    }

    public String getWon() {
        return mWon;
    }

    public void setWon(String won) {
        mWon = won;
    }

}
