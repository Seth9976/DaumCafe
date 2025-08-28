package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.text.style.TypefaceSpan;

public final class j {
    public static final j INSTANCE;

    static {
        j.INSTANCE = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final TypefaceSpan createTypefaceSpan(Typeface typeface0) {
        return new TypefaceSpan(typeface0);
    }
}

