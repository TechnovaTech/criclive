
package com.nextzen.cricketbuzz.data.models.matchDetails.graph;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class ScoreChart {

    @SerializedName("format")
    private String mFormat;
    @SerializedName("inningsPhase")
    private List<InningsPhase> mInningsPhase;

    public String getFormat() {
        return mFormat;
    }

    public void setFormat(String format) {
        mFormat = format;
    }

    public List<InningsPhase> getInningsPhase() {
        return mInningsPhase;
    }

    public void setInningsPhase(List<InningsPhase> inningsPhase) {
        mInningsPhase = inningsPhase;
    }

}
