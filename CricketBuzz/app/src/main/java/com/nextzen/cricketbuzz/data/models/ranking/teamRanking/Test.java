
package com.nextzen.cricketbuzz.data.models.ranking.teamRanking;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class Test {

    @SerializedName("men")
    private Men mMen;
    @SerializedName("women")
    private Women mWomen;

    public Men getMen() {
        return mMen;
    }

    public void setMen(Men men) {
        mMen = men;
    }

    public Women getWomen() {
        return mWomen;
    }

    public void setWomen(Women women) {
        mWomen = women;
    }

}
