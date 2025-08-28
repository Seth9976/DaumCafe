package androidx.glance.appwidget;

import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.glance.z;
import d1.a;
import d1.c;
import d1.e;
import e1.d;
import f1.j;
import kotlin.jvm.internal.A;

public final class l0 {
    public static final int $stable;
    public static final l0 INSTANCE;

    static {
        l0.INSTANCE = new l0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final k0 colors(o o0, int v) {
        a a0;
        ((s)o0).startReplaceableGroup(0x2ED3F9C5);
        z z0 = z.INSTANCE;
        int v1 = z.$stable;
        if(A.areEqual(z0.getColors(((s)o0), v1), d.INSTANCE)) {
            a0 = new e(e0.glance_default_radio_button);
        }
        else {
            f1.a a1 = z0.getColors(((s)o0), v1).getPrimary();
            f1.a a2 = z0.getColors(((s)o0), v1).getOnSurfaceVariant();
            a0 = c.Companion.createCheckableColorProvider("CheckBoxColors", a1, a2);
        }
        k0 k00 = new k0(a0);
        ((s)o0).endReplaceableGroup();
        return k00;
    }

    public final k0 colors(f1.a a0, f1.a a1) {
        return new k0(c.Companion.createCheckableColorProvider("RadioButtonColors", a0, a1));
    }

    public final k0 colors--OWjLjI(long v, long v1) {
        return this.colors(new j(v, null), new j(v1, null));
    }
}

