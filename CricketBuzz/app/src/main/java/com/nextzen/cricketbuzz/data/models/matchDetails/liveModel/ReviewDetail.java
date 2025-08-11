
package com.nextzen.cricketbuzz.data.models.matchDetails.liveModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class ReviewDetail {

    @SerializedName("review")
    private String mReview;
    @SerializedName("teamName")
    private String mTeamName;

    public String getReview() {
        return mReview;
    }

    public void setReview(String review) {
        mReview = review;
    }

    public String getTeamName() {
        return mTeamName;
    }

    public void setTeamName(String teamName) {
        mTeamName = teamName;
    }

}
