package com.bumptech.glide.load.resource.bitmap;

import W2.t;
import android.os.Build.VERSION;
import android.util.Log;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

public final class F {
    public static final boolean BLOCK_HARDWARE_BITMAPS_WHEN_GL_CONTEXT_MIGHT_NOT_BE_INITIALIZED = false;
    public static final boolean HARDWARE_BITMAPS_SUPPORTED = false;
    public static final int NO_MAX_FD_COUNT = -1;
    public final boolean a;
    public final int b;
    public int c;
    public boolean d;
    public final AtomicBoolean e;
    public static final File f;
    public static volatile F g;
    public static volatile int h;

    static {
        F.BLOCK_HARDWARE_BITMAPS_WHEN_GL_CONTEXT_MIGHT_NOT_BE_INITIALIZED = Build.VERSION.SDK_INT < 29;
        F.HARDWARE_BITMAPS_SUPPORTED = true;
        F.f = new File("/proc/self/fd");
        F.h = -1;
    }

    public F() {
        super();
        this.d = true;
        this.e = new AtomicBoolean(false);
        this.a = true;
        this.b = 20000;
    }

    public boolean areHardwareBitmapsBlocked() {
        t.assertMainThread();
        return !this.e.get();
    }

    public void blockHardwareBitmaps() {
        t.assertMainThread();
        this.e.set(false);
    }

    public static F getInstance() {
        if(F.g == null) {
            Class class0 = F.class;
            __monitor_enter(class0);
            try {
                if(F.g == null) {
                    F.g = new F();
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(class0);
                throw throwable0;
            }
            __monitor_exit(class0);
        }
        return F.g;
    }

    public boolean isHardwareConfigAllowed(int v, int v1, boolean z, boolean z1) {
        if(!z) {
            if(Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if(!this.a) {
            if(Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by device model");
            }
            return false;
        }
        if(!F.HARDWARE_BITMAPS_SUPPORTED) {
            if(Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        }
        if(F.BLOCK_HARDWARE_BITMAPS_WHEN_GL_CONTEXT_MIGHT_NOT_BE_INITIALIZED && !this.e.get()) {
            if(Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        }
        if(z1) {
            if(Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        if(v < 0) {
            if(Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because width is too small");
            }
            return false;
        }
        if(v1 < 0) {
            if(Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because height is too small");
            }
            return false;
        }
        __monitor_enter(this);
        try {
            int v2 = this.c + 1;
            this.c = v2;
            if(v2 >= 50) {
                this.c = 0;
                String[] arr_s = F.f.list();
                int v3 = F.h == -1 ? this.b : F.h;
                boolean z2 = ((long)arr_s.length) < ((long)v3);
                this.d = z2;
                if(!z2 && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we\'re over the file descriptor limit, file descriptors " + arr_s.length + ", limit " + ((long)v3));
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        if(!this.d) {
            if(Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
            }
            return false;
        }
        return true;
    }

    public void unblockHardwareBitmaps() {
        t.assertMainThread();
        this.e.set(true);
    }
}

