package androidx.compose.ui.input.pointer;

import android.view.PointerIcon;

public abstract class w {
    public static final b a;
    public static final b b;
    public static final b c;
    public static final b d;

    static {
        w.a = new b(1000);
        w.b = new b(1007);
        w.c = new b(0x3F0);
        w.d = new b(1002);
    }

    public static final t PointerIcon(int v) {
        return new b(v);
    }

    public static final t PointerIcon(PointerIcon pointerIcon0) {
        return new a(pointerIcon0);
    }

    public static final t getPointerIconCrosshair() {
        return w.b;
    }

    public static final t getPointerIconDefault() {
        return w.a;
    }

    public static final t getPointerIconHand() {
        return w.d;
    }

    public static final t getPointerIconText() {
        return w.c;
    }
}

