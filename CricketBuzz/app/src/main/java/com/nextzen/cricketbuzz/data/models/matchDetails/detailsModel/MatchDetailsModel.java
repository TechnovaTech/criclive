
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class MatchDetailsModel {

    @SerializedName("awayPlayingXI")
    private List<PlayingXI> mAwayPlayingXI;
    @SerializedName("awayTeamID")
    private String mAwayTeamID;
    @SerializedName("awayTeamName")
    private String mAwayTeamName;
    @SerializedName("awayTeamShortName")
    private String mAwayTeamShortName;
    @SerializedName("date")
    private String mDate;
    @SerializedName("head2head")
    private List<Head2head> mHead2head;
    @SerializedName("homePlayingXI")
    private List<PlayingXI> mHomePlayingXI;
    @SerializedName("homeTeamID")
    private String mHomeTeamID;
    @SerializedName("homeTeamName")
    private String mHomeTeamName;
    @SerializedName("homeTeamShortName")
    private String mHomeTeamShortName;
    @SerializedName("matchOrder")
    private String mMatchOrder;
    @SerializedName("matchReferee")
    private String mMatchReferee;
    @SerializedName("overallAgainst")
    private List<OverallAgainst> mOverallAgainst;
    @SerializedName("recentPerformance")
    private List<RecentPerformance> mRecentPerformance;
    @SerializedName("seriesID")
    private String mSeriesID;
    @SerializedName("seriesName")
    private String mSeriesName;
    @SerializedName("thirdUmpire")
    private String mThirdUmpire;
    @SerializedName("toss")
    private String mToss;
    @SerializedName("type")
    private String mType;
    @SerializedName("umpires")
    private String mUmpires;
    @SerializedName("venue")
    private String mVenue;
    @SerializedName("venueID")
    private String mVenueID;
    @SerializedName("weatherConditions")
    private WeatherConditions mWeatherConditions;
    @SerializedName("teamHub")
    private TeamRecordModel mTeamHub;
    @SerializedName("venueDetails")
    private VenueDetails mVenueDetails;

    public WeatherConditions getWeatherConditions() {
        return mWeatherConditions;
    }
    public void setWeatherConditions(WeatherConditions mWeatherConditions) {
        this.mWeatherConditions = mWeatherConditions;
    }

    public TeamRecordModel getTeamHub() {
        return mTeamHub;
    }

    public void setTeamHub(TeamRecordModel mTeamHub) {
        this.mTeamHub = mTeamHub;
    }

    public List<PlayingXI> getAwayPlayingXI() {
        return mAwayPlayingXI;
    }

    public void setAwayPlayingXI(List<PlayingXI> awayPlayingXI) {
        mAwayPlayingXI = awayPlayingXI;
    }

    public String getAwayTeamID() {
        return mAwayTeamID;
    }

    public void setAwayTeamID(String awayTeamID) {
        mAwayTeamID = awayTeamID;
    }

    public String getAwayTeamName() {
        return mAwayTeamName;
    }

    public void setAwayTeamName(String awayTeamName) {
        mAwayTeamName = awayTeamName;
    }

    public String getAwayTeamShortName() {
        return mAwayTeamShortName;
    }

    public void setAwayTeamShortName(String awayTeamShortName) {
        mAwayTeamShortName = awayTeamShortName;
    }

    public String getDate() {
        return mDate;
    }

    public void setDate(String date) {
        mDate = date;
    }

    public List<Head2head> getHead2head() {
        return mHead2head;
    }

    public void setHead2head(List<Head2head> head2head) {
        mHead2head = head2head;
    }

    public List<PlayingXI> getHomePlayingXI() {
        return mHomePlayingXI;
    }

    public void setHomePlayingXI(List<PlayingXI> homePlayingXI) {
        mHomePlayingXI = homePlayingXI;
    }

    public String getHomeTeamID() {
        return mHomeTeamID;
    }

    public void setHomeTeamID(String homeTeamID) {
        mHomeTeamID = homeTeamID;
    }

    public String getHomeTeamName() {
        return mHomeTeamName;
    }

    public void setHomeTeamName(String homeTeamName) {
        mHomeTeamName = homeTeamName;
    }

    public String getHomeTeamShortName() {
        return mHomeTeamShortName;
    }

    public void setHomeTeamShortName(String homeTeamShortName) {
        mHomeTeamShortName = homeTeamShortName;
    }

    public String getMatchOrder() {
        return mMatchOrder;
    }

    public void setMatchOrder(String matchOrder) {
        mMatchOrder = matchOrder;
    }

    public String getMatchReferee() {
        return mMatchReferee;
    }

    public void setMatchReferee(String matchReferee) {
        mMatchReferee = matchReferee;
    }

    public List<OverallAgainst> getOverallAgainst() {
        return mOverallAgainst;
    }

    public void setOverallAgainst(List<OverallAgainst> overallAgainst) {
        mOverallAgainst = overallAgainst;
    }

    public List<RecentPerformance> getRecentPerformance() {
        return mRecentPerformance;
    }

    public void setRecentPerformance(List<RecentPerformance> recentPerformance) {
        mRecentPerformance = recentPerformance;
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

    public String getThirdUmpire() {
        return mThirdUmpire;
    }

    public void setThirdUmpire(String thirdUmpire) {
        mThirdUmpire = thirdUmpire;
    }

    public String getToss() {
        return mToss;
    }

    public void setToss(String toss) {
        mToss = toss;
    }

    public String getType() {
        return mType;
    }

    public void setType(String type) {
        mType = type;
    }

    public String getUmpires() {
        return mUmpires;
    }

    public void setUmpires(String umpires) {
        mUmpires = umpires;
    }

    public String getVenue() {
        return mVenue;
    }

    public void setVenue(String venue) {
        mVenue = venue;
    }

    public String getVenueID() {
        return mVenueID;
    }

    public void setVenueID(String venueID) {
        mVenueID = venueID;
    }

    public VenueDetails getVenueDetails() {
        return mVenueDetails;
    }

    public void setVenueDetails(VenueDetails mVenueDetails) {
        this.mVenueDetails = mVenueDetails;
    }
}
