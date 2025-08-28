package F2;

import android.app.ActivityManager;
import android.content.Context;
import android.text.format.Formatter;
import android.util.Log;

public final class v {
    public final int a;
    public final int b;
    public final int c;

    public v(s s0) {
        super();
        Context context0 = s0.a;
        ActivityManager activityManager0 = s0.b;
        int v = activityManager0.isLowRamDevice() ? s0.h / 2 : s0.h;
        this.c = v;
        float f = s0.f;
        float f1 = s0.g;
        int v1 = activityManager0.getMemoryClass();
        if(activityManager0.isLowRamDevice()) {
            f = f1;
        }
        int v2 = Math.round(((float)(v1 * 0x100000)) * f);
        int v3 = s0.c.getWidthPixels();
        float f2 = (float)(s0.c.getHeightPixels() * v3 * 4);
        int v4 = Math.round(s0.e * f2);
        int v5 = Math.round(f2 * s0.d);
        int v6 = v2 - v;
        int v7 = v5 + v4;
        if(v7 <= v6) {
            this.b = v5;
            this.a = v4;
        }
        else {
            float f3 = s0.d;
            float f4 = ((float)v6) / (s0.e + f3);
            this.b = Math.round(f3 * f4);
            this.a = Math.round(f4 * s0.e);
        }
        if(Log.isLoggable("MemorySizeCalculator", 3)) {
            Log.d("MemorySizeCalculator", "Calculation complete, Calculated memory cache size: " + Formatter.formatFileSize(context0, ((long)this.b)) + ", pool size: " + Formatter.formatFileSize(context0, ((long)this.a)) + ", byte array size: " + Formatter.formatFileSize(context0, ((long)v)) + ", memory class limited? " + (v7 > v2) + ", max size: " + Formatter.formatFileSize(context0, ((long)v2)) + ", memoryClass: " + activityManager0.getMemoryClass() + ", isLowMemoryDevice: " + activityManager0.isLowRamDevice());
        }
    }

    public int getArrayPoolSizeInBytes() {
        return this.c;
    }

    public int getBitmapPoolSize() {
        return this.a;
    }

    public int getMemoryCacheSize() {
        return this.b;
    }
}

