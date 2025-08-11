
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Overall {

    @SerializedName("average_first_innings_score")
    private String mAverageFirstInningsScore;
    @SerializedName("average_innings_score")
    private String mAverageInningsScore;
    @SerializedName("average_second_innings_score")
    private String mAverageSecondInningsScore;
    @SerializedName("bat_first")
    private BatFirst mBatFirst;
    @SerializedName("bowl_first")
    private BowlFirst mBowlFirst;
    @SerializedName("highest_score_at_venue")
    private String mHighestScoreAtVenue;
    @SerializedName("pacer_stats")
    private PacerStats mPacerStats;
    @SerializedName("pitch_bat_bowl_condition_desc")
    private String mPitchBatBowlConditionDesc;
    @SerializedName("pitch_bat_bowl_condition_id")
    private String mPitchBatBowlConditionId;
    @SerializedName("pitch_for_spin_pace")
    private String mPitchForSpinPace;
    @SerializedName("spinner_stats")
    private SpinnerStats mSpinnerStats;
    @SerializedName("team_stats")
    private List<Object> mTeamStats;
    @SerializedName("toss_winner")
    private TossWinner mTossWinner;

    public String getAverageFirstInningsScore() {
        return mAverageFirstInningsScore;
    }

    public void setAverageFirstInningsScore(String averageFirstInningsScore) {
        mAverageFirstInningsScore = averageFirstInningsScore;
    }

    public String getAverageInningsScore() {
        return mAverageInningsScore;
    }

    public void setAverageInningsScore(String averageInningsScore) {
        mAverageInningsScore = averageInningsScore;
    }

    public String getAverageSecondInningsScore() {
        return mAverageSecondInningsScore;
    }

    public void setAverageSecondInningsScore(String averageSecondInningsScore) {
        mAverageSecondInningsScore = averageSecondInningsScore;
    }

    public BatFirst getBatFirst() {
        return mBatFirst;
    }

    public void setBatFirst(BatFirst batFirst) {
        mBatFirst = batFirst;
    }

    public BowlFirst getBowlFirst() {
        return mBowlFirst;
    }

    public void setBowlFirst(BowlFirst bowlFirst) {
        mBowlFirst = bowlFirst;
    }

    public String getHighestScoreAtVenue() {
        return mHighestScoreAtVenue;
    }

    public void setHighestScoreAtVenue(String highestScoreAtVenue) {
        mHighestScoreAtVenue = highestScoreAtVenue;
    }

    public PacerStats getPacerStats() {
        return mPacerStats;
    }

    public void setPacerStats(PacerStats pacerStats) {
        mPacerStats = pacerStats;
    }

    public String getPitchBatBowlConditionDesc() {
        return mPitchBatBowlConditionDesc;
    }

    public void setPitchBatBowlConditionDesc(String pitchBatBowlConditionDesc) {
        mPitchBatBowlConditionDesc = pitchBatBowlConditionDesc;
    }

    public String getPitchBatBowlConditionId() {
        return mPitchBatBowlConditionId;
    }

    public void setPitchBatBowlConditionId(String pitchBatBowlConditionId) {
        mPitchBatBowlConditionId = pitchBatBowlConditionId;
    }

    public String getPitchForSpinPace() {
        return mPitchForSpinPace;
    }

    public void setPitchForSpinPace(String pitchForSpinPace) {
        mPitchForSpinPace = pitchForSpinPace;
    }

    public SpinnerStats getSpinnerStats() {
        return mSpinnerStats;
    }

    public void setSpinnerStats(SpinnerStats spinnerStats) {
        mSpinnerStats = spinnerStats;
    }

    public List<Object> getTeamStats() {
        return mTeamStats;
    }

    public void setTeamStats(List<Object> teamStats) {
        mTeamStats = teamStats;
    }

    public TossWinner getTossWinner() {
        return mTossWinner;
    }

    public void setTossWinner(TossWinner tossWinner) {
        mTossWinner = tossWinner;
    }

}
