package com.gholamreza007.freecadlauncher;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final String PREFS = "freecad_launcher";
    private static final String DEFAULT_COMMAND =
        "(pgrep -f virgl_test_server_android >/dev/null || virgl_test_server_android >/dev/null 2>&1 &) ; " +
        "(pgrep -f 'termux-x11 :0' >/dev/null || termux-x11 :0 -ac >/dev/null 2>&1 &) ; " +
        "sleep 2; am start -n com.termux.x11/.MainActivity >/dev/null 2>&1 || true; " +
        "proot-distro login debian --shared-tmp -- bash -lc 'export DISPLAY=:0 GALLIUM_DRIVER=virpipe MESA_GL_VERSION_OVERRIDE=4.0; freecad'";

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        SharedPreferences prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(28, 36, 28, 28);

        TextView title = new TextView(this);
        title.setText("FreeCAD Launcher");
        title.setTextSize(24);
        root.addView(title);

        TextView help = new TextView(this);
        help.setText("این برنامه FreeCAD را از Debian داخل Termux اجرا می‌کند. اگر دستور اجرای شما متفاوت است، آن را ویرایش کنید.");
        help.setTextSize(15);
        root.addView(help);

        EditText command = new EditText(this);
        command.setText(prefs.getString("command", DEFAULT_COMMAND));
        command.setHint("Termux command");
        command.setMinLines(5);
        command.setGravity(android.view.Gravity.TOP | android.view.Gravity.START);
        root.addView(command, new LinearLayout.LayoutParams(-1, 0, 1));

        Button launch = new Button(this);
        launch.setText("اجرای FreeCAD");
        root.addView(launch);

        TextView footer = new TextView(this);
        footer.setText("Termux و Termux:X11 باید نصب باشند؛ گزینه اجرای فرمان از برنامه‌های دیگر نیز باید در Termux فعال باشد.");
        root.addView(footer);

        launch.setOnClickListener(v -> {
            String cmd = command.getText().toString().trim();
            if (cmd.isEmpty()) {
                Toast.makeText(this, "دستور اجرا خالی است", Toast.LENGTH_LONG).show();
                return;
            }
            prefs.edit().putString("command", cmd).apply();
            try {
                Intent intent = new Intent("com.termux.RUN_COMMAND");
                intent.setPackage("com.termux");
                intent.putExtra("com.termux.RUN_COMMAND_PATH", "/data/data/com.termux/files/usr/bin/bash");
                intent.putExtra("com.termux.RUN_COMMAND_ARGUMENTS", new String[]{"-lc", cmd});
                intent.putExtra("com.termux.RUN_COMMAND_WORKDIR", "/data/data/com.termux/files/home");
                intent.putExtra("com.termux.RUN_COMMAND_BACKGROUND", false);
                startService(intent);
                Toast.makeText(this, "فرمان به Termux ارسال شد", Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(this, "Termux در دسترس نیست یا مجوز اجرا فعال نشده است", Toast.LENGTH_LONG).show();
            }
        });
        setContentView(root);
    }
}
