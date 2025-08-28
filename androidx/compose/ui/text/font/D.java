package androidx.compose.ui.text.font;

import O7.f;
import android.content.Context;
import android.graphics.Typeface;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.s;
import w0.t;

public abstract class d {
    public static final Typeface access$load(h0 h00, Context context0) {
        Typeface typeface0 = t.getFont(context0, h00.getResId());
        A.checkNotNull(typeface0);
        return typeface0;
    }

    public static final Object access$loadAsync(h0 h00, Context context0, kotlin.coroutines.d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        t.getFont(context0, h00.getResId(), new c(s0, h00), null);
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }
}

