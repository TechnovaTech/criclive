/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.data.models.matchDetails.commentary;

import com.google.gson.annotations.SerializedName;

   
public class Balls {

   @SerializedName("over")
   String over;

   @SerializedName("runs")
   String runs;


    public void setOver(String over) {
        this.over = over;
    }
    public String getOver() {
        return over;
    }
    
    public void setRuns(String runs) {
        this.runs = runs;
    }
    public String getRuns() {
        return runs;
    }
    
}