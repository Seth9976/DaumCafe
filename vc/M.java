package Vc;

import U7.l;
import U7.q;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import java.util.List;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.external.tiara.n;

public abstract class m {
    public static final void HomeHeaderContent(List list0, boolean z, l l0, o o0, int v) {
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(l0, "onListAction");
        o o1 = ((s)o0).startRestartGroup(0xB8AE8D08);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(list0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(z) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            m.a(b.rememberComposableLambda(753501749, true, new f(list0, z, l0, ((n)((s)o1).consume(TiaraSectionKt.getLocalTiaraSection()))), ((s)o1), 54), ((s)o1), 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new g(list0, z, l0, v, 0));
        }
    }

    public static final void HomeHeaderPlaceholderItem(o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(-2084950636);
        if(v != 0 || !((s)o1).getSkipping()) {
            m.a(a.INSTANCE.getLambda$-1091630719$app_prodRelease(), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.f(v, 3));
        }
    }

    public static final void a(q q0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x32429900);
        if((((v & 6) == 0 ? (((s)o1).changedInstance(q0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            Wc.o.HomeLayout-X-z6DiA(null, Wc.l.INSTANCE.contentPadding-ixp7dh8(0.0f, 0.0f, o1, 390, 2), null, 0L, 0L, null, null, b.rememberComposableLambda(1687238803, true, new j(q0, 0), o1, 54), o1, 0xC00000, 0x7D);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new k(q0, v, 0));
        }
    }
}

