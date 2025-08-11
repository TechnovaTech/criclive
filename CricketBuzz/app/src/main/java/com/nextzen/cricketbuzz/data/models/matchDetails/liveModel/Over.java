
package com.nextzen.cricketbuzz.data.models.matchDetails.liveModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Over {

    @SerializedName("isBall")
    private String mIsBall;
    @SerializedName("isLastBall")
    private String mIsLastBall;
    @SerializedName("isWicket")
    private String mIsWicket;
    @SerializedName("overNumber")
    private String mOverNumber;
    @SerializedName("runs")
    private String mRuns;
    @SerializedName("type")
    private String mType;

    public String getIsBall() {
        return mIsBall;
    }

    public void setIsBall(String isBall) {
        mIsBall = isBall;
    }

    public String getIsLastBall() {
        return mIsLastBall;
    }

    public void setIsLastBall(String isLastBall) {
        mIsLastBall = isLastBall;
    }

    public String getIsWicket() {
        return mIsWicket;
    }

    public void setIsWicket(String isWicket) {
        mIsWicket = isWicket;
    }

    public String getOverNumber() {
        return mOverNumber;
    }

    public void setOverNumber(String overNumber) {
        mOverNumber = overNumber;
    }

    public String getRuns() {
        return mRuns;
    }

    public void setRuns(String runs) {
        mRuns = runs;
    }

    public String getType() {
        return mType;
    }

    public void setType(String type) {
        mType = type;
    }

}
