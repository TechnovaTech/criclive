
package com.nextzen.cricketbuzz.data.models.ranking.womenRanking;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class WomenRankingModel {

    @SerializedName("ODI")
    private ODI mODI;
    @SerializedName("T20")
    private T20 mT20;
    @SerializedName("Test")
    private Test mTest;

    public ODI getODI() {
        return mODI;
    }

    public void setODI(ODI oDI) {
        mODI = oDI;
    }

    public T20 getT20() {
        return mT20;
    }

    public void setT20(T20 t20) {
        mT20 = t20;
    }

    public Test getTest() {
        return mTest;
    }

    public void setTest(Test test) {
        mTest = test;
    }

}
