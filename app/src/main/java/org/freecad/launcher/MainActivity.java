package org.freecad.launcher;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.view.Gravity;
import android.graphics.Typeface;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final String TERMUX_PACKAGE = "com.termux";
    private static final String TERMUX_SERVICE = "com.termux.app.RunCommandService";
    private static final String TERMUX_PREFIX = "/data/data/com.termux/files/usr";

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(32, 32, 32, 32);

        TextView title = new TextView(this);
        title.setText("FreeCAD");
        title.setTextSize(30);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("اجرای FreeCAD از Debian در Termux");
        info.setTextSize(16);
        info.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams infoParams = new LinearLayout.LayoutParams(-1, -2);
        infoParams.setMargins(0, 16, 0, 28);
        layout.addView(info, infoParams);

        Button launch = new Button(this);
        launch.setText("اجرای FreeCAD");
        launch.setTextSize(18);
        launch.setOnClickListener(v -> launchFreeCAD());
        layout.addView(launch, new LinearLayout.LayoutParams(-1, -2));

        setContentView(layout);
    }

    private void launchFreeCAD() {
        String script =
            "set -eu\n" +
            "if ! pgrep -f '[v]irgl_test_server_android' >/dev/null 2>&1; then " +
            "virgl_test_server_android >/dev/null 2>&1 & fi\n" +
            "if ! pgrep -f '[t]ermux-x11 :0' >/dev/null 2>&1; then " +
            "termux-x11 :0 -ac >/dev/null 2>&1 & fi\n" +
            "sleep 3\n" +
            "am start -n com.termux.x11/.MainActivity >/dev/null 2>&1 || true\n" +
            "sleep 2\n" +
            "exec proot-distro login debian --shared-tmp -- env " +
            "DISPLAY=:0 XDG_RUNTIME_DIR=/tmp " +
            "GALLIUM_DRIVER=virpipe MESA_GL_VERSION_OVERRIDE=4.0 " +
            "QT_QPA_PLATFORM=xcb freecad";

        Intent intent = new Intent("com.termux.RUN_COMMAND");
        intent.setComponent(new ComponentName(TERMUX_PACKAGE, TERMUX_SERVICE));
        intent.putExtra("com.termux.RUN_COMMAND_PATH", TERMUX_PREFIX + "/bin/bash");
        intent.putExtra("com.termux.RUN_COMMAND_ARGUMENTS", new String[]{"-lc", script});
        intent.putExtra("com.termux.RUN_COMMAND_WORKDIR", "/data/data/com.termux/files/home");
        intent.putExtra("com.termux.RUN_COMMAND_BACKGROUND", true);
        intent.putExtra("com.termux.RUN_COMMAND_COMMAND_LABEL", "FreeCAD");
        try {
            startService(intent);
            Toast.makeText(this, "درخواست اجرای FreeCAD به Termux ارسال شد", Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            Toast.makeText(this, "خطا: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
