
package com.nextzen.cricketbuzz.data.models.scheduleModel;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class ScheduleModel {

    @SerializedName("matchType")
    private String mMatchType;
    @SerializedName("matches")
    private List<Match> mMatches;
    @SerializedName("seriesAvailable")
    private Boolean mSeriesAvailable;
    @SerializedName("seriesID")
    private String mSeriesID;
    @SerializedName("seriesName")
    private String mSeriesName;
    @SerializedName("type")
    private String mType;

    public String getMatchType() {
        return mMatchType;
    }

    public void setMatchType(String matchType) {
        mMatchType = matchType;
    }

    public List<Match> getMatches() {
        return mMatches;
    }

    public void setMatches(List<Match> matches) {
        mMatches = matches;
    }

    public Boolean getSeriesAvailable() {
        return mSeriesAvailable;
    }

    public void setSeriesAvailable(Boolean seriesAvailable) {
        mSeriesAvailable = seriesAvailable;
    }

    public String getSeriesID() {
        return mSeriesID;
    }

    public void setSeriesID(String seriesID) {
        mSeriesID = seriesID;
    }

    public String getSeriesName() {
        return mSeriesName;
    }

    public void setSeriesName(String seriesName) {
        mSeriesName = seriesName;
    }

    public String getType() {
        return mType;
    }

    public void setType(String type) {
        mType = type;
    }

}
