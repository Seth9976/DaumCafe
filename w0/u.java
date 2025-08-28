package w0;

import android.content.res.TypedArray;
import android.graphics.Typeface;
import kotlin.jvm.internal.A;

public final class u {
    public static final u INSTANCE;

    static {
        u.INSTANCE = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final Typeface getFont(TypedArray typedArray0, int v) {
        Typeface typeface0 = typedArray0.getFont(v);
        A.checkNotNull(typeface0);
        return typeface0;
    }
}

