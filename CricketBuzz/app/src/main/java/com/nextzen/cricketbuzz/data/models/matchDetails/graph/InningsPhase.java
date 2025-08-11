
package com.nextzen.cricketbuzz.data.models.matchDetails.graph;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class InningsPhase {

    @SerializedName("data")
    private List<Datum> mData;
    @SerializedName("highestRunrate")
    private String mHighestRunrate;
    @SerializedName("innings")
    private String mInnings;
    @SerializedName("teamID")
    private String mTeamID;
    @SerializedName("teamShortName")
    private String mTeamShortName;
    @SerializedName("totalRuns")
    private String mTotalRuns;
    @SerializedName("totalWickets")
    private String mTotalWickets;
    @SerializedName("_id")
    private String m_id;

    public List<Datum> getData() {
        return mData;
    }

    public void setData(List<Datum> data) {
        mData = data;
    }

    public String getHighestRunrate() {
        return mHighestRunrate;
    }

    public void setHighestRunrate(String highestRunrate) {
        mHighestRunrate = highestRunrate;
    }

    public String getInnings() {
        return mInnings;
    }

    public void setInnings(String innings) {
        mInnings = innings;
    }

    public String getTeamID() {
        return mTeamID;
    }

    public void setTeamID(String teamID) {
        mTeamID = teamID;
    }

    public String getTeamShortName() {
        return mTeamShortName;
    }

    public void setTeamShortName(String teamShortName) {
        mTeamShortName = teamShortName;
    }

    public String getTotalRuns() {
        return mTotalRuns;
    }

    public void setTotalRuns(String totalRuns) {
        mTotalRuns = totalRuns;
    }

    public String getTotalWickets() {
        return mTotalWickets;
    }

    public void setTotalWickets(String totalWickets) {
        mTotalWickets = totalWickets;
    }

    public String get_id() {
        return m_id;
    }

    public void set_id(String _id) {
        m_id = _id;
    }

}
