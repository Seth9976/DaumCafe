package androidx.compose.runtime;

import android.os.Looper;
import android.util.Log;
import androidx.compose.runtime.snapshots.x;
import kotlin.f;
import kotlin.l;
import kotlin.n;

public abstract class b {
    public static final l a;
    public static final long b;

    static {
        long v;
        b.a = n.lazy(ActualAndroid_androidKt.DefaultMonotonicFrameClock.2.INSTANCE);
        try {
            v = -1L;
            v = Looper.getMainLooper().getThread().getId();
        }
        catch(Exception unused_ex) {
        }
        b.b = v;
    }

    public static final y0 createSnapshotMutableDoubleState(double f) {
        return new ParcelableSnapshotMutableDoubleState(f);
    }

    public static final z0 createSnapshotMutableFloatState(float f) {
        return new ParcelableSnapshotMutableFloatState(f);
    }

    public static final A0 createSnapshotMutableIntState(int v) {
        return new ParcelableSnapshotMutableIntState(v);
    }

    public static final B0 createSnapshotMutableLongState(long v) {
        return new ParcelableSnapshotMutableLongState(v);
    }

    public static final x createSnapshotMutableState(Object object0, M1 m10) {
        return new ParcelableSnapshotMutableState(object0, m10);
    }

    public static final u0 getDefaultMonotonicFrameClock() {
        return (u0)b.a.getValue();
    }

    @f
    public static void getDefaultMonotonicFrameClock$annotations() {
    }

    public static final long getMainThreadId() {
        return b.b;
    }

    public static final void logError(String s, Throwable throwable0) {
        Log.e("ComposeInternal", s, throwable0);
    }
}

