
package com.nextzen.cricketbuzz.data.models.favTeamModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class FavTeamModel {

    @SerializedName("down_color")
    private String mDownColor;
    @SerializedName("f_key")
    private String mFKey;
    @SerializedName("team_name")
    private String mTeamName;
    @SerializedName("theme_color_code")
    private String mThemeColorCode;
    @SerializedName("up_color")
    private String mUpColor;
    @SerializedName("_id")
    private String m_id;

    public String getDownColor() {
        return mDownColor;
    }

    public void setDownColor(String downColor) {
        mDownColor = downColor;
    }

    public String getFKey() {
        return mFKey;
    }

    public void setFKey(String fKey) {
        mFKey = fKey;
    }

    public String getTeamName() {
        return mTeamName;
    }

    public void setTeamName(String teamName) {
        mTeamName = teamName;
    }

    public String getThemeColorCode() {
        return mThemeColorCode;
    }

    public void setThemeColorCode(String themeColorCode) {
        mThemeColorCode = themeColorCode;
    }

    public String getUpColor() {
        return mUpColor;
    }

    public void setUpColor(String upColor) {
        mUpColor = upColor;
    }

    public String get_id() {
        return m_id;
    }

    public void set_id(String _id) {
        m_id = _id;
    }

}
