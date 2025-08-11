
package com.nextzen.cricketbuzz.data.models.matchDetails.liveModel;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class MiniScoreCard {

    @SerializedName("batting")
    private List<Batting> mBatting;
    @SerializedName("bowling")
    private List<Bowling> mBowling;
    @SerializedName("data")
    private List<Datum> mData;
    @SerializedName("isDisplayDugout")
    private Boolean mIsDisplayDugout;
    @SerializedName("liveScoreUrl")
    private String mLiveScoreUrl;
    @SerializedName("oversRemaining")
    private String mOversRemaining;
    @SerializedName("partnership")
    private String mPartnership;
    @SerializedName("rRunRate")
    private String mRRunRate;
    @SerializedName("reviewDetails")
    private List<ReviewDetail> mReviewDetails;
    @SerializedName("runRate")
    private String mRunRate;

    public List<Batting> getBatting() {
        return mBatting;
    }

    public void setBatting(List<Batting> batting) {
        mBatting = batting;
    }

    public List<Bowling> getBowling() {
        return mBowling;
    }

    public void setBowling(List<Bowling> bowling) {
        mBowling = bowling;
    }

    public List<Datum> getData() {
        return mData;
    }

    public void setData(List<Datum> data) {
        mData = data;
    }

    public Boolean getIsDisplayDugout() {
        return mIsDisplayDugout;
    }

    public void setIsDisplayDugout(Boolean isDisplayDugout) {
        mIsDisplayDugout = isDisplayDugout;
    }

    public String getLiveScoreUrl() {
        return mLiveScoreUrl;
    }

    public void setLiveScoreUrl(String liveScoreUrl) {
        mLiveScoreUrl = liveScoreUrl;
    }

    public String getOversRemaining() {
        return mOversRemaining;
    }

    public void setOversRemaining(String oversRemaining) {
        mOversRemaining = oversRemaining;
    }

    public String getPartnership() {
        return mPartnership;
    }

    public void setPartnership(String partnership) {
        mPartnership = partnership;
    }

    public String getRRunRate() {
        return mRRunRate;
    }

    public void setRRunRate(String rRunRate) {
        mRRunRate = rRunRate;
    }

    public List<ReviewDetail> getReviewDetails() {
        return mReviewDetails;
    }

    public void setReviewDetails(List<ReviewDetail> reviewDetails) {
        mReviewDetails = reviewDetails;
    }

    public String getRunRate() {
        return mRunRate;
    }

    public void setRunRate(String runRate) {
        mRunRate = runRate;
    }

}
