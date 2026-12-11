package com.example.jarviswallpaper;

import android.service.wallpaper.WallpaperService;
import android.view.SurfaceHolder;
import android.view.MotionEvent;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class JarvisWallpaperService extends WallpaperService {
    @Override
    public Engine onCreateEngine() {
        return new JarvisEngine();
    }

    private class JarvisEngine extends Engine {
        private final Handler handler = new Handler(Looper.getMainLooper());
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private boolean visible = false;
        private float phase = 0f;
        private final Runnable drawRunner = new Runnable() {
            @Override public void run() {
                drawFrame();
                if (visible) handler.postDelayed(this, 50);
            }
        };

        JarvisEngine() {
            setTouchEventsEnabled(true);
        }

        @Override
        public void onVisibilityChanged(boolean isVisible) {
            visible = isVisible;
            handler.removeCallbacks(drawRunner);
            if (visible) handler.post(drawRunner);
        }

        @Override
        public void onSurfaceChanged(SurfaceHolder holder, int format, int width, int height) {
            super.onSurfaceChanged(holder, format, width, height);
            drawFrame();
        }

        @Override
        public void onSurfaceDestroyed(SurfaceHolder holder) {
            visible = false;
            handler.removeCallbacks(drawRunner);
            super.onSurfaceDestroyed(holder);
        }

        @Override
        public void onTouchEvent(MotionEvent event) {
            if (event.getAction() == MotionEvent.ACTION_UP) {
                try {
                    Intent assist = new Intent(Intent.ACTION_ASSIST);
                    assist.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    JarvisWallpaperService.this.startActivity(assist);
                } catch (Exception ignored) {
                    // Android may block activity launches from wallpaper services.
                    // Use the JARVIS app's assistant button as a reliable fallback.
                }
            }
        }

        private void drawFrame() {
            SurfaceHolder holder = getSurfaceHolder();
            Canvas c = null;
            try {
                c = holder.lockCanvas();
                if (c == null) return;
                int w = c.getWidth(), h = c.getHeight();
                c.drawColor(Color.rgb(2, 8, 18));

                float cx = w / 2f;
                float cy = h * 0.43f;
                float base = Math.min(w, h) * 0.23f;

                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(2f);
                paint.setColor(Color.rgb(24, 135, 190));
                c.drawCircle(cx, cy, base * 1.55f, paint);
                paint.setColor(Color.rgb(35, 205, 245));
                c.drawCircle(cx, cy, base * 1.28f, paint);
                paint.setStrokeWidth(1f);
                c.drawCircle(cx, cy, base * (1.02f + 0.025f * (float)Math.sin(phase)), paint);

                paint.setColor(Color.rgb(30, 150, 210));
                paint.setStrokeWidth(3f);
                c.save();
                c.rotate(phase * 18f, cx, cy);
                c.drawArc(cx - base * 1.42f, cy - base * 1.42f,
                        cx + base * 1.42f, cy + base * 1.42f, 25, 82, false, paint);
                c.drawArc(cx - base * 1.42f, cy - base * 1.42f,
                        cx + base * 1.42f, cy + base * 1.42f, 205, 82, false, paint);
                c.restore();

                paint.setStyle(Paint.Style.FILL);
                paint.setColor(Color.rgb(80, 225, 255));
                c.drawCircle(cx, cy, base * 0.10f, paint);
                paint.setColor(Color.argb(45, 45, 190, 255));
                c.drawCircle(cx, cy, base * 0.42f, paint);

                paint.setColor(Color.rgb(115, 225, 255));
                paint.setTypeface(Typeface.create("sans-serif-light", Typeface.NORMAL));
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setTextSize(Math.max(24, w * 0.055f));
                c.drawText("J.A.R.V.I.S.", cx, cy + base * 2.05f, paint);

                paint.setTextSize(Math.max(12, w * 0.026f));
                paint.setColor(Color.rgb(90, 175, 210));
                c.drawText("PERSONAL INTERFACE SYSTEM", cx, cy + base * 2.30f, paint);

                String time = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
                String date = new SimpleDateFormat("EEE, dd MMM", Locale.getDefault()).format(new Date());
                paint.setTextSize(Math.max(34, w * 0.085f));
                paint.setColor(Color.WHITE);
                c.drawText(time, cx, h * 0.13f, paint);
                paint.setTextSize(Math.max(14, w * 0.032f));
                paint.setColor(Color.rgb(100, 190, 220));
                c.drawText(date, cx, h * 0.17f, paint);

                paint.setTextSize(Math.max(11, w * 0.024f));
                paint.setColor(Color.rgb(70, 145, 180));
                c.drawText("TAP TO ACTIVATE ASSISTANT", cx, h * 0.88f, paint);
                phase += 0.045f;
            } catch (Exception ignored) {
            } finally {
                if (c != null) holder.unlockCanvasAndPost(c);
            }
        }
    }
}
