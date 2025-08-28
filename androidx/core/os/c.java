package androidx.core.os;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;

public final class c {
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void putSize(Bundle bundle0, String s, Size size0) {
        bundle0.putSize(s, size0);
    }

    public static final void putSizeF(Bundle bundle0, String s, SizeF sizeF0) {
        bundle0.putSizeF(s, sizeF0);
    }
}

