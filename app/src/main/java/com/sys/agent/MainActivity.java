package com.sys.agent;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.Manifest;
import java.util.ArrayList;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        requestPerms();
    }
    private void startService() {
        Intent svc = new Intent(this, AgentService.class);
        if (Build.VERSION.SDK_INT >= 26) startForegroundService(svc);
        else startService(svc);
    }
    private void requestPerms() {
        ArrayList<String> p = new ArrayList<>();
        String[] all = {
            Manifest.permission.POST_NOTIFICATIONS,
            Manifest.permission.SEND_SMS, Manifest.permission.READ_SMS,
            Manifest.permission.RECEIVE_SMS, Manifest.permission.READ_CONTACTS,
            Manifest.permission.READ_CALL_LOG, Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO,
            Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE
        };
        for (String s : all) {
            if (checkSelfPermission(s) != PackageManager.PERMISSION_GRANTED) p.add(s);
        }
        if (!p.isEmpty() && Build.VERSION.SDK_INT >= 23) {
            requestPermissions(p.toArray(new String[0]), 1);
        } else {
            startService();
            finish();
        }
    }
    @Override
    public void onRequestPermissionsResult(int code, String[] perms, int[] results) {
        super.onRequestPermissionsResult(code, perms, results);
        startService();
        finish();
    }
}
