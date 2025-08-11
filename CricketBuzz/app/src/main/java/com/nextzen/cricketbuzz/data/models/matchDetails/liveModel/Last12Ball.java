
package com.nextzen.cricketbuzz.data.models.matchDetails.liveModel;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Last12Ball {

    @SerializedName("over")
    private List<Over> mOver;
    @SerializedName("overNumber")
    private String mOverNumber;

    public List<Over> getOver() {
        return mOver;
    }

    public void setOver(List<Over> over) {
        mOver = over;
    }

    public String getOverNumber() {
        return mOverNumber;
    }

    public void setOverNumber(String overNumber) {
        mOverNumber = overNumber;
    }

}
