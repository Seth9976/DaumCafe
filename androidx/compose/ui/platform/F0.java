package androidx.compose.ui.platform;

import android.os.Looper;
import android.view.Choreographer;
import androidx.core.os.m;

public final class f0 extends ThreadLocal {
    @Override
    public Object initialValue() {
        Choreographer choreographer0 = Choreographer.getInstance();
        Looper looper0 = Looper.myLooper();
        if(looper0 == null) {
            throw new IllegalStateException("no Looper on this thread");
        }
        i0 i00 = new i0(choreographer0, m.createAsync(looper0), null);
        return i00.plus(i00.getFrameClock());
    }
}

