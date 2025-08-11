
package com.nextzen.cricketbuzz.data.models.matchDetails.scorecard;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Zad {

    @SerializedName("runs")
    private String mRuns;
    @SerializedName("zadval")
    private String mZadval;

    public String getRuns() {
        return mRuns;
    }

    public void setRuns(String runs) {
        mRuns = runs;
    }

    public String getZadval() {
        return mZadval;
    }

    public void setZadval(String zadval) {
        mZadval = zadval;
    }

}
