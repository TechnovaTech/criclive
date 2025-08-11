/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.data.models.matchDetails.commentary;

import com.google.gson.annotations.SerializedName;

   
public class Batsmen {

   @SerializedName("batsmanName")
   String batsmanName;

   @SerializedName("onStrike")
   boolean onStrike;

   @SerializedName("runs")
   String runs;

   @SerializedName("balls")
   String balls;

   @SerializedName("fours")
   String fours;

   @SerializedName("sixes")
   String sixes;


    public void setBatsmanName(String batsmanName) {
        this.batsmanName = batsmanName;
    }
    public String getBatsmanName() {
        return batsmanName;
    }
    
    public void setOnStrike(boolean onStrike) {
        this.onStrike = onStrike;
    }
    public boolean getOnStrike() {
        return onStrike;
    }
    
    public void setRuns(String runs) {
        this.runs = runs;
    }
    public String getRuns() {
        return runs;
    }
    
    public void setBalls(String balls) {
        this.balls = balls;
    }
    public String getBalls() {
        return balls;
    }
    
    public void setFours(String fours) {
        this.fours = fours;
    }
    public String getFours() {
        return fours;
    }
    
    public void setSixes(String sixes) {
        this.sixes = sixes;
    }
    public String getSixes() {
        return sixes;
    }
    
}