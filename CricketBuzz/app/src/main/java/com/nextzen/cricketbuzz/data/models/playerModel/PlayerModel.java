
package com.nextzen.cricketbuzz.data.models.playerModel;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class PlayerModel {

    @SerializedName("actionShotImage")
    private String mActionShotImage;
    @SerializedName("battingStats")
    private List<BattingStat> mBattingStats;
    @SerializedName("battingStyle")
    private String mBattingStyle;
    @SerializedName("birthPlace")
    private String mBirthPlace;
    @SerializedName("bowlingStats")
    private List<BowlingStat> mBowlingStats;
    @SerializedName("bowlingStyle")
    private String mBowlingStyle;
    @SerializedName("description")
    private String mDescription;
    @SerializedName("dob")
    private String mDob;
    @SerializedName("fieldingStats")
    private List<FieldingStat> mFieldingStats;
    @SerializedName("fullName")
    private String mFullName;
    @SerializedName("headShotImage")
    private String mHeadShotImage;
    @SerializedName("intlTeam")
    private String mIntlTeam;
    @SerializedName("name")
    private String mName;
    @SerializedName("nationality")
    private String mNationality;
    @SerializedName("nationalityId")
    private Long mNationalityId;
    @SerializedName("playerID")
    private String mPlayerID;
    @SerializedName("playerIPLBid")
    private Object mPlayerIPLBid;
    @SerializedName("playerIPLTeam")
    private Object mPlayerIPLTeam;
    @SerializedName("rankings")
    private Rankings mRankings;
    @SerializedName("role")
    private String mRole;
    @SerializedName("teamID")
    private String mTeamID;
    @SerializedName("teams")
    private List<Team> mTeams;

    public String getActionShotImage() {
        return mActionShotImage;
    }

    public void setActionShotImage(String actionShotImage) {
        mActionShotImage = actionShotImage;
    }

    public List<BattingStat> getBattingStats() {
        return mBattingStats;
    }

    public void setBattingStats(List<BattingStat> battingStats) {
        mBattingStats = battingStats;
    }

    public String getBattingStyle() {
        return mBattingStyle;
    }

    public void setBattingStyle(String battingStyle) {
        mBattingStyle = battingStyle;
    }

    public String getBirthPlace() {
        return mBirthPlace;
    }

    public void setBirthPlace(String birthPlace) {
        mBirthPlace = birthPlace;
    }

    public List<BowlingStat> getBowlingStats() {
        return mBowlingStats;
    }

    public void setBowlingStats(List<BowlingStat> bowlingStats) {
        mBowlingStats = bowlingStats;
    }

    public String getBowlingStyle() {
        return mBowlingStyle;
    }

    public void setBowlingStyle(String bowlingStyle) {
        mBowlingStyle = bowlingStyle;
    }

    public String getDescription() {
        return mDescription;
    }

    public void setDescription(String description) {
        mDescription = description;
    }

    public String getDob() {
        return mDob;
    }

    public void setDob(String dob) {
        mDob = dob;
    }

    public List<FieldingStat> getFieldingStats() {
        return mFieldingStats;
    }

    public void setFieldingStats(List<FieldingStat> fieldingStats) {
        mFieldingStats = fieldingStats;
    }

    public String getFullName() {
        return mFullName;
    }

    public void setFullName(String fullName) {
        mFullName = fullName;
    }

    public String getHeadShotImage() {
        return mHeadShotImage;
    }

    public void setHeadShotImage(String headShotImage) {
        mHeadShotImage = headShotImage;
    }

    public String getIntlTeam() {
        return mIntlTeam;
    }

    public void setIntlTeam(String intlTeam) {
        mIntlTeam = intlTeam;
    }

    public String getName() {
        return mName;
    }

    public void setName(String name) {
        mName = name;
    }

    public String getNationality() {
        return mNationality;
    }

    public void setNationality(String nationality) {
        mNationality = nationality;
    }

    public Long getNationalityId() {
        return mNationalityId;
    }

    public void setNationalityId(Long nationalityId) {
        mNationalityId = nationalityId;
    }

    public String getPlayerID() {
        return mPlayerID;
    }

    public void setPlayerID(String playerID) {
        mPlayerID = playerID;
    }

    public Object getPlayerIPLBid() {
        return mPlayerIPLBid;
    }

    public void setPlayerIPLBid(Object playerIPLBid) {
        mPlayerIPLBid = playerIPLBid;
    }

    public Object getPlayerIPLTeam() {
        return mPlayerIPLTeam;
    }

    public void setPlayerIPLTeam(Object playerIPLTeam) {
        mPlayerIPLTeam = playerIPLTeam;
    }

    public Rankings getRankings() {
        return mRankings;
    }

    public void setRankings(Rankings rankings) {
        mRankings = rankings;
    }

    public String getRole() {
        return mRole;
    }

    public void setRole(String role) {
        mRole = role;
    }

    public String getTeamID() {
        return mTeamID;
    }

    public void setTeamID(String teamID) {
        mTeamID = teamID;
    }

    public List<Team> getTeams() {
        return mTeams;
    }

    public void setTeams(List<Team> teams) {
        mTeams = teams;
    }

}
