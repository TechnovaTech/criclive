
package com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Fielding {

    @SerializedName("Most_Catches")
    private List<MostCatch> mMostCatches;
    @SerializedName("Most_Dismissals")
    private List<MostDismissal> mMostDismissals;
    @SerializedName("Most_Run_Outs")
    private List<MostRunOut> mMostRunOuts;

    public List<MostCatch> getMostCatches() {
        return mMostCatches;
    }

    public void setMostCatches(List<MostCatch> mostCatches) {
        mMostCatches = mostCatches;
    }

    public List<MostDismissal> getMostDismissals() {
        return mMostDismissals;
    }

    public void setMostDismissals(List<MostDismissal> mostDismissals) {
        mMostDismissals = mostDismissals;
    }

    public List<MostRunOut> getMostRunOuts() {
        return mMostRunOuts;
    }

    public void setMostRunOuts(List<MostRunOut> mostRunOuts) {
        mMostRunOuts = mostRunOuts;
    }

}
