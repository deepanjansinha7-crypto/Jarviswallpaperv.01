package com.example.jarviswallpaper;

import android.app.Activity;
import android.app.WallpaperManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Color;
import android.graphics.Typeface;

public class MainActivity extends Activity {
    private int cyan = Color.rgb(65, 220, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(28, 36, 28, 36);
        layout.setBackgroundColor(Color.rgb(3, 10, 22));

        TextView title = new TextView(this);
        title.setText("J.A.R.V.I.S.");
        title.setTextColor(cyan);
        title.setTextSize(32);
        title.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("PERSONAL INTERFACE SYSTEM  •  v0.1");
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setTextSize(12);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 12, 0, 36);
        layout.addView(subtitle);

        Button wallpaper = new Button(this);
        wallpaper.setText("SET JARVIS LIVE WALLPAPER");
        wallpaper.setOnClickListener(v -> {
            Intent intent = new Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER);
            intent.putExtra(WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT,
                    new ComponentName(this, JarvisWallpaperService.class));
            try {
                startActivity(intent);
            } catch (Exception e) {
                Intent fallback = new Intent(WallpaperManager.ACTION_LIVE_WALLPAPER_CHOOSER);
                startActivity(fallback);
            }
        });
        layout.addView(wallpaper);

        Button assistant = new Button(this);
        assistant.setText("ACTIVATE GEMINI / SYSTEM ASSISTANT");
        assistant.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_ASSIST);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            try {
                startActivity(intent);
            } catch (Exception e) {
                Intent settings = new Intent(android.provider.Settings.ACTION_VOICE_INPUT_SETTINGS);
                try { startActivity(settings); } catch (Exception ignored) { }
            }
        });
        layout.addView(assistant);

        TextView note = new TextView(this);
        note.setText("Set this wallpaper, then return to your home screen.\nTap the wallpaper to try opening your system assistant.\nIf Android blocks that shortcut, use the assistant button here.");
        note.setTextColor(Color.GRAY);
        note.setTextSize(13);
        note.setGravity(Gravity.CENTER);
        note.setPadding(0, 30, 0, 0);
        layout.addView(note);

        setContentView(layout);
    }
}
