
package com.nextzen.cricketbuzz.data.models.playerModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Team {

    @SerializedName("active")
    private Boolean mActive;
    @SerializedName("is_international")
    private Boolean mIsInternational;
    @SerializedName("team_id")
    private Long mTeamId;
    @SerializedName("team_name")
    private String mTeamName;

    public Boolean getActive() {
        return mActive;
    }

    public void setActive(Boolean active) {
        mActive = active;
    }

    public Boolean getIsInternational() {
        return mIsInternational;
    }

    public void setIsInternational(Boolean isInternational) {
        mIsInternational = isInternational;
    }

    public Long getTeamId() {
        return mTeamId;
    }

    public void setTeamId(Long teamId) {
        mTeamId = teamId;
    }

    public String getTeamName() {
        return mTeamName;
    }

    public void setTeamName(String teamName) {
        mTeamName = teamName;
    }

}
