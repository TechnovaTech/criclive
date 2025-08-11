
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class BowlFirst {

    @SerializedName("abandoned")
    private String mAbandoned;
    @SerializedName("bowl_first_percentage")
    private String mBowlFirstPercentage;
    @SerializedName("lost")
    private String mLost;
    @SerializedName("matches_played")
    private String mMatchesPlayed;
    @SerializedName("noresult")
    private String mNoresult;
    @SerializedName("tied")
    private String mTied;
    @SerializedName("win_percentage")
    private String mWinPercentage;
    @SerializedName("won")
    private String mWon;

    public String getAbandoned() {
        return mAbandoned;
    }

    public void setAbandoned(String abandoned) {
        mAbandoned = abandoned;
    }

    public String getBowlFirstPercentage() {
        return mBowlFirstPercentage;
    }

    public void setBowlFirstPercentage(String bowlFirstPercentage) {
        mBowlFirstPercentage = bowlFirstPercentage;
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

    public String getNoresult() {
        return mNoresult;
    }

    public void setNoresult(String noresult) {
        mNoresult = noresult;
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
