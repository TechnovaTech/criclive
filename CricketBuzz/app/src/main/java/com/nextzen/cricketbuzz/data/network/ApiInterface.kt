/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 8/7/24, 4:12 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 8/7/24, 4:12 AM
 *  *********************************************************************
 */
package com.nextzen.cricketbuzz.data.network

import com.nextzen.cricketbuzz.data.models.favTeamModel.FavTeamModel
import com.nextzen.cricketbuzz.data.models.featuredModel.FeaturedModel
import com.nextzen.cricketbuzz.data.models.matchDetails.commentary.CommentaryModel
import com.nextzen.cricketbuzz.data.models.matchDetails.detailsModel.MatchDetailsModel
import com.nextzen.cricketbuzz.data.models.matchDetails.graph.GraphModel
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.MatchLiveModel
import com.nextzen.cricketbuzz.data.models.matchDetails.scorecard.ScorecardModel
import com.nextzen.cricketbuzz.data.models.news.NewsDetailsModel
import com.nextzen.cricketbuzz.data.models.news.NewsModel
import com.nextzen.cricketbuzz.data.models.player.recentModel.PlayerRecentModel
import com.nextzen.cricketbuzz.data.models.playerModel.PlayerModel
import com.nextzen.cricketbuzz.data.models.ranking.menRanking.MenRankingModel
import com.nextzen.cricketbuzz.data.models.ranking.teamRanking.TeamRankingModel
import com.nextzen.cricketbuzz.data.models.ranking.womenRanking.WomenRankingModel
import com.nextzen.cricketbuzz.data.models.scheduleModel.ScheduleModel
import com.nextzen.cricketbuzz.data.models.seriesDetails.point_tables.PointTableModel
import com.nextzen.cricketbuzz.data.models.seriesDetails.series_matches.SeriesMatchModel
import com.nextzen.cricketbuzz.data.models.seriesDetails.series_stats.SeriesStatsModel
import com.nextzen.cricketbuzz.data.models.seriesDetails.team_squads.TeamSquadModel
import com.nextzen.cricketbuzz.data.models.seriesModel.SeriesModel
import com.nextzen.cricketbuzz.data.models.shortsNews.ShortNewsModel
import io.reactivex.Observable
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiInterface {

    //TODO: MATCH SCHEDULE
    @GET("cricket/api/v2/match/schedule")
    fun getScheduleMatch(@Query("type") type: String?, @Query("status") status: String?, @Query("page") page: Int): Observable<List<ScheduleModel?>?>?

    @get:GET("cricket/api/v2/match/featured")
    val featuredMatches: Observable<List<FeaturedModel?>?>?

    //TODO: SERIES DETAILS
    @GET("cricket/api/v2/series")
    fun getSeries(@Query("filter") filter: String?): Observable<List<SeriesModel?>?>?

    @GET("cricket/api/v2/series/home")
    fun getSeriesHome(@Query("type") type: String?, @Query("filter") status: String?): Observable<List<SeriesModel?>?>?

    @GET("cricket/api/v2/series/{id}/matches")
    fun getSeriesMatches(@Path("id") id: String?): Observable<List<SeriesMatchModel?>?>?
    @GET("cricket/api/v2/series/{id}/point-table")
    fun getSeriesPointsTable(@Path("id") id: String?): Observable<List<PointTableModel?>?>?
    @GET("cricket/api/v2/series/{id}/squads")
    fun getSeriesTeamSquad(@Path("id") id: String?): Observable<TeamSquadModel?>?
    @GET("cricket/api/v2/series/{id}/statics")
    fun getSeriesStats(@Path("id") id: String?): Observable<SeriesStatsModel?>?


    //TODO: PLAYER DETAILS
    @GET("cricket/api/v2/player/{id}")
    fun getPlayerProfile(@Path("id") id: String?): Observable<PlayerModel?>?
    @GET("cricket/api/v2/player/{id}/recent")
    fun getPlayerRecent(@Path("id") id: String?): Observable<PlayerRecentModel?>?

    //TODO: NEWS
    @GET("cricket/api/v2/news")
    fun getNews(@Query("page") page: Int): Observable<List<NewsModel?>?>?
    @GET("cricket/api/v2/news/details/{id}")
    fun getNewsDetails(@Path("id") id: String?): Observable<NewsDetailsModel?>?

    @GET("cricket/api/v2/news/shorts")
    fun getShortNews(@Query("nextItem") nextItem: Int, @Query("limit") limit: Int): Observable<List<ShortNewsModel?>?>?

    //TODO: MATCH DETAILS
    @GET("cricket/api/v2/match/{id}/details")
    fun getMatchInfo(@Path("id") id: String?): Observable<MatchDetailsModel?>?
    @GET("cricket/api/v2/match/{id}/scoreboard")
    fun getMatchScoreCard(@Path("id") id: String?): Observable<List<ScorecardModel?>?>?
    @GET("cricket/api/v2/match/{id}/graph")
    fun getMatchGraph(@Path("id") id: String?): Observable<GraphModel?>?
    @GET("cricket/api/v2/match/{id}/live")
    fun getLiveScorecard(@Path("id") id: String?, @Query("innings") innings: String?): Observable<MatchLiveModel?>

    @GET("cricket/api/v2/match/{id}/commentary")
    fun getLiveCommentary(@Path("id") id: String?, @Query("innings") innings: String?, @Query("timeStamp") timeStamp: Int): Observable<List<CommentaryModel?>?>?


    @get:GET("cricket/api/v2/ranking/men")
    val menPlayerRanking: Observable<MenRankingModel?>?

    @get:GET("cricket/api/v2/ranking/women")
    val womenPlayerRanking: Observable<WomenRankingModel?>?

    @get:GET("cricket/api/v2/ranking/team")
    val teamRanking: Observable<TeamRankingModel?>?


    @get:GET("cricket/api/v2/teams/favorites")
    val favTeams: Observable<List<FavTeamModel?>?>?
}
