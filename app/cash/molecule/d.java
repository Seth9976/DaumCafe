package app.cash.molecule;

import android.os.Looper;

public abstract class d {
    public static final boolean access$isMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }
}

