package androidx.compose.ui.graphics.colorspace;

import androidx.collection.Q;
import androidx.collection.w;

public abstract class p {
    public static final Q a;

    static {
        int v = x.Companion.getPerceptual-uksYyKA();
        o o0 = o.Companion.identity$ui_graphics_release(k.INSTANCE.getSrgb());
        int v1 = x.Companion.getPerceptual-uksYyKA();
        int v2 = x.Companion.getPerceptual-uksYyKA();
        o o1 = new o(k.INSTANCE.getSrgb(), k.INSTANCE.getOklab(), v2, null);
        int v3 = x.Companion.getPerceptual-uksYyKA();
        int v4 = x.Companion.getPerceptual-uksYyKA();
        o o2 = new o(k.INSTANCE.getOklab(), k.INSTANCE.getSrgb(), v4, null);
        p.a = w.mutableIntObjectMapOf(k.INSTANCE.getSrgb().getId$ui_graphics_release() | k.INSTANCE.getSrgb().getId$ui_graphics_release() << 6 | v << 12, o0, k.INSTANCE.getSrgb().getId$ui_graphics_release() | k.INSTANCE.getOklab().getId$ui_graphics_release() << 6 | v1 << 12, o1, k.INSTANCE.getOklab().getId$ui_graphics_release() | k.INSTANCE.getSrgb().getId$ui_graphics_release() << 6 | v3 << 12, o2);
    }

    public static final int connectorKey-YBCOT_4(int v, int v1, int v2) {
        return v | v1 << 6 | v2 << 12;
    }

    public static final Q getConnectors() {
        return p.a;
    }
}

