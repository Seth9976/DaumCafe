package androidx.compose.ui.text.font;

import kotlin.f;
import kotlin.jvm.internal.s;

public abstract class t {
    public static final int $stable;
    public static final r Companion;
    public final boolean b;
    public static final j c;
    public static final X d;
    public static final X e;
    public static final X f;
    public static final X g;

    static {
        t.Companion = new r(null);
        t.c = new j();
        t.d = new X("sans-serif", "FontFamily.SansSerif");
        t.e = new X("serif", "FontFamily.Serif");
        t.f = new X("monospace", "FontFamily.Monospace");
        t.g = new X("cursive", "FontFamily.Cursive");
    }

    public t(boolean z, s s0) {
        super();
        this.b = z;
    }

    @f
    public final boolean getCanLoadSynchronously() {
        return this.b;
    }

    public static void getCanLoadSynchronously$annotations() {
    }
}

