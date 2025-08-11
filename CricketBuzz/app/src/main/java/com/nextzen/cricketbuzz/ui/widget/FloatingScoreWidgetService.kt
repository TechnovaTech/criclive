/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 9/4/24, 12:43 AM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 9/4/24, 12:43 AM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.widget

import android.annotation.SuppressLint
import android.app.Service
import android.content.Intent
import android.graphics.Point
import android.graphics.Rect
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.VibrationEffect
import android.os.Vibrator
import android.text.format.DateFormat
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.VelocityTracker
import android.view.View
import android.view.View.OnTouchListener
import android.view.WindowManager
import android.view.animation.AccelerateDecelerateInterpolator
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.view.animation.Interpolator
import android.view.animation.ScaleAnimation
import androidx.annotation.RequiresApi
import androidx.dynamicanimation.animation.FloatPropertyCompat
import androidx.dynamicanimation.animation.SpringAnimation
import androidx.dynamicanimation.animation.SpringForce
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.nextzen.cricketbuzz.R
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.Last12Ball
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.MatchLiveModel
import com.nextzen.cricketbuzz.data.network.APIClient
import com.nextzen.cricketbuzz.databinding.FloatingBubbleLayoutBinding
import com.nextzen.cricketbuzz.databinding.FloatingRemoveLayoutBinding
import com.nextzen.cricketbuzz.shared.Constants
import com.nextzen.cricketbuzz.ui.activity.matchDetails.ActivityLiveMatch
import com.nextzen.cricketbuzz.ui.custom.SpringRelativeLayout
import com.facebook.ads.AdError
import com.google.android.material.floatingactionbutton.FloatingActionButton
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.schedulers.Schedulers
import java.util.Date
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.min


class FloatingScoreWidgetService: Service(){


 //   private var floatingBubble: View? = null
//    private var layoutCircleClose: View? = null

    private var mLayoutParams: WindowManager.LayoutParams? = null

    private var mWindowManager: WindowManager? = null
    private var velocityTracker: VelocityTracker? = null
    private var animation: Animation? = null
    private var springAnimation1: SpringAnimation? = null
    private var springAnimation2: SpringAnimation? = null

    private var closeCircle: FloatingActionButton? = null
    private var bubbleAppearTime: Long = 0
    private var bubbleAppear: Animation? = null
    private var bubbleDisappear: Animation? = null
    
    var binding: FloatingBubbleLayoutBinding? = null
    var bindingClose: FloatingRemoveLayoutBinding? = null

    private var handler: Handler? = null
    private var delay: Int = 2500 // 1000 milliseconds == 1 second
    private var matchID: String? = ""
    private var innings: String? = ""
    private var status: String? = "live"

    private val mPoint = Point()

    private val disposables = CompositeDisposable()

