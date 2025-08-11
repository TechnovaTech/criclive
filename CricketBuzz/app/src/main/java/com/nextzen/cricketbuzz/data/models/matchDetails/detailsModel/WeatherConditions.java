
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class WeatherConditions {

    @SerializedName("description")
    private String mDescription;
    @SerializedName("humidity")
    private String mHumidity;
    @SerializedName("temperature")
    private String mTemperature;
    @SerializedName("visibility")
    private String mVisibility;
    @SerializedName("weather")
    private String mWeather;
    @SerializedName("weatherId")
    private String mWeatherId;
    @SerializedName("windSpeed")
    private String mWindSpeed;

    public String getDescription() {
        return mDescription;
    }

    public void setDescription(String description) {
        mDescription = description;
    }

    public String getHumidity() {
        return mHumidity;
    }

    public void setHumidity(String humidity) {
        mHumidity = humidity;
    }

    public String getTemperature() {
        return mTemperature;
    }

    public void setTemperature(String temperature) {
        mTemperature = temperature;
    }

    public String getVisibility() {
        return mVisibility;
    }

    public void setVisibility(String visibility) {
        mVisibility = visibility;
    }

    public String getWeather() {
        return mWeather;
    }

    public void setWeather(String weather) {
        mWeather = weather;
    }

    public String getWeatherId() {
        return mWeatherId;
    }

    public void setWeatherId(String weatherId) {
        mWeatherId = weatherId;
    }

    public String getWindSpeed() {
        return mWindSpeed;
    }

    public void setWindSpeed(String windSpeed) {
        mWindSpeed = windSpeed;
    }

}
