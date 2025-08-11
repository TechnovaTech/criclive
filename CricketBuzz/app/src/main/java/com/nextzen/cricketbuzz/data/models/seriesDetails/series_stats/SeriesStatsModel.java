
package com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats;

import java.util.List;
import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class SeriesStatsModel {

    @SerializedName("formatArray")
    private List<String> mFormatArray;
    @SerializedName("odi")
    private FormatType mOdi;
    @SerializedName("t20")
    private FormatType mT20;
    @SerializedName("test")
    private FormatType mTest;
    @SerializedName("tourType")
    private String mTourType;

    public List<String> getFormatArray() {
        return mFormatArray;
    }

    public void setFormatArray(List<String> formatArray) {
        mFormatArray = formatArray;
    }

    public FormatType getOdi() {
        return mOdi;
    }

    public void setOdi(FormatType odi) {
        mOdi = odi;
    }

    public FormatType getT20() {
        return mT20;
    }

    public void setT20(FormatType t20) {
        mT20 = t20;
    }

    public FormatType getTest() {
        return mTest;
    }

    public void setTest(FormatType test) {
        mTest = test;
    }

    public String getTourType() {
        return mTourType;
    }

    public void setTourType(String tourType) {
        mTourType = tourType;
    }

}
