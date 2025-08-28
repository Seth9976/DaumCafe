package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import f3.D;
import f3.E;
import f3.I;
import q3.a;

public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final int a;

    public AlarmManagerSchedulerBroadcastReceiver() {
        super();
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        String s = intent0.getData().getQueryParameter("backendName");
        String s1 = intent0.getData().getQueryParameter("extras");
        int v = (int)Integer.valueOf(intent0.getData().getQueryParameter("priority"));
        int v1 = intent0.getExtras().getInt("attemptNumber");
        I.initialize(context0);
        D d0 = E.builder().setBackendName(s).setPriority(a.valueOf(v));
        if(s1 != null) {
            d0.setExtras(Base64.decode(s1, 0));
        }
        I.getInstance().getUploader().upload(d0.build(), v1, new m3.a(0));
    }
}

