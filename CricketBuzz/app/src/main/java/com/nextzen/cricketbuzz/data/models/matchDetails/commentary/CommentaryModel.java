/*
 * Created by Pronab Sen Gupta on 11/12/23, 12:16 AM
 * Software Engineer at Nextzen Limited
 * Copyright CrickTime 2023 . All rights reserved.
 * Last modified 11/12/23, 12:15 AM
 */

package com.nextzen.cricketbuzz.data.models.matchDetails.commentary;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.lang.reflect.Type;
import java.util.List;

import javax.annotation.Generated;

@Generated("net.hexar.json2pojo")
@SuppressWarnings("unused")
public class CommentaryModel {

   @SerializedName("id")
   @Expose
   int id;

   @SerializedName("over")
   @Expose
   String over;

   @SerializedName("ballType")
   @Expose
   String ballType;

   @SerializedName("score")
   @Expose
   Object score;

   @SerializedName("teamShortName")
   @Expose
   String teamShortName;

   @SerializedName("batsmen")
   @Expose
   List<Batsmen> batsmen;

   @SerializedName("bowler")
   @Expose
   List<Bowler> bowler;

   @SerializedName("innings")
   @Expose
   String innings;

   @SerializedName("bowlerID")
   @Expose
   String bowlerID;
   @SerializedName("batsmanID")
   @Expose
   String batsmanID;
   @SerializedName("commentary")
   @Expose
   String commentary;
   @SerializedName("battingStyle")
   @Expose
   String battingStyle;
   @SerializedName("bowlerName")
   @Expose
   String bowlerName;
   @SerializedName("batsmanName")
   @Expose
   String batsmanName;
   @SerializedName("runs")
   @Expose
   String runs;
   @SerializedName("type")
   @Expose
   String type;
   @SerializedName("wicket")
   @Expose
   boolean wicket;
   @SerializedName("isBall")
   @Expose
   boolean isBall;
   @SerializedName("isLastBall")
   @Expose
   boolean isLastBall;
   @SerializedName("balls")
   @Expose
   List<Balls> balls;
   @SerializedName("battingList")
   @Expose
   List<BattingList> battingList;
   @SerializedName("bowlingList")
   @Expose
   List<BowlingList> bowlingList;
   @SerializedName("playerDetails")
   @Expose
   PlayerDetails playerDetails;

    private String dismissed;
    private String wicketType;

    private String ISScore;
    private String ISOvers;
    private String ISRunsScored;
    private String ISWickets;
    private String ISRunRate;
    private String ISBattingTeamName;
    private String ISBattingTeamID;

    public String getISScore() {
        return ISScore;
    }

    public void setISScore(String ISScore) {
        this.ISScore = ISScore;
    }

    public String getISOvers() {
        return ISOvers;
    }

    public void setISOvers(String ISOvers) {
        this.ISOvers = ISOvers;
    }


    public String getISRunsScored() {
        return ISRunsScored;
    }

    public void setISRunsScored(String ISRunsScored) {
        this.ISRunsScored = ISRunsScored;
    }

    public String getISWickets() {
        return ISWickets;
    }

    public void setISWickets(String ISWickets) {
        this.ISWickets = ISWickets;
    }

    public String getISRunRate() {
        return ISRunRate;
    }

    public void setISRunRate(String ISRunRate) {
        this.ISRunRate = ISRunRate;
    }

    public String getISBattingTeamName() {
        return ISBattingTeamName;
    }

    public void setISBattingTeamName(String ISBattingTeamName) {
        this.ISBattingTeamName = ISBattingTeamName;
    }

    public String getISBattingTeamID() {
        return ISBattingTeamID;
    }

    public void setISBattingTeamID(String ISBattingTeamID) {
        this.ISBattingTeamID = ISBattingTeamID;
    }

    public Object getScore() {
        return score;
    }

    public String getDismissed() {
        return dismissed;
    }

    public void setDismissed(String dismissed) {
        this.dismissed = dismissed;
    }

    public String getWicketType() {
        return wicketType;
    }

    public void setWicketType(String wicketType) {
        this.wicketType = wicketType;
    }

    public PlayerDetails getPlayerDetails() {
        return playerDetails;
    }

    public void setPlayerDetails(PlayerDetails playerDetails) {
        this.playerDetails = playerDetails;
    }

    public String getBowlerID() {
        return bowlerID;
    }

    public void setBowlerID(String bowlerID) {
        this.bowlerID = bowlerID;
    }

    public String getBatsmanID() {
        return batsmanID;
    }

