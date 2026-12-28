package org.vosk.demo;

import android.animation.ValueAnimator;
import android.app.*;
import android.content.*;
import android.graphics.*;
import android.graphics.drawable.Drawable;
import android.os.*;
import android.view.*;
import android.view.animation.LinearInterpolator;
import android.widget.*;
import androidx.core.app.NotificationCompat;

public class FloatingMicService extends Service {
    private final Handler ui = new Handler(Looper.getMainLooper());
    private WindowManager wm;
    private View floatView, waveView;
    private TextView micBtn, closeBtn, badge;
    private int touchSlop;
    private ValueAnimator borderAnim;
    private float wavePhase = 0f, waveEnergy = 0.08f;
    private volatile float targetEnergy = 0.08f;
    private volatile boolean isRec = false;

    private int dp(int v) {
        return Math.round(v * getResources().getDisplayMetrics().density);
    }

    @Override
    public void onCreate() {
        super.onCreate();
        touchSlop = ViewConfiguration.get(this).getScaledTouchSlop();
        String chId = "vv_floating_ch";
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel ch = new NotificationChannel(chId, "HexTalk Floating Mic", NotificationManager.IMPORTANCE_LOW);
            ((NotificationManager) getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(ch);
        }
        Notification n = new NotificationCompat.Builder(this, chId)
            .setContentTitle("HexTalk Floating Mic")
            .setContentText("Tap MIC to dictate • Tap × to close")
            .setSmallIcon(android.R.drawable.ic_btn_speak_now).build();
        startForeground(101, n);

        initPill();
        VoskActivity.setEngineListener(new VoskActivity.EngineListener() {
            @Override public void onStateChanged(boolean listening) {
                ui.post(() -> {
                    stylePill(listening);
                    if (!listening && badge != null) badge.setVisibility(View.GONE);
                });
            }
            @Override public void onPartialText(String live) {
                if (isRec) targetEnergy = 1.0f;
                ui.post(() -> {
                    if (badge != null && live != null && !live.isEmpty()) {
                        badge.setVisibility(View.VISIBLE);
                        badge.setText(live.length() > 24 ? "..." + live.substring(live.length() - 24) : live);
                    }
                });
            }
            @Override public void onMicLevel(float level) {
                if (isRec && level > targetEnergy) targetEnergy = level;
            }
        });
    }

    private void stylePill(boolean listening) {
        isRec = listening;
        if (micBtn != null) {
            micBtn.setTextColor(Color.parseColor("#00F0FF"));
            micBtn.setText(" ⬡ MIC ");
            micBtn.setVisibility(listening ? View.GONE : View.VISIBLE);
        }
        if (waveView != null) {
            waveView.setVisibility(listening ? View.VISIBLE : View.GONE);
        }
        targetEnergy = 0.08f;
        waveEnergy = 0.08f;
    }

