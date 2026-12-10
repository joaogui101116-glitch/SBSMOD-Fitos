package com.commandcenter.overlay;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.os.IBinder;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class FloatingMenuService extends Service {

    private WindowManager manager;
    private LinearLayout menu;

    @Override
    public void onCreate() {
        super.onCreate();

        manager = (WindowManager) getSystemService(WINDOW_SERVICE);

        menu = new LinearLayout(this);
        menu.setOrientation(LinearLayout.VERTICAL);
        menu.setPadding(20, 20, 20, 20);
        menu.setBackgroundColor(Color.rgb(15, 20, 35));

        TextView title = new TextView(this);
        title.setText("COMMAND CENTER");
        title.setTextColor(Color.CYAN);
        title.setTextSize(18);
        menu.addView(title);

        String[] options = {
            "PERSONAGENS",
            "SKINS",
            "PRANCHAS",
            "MAPAS",
            "PODERES",
            "MODOS DE JOGO"
        };

        for (String option : options) {
            Button button = new Button(this);
            button.setText(option);
            menu.addView(button);
        }

        Button close = new Button(this);
        close.setText("FECHAR MENU");
        close.setOnClickListener(v -> stopSelf());
        menu.addView(close);

        WindowManager.LayoutParams params =
            new WindowManager.LayoutParams(
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                PixelFormat.TRANSLUCENT
            );

        params.gravity = Gravity.TOP | Gravity.START;
        params.x = 30;
        params.y = 150;

        manager.addView(menu, params);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();

        if (menu != null) {
            manager.removeView(menu);
        }
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
