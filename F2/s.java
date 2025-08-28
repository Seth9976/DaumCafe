package F2;

import W2.r;
import android.app.ActivityManager;
import android.content.Context;

public final class s {
    public final Context a;
    public final ActivityManager b;
    public final t c;
    public float d;
    public float e;
    public float f;
    public float g;
    public int h;

    public s(Context context0) {
        super();
        this.d = 2.0f;
        this.e = 1.0f;
        this.f = 0.4f;
        this.g = 0.33f;
        this.h = 0x400000;
        this.a = context0;
        ActivityManager activityManager0 = (ActivityManager)context0.getSystemService("activity");
        this.b = activityManager0;
        this.c = new t(context0.getResources().getDisplayMetrics());
        if(activityManager0.isLowRamDevice()) {
            this.e = 0.0f;
        }
    }

    public v build() {
        return new v(this);
    }

    public s setArrayPoolSize(int v) {
        this.h = v;
        return this;
    }

    public s setBitmapPoolScreens(float f) {
        r.checkArgument(f >= 0.0f, "Bitmap pool screens must be greater than or equal to 0");
        this.e = f;
        return this;
    }

    public s setLowMemoryMaxSizeMultiplier(float f) {
        r.checkArgument(f >= 0.0f && f <= 1.0f, "Low memory max size multiplier must be between 0 and 1");
        this.g = f;
        return this;
    }

    public s setMaxSizeMultiplier(float f) {
        r.checkArgument(f >= 0.0f && f <= 1.0f, "Size multiplier must be between 0 and 1");
        this.f = f;
        return this;
    }

    public s setMemoryCacheScreens(float f) {
        r.checkArgument(f >= 0.0f, "Memory cache screens must be greater than or equal to 0");
        this.d = f;
        return this;
    }
}

