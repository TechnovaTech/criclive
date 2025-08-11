/*
 * *********************************************************************
 *  * CrickTime
 *  *
 *  * Created by Pronab Sen Gupta on 9/6/24, 10:38 PM
 *  * Software Engineer at Nextzen Limited
 *  * Copyright CrickTime 2024 . All rights reserved.
 *  * Last modified 9/6/24, 10:38 PM
 *  *********************************************************************
 */

package com.nextzen.cricketbuzz.ui.widget;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.format.DateFormat;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.nextzen.cricketbuzz.R;
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.Datum;
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.Last12Ball;
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.MatchLiveModel;
import com.nextzen.cricketbuzz.data.models.matchDetails.liveModel.Over;
import com.nextzen.cricketbuzz.data.network.APIClient;
import com.nextzen.cricketbuzz.shared.Constants;
import com.nextzen.cricketbuzz.ui.custom.SpringRelativeLayout;
import com.facebook.ads.AdError;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.Date;
import java.util.List;
import java.util.Objects;

import de.hdodenhof.circleimageview.CircleImageView;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;

public class FloatingScoreWidget extends Service {
    

    private View floatingBubble;
    private View layoutCircleClose;
    
    private WindowManager.LayoutParams mLayoutParams;

    private WindowManager mWindowManager;
    private VelocityTracker velocityTracker;
    private Animation animation;
    private SpringAnimation springAnimation1;
    private SpringAnimation springAnimation2;
    
    private FloatingActionButton closeCircle;
    private long bubbleAppearTime;
    private Animation bubbleAppear;
    private Animation bubbleDisappear;

    private CardView floatingCardview;
    private SpringRelativeLayout floatingBubbleRoot;

    TextView floatingVs;
    AppCompatTextView floatingCurrent;
    LinearLayout floatingRunsLayout;
    CircleImageView battingTeamLogo;
    ProgressBar floatingProgress;
    AppCompatTextView floatingScore;
    TextView floatingCRR;
    AppCompatTextView floatingOvers;
    AppCompatTextView comment;
    LinearLayout commentTop;

    Handler handler;
    int delay = 2500; // 1000 milliseconds == 1 second
    String matchID = "";
    String innings = "";
    String status = "live";

    private final Point mPoint = new Point();

    private final CompositeDisposable disposables = new CompositeDisposable();
    
