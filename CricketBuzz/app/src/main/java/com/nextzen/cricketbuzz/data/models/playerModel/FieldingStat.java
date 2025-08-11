
package com.nextzen.cricketbuzz.data.models.playerModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class FieldingStat {

    @SerializedName("catches")
    private String mCatches;
    @SerializedName("format")
    private String mFormat;
    @SerializedName("runOuts")
    private String mRunOuts;
    @SerializedName("stupms")
    private String mStupms;

    public String getCatches() {
        return mCatches;
    }

    public void setCatches(String catches) {
        mCatches = catches;
    }

    public String getFormat() {
        return mFormat;
    }

    public void setFormat(String format) {
        mFormat = format;
    }

    public String getRunOuts() {
        return mRunOuts;
    }

    public void setRunOuts(String runOuts) {
        mRunOuts = runOuts;
    }

    public String getStupms() {
        return mStupms;
    }

    public void setStupms(String stupms) {
        mStupms = stupms;
    }

}
