
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class RecentPerformance {

    @SerializedName("id")
    private String mId;
    @SerializedName("last_five_matches")
    private List<LastFiveMatch> mLastFiveMatches;

    public String getId() {
        return mId;
    }

    public void setId(String id) {
        mId = id;
    }

    public List<LastFiveMatch> getLastFiveMatches() {
        return mLastFiveMatches;
    }

    public void setLastFiveMatches(List<LastFiveMatch> lastFiveMatches) {
        mLastFiveMatches = lastFiveMatches;
    }

}