    @Override
    public void onCreate() {
        super.onCreate();
        bubbleAppear = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.bubble_appear);
        bubbleDisappear = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.bubble_disappear);

        init();
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    public class onTouchListener implements View.OnTouchListener {

        class animationListener implements Animation.AnimationListener {

            @Override
            public void onAnimationEnd(Animation animation) {
                layoutCircleClose.setVisibility(View.GONE);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {}

            @Override
            public void onAnimationStart(Animation animation) {}
        }

        class RunnableC0335b implements Runnable {
            @Override
            public void run() {
                layoutCircleClose.setAlpha(1.0f);
            }
        }

        class FloatProperty1 extends FloatPropertyCompat<SpringRelativeLayout> {
            FloatProperty1(String str) {
                super(str);
            }

            @Override
            public float getValue(SpringRelativeLayout object) {
                return mLayoutParams.x;
            }

            @Override
            public void setValue(SpringRelativeLayout object, float value) {
                mLayoutParams.x = (int) value;
                closeCircleBackGround(false);
            }
        }
        class FloatProperty2 extends FloatPropertyCompat<SpringRelativeLayout> {
            FloatProperty2(String str) {
                super(str);
            }

            @Override
            public float getValue(SpringRelativeLayout object) {
                return mLayoutParams.y;
            }

            @Override
            public void setValue(SpringRelativeLayout object, float value) {
                mLayoutParams.y = (int) value;
                closeCircleBackGround(false);
            }
            
        }

        @SuppressLint("ClickableViewAccessibility")
        @Override
        public boolean onTouch(View view, MotionEvent motionEvent) {
            try {
                mWindowManager.getDefaultDisplay().getSize(mPoint);
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action == 2) {
                            if (velocityTracker != null) {
                                velocityTracker.addMovement(motionEvent);
                            }
                            floatingBubbleRoot.f38552t = true;
                            mLayoutParams.x = (int) Math.min(mPoint.x, Math.max(0.0f, (floatingBubbleRoot.f38547o + motionEvent.getRawX()) - floatingBubbleRoot.f38550r));
                            mLayoutParams.y = (int) Math.min(mPoint.y, Math.max(0.0f, (floatingBubbleRoot.f38548p + motionEvent.getRawY()) - floatingBubbleRoot.f38551s));
                            closeCircleBackGround(true);
                        }
                    } else {
                        long time = new Date().getTime();
                        long max = Math.max(-200L, Math.min(0L, time - bubbleAppearTime));
                        bubbleDisappear.setStartOffset(Math.max(-200L, Math.min(0L, time - bubbleAppearTime)));
                        bubbleDisappear.setAnimationListener(new animationListener());
                        if (max < 0) {
                            layoutCircleClose.setAlpha(0.0f);
                            new Handler().postDelayed(new RunnableC0335b(), 6L);
                        }
                        closeCircle.startAnimation(bubbleDisappear);
                        animation.setInterpolator(new InterpolatorCustom());
                        closeCircleBackGround(false);
                        velocityTracker.computeCurrentVelocity(AdError.NETWORK_ERROR_CODE);
                        float xVelocity = velocityTracker.getXVelocity();
                        float yVelocity = velocityTracker.getYVelocity();
                        float min = Math.min(Math.max(0.0f, mLayoutParams.x + (xVelocity / 19.0f)), mPoint.x - floatingBubbleRoot.getWidth());
                        float min2 = Math.min(Math.max(0.0f, mLayoutParams.y + (yVelocity / 19.0f)), mPoint.y - floatingBubbleRoot.getHeight());
                        springAnimation1 = new SpringAnimation(floatingBubbleRoot, new FloatProperty1(""), min).setStartVelocity(xVelocity).setSpring(new SpringForce(min).setDampingRatio(0.75f).setStiffness(200.0f));
                        springAnimation1.start();
                        springAnimation2 = new SpringAnimation(floatingBubbleRoot, new FloatProperty2(""), min2).setStartVelocity(yVelocity).setSpring(new SpringForce(min2).setDampingRatio(0.75f).setStiffness(200.0f));
                        springAnimation2.start();
                        if ((!floatingBubbleRoot.f38552t && time - floatingBubbleRoot.f38549q < 500) || (Math.abs(floatingBubbleRoot.f38547o - mLayoutParams.x) < 4 && Math.abs(floatingBubbleRoot.f38548p - mLayoutParams.y) < 4 && time - floatingBubbleRoot.f38549q < 400 && Math.abs(xVelocity) < 25.0f && Math.abs(yVelocity) < 25.0f)) {
                          // START ACTIVITY  N();
                        }
                    }
                    return false;
                }
                int i10 = Build.VERSION.SDK_INT;
                bubbleAppear.setStartOffset(60L);
                bubbleAppearTime = new Date().getTime() + bubbleAppear.getDuration() + bubbleAppear.getStartOffset();
                layoutCircleClose.setVisibility(View.VISIBLE);
                closeCircle.startAnimation(bubbleAppear);
                floatingBubbleRoot.f38550r = motionEvent.getRawX();
                floatingBubbleRoot.f38551s = motionEvent.getRawY();
                floatingBubbleRoot.f38549q = new Date().getTime();
                mLayoutParams.x = Math.max(0, Math.min(mLayoutParams.x, mPoint.x - floatingBubbleRoot.getWidth()));
                mLayoutParams.y = Math.max(0, Math.min(mLayoutParams.y, mPoint.y - floatingBubbleRoot.getHeight()));
                floatingBubbleRoot.f38547o = mLayoutParams.x;
                floatingBubbleRoot.f38548p = mLayoutParams.y;
                Vibrator vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
                if (i10 >= 26) {
                    vibrator.vibrate(VibrationEffect.createOneShot(25L, -1));
                } else {
                    vibrator.vibrate(25L);
                }
                animation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f, 1, 0.5f, 1, 0.5f);
                animation.setDuration(200L);
                animation.setInterpolator(new AccelerateDecelerateInterpolator());
                animation.setFillAfter(true);
                animation.setFillBefore(true);
                floatingCardview.startAnimation(animation);
                if (velocityTracker == null) {
                    velocityTracker = VelocityTracker.obtain();
                } else {
                    velocityTracker.clear();
                }
                velocityTracker.addMovement(motionEvent);
                floatingBubbleRoot.f38552t = false;
                floatingBubbleRoot.f38553u = true;
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    public class AnimationListener implements Animation.AnimationListener {
        @Override
        public void onAnimationEnd(Animation animation) {
            mWindowManager.removeView(floatingBubble);
            mWindowManager.removeView(layoutCircleClose);
            stopForeground(true);
            stopSelf();
        }

        @Override
        public void onAnimationRepeat(Animation animation) {
        }

        @Override
        public void onAnimationStart(Animation animation) {
        }
    }

    public void closeCircleBackGround(boolean close) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        floatingBubble.getLocationOnScreen(iArr);
        layoutCircleClose.getLocationOnScreen(iArr2);
        int customSize = closeCircle.getCustomSize();
        double maxCardElevation = floatingCardview.getMaxCardElevation();
        double cos = (1.0d - Math.cos(Math.toRadians(45.0d))) * floatingCardview.getRadius();
        int width = floatingBubble.getWidth() - ((int) (maxCardElevation + cos));
        int height = floatingBubble.getHeight() - ((int) ((maxCardElevation * 1.5d) + cos));
        int i10 = iArr[0];
        Rect rect = new Rect(i10, iArr[1], floatingBubble.getMeasuredWidth() + i10, iArr[1] + floatingBubble.getMeasuredHeight());
        int i11 = iArr2[0];
        Rect rect2 = new Rect(i11, iArr2[1], layoutCircleClose.getMeasuredWidth() + i11, iArr2[1] + layoutCircleClose.getMeasuredHeight());
        int i12 = (rect2.left + rect2.right) / 2;
        int i13 = customSize / 2;
        rect2.left = i12 - i13;
        rect2.right = i12 + i13;
        int i14 = (rect2.top + rect2.bottom) / 2;
        rect2.top = i14 - i13;
        rect2.bottom = i14 + i13;
        int i15 = (rect.left + rect.right) / 2;
        int i16 = width / 2;
        rect.left = i15 - i16;
        rect.right = i15 + i16;
        int i17 = (rect.top + rect.bottom) / 2;
        int i18 = height / 2;
        rect.top = i17 - i18;
        rect.bottom = i17 + i18;
        boolean intersect = rect.intersect(rect2);
        if (!close) {
            if (intersect) {
                floatingCardview.setCardBackgroundColor(getResources().getColor(R.color.paletteDayRed));
                closeViewAnimation();
            } else {
                floatingCardview.setCardBackgroundColor(getResources().getColor(R.color.primary_fg));
            }
        } else if (intersect) {
            floatingCardview.setCardBackgroundColor(getResources().getColor(R.color.paletteDayRed));
            Vibrator vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
            if (floatingBubbleRoot.f38553u) {
                floatingBubbleRoot.f38553u = false;
                if (Build.VERSION.SDK_INT >= 26) {
                    vibrator.vibrate(VibrationEffect.createOneShot(60L, -1));
                } else {
                    vibrator.vibrate(60L);
                }
            }
        } else {
            floatingBubbleRoot.f38553u = true;
            floatingCardview.setCardBackgroundColor(getResources().getColor(R.color.primary_fg));
        }
        try {
            mWindowManager.updateViewLayout(floatingBubble, this.mLayoutParams);
        } catch (Exception unused) {

        }
    }

    private void closeViewAnimation() {

        if (springAnimation1 != null) {
            springAnimation1.cancel();
        }
        if (springAnimation2 != null) {
            springAnimation2.cancel();
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 1, 0.5f, 1, 0.5f);
        animation = scaleAnimation;
        scaleAnimation.setDuration(200L);
        animation.setInterpolator(new AccelerateDecelerateInterpolator());
        animation.setFillAfter(true);
        animation.setAnimationListener(new AnimationListener());
        animation.setFillBefore(true);
        floatingBubble.setVisibility(View.VISIBLE);
        floatingCardview.startAnimation(animation);
    }

    @SuppressLint("InflateParams")
    private void init() {
        mWindowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        LayoutInflater inflater = (LayoutInflater) getSystemService(LAYOUT_INFLATER_SERVICE);
        floatingBubble = inflater.inflate(R.layout.floating_bubble_layout, null);
        layoutCircleClose = inflater.inflate(R.layout.floating_remove_layout,null);
        layoutCircleClose.setVisibility(View.GONE);
        createSystem();

        handler = new Handler();
    }

    private void createSystem() {
        WindowManager.LayoutParams layoutParams;

        if (Build.VERSION.SDK_INT >= 26) {
            layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 8, -3);
        } else {
            layoutParams = new WindowManager.LayoutParams(-2, -2, AdError.CACHE_ERROR_CODE, 8, -3);
        }

        layoutParams.gravity = Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL;
        closeCircle = (FloatingActionButton) layoutCircleClose.findViewById(R.id.close_circle);
        mWindowManager.addView(layoutCircleClose, layoutParams);
        mWindowManager.getDefaultDisplay().getSize(mPoint);

        if (Build.VERSION.SDK_INT >= 26) {
            mLayoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 8, -3);
        } else {
            mLayoutParams = new WindowManager.LayoutParams(-2, -2, 2002, 8, -3);
        }

        mLayoutParams.gravity = Gravity.TOP | Gravity.LEFT;
        mLayoutParams.x = (int) ((mPoint.x * 3.0f) / 4.0f);
        mLayoutParams.y = (int) ((mPoint.y * 3.0f) / 5.0f);

        mWindowManager.addView(floatingBubble, mLayoutParams);
        floatingBubbleRoot = floatingBubble.findViewById(R.id.floating_bubble_root);
        floatingBubble.findViewById(R.id.floating_cardview).setClipToOutline(false);

        floatingVs = floatingBubble.findViewById(R.id.floating_vs);
        floatingCurrent = floatingBubble.findViewById(R.id.floating_current);
        floatingRunsLayout = floatingBubble.findViewById(R.id.floating_sound_layout);
        battingTeamLogo = floatingBubble.findViewById(R.id.batting_team_logo);
        floatingProgress = floatingBubble.findViewById(R.id.floating_progress);
        floatingScore = floatingBubble.findViewById(R.id.floating_score);
        floatingCardview = floatingBubble.findViewById(R.id.floating_cardview);
        floatingCRR = floatingBubble.findViewById(R.id.floating_crr);
        floatingOvers = floatingBubble.findViewById(R.id.floating_overs);
        commentTop = floatingBubble.findViewById(R.id.comment_top);
        comment = floatingBubble.findViewById(R.id.comment);

        floatingCardview.setCardBackgroundColor(getResources().getColor(R.color.primary_fg));

        floatingBubble.findViewById(R.id.floating_bubble_root).setOnTouchListener(new onTouchListener());
    }

    static class InterpolatorCustom implements Interpolator {

        @Override
        public float getInterpolation(float f10) {
            return Math.abs(f10 - 1.0f);
        }
    }

    void getData() {
        disposables.add(APIClient.getAPIClient().getLiveScorecard(matchID, innings)
                .subscribeOn(Schedulers.io())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe(this::onSuccessMiniScorecard, this::onError));

    }
    public void onError(Throwable e) {
        if (e != null) {
            Log.e("API Error", Objects.requireNonNull(e.getMessage()));
            e.printStackTrace();
            //  onErrorBase(e);
        }
    }

    public static String convertDate(String dateInMilliseconds,String dateFormat) {
        return DateFormat.format(dateFormat, Long.parseLong(dateInMilliseconds)).toString();
    }

    @SuppressLint("SetTextI18n")
    public void onSuccessMiniScorecard(MatchLiveModel miniScorecard) {

        floatingProgress.setVisibility(View.GONE);

        if (miniScorecard.getMiniScoreCard() != null) {

            if (miniScorecard.getMiniScoreCard().getData().get(0) != null){

                Datum data = miniScorecard.getMiniScoreCard().getData().get(0);

                if (Objects.equals(data.getMatchStatus(), "upcoming")){

                    floatingVs.setVisibility(View.VISIBLE);
                    floatingVs.setText(data.getHomeTeamName() + " vs " + data.getAwayTeamName());
                    comment.setVisibility(View.VISIBLE);
                    commentTop.setVisibility(View.VISIBLE);

                    String startTime = "TBA";
                    if (!data.getStartDate().isEmpty() && data.getStartDate() != null){
                        Long startDate = Long.parseLong(data.getStartDate()) - 19800000;
                        startTime = convertDate(String.valueOf(startDate),"dd MMMM | hh:mm a");
                    }

                    comment.setText("Match will be begins at " + startTime );

                } else {

                    floatingVs.setVisibility(View.VISIBLE);

                    battingTeamLogo.setVisibility(View.VISIBLE);
                    floatingScore.setVisibility(View.VISIBLE);
                    floatingCRR.setVisibility(View.VISIBLE);
                    floatingOvers.setVisibility(View.VISIBLE);
                    comment.setVisibility(View.VISIBLE);
                    commentTop.setVisibility(View.VISIBLE);


                    status = data.getMatchStatus();
                    innings = data.getCurrentinningsNo();


                    onSuccessLastBall(miniScorecard.getLast12Balls());


                    if (!data.getMatchType().equals("Test")) {
                        if (Objects.equals(data.getCurrentinningsNo(), "1")) {
                            Glide.with(this)
                                    .load(Constants.mTeamLogo + data.getMatchScore().get(0).getTeamID())
                                    .apply(RequestOptions
                                            .placeholderOf(R.drawable.placeholder)
                                            .dontAnimate()
                                            .error(R.drawable.placeholder))
                                    .into(battingTeamLogo);

                            floatingOvers.setText(data.getMatchScore().get(0).getTeamScore().get(0).getOvers() + " Ov");
                            floatingScore.setText(data.getMatchScore().get(0).getTeamScore().get(0).getRunsScored() + " - " + data.getMatchScore().get(0).getTeamScore().get(0).getWickets());
                            floatingScore.setText(data.getMatchScore().get(0).getTeamScore().get(0).getRunsScored() + " - " + data.getMatchScore().get(0).getTeamScore().get(0).getWickets());

                        } else {
                            Glide.with(this)
                                    .load(Constants.mTeamLogo + data.getMatchScore().get(1).getTeamID())
                                    .apply(RequestOptions
                                            .placeholderOf(R.drawable.placeholder)
                                            .dontAnimate()
                                            .error(R.drawable.placeholder))
                                    .into(battingTeamLogo);
                            floatingOvers.setText(data.getMatchScore().get(1).getTeamScore().get(0).getOvers() + " Ov");
                            floatingScore.setText(data.getMatchScore().get(1).getTeamScore().get(0).getRunsScored() + " - " + data.getMatchScore().get(1).getTeamScore().get(0).getWickets());
                            floatingScore.setText(data.getMatchScore().get(1).getTeamScore().get(0).getRunsScored() + " - " + data.getMatchScore().get(1).getTeamScore().get(0).getWickets());

                        }
                    }


                    if (miniScorecard.getMiniScoreCard().getRRunRate() != null && !miniScorecard.getMiniScoreCard().getRRunRate().isEmpty()) {
                        floatingCRR.setText("RRR: " + miniScorecard.getMiniScoreCard().getRRunRate());
                    } else {
                        floatingCRR.setText("CR: " + miniScorecard.getMiniScoreCard().getRunRate());
                    }
                    comment.setText(data.getStatusMessage());
                    floatingVs.setText(data.getHomeTeamName() + " vs " + data.getAwayTeamName());
                }


            }

        }

    }

    public void onSuccessLastBall(List<Last12Ball> last12balls){

        if (last12balls != null){
            if (!last12balls.isEmpty()){

               floatingCurrent.setVisibility(View.VISIBLE);
               floatingRunsLayout.setVisibility(View.VISIBLE);

                Last12Ball response = last12balls.get(last12balls.size() - 1);
                Over over = response.getOver().get(response.getOver().size() -1);
                floatingCurrent.setText(over.getRuns());
            }
        } else {
            floatingCurrent.setVisibility(View.GONE);
            //floatingRunsLayout.setVisibility(View.GONE);
        }

    }


    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {

        matchID = intent.getStringExtra("matchID");
        status = intent.getStringExtra("status");
        innings = intent.getStringExtra("innings");

        getData();

        handler.postDelayed(new Runnable() {
            public void run() {
                if (status.equals("live")) {
                    getData();
                    handler.postDelayed(this, delay);
                }
            }
        }, delay);

        return START_STICKY;
    }
    
}
