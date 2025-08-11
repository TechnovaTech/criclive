
package com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel;

import javax.annotation.Generated;
import com.google.gson.annotations.SerializedName;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class VenueDetails {

    @SerializedName("capacity")
    private String mCapacity;
    @SerializedName("city")
    private String mCity;
    @SerializedName("country")
    private String mCountry;
    @SerializedName("established")
    private String mEstablished;
    @SerializedName("name")
    private String mName;
    @SerializedName("overall")
    private Overall mOverall;
    @SerializedName("venueId")
    private String mVenueId;
    @SerializedName("venueLat")
    private String mVenueLat;
    @SerializedName("venueLong")
    private String mVenueLong;

    public String getCapacity() {
        return mCapacity;
    }

    public void setCapacity(String capacity) {
        mCapacity = capacity;
    }

    public String getCity() {
        return mCity;
    }

    public void setCity(String city) {
        mCity = city;
    }

    public String getCountry() {
        return mCountry;
    }

    public void setCountry(String country) {
        mCountry = country;
    }

    public String getEstablished() {
        return mEstablished;
    }

    public void setEstablished(String established) {
        mEstablished = established;
    }

    public String getName() {
        return mName;
    }

    public void setName(String name) {
        mName = name;
    }

    public Overall getOverall() {
        return mOverall;
    }

    public void setOverall(Overall overall) {
        mOverall = overall;
    }

    public String getVenueId() {
        return mVenueId;
    }

    public void setVenueId(String venueId) {
        mVenueId = venueId;
    }

    public String getVenueLat() {
        return mVenueLat;
    }

    public void setVenueLat(String venueLat) {
        mVenueLat = venueLat;
    }

    public String getVenueLong() {
        return mVenueLong;
    }

    public void setVenueLong(String venueLong) {
        mVenueLong = venueLong;
    }

}
