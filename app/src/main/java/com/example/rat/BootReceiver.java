package com.example.rat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context ctx, Intent intent) {
        if (!Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) return;
        SharedPreferences sp = ctx.getSharedPreferences("rat", Context.MODE_PRIVATE);
        String server = sp.getString("server", "");
        String cid = sp.getString("clientId", "");
        if (server.isEmpty()) return;
        Intent i = new Intent(ctx, RatService.class);
        i.putExtra("server", server);
        i.putExtra("clientId", cid);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) ctx.startForegroundService(i);
        else ctx.startService(i);
    }
}
