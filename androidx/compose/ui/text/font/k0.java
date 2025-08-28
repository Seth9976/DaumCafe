package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import i0.a;

public final class k0 {
    public static final k0 INSTANCE;
    public static final ThreadLocal a;

    static {
        k0.INSTANCE = new k0();  // 初始化器: Ljava/lang/Object;-><init>()V
        k0.a = new ThreadLocal();
    }

    public final Typeface setFontVariationSettings(Typeface typeface0, P p0, Context context0) {
        if(typeface0 == null) {
            return null;
        }
        if(p0.getSettings().isEmpty()) {
            return typeface0;
        }
        ThreadLocal threadLocal0 = k0.a;
        Paint paint0 = (Paint)threadLocal0.get();
        if(paint0 == null) {
            paint0 = new Paint();
            threadLocal0.set(paint0);
        }
        paint0.setTypeface(typeface0);
        paint0.setFontVariationSettings(a.fastJoinToString$default(p0.getSettings(), null, null, null, 0, null, new TypefaceCompatApi26.toAndroidString.1(g0.a.Density(context0)), 0x1F, null));
        return paint0.getTypeface();
    }
}

