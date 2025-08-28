package androidx.work;

import android.util.Log;

public final class y extends z {
    public final int c;

    public y(int v) {
        super(v);
        this.c = v;
    }

    @Override  // androidx.work.z
    public void debug(String s, String s1) {
        if(this.c <= 3) {
            Log.d(s, s1);
        }
    }

    @Override  // androidx.work.z
    public void debug(String s, String s1, Throwable throwable0) {
        if(this.c <= 3) {
            Log.d(s, s1, throwable0);
        }
    }

    @Override  // androidx.work.z
    public void error(String s, String s1) {
        if(this.c <= 6) {
            Log.e(s, s1);
        }
    }

    @Override  // androidx.work.z
    public void error(String s, String s1, Throwable throwable0) {
        if(this.c <= 6) {
            Log.e(s, s1, throwable0);
        }
    }

    @Override  // androidx.work.z
    public void info(String s, String s1) {
        if(this.c <= 4) {
            Log.i(s, s1);
        }
    }

    @Override  // androidx.work.z
    public void info(String s, String s1, Throwable throwable0) {
        if(this.c <= 4) {
            Log.i(s, s1, throwable0);
        }
    }

    @Override  // androidx.work.z
    public void verbose(String s, String s1) {
        if(this.c <= 2) {
            Log.v(s, s1);
        }
    }

    @Override  // androidx.work.z
    public void verbose(String s, String s1, Throwable throwable0) {
        if(this.c <= 2) {
            Log.v(s, s1, throwable0);
        }
    }

    @Override  // androidx.work.z
    public void warning(String s, String s1) {
        if(this.c <= 5) {
            Log.w(s, s1);
        }
    }

    @Override  // androidx.work.z
    public void warning(String s, String s1, Throwable throwable0) {
        if(this.c <= 5) {
            Log.w(s, s1, throwable0);
        }
    }
}

