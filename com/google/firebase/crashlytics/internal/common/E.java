package com.google.firebase.crashlytics.internal.common;

import I5.g;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

public final class e {
    public final Float a;
    public final boolean b;

    public e(Float float0, boolean z) {
        super();
        this.b = z;
        this.a = float0;
    }

    public static e get(Context context0) {
        boolean z = false;
        try {
            Intent intent0 = context0.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if(intent0 != null) {
                switch(intent0.getIntExtra("status", -1)) {
                    case 2: 
                    case 5: {
                        z = true;
                    }
                }
                int v = intent0.getIntExtra("level", -1);
                int v1 = intent0.getIntExtra("scale", -1);
                if(v != -1 && v1 != -1) {
                    return new e(((float)(((float)v) / ((float)v1))), z);
                }
            }
        }
        catch(IllegalStateException illegalStateException0) {
            g.getLogger().e("An error occurred getting battery state.", illegalStateException0);
            return new e(null, z);
        }
        return new e(null, z);
    }

    public Float getBatteryLevel() {
        return this.a;
    }

    public int getBatteryVelocity() {
        if(this.b) {
            Float float0 = this.a;
            if(float0 != null) {
                return ((double)(((float)float0))) < 0.99 ? 2 : 3;
            }
        }
        return 1;
    }
}

