
package com.nextzen.cricketbuzz.data.models.seriesModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class SeriesModel {

    @SerializedName("league")
    private String mLeague;
    @SerializedName("matchLevel")
    private String mMatchLevel;
    @SerializedName("Odicount")
    private Integer mOdicount;
    @SerializedName("seriesEndDate")
    private String mSeriesEndDate;
    @SerializedName("seriesSearchNameForES")
    private String mSeriesSearchNameForES;
    @SerializedName("seriesStartDate")
    private String mSeriesStartDate;
    @SerializedName("T20count")
    private Integer mT20count;
    @SerializedName("Testcount")
    private Integer mTestcount;
    @SerializedName("tourID")
    private String mTourID;
    @SerializedName("tourName")
    private String mTourName;
    @SerializedName("seriesStatus")
    private String mSeriesStatus;

    public String getLeague() {
        return mLeague;
    }

    public void setLeague(String league) {
        mLeague = league;
    }

    public String getMatchLevel() {
        return mMatchLevel;
    }

    public void setMatchLevel(String matchLevel) {
        mMatchLevel = matchLevel;
    }

    public Integer getOdicount() {
        return mOdicount;
    }

    public void setOdicount(Integer odicount) {
        mOdicount = odicount;
    }

    public String getSeriesEndDate() {
        return mSeriesEndDate;
    }

    public void setSeriesEndDate(String seriesEndDate) {
        mSeriesEndDate = seriesEndDate;
    }

    public String getSeriesSearchNameForES() {
        return mSeriesSearchNameForES;
    }

    public void setSeriesSearchNameForES(String seriesSearchNameForES) {
        mSeriesSearchNameForES = seriesSearchNameForES;
    }

    public String getSeriesStartDate() {
        return mSeriesStartDate;
    }

    public void setSeriesStartDate(String seriesStartDate) {
        mSeriesStartDate = seriesStartDate;
    }

    public Integer getT20count() {
        return mT20count;
    }

    public void setT20count(Integer t20count) {
        mT20count = t20count;
    }

    public Integer getTestcount() {
        return mTestcount;
    }

    public void setTestcount(Integer testcount) {
        mTestcount = testcount;
    }

    public String getTourID() {
        return mTourID;
    }

    public void setTourID(String tourID) {
        mTourID = tourID;
    }

    public String getTourName() {
        return mTourName;
    }

    public void setTourName(String tourName) {
        mTourName = tourName;
    }

    public String getSeriesStatus() {
        return mSeriesStatus;
    }

    public void setSeriesStatus(String mSeriesStatus) {
        this.mSeriesStatus = mSeriesStatus;
    }
}
