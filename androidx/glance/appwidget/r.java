package androidx.glance.appwidget;

import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.glance.z;
import d1.c;
import d1.e;
import e1.d;
import f1.a;
import f1.j;
import kotlin.jvm.internal.A;

public final class r {
    public static final int $stable;
    public static final r INSTANCE;

    static {
        r.INSTANCE = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final p checkBoxColors(a a0, a a1) {
        return new q(c.Companion.createCheckableColorProvider("CheckBoxColors", a0, a1));
    }

    public final p colors(o o0, int v) {
        d1.a a0;
        ((s)o0).startReplaceableGroup(0x81704B4B);
        z z0 = z.INSTANCE;
        int v1 = z.$stable;
        if(A.areEqual(z0.getColors(((s)o0), v1), d.INSTANCE)) {
            a0 = new e(e0.glance_default_check_box);
        }
        else {
            a a1 = z0.getColors(((s)o0), v1).getPrimary();
            a a2 = z0.getColors(((s)o0), v1).getOnSurface();
            a0 = c.Companion.createCheckableColorProvider("CheckBoxColors", a1, a2);
        }
        p p0 = new q(a0);
        ((s)o0).endReplaceableGroup();
        return p0;
    }

    public final p colors(a a0, a a1, o o0, int v) {
        ((s)o0).startReplaceableGroup(0xCB92F263);
        p p0 = this.checkBoxColors(a0, a1);
        ((s)o0).endReplaceableGroup();
        return p0;
    }

    public final p colors-RFnl5yQ(long v, long v1, o o0, int v2) {
        ((s)o0).startReplaceableGroup(837737093);
        j j0 = new j(v, null);
        j j1 = new j(v1, null);
        p p0 = r.INSTANCE.colors(j0, j1, ((s)o0), j.$stable << 3 | (j.$stable | 0x180));
        ((s)o0).endReplaceableGroup();
        return p0;
    }
}