    override fun onCreate() {
        super.onCreate()
        bubbleAppear = AnimationUtils.loadAnimation(applicationContext, R.anim.bubble_appear)
        bubbleDisappear = AnimationUtils.loadAnimation(applicationContext, R.anim.bubble_disappear)

        init()
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    inner class TouchListener : OnTouchListener {
        internal inner class AnimationListener : Animation.AnimationListener {
            override fun onAnimationEnd(animation: Animation) {
                bindingClose!!.root.visibility = View.GONE
            }

            override fun onAnimationRepeat(animation: Animation) {}

            override fun onAnimationStart(animation: Animation) {}
        }

        internal inner class RunnableC0335b : Runnable {
            override fun run() {
                bindingClose!!.root.alpha = 1.0f
            }
        }

        internal inner class FloatProperty1(str: String?) :
            FloatPropertyCompat<SpringRelativeLayout?>(str) {
            override fun getValue(`object`: SpringRelativeLayout?): Float {
                return mLayoutParams!!.x.toFloat()
            }

            override fun setValue(`object`: SpringRelativeLayout?, value: Float) {
                mLayoutParams!!.x = value.toInt()
                closeCircleBackGround(false)
            }
        }

        internal inner class FloatProperty2(str: String?) :
            FloatPropertyCompat<SpringRelativeLayout?>(str) {
            override fun getValue(`object`: SpringRelativeLayout?): Float {
                return mLayoutParams!!.y.toFloat()
            }

            override fun setValue(`object`: SpringRelativeLayout?, value: Float) {
                mLayoutParams!!.y = value.toInt()
                closeCircleBackGround(false)
            }
        }

        @RequiresApi(Build.VERSION_CODES.O)
        @SuppressLint("ClickableViewAccessibility")
        override fun onTouch(view: View, motionEvent: MotionEvent): Boolean {
            try {
                mWindowManager!!.defaultDisplay.getSize(mPoint)
                val action = motionEvent.action
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            if (velocityTracker != null) {
                                velocityTracker!!.addMovement(motionEvent)
                            }
                            binding!!.floatingBubbleRoot.f38552t = true
                            mLayoutParams!!.x =
                                min(
                                    mPoint.x.toDouble(),
                                    max(
                                        0.0,
                                        ((binding!!.floatingBubbleRoot.f38547o + motionEvent.rawX) - binding!!.floatingBubbleRoot.f38550r).toDouble()
                                    )
                                )
                                    .toInt()
                            mLayoutParams!!.y =
                                min(
                                    mPoint.y.toDouble(),
                                    max(
                                        0.0,
                                        ((binding!!.floatingBubbleRoot.f38548p + motionEvent.rawY) - binding!!.floatingBubbleRoot.f38551s).toDouble()
                                    )
                                )
                                    .toInt()
                            closeCircleBackGround(true)
                        }
                    } else {
                        val time = Date().time
                        val max = max(-200.0, min(0.0, (time - bubbleAppearTime).toDouble()))
                            .toLong()
                        bubbleDisappear!!.startOffset = max(
                            -200.0,
                            min(0.0, (time - bubbleAppearTime).toDouble())
                        ).toDouble().toLong()
                        bubbleDisappear!!.setAnimationListener(AnimationListener())
                        if (max < 0) {
                            bindingClose!!.root.alpha = 0.0f
                            Handler().postDelayed(RunnableC0335b(), 6L)
                        }
                        closeCircle!!.startAnimation(bubbleDisappear)
                        animation!!.interpolator = InterpolatorCustom()
                        closeCircleBackGround(false)
                        velocityTracker!!.computeCurrentVelocity(AdError.NETWORK_ERROR_CODE)
                        val xVelocity: Float = velocityTracker!!.xVelocity
                        val yVelocity: Float = velocityTracker!!.yVelocity
                        val min = min(
                            max(0.0, (mLayoutParams!!.x + (xVelocity / 19.0f)).toDouble()),
                            (mPoint.x - binding!!.floatingBubbleRoot.width).toDouble()
                        )
                            .toFloat()
                        val min2 = min(
                            max(0.0, (mLayoutParams!!.y + (yVelocity / 19.0f)).toDouble()),
                            (mPoint.y - binding!!.floatingBubbleRoot.height).toDouble()
                        )
                            .toFloat()
                        springAnimation1 = SpringAnimation(
                            binding!!.floatingBubbleRoot,
                            FloatProperty1(""),
                            min
                        ).setStartVelocity(xVelocity)
                            .setSpring(SpringForce(min).setDampingRatio(0.75f).setStiffness(200.0f))
                        springAnimation1!!.start()
                        springAnimation2 = SpringAnimation(
                            binding!!.floatingBubbleRoot,
                            FloatProperty2(""),
                            min2
                        ).setStartVelocity(yVelocity).setSpring(
                            SpringForce(min2).setDampingRatio(0.75f).setStiffness(200.0f)
                        )
                        springAnimation2!!.start()
                        if ((!binding!!.floatingBubbleRoot.f38552t && time - binding!!.floatingBubbleRoot.f38549q < 500) || (abs(
                                (binding!!.floatingBubbleRoot.f38547o - mLayoutParams!!.x).toDouble()
                            ) < 4 && abs((binding!!.floatingBubbleRoot.f38548p - mLayoutParams!!.y).toDouble()) < 4 && time - binding!!.floatingBubbleRoot.f38549q < 400 && abs(
                                xVelocity.toDouble()
                            ) < 25.0f && abs(yVelocity.toDouble()) < 25.0f)
                        ) {
                            val intent = Intent(this@FloatingScoreWidgetService, ActivityLiveMatch::class.java)
                            intent.putExtra("matchID", matchID)
                            intent.putExtra("status", status)
                            intent.putExtra("toolbarTitle", binding!!.floatingVs.text.toString())
                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)
                            startActivity(intent)
                        }
                    }
                    return false
                }

