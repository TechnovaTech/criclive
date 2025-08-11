/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.data.models.matchDetails.commentary;

import com.google.gson.annotations.SerializedName;

   
public class Bowler {

   @SerializedName("bowlerName")
   String bowlerName;

   @SerializedName("overs")
   String overs;

   @SerializedName("maidens")
   String maidens;

   @SerializedName("runs")
   String runs;

   @SerializedName("wickets")
   String wickets;


    public void setBowlerName(String bowlerName) {
        this.bowlerName = bowlerName;
    }
    public String getBowlerName() {
        return bowlerName;
    }
    
    public void setOvers(String overs) {
        this.overs = overs;
    }
    public String getOvers() {
        return overs;
    }
    
    public void setMaidens(String maidens) {
        this.maidens = maidens;
    }
    public String getMaidens() {
        return maidens;
    }
    
    public void setRuns(String runs) {
        this.runs = runs;
    }
    public String getRuns() {
        return runs;
    }
    
    public void setWickets(String wickets) {
        this.wickets = wickets;
    }
    public String getWickets() {
        return wickets;
    }
    
}