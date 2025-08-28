package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.runtime.a2;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;

public abstract class w {
    public static final s createFontFamilyResolver(Context context0) {
        return new FontFamilyResolverImpl(new AndroidFontLoader(context0), f.AndroidFontResolveInterceptor(context0), null, null, null, 28, null);
    }

    public static final s createFontFamilyResolver(Context context0, m m0) {
        return new FontFamilyResolverImpl(new AndroidFontLoader(context0), f.AndroidFontResolveInterceptor(context0), v.getGlobalTypefaceRequestCache(), new FontListFontFamilyTypefaceAdapter(v.getGlobalAsyncTypefaceCache(), m0), null, 16, null);
    }

    public static final s emptyCacheFontFamilyResolver(Context context0) {
        return new FontFamilyResolverImpl(new AndroidFontLoader(context0), null, new TypefaceRequestCache(), new FontListFontFamilyTypefaceAdapter(new AsyncTypefaceCache(), null, 2, null), null, 18, null);
    }

    public static final a2 resolveAsTypeface-Wqqsr6A(s s0, t t0, T t1, int v, int v1) {
        a2 a20 = ((FontFamilyResolverImpl)s0).resolve-DPcqOEQ(t0, t1, v, v1);
        A.checkNotNull(a20, "null cannot be cast to non-null type androidx.compose.runtime.State<android.graphics.Typeface>");
        return a20;
    }

    public static a2 resolveAsTypeface-Wqqsr6A$default(s s0, t t0, T t1, int v, int v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            t0 = null;
        }
        if((v2 & 2) != 0) {
            t1 = T.Companion.getNormal();
        }
        if((v2 & 4) != 0) {
            v = H.Companion.getNormal-_-LCdwA();
        }
        if((v2 & 8) != 0) {
            v1 = J.Companion.getAll-GVVA2EU();
        }
        return w.resolveAsTypeface-Wqqsr6A(s0, t0, t1, v, v1);
    }
}