    private void initPill() {
        wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        int type = Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
            ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY : WindowManager.LayoutParams.TYPE_PHONE;
        WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
            type, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE, PixelFormat.TRANSLUCENT);
        lp.gravity = Gravity.TOP | Gravity.START; lp.x = 20; lp.y = 250;

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.HORIZONTAL);
        layout.setGravity(Gravity.CENTER_VERTICAL);

        micBtn = new TextView(this);
        micBtn.setTextSize(14);
        micBtn.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        micBtn.setPadding(24, 16, 16, 16);
        micBtn.setText(" ⬡ MIC ");

        final int[] barColors = {
            Color.parseColor("#00F0FF"), Color.parseColor("#38BDF8"),
            Color.parseColor("#FFE600"), Color.parseColor("#FF6B00"),
            Color.parseColor("#FF003C")
        };
        waveView = new View(this) {
            final Paint bp = new Paint(Paint.ANTI_ALIAS_FLAG);
            final RectF rf = new RectF();
            @Override protected void onDraw(Canvas c) {
                super.onDraw(c);
                int w = getWidth(), h = getHeight();
                if (w <= 0 || h <= 0) return;
                int bars = 5;
                float padX = w * 0.14f;
                float usableW = w - (padX * 2f);
                float slotW = usableW / bars;
                float barW = Math.max(4f, slotW * 0.48f);
                float cy = h / 2f;
                float maxHalf = h * 0.38f;
                float minHalf = Math.max(3f, h * 0.08f);
                for (int i = 0; i < bars; i++) {
                    float raw = (float) (0.5 + 0.5 * Math.sin(wavePhase + i * 1.15));
                    float amp = 0.05f + (raw * waveEnergy * 0.95f);
                    float half = minHalf + (maxHalf - minHalf) * amp;
                    float x = padX + i * slotW + (slotW - barW) / 2f;
                    rf.set(x, cy - half, x + barW, cy + half);
                    bp.setColor(barColors[i]);
                    c.drawRoundRect(rf, barW / 2f, barW / 2f, bp);
                }
            }
        };
        waveView.setVisibility(View.GONE);

        FrameLayout micSlot = new FrameLayout(this);
        micSlot.addView(micBtn, new FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.WRAP_CONTENT, FrameLayout.LayoutParams.WRAP_CONTENT, Gravity.CENTER));
        micSlot.addView(waveView, new FrameLayout.LayoutParams(dp(72), dp(40), Gravity.CENTER));

        closeBtn = new TextView(this);
        closeBtn.setText(" × ");
        closeBtn.setTextSize(16);
        closeBtn.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        closeBtn.setTextColor(Color.parseColor("#FFE600"));
        closeBtn.setPadding(10, 14, 20, 14);
        closeBtn.setOnClickListener(v -> stopSelf());

        LinearLayout pillBody = new LinearLayout(this);
        pillBody.setOrientation(LinearLayout.HORIZONTAL);
        pillBody.setGravity(Gravity.CENTER_VERTICAL);
        pillBody.addView(micSlot);
        pillBody.addView(closeBtn);

        final int[] colors = {
            Color.parseColor("#00F0FF"), Color.parseColor("#FF003C"),
            Color.parseColor("#FFE600"), Color.parseColor("#FF6B00"),
            Color.parseColor("#00FF66"), Color.parseColor("#00F0FF")
        };
        final float[] angle = {0f};
        Drawable neonBg = new Drawable() {
            final Paint fill = new Paint(Paint.ANTI_ALIAS_FLAG);
            final Paint stroke = new Paint(Paint.ANTI_ALIAS_FLAG);
            final Matrix m = new Matrix();
            @Override public void draw(Canvas c) {
                Rect b = getBounds();
                RectF rf = new RectF(b.left + 3, b.top + 3, b.right - 3, b.bottom - 3);
                fill.setColor(Color.BLACK);
                c.drawRoundRect(rf, 40f, 40f, fill);
                SweepGradient sg = new SweepGradient(rf.centerX(), rf.centerY(), colors, null);
                m.setRotate(angle[0], rf.centerX(), rf.centerY());
                sg.setLocalMatrix(m);
                stroke.setShader(sg);
                stroke.setStyle(Paint.Style.STROKE);
                stroke.setStrokeWidth(5f);
                c.drawRoundRect(rf, 40f, 40f, stroke);
            }
            @Override public void setAlpha(int a) {}
            @Override public void setColorFilter(ColorFilter cf) {}
            @Override public int getOpacity() { return PixelFormat.TRANSLUCENT; }
        };
        pillBody.setBackground(neonBg);

        borderAnim = ValueAnimator.ofFloat(0f, 360f);
        borderAnim.setDuration(2000);
        borderAnim.setRepeatCount(ValueAnimator.INFINITE);
        borderAnim.setInterpolator(new LinearInterpolator());
        borderAnim.addUpdateListener(a -> {
            angle[0] = (float) a.getAnimatedValue();
            pillBody.invalidate();
            if (isRec && waveView != null) {
                wavePhase += 0.16f;
                if (wavePhase > 62.83f) wavePhase -= 62.83f;
                waveEnergy += (targetEnergy - waveEnergy) * 0.25f;
                targetEnergy = Math.max(0.08f, targetEnergy - 0.015f);
                waveView.invalidate();
            }
        });
        borderAnim.start();

        stylePill(VoskActivity.isRecording());

        badge = new TextView(this);
        badge.setTextSize(11); badge.setTextColor(Color.parseColor("#00F0FF"));
        badge.setBackgroundColor(Color.BLACK);
        badge.setPadding(12, 10, 12, 10); badge.setVisibility(View.GONE);

        layout.addView(pillBody); layout.addView(badge);
        floatView = layout;

        micSlot.setOnTouchListener(new View.OnTouchListener() {
            private int ix, iy; private float sx, sy; private boolean moved;
            @Override public boolean onTouch(View v, MotionEvent e) {
                if (e.getAction() == MotionEvent.ACTION_DOWN) {
                    ix = lp.x; iy = lp.y; sx = e.getRawX(); sy = e.getRawY(); moved = false; return true;
                }
                if (e.getAction() == MotionEvent.ACTION_MOVE) {
                    float dx = e.getRawX() - sx, dy = e.getRawY() - sy;
                    if (Math.abs(dx) > touchSlop || Math.abs(dy) > touchSlop) {
                        moved = true; lp.x = ix + (int) dx; lp.y = iy + (int) dy;
                        wm.updateViewLayout(floatView, lp);
                    }
                    return true;
                }
                if (e.getAction() == MotionEvent.ACTION_UP) {
                    if (!moved) VoskActivity.triggerGlobalToggle(FloatingMicService.this);
                    return true;
                }
                return false;
            }
        });
        wm.addView(floatView, lp);
    }

    @Override public void onTaskRemoved(Intent rootIntent) {
        stopSelf();
        super.onTaskRemoved(rootIntent);
    }

    @Override public void onDestroy() {
        super.onDestroy();
        if (borderAnim != null) borderAnim.cancel();
        VoskActivity.setEngineListener(null);
        if (floatView != null && wm != null) wm.removeView(floatView);
    }
    @Override public IBinder onBind(Intent intent) { return null; }
}
