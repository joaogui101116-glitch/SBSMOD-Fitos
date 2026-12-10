package com.commandcenter.overlay;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 50, 30, 30);
        layout.setBackgroundColor(0xFF0B1220);

        TextView title = new TextView(this);
        title.setText("COMMAND CENTER");
        title.setTextSize(25);
        title.setTextColor(0xFF42D9F5);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("\nPainel flutuante Subway Surfers\n");
        info.setTextColor(0xFFFFFFFF);
        layout.addView(info);

        Button start = new Button(this);
        start.setText("ATIVAR MENU FLUTUANTE");

        start.setOnClickListener(v -> {
            if (Build.VERSION.SDK_INT >= 23 &&
                !Settings.canDrawOverlays(this)) {

                Intent intent = new Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + getPackageName())
                );

                startActivity(intent);
            } else {
                Intent intent = new Intent(
                    this, FloatingMenuService.class
                );

                if (Build.VERSION.SDK_INT >= 26)
                    startForegroundService(intent);
                else
                    startService(intent);
            }
        });

        layout.addView(start);
        setContentView(layout);
    }
}
