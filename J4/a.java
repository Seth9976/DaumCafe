package j4;

import android.os.Looper;
import android.text.TextUtils;

public abstract class a {
    public static void checkArgument(boolean z) {
        if(!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void checkArgument(boolean z, Object object0) {
        if(!z) {
            throw new IllegalArgumentException(String.valueOf(object0));
        }
    }

    public static int checkIndex(int v, int v1, int v2) {
        if(v < v1 || v >= v2) {
            throw new IndexOutOfBoundsException();
        }
        return v;
    }

    public static void checkMainThread() {
        if(Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("Not in applications main thread");
        }
    }

    public static String checkNotEmpty(String s) {
        if(TextUtils.isEmpty(s)) {
            throw new IllegalArgumentException();
        }
        return s;
    }

    public static String checkNotEmpty(String s, Object object0) {
        if(TextUtils.isEmpty(s)) {
            throw new IllegalArgumentException(String.valueOf(object0));
        }
        return s;
    }

    public static Object checkNotNull(Object object0) {
        object0.getClass();
        return object0;
    }

    public static Object checkNotNull(Object object0, Object object1) {
        if(object0 == null) {
            throw new NullPointerException(String.valueOf(object1));
        }
        return object0;
    }

    public static void checkState(boolean z) {
        if(!z) {
            throw new IllegalStateException();
        }
    }

    public static void checkState(boolean z, Object object0) {
        if(!z) {
            throw new IllegalStateException(String.valueOf(object0));
        }
    }

    public static Object checkStateNotNull(Object object0) {
        if(object0 == null) {
            throw new IllegalStateException();
        }
        return object0;
    }

    public static Object checkStateNotNull(Object object0, Object object1) {
        if(object0 == null) {
            throw new IllegalStateException(String.valueOf(object1));
        }
        return object0;
    }
}

