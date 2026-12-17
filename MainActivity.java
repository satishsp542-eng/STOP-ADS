package com.stopads.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.graphics.Color;
import android.graphics.Typeface;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/** STOP ADS: Private DNS setup assistant. Filtering is provided by Android's Private DNS resolver. */
public class MainActivity extends Activity {
    private static final String DNS_HOST = "dns.adguard-dns.com";
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + 0.5f); }
    private TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD); return t;
    }
    private void addButton(LinearLayout root, String label, Runnable action) {
        Button b = new Button(this); b.setText(label);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(54)); lp.topMargin = dp(10);
        root.addView(b, lp); b.setOnClickListener(v -> action.run());
    }
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(12, 22, 32));
        getWindow().setNavigationBarColor(Color.rgb(12, 22, 32));
        LinearLayout root = new LinearLayout(this); root.setOrientation(1);
        root.setPadding(dp(22), dp(26), dp(22), dp(24)); root.setBackgroundColor(Color.rgb(12,22,32));
        TextView logo = text("🛡  STOP ADS", 29, Color.WHITE, true); logo.setGravity(Gravity.CENTER);
        root.addView(logo);
        TextView tagline = text("BLOCK ADS. ENJOY FREEDOM.", 12, Color.rgb(74,222,128), true); tagline.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(-1,-2); tp.topMargin=dp(8); tp.bottomMargin=dp(22); root.addView(tagline,tp);
        TextView title = text("Ad blocking via Private DNS", 19, Color.WHITE, true); root.addView(title);
        TextView desc = text("This free setup uses Android's built-in Private DNS with an ad-blocking DNS provider. No root access or always-on VPN is required.", 14, Color.LTGRAY, false);
        LinearLayout.LayoutParams dp1 = new LinearLayout.LayoutParams(-1,-2); dp1.topMargin=dp(8); root.addView(desc,dp1);
        TextView steps = text("HOW TO ENABLE\n1. Tap Open Private DNS Settings.\n2. Choose 'Private DNS provider hostname'.\n3. Enter the hostname shown below.\n4. Tap Save.", 14, Color.WHITE, false);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1,-2); sp.topMargin=dp(22); root.addView(steps,sp);
        TextView host = text(DNS_HOST, 18, Color.rgb(74,222,128), true); host.setGravity(Gravity.CENTER);
        host.setPadding(dp(8),dp(15),dp(8),dp(15)); host.setBackgroundColor(Color.rgb(31,45,58));
        LinearLayout.LayoutParams hp = new LinearLayout.LayoutParams(-1,-2); hp.topMargin=dp(14); root.addView(host,hp);
        addButton(root,"COPY DNS HOSTNAME", () -> {
            ClipboardManager cm=(ClipboardManager)getSystemService(Context.CLIPBOARD_SERVICE);
            cm.setPrimaryClip(ClipData.newPlainText("Private DNS hostname",DNS_HOST));
            Toast.makeText(this,"DNS hostname copied",Toast.LENGTH_SHORT).show();
        });
        addButton(root,"OPEN PRIVATE DNS SETTINGS", () -> {
            try { startActivity(new Intent(Settings.ACTION_WIRELESS_SETTINGS)); }
            catch(Exception e) { startActivity(new Intent(Settings.ACTION_SETTINGS)); }
        });
        TextView note = text("IMPORTANT\nSTOP ADS does not silently change system settings. You must save the DNS hostname yourself. DNS blocking depends on the provider and cannot remove every ad (including all YouTube ads). If an app or website stops working, switch Private DNS back to Automatic.", 12, Color.LTGRAY, false);
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(-1,-2); np.topMargin=dp(22); root.addView(note,np);
        TextView version = text("STOP ADS • Free edition • v0.2.0", 11, Color.GRAY, false); version.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams vp = new LinearLayout.LayoutParams(-1,-2); vp.topMargin=dp(22); root.addView(version,vp);
        setContentView(root);
    }
}