    public void setBatsmanID(String batsmanID) {
        this.batsmanID = batsmanID;
    }

    public String getCommentary() {
        return commentary;
    }

    public void setCommentary(String commentary) {
        this.commentary = commentary;
    }

    public String getBattingStyle() {
        return battingStyle;
    }

    public void setBattingStyle(String battingStyle) {
        this.battingStyle = battingStyle;
    }

    public String getBowlerName() {
        return bowlerName;
    }

    public void setBowlerName(String bowlerName) {
        this.bowlerName = bowlerName;
    }

    public String getBatsmanName() {
        return batsmanName;
    }

    public void setBatsmanName(String batsmanName) {
        this.batsmanName = batsmanName;
    }

    public String getRuns() {
        return runs;
    }

    public void setRuns(String runs) {
        this.runs = runs;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isWicket() {
        return wicket;
    }

    public void setWicket(boolean wicket) {
        this.wicket = wicket;
    }

    public boolean isBall() {
        return isBall;
    }

    public void setBall(boolean ball) {
        isBall = ball;
    }

    public boolean isLastBall() {
        return isLastBall;
    }

    public void setLastBall(boolean lastBall) {
        isLastBall = lastBall;
    }

    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return id;
    }
    
    public void setOver(String over) {
        this.over = over;
    }
    public String getOver() {
        return over;
    }
    
    public void setBallType(String ballType) {
        this.ballType = ballType;
    }
    public String getBallType() {
        return ballType;
    }

    
    public void setTeamShortName(String teamShortName) {
        this.teamShortName = teamShortName;
    }
    public String getTeamShortName() {
        return teamShortName;
    }
    
    public void setBatsmen(List<Batsmen> batsmen) {
        this.batsmen = batsmen;
    }
    public List<Batsmen> getBatsmen() {
        return batsmen;
    }
    
    public void setBowler(List<Bowler> bowler) {
        this.bowler = bowler;
    }
    public List<Bowler> getBowler() {
        return bowler;
    }
    
    public void setInnings(String innings) {
        this.innings = innings;
    }
    public String getInnings() {
        return innings;
    }

    public List<BattingList> getBattingList() {
        return battingList;
    }

    public void setBattingList(List<BattingList> battingList) {
        this.battingList = battingList;
    }

    public List<BowlingList> getBowlingList() {
        return bowlingList;
    }

    public void setBowlingList(List<BowlingList> bowlingList) {
        this.bowlingList = bowlingList;
    }

    public void setBalls(List<Balls> balls) {
        this.balls = balls;
    }
    public List<Balls> getBalls() {
        return balls;
    }

    public static class ScoreStateDeserializer implements JsonDeserializer<CommentaryModel> {

        @Override
        public CommentaryModel deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            CommentaryModel response = new Gson().fromJson(json, CommentaryModel.class);
            JsonObject jsonObject = json.getAsJsonObject();

            if (jsonObject.has("score")) {
                JsonElement elem = jsonObject.get("score");
                if (elem != null && !elem.isJsonNull()) {
                    if(elem.isJsonPrimitive()){
                        response.setISScore(elem.getAsString());
                    }else{
                        response.setISOvers(elem.getAsJsonObject().get("overs").getAsString());
                        response.setISRunsScored(elem.getAsJsonObject().get("runsScored").getAsString());
                        response.setISWickets(elem.getAsJsonObject().get("wickets").getAsString());
                        response.setISRunRate(elem.getAsJsonObject().get("runRate").getAsString());
                        response.setISBattingTeamName(elem.getAsJsonObject().get("battingTeamName").getAsString());
                        response.setISBattingTeamID(elem.getAsJsonObject().get("battingTeamID").getAsString());

                    }
                }
            }

            if (jsonObject.has("dismissed")) {
                JsonElement elem = jsonObject.get("dismissed");
                if (elem != null && !elem.isJsonNull()) {
                    if(elem.isJsonPrimitive()){
                        response.setDismissed(elem.getAsString());
                    }else{
                        response.setDismissed(elem.getAsJsonObject().get("dismissed").getAsString());
                    }
                }
            }

            if (jsonObject.has("wicketType")) {
                JsonElement elem = jsonObject.get("wicketType");
                if (elem != null && !elem.isJsonNull()) {
                    if(elem.isJsonPrimitive()){
                        response.setWicketType(elem.getAsString());
                    }else{
                        response.setWicketType(elem.getAsJsonObject().get("wicketType").getAsString());
                    }
                }
            }
            return response ;
        }
    }
}