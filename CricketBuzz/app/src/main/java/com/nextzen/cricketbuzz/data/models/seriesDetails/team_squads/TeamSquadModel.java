
package com.nextzen.cricketbuzz.data.models.seriesDetails.team_squads;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class TeamSquadModel {

    @SerializedName("displayFormats")
    private List<String> mDisplayFormats;
    @SerializedName("isNewSeries")
    private Boolean mIsNewSeries;
    @SerializedName("squadData")
    private List<SquadDatum> mSquadData;

    public List<String> getDisplayFormats() {
        return mDisplayFormats;
    }

    public void setDisplayFormats(List<String> displayFormats) {
        mDisplayFormats = displayFormats;
    }

    public Boolean getIsNewSeries() {
        return mIsNewSeries;
    }

    public void setIsNewSeries(Boolean isNewSeries) {
        mIsNewSeries = isNewSeries;
    }

    public List<SquadDatum> getSquadData() {
        return mSquadData;
    }

    public void setSquadData(List<SquadDatum> squadData) {
        mSquadData = squadData;
    }

}