                bubbleAppear!!.startOffset = 60L
                bubbleAppearTime = Date().time + bubbleAppear!!.duration + bubbleAppear!!.startOffset
                bindingClose!!.root.visibility = View.VISIBLE
                closeCircle!!.startAnimation(bubbleAppear)
                binding!!.floatingBubbleRoot.f38550r = motionEvent.rawX
                binding!!.floatingBubbleRoot.f38551s = motionEvent.rawY
                binding!!.floatingBubbleRoot.f38549q = Date().time
                mLayoutParams!!.x = max(
                    0.0,
                    min(
                        mLayoutParams!!.x.toDouble(),
                        (mPoint.x - binding!!.floatingBubbleRoot.width).toDouble()
                    )
                ).toInt()
                mLayoutParams!!.y = max(
                    0.0,
                    min(
                        mLayoutParams!!.y.toDouble(),
                        (mPoint.y - binding!!.floatingBubbleRoot.height).toDouble()
                    )
                ).toInt()
                binding!!.floatingBubbleRoot.f38547o = mLayoutParams!!.x
                binding!!.floatingBubbleRoot.f38548p = mLayoutParams!!.y
                val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
                if (Build.VERSION.SDK_INT >= 26) { 
                    vibrator.vibrate(VibrationEffect.createOneShot(25L, -1))
                } else {
                    vibrator.vibrate(25L)
                }
                animation = ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f, 1, 0.5f, 1, 0.5f)
                animation!!.duration = 200L
                animation!!.interpolator = AccelerateDecelerateInterpolator()
                animation!!.fillAfter = true
                animation!!.fillBefore = true
                binding!!.floatingCardview.startAnimation(animation)
                if (velocityTracker == null) {
                    velocityTracker = VelocityTracker.obtain()
                } else {
                    velocityTracker!!.clear()
                }
                velocityTracker!!.addMovement(motionEvent)
                binding!!.floatingBubbleRoot.f38552t = false
                binding!!.floatingBubbleRoot.f38553u = true
                return true
            } catch (e: Exception) {
                e.printStackTrace()
                return false
            }
        }
    }

    inner class AnimationListener : Animation.AnimationListener {
        override fun onAnimationEnd(animation: Animation) {
            mWindowManager!!.removeView(binding!!.root)
            mWindowManager!!.removeView(bindingClose!!.root)
            stopForeground(true)
            stopSelf()
        }

        override fun onAnimationRepeat(animation: Animation) {
        }

        override fun onAnimationStart(animation: Animation) {
        }
    }

    fun closeCircleBackGround(close: Boolean) {
        val iArr = IntArray(2)
        val iArr2 = IntArray(2)
        binding!!.root.getLocationOnScreen(iArr)
        bindingClose!!.root.getLocationOnScreen(iArr2)
        val customSize = closeCircle!!.customSize
        val maxCardElevation = binding!!.floatingCardview.maxCardElevation.toDouble()
        val cos = (1.0 - cos(Math.toRadians(45.0))) * binding!!.floatingCardview.radius
        val width = binding!!.root.width - ((maxCardElevation + cos).toInt())
        val height = binding!!.root.height - (((maxCardElevation * 1.5) + cos).toInt())
        val i10 = iArr[0]
        val rect = Rect(
            i10,
            iArr[1],
            binding!!.root.measuredWidth + i10,
            iArr[1] + binding!!.root.measuredHeight
        )
        val i11 = iArr2[0]
        val rect2 = Rect(
            i11,
            iArr2[1],
            bindingClose!!.root.measuredWidth + i11,
            iArr2[1] + bindingClose!!.root.measuredHeight
        )
        val i12 = (rect2.left + rect2.right) / 2
        val i13 = customSize / 2
        rect2.left = i12 - i13
        rect2.right = i12 + i13
        val i14 = (rect2.top + rect2.bottom) / 2
        rect2.top = i14 - i13
        rect2.bottom = i14 + i13
        val i15 = (rect.left + rect.right) / 2
        val i16 = width / 2
        rect.left = i15 - i16
        rect.right = i15 + i16
        val i17 = (rect.top + rect.bottom) / 2
        val i18 = height / 2
        rect.top = i17 - i18
        rect.bottom = i17 + i18
        val intersect = rect.intersect(rect2)
        if (!close) {
            if (intersect) {
                binding!!.floatingCardview.setCardBackgroundColor(resources.getColor(R.color.red))
                closeViewAnimation()
            } else {
                binding!!.floatingCardview.setCardBackgroundColor(resources.getColor(R.color.primary_fg))
            }
        } else if (intersect) {
            binding!!.floatingCardview.setCardBackgroundColor(resources.getColor(R.color.red))
            val vibrator = getSystemService(VIBRATOR_SERVICE) as Vibrator
            if (binding!!.floatingBubbleRoot.f38553u) {
                binding!!.floatingBubbleRoot.f38553u = false
                if (Build.VERSION.SDK_INT >= 26) {
                    vibrator.vibrate(VibrationEffect.createOneShot(60L, -1))
                } else {
                    vibrator.vibrate(60L)
                }
            }
        } else {
            binding!!.floatingBubbleRoot.f38553u = true
            binding!!.floatingCardview.setCardBackgroundColor(resources.getColor(R.color.primary_fg))
        }
        try {
            mWindowManager!!.updateViewLayout(binding!!.root, this.mLayoutParams)
        } catch (_: Exception) {
        }
    }

    private fun closeViewAnimation() {
        springAnimation1?.cancel()
        springAnimation2?.cancel()
        animation = ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f)
        animation!!.duration = 200L
        animation!!.interpolator = AccelerateDecelerateInterpolator()
        animation!!.fillAfter = true
        animation!!.setAnimationListener(AnimationListener())
        animation!!.fillBefore = true
        binding!!.root.visibility = View.VISIBLE
        binding!!.floatingCardview.startAnimation(animation)
    }

    @SuppressLint("InflateParams")
    private fun init() {
        mWindowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        val inflater = getSystemService(LAYOUT_INFLATER_SERVICE) as LayoutInflater
        binding = FloatingBubbleLayoutBinding.inflate(inflater)
        bindingClose = FloatingRemoveLayoutBinding.inflate(inflater)
        bindingClose!!.root.visibility = View.GONE
        createSystem()

        handler = Handler()
    }

    @SuppressLint("CutPasteId")
    private fun createSystem() {
        val layoutParams = if (Build.VERSION.SDK_INT >= 26) {
            WindowManager.LayoutParams(-2, -2, 2038, 8, -3)
        } else {
            WindowManager.LayoutParams(-2, -2, AdError.CACHE_ERROR_CODE, 8, -3)
        }

        layoutParams.gravity = Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL
        closeCircle = bindingClose!!.root.findViewById<View>(R.id.close_circle) as FloatingActionButton
        mWindowManager!!.addView(bindingClose!!.root, layoutParams)
        mWindowManager!!.defaultDisplay.getSize(mPoint)

        mLayoutParams = if (Build.VERSION.SDK_INT >= 26) {
            WindowManager.LayoutParams(-2, -2, 2038, 8, -3)
        } else {
            WindowManager.LayoutParams(-2, -2, 2002, 8, -3)
        }

        mLayoutParams!!.gravity = Gravity.TOP or Gravity.LEFT
        mLayoutParams!!.x = ((mPoint.x * 3.0f) / 4.0f).toInt()
        mLayoutParams!!.y = ((mPoint.y * 3.0f) / 5.0f).toInt()

        mWindowManager!!.addView(binding!!.root, mLayoutParams)
        binding!!.floatingCardview.clipToOutline = false
        binding!!.floatingCardview.setCardBackgroundColor(resources.getColor(R.color.primary_fg))

        binding!!.root.findViewById<View>(R.id.floating_bubble_root).setOnTouchListener(TouchListener())
    }

    
    inner class InterpolatorCustom : Interpolator {
        override fun getInterpolation(f10: Float): Float {
            return abs((f10 - 1.0f).toDouble()).toFloat()
        }
    }

    fun getData() {
        disposables.add(
            APIClient.getAPIClient().getLiveScorecard(matchID, innings)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe({ miniScorecard: MatchLiveModel? ->
                    if (miniScorecard != null) {
                        this.onSuccessMiniScorecard(miniScorecard)
                    }
                },
                    { e: Throwable? -> this.onError(e) })
        )
    }

    fun onError(e: Throwable?) {
        if (e != null) {
            Log.e("API Error", e.message!!)
            e.printStackTrace()
        }
    }

    fun convertDate(dateInMilliseconds: String, dateFormat: String?): String {
        return DateFormat.format(dateFormat, dateInMilliseconds.toLong()).toString()
    }

    @SuppressLint("SetTextI18n")
    fun onSuccessMiniScorecard(miniScorecard: MatchLiveModel) {
        binding!!.floatingProgress.visibility = View.GONE

        if (miniScorecard.miniScoreCard != null) {
            if (miniScorecard.miniScoreCard.data[0] != null) {
                val data = miniScorecard.miniScoreCard.data[0]

                if (data.matchStatus == "upcoming") {
                    binding!!.floatingVs.visibility = View.VISIBLE
                   // binding!!.floatingVs.text = data.seriesName
                    binding!!.floatingCrr.visibility = View.GONE
                    binding!!.comment.visibility = View.VISIBLE
                    binding!!.commentTop.visibility = View.VISIBLE
                    binding!!.floatingVsIcon.visibility = View.VISIBLE

                    var startTime = "TBA"
                    if (data.startDate.isNotEmpty() && data.startDate != null) {
                        val startDate = data.startDate.toLong() - 19800000
                        startTime = convertDate(startDate.toString(), "dd MMM | hh:mm a")
                    }

                    binding!!.team1Logo.visibility = View.VISIBLE
                    binding!!.team2Logo.visibility = View.VISIBLE

                    Glide.with(this)
                        .load(Constants.mTeamLogo + data.homeTeamID)
                        .apply(
                            RequestOptions
                                .placeholderOf(R.drawable.placeholder)
                                .dontAnimate()
                                .error(R.drawable.placeholder)
                        ).into(binding!!.team1Logo)

                    Glide.with(this)
                        .load(Constants.mTeamLogo + data.awayTeamID)
                        .apply(
                            RequestOptions
                                .placeholderOf(R.drawable.placeholder)
                                .dontAnimate()
                                .error(R.drawable.placeholder)
                        ).into(binding!!.team2Logo)

                    binding!!.floatingTeam1Short.visibility = View.VISIBLE
                    binding!!.floatingTeam2Short.visibility = View.VISIBLE

                    binding!!.floatingTeam1Short.text = data.homeTeamName.replace("-", "")
                    binding!!.floatingTeam2Short.text = data.awayTeamName.replace("-", "")

                    binding!!.comment.text = "Match will be begins at $startTime"
                } else {
                    binding!!.floatingVs.visibility = View.VISIBLE
                    binding!!.floatingVsIcon.visibility = View.INVISIBLE
                    binding!!.battingTeamLogo.visibility = View.VISIBLE
                    binding!!.floatingScore.visibility = View.VISIBLE
                    binding!!.floatingCrr.visibility = View.VISIBLE
                    binding!!.floatingOvers.visibility = View.VISIBLE
                    binding!!.comment.visibility = View.VISIBLE
                    binding!!.commentTop.visibility = View.VISIBLE

                    status = data.matchStatus
                    innings = data.currentinningsNo

                    onSuccessLastBall(miniScorecard.last12Balls)

                    Glide.with(this)
                        .load(Constants.mTeamLogo + data.currentInningteamID)
                        .apply(
                            RequestOptions
                                .placeholderOf(R.drawable.placeholder)
                                .dontAnimate()
                                .error(R.drawable.placeholder)
                        )
                        .into(binding!!.battingTeamLogo)


                    binding!!.floatingOvers.text = data.matchScore.first { it.teamID == data.currentInningteamID }.teamScore.first().overs + " Ov"
                    binding!!.floatingScore.text = data.matchScore.first { it.teamID == data.currentInningteamID }.teamScore.first().runsScored + " - " +
                            data.matchScore.first { it.teamID == data.currentInningteamID }.teamScore.first().wickets

/*
                    if (data.matchType != "Test") {
                        if (data.currentinningsNo == "1") {
                            Glide.with(this)
                                .load(Constants.mTeamLogo + data.matchScore[0].teamID)
                                .apply(
                                    RequestOptions
                                        .placeholderOf(R.drawable.placeholder)
                                        .dontAnimate()
                                        .error(R.drawable.placeholder)
                                )
                                .into(battingTeamLogo!!)

                            floatingOvers!!.text = data.matchScore[0].teamScore[0].overs + " Ov"
                            floatingScore!!.text = data.matchScore[0].teamScore[0].runsScored + " - " + data.matchScore[0].teamScore[0].wickets
                            floatingScore!!.text = data.matchScore[0].teamScore[0].runsScored + " - " + data.matchScore[0].teamScore[0].wickets
                        } else {
                            Glide.with(this)
                                .load(Constants.mTeamLogo + data.matchScore[1].teamID)
                                .apply(
                                    RequestOptions
                                        .placeholderOf(R.drawable.placeholder)
                                        .dontAnimate()
                                        .error(R.drawable.placeholder)
                                )
                                .into(battingTeamLogo!!)
                            floatingOvers!!.text = data.matchScore[1].teamScore[0].overs + " Ov"
                            floatingScore!!.text = data.matchScore[1].teamScore[0].runsScored + " - " + data.matchScore[1].teamScore[0].wickets
                            floatingScore!!.text = data.matchScore[1].teamScore[0].runsScored + " - " + data.matchScore[1].teamScore[0].wickets
                        }
                    }*/


                    if (miniScorecard.miniScoreCard.rRunRate != null && miniScorecard.miniScoreCard.rRunRate.isNotEmpty()) {
                        binding!!.floatingCrr.text = "RRR: " + miniScorecard.miniScoreCard.rRunRate
                    } else {
                        binding!!.floatingCrr.text = "CR: " + miniScorecard.miniScoreCard.runRate
                    }
                    binding!!.comment.text = data.statusMessage
                    binding!!.floatingVs.text = data.homeTeamName.replace("-", "") + " vs " + data.awayTeamName.replace("-", "")
                }
            }
        }
    }

    @SuppressLint("SetTextI18n")
    fun onSuccessLastBall(last12balls: List<Last12Ball>?) {
        if (last12balls != null) {
            if (last12balls.isNotEmpty()) {
                binding!!.floatingCurrent.visibility = View.VISIBLE

                val response = last12balls[last12balls.size - 1]
                val over = response.over[response.over.size - 1]
                binding!!.floatingCurrent.text = over.runs


                if (over.type == "four") {
                    binding!!.floatingCurrent.text = over.runs
                } else if (over.type == "six") {
                    binding!!.floatingCurrent.text = over.runs
                } else if (over.type == "leg bye") {
                    binding!!.floatingCurrent.text = "LB"
                } else if (over.type == "wide") {
                    binding!!.floatingCurrent.text = "WD"
                } else if (over.type == "no ball") {
                    binding!!.floatingCurrent.text = over.runs + "NB"
                } else if (over.isWicket.equals("true")) {
                    binding!!.floatingCurrent.text = "W"
                } else if (over.type.isEmpty()) {
                    binding!!.floatingCurrent.text = over.runs
                } else {
                    binding!!.floatingCurrent.text = over.runs
                }

            }
        } else {
            binding!!.floatingCurrent.visibility = View.GONE
        }
    }


    override fun onStartCommand(intent: Intent, flags: Int, startId: Int): Int {
        matchID = intent.getStringExtra("matchID")
        status = intent.getStringExtra("status")
        innings = intent.getStringExtra("innings")

        getData()

        handler!!.postDelayed(object : Runnable {
            override fun run() {
                if (status == "live") {
                    getData()
                    handler!!.postDelayed(this, delay.toLong())
                }
            }
        }, delay.toLong())

        return START_STICKY
    }
    override fun onDestroy() {
        super.onDestroy()
       try {
           disposables.clear()

           handler!!.removeCallbacksAndMessages(null)
           if (binding != null) {
               mWindowManager!!.removeView(binding!!.root)
           }
           if (bindingClose != null) {
               mWindowManager!!.removeView(bindingClose!!.root)
           }
       } catch (e: Exception){
           e.printStackTrace()
       }
    }
}