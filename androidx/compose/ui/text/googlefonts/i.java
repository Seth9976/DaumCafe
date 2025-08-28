package androidx.compose.ui.text.googlefonts;

import D0.h;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.ui.text.font.a;
import androidx.compose.ui.text.font.b;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.s;

public final class i implements a {
    public static final int $stable;
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final Handler access$asyncHandlerForCurrentThreadOrMainIfNoLooper(i i0) {
        i0.getClass();
        Looper looper0 = Looper.myLooper();
        if(looper0 == null) {
            looper0 = Looper.getMainLooper();
        }
        return k.INSTANCE.createAsync(looper0);
    }

    @Override  // androidx.compose.ui.text.font.a
    public Object awaitLoad(Context context0, b b0, d d0) {
        return this.awaitLoad$ui_text_google_fonts_release(context0, b0, androidx.compose.ui.text.googlefonts.a.INSTANCE, d0);
    }

    public final Object awaitLoad$ui_text_google_fonts_release(Context context0, b b0, c c0, d d0) {
        if(!(b0 instanceof f)) {
            throw new IllegalArgumentException(("Only GoogleFontImpl supported (actual " + b0 + ')').toString());
        }
        h h0 = ((f)b0).toFontRequest();
        int v = ((f)b0).toTypefaceStyle();
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        androidx.compose.ui.text.googlefonts.h h1 = new androidx.compose.ui.text.googlefonts.h(s0, b0);
        ((androidx.compose.ui.text.googlefonts.a)c0).requestFont(context0, h0, v, i.access$asyncHandlerForCurrentThreadOrMainIfNoLooper(i.INSTANCE), h1);
        Object object0 = s0.getResult();
        if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    @Override  // androidx.compose.ui.text.font.a
    public Typeface loadBlocking(Context context0, b b0) {
        throw new IllegalStateException(("GoogleFont only support async loading: " + b0).toString());
    }
}

