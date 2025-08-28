package Vc;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.W0;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.F;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.d;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.Z;

public final class p0 implements q {
    public final int b;
    public final boolean c;
    public final boolean d;

    public p0(int v, boolean z, boolean z1) {
        this.b = v;
        this.c = z;
        this.d = z1;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        if(this.b != 0) {
            int v = (int)(((Integer)object2));
            A.checkNotNullParameter(((X0)object0), "$this$HomeTopLayout");
            if((v & 6) == 0) {
                v |= (((s)(((o)object1))).changed(((X0)object0)) ? 4 : 2);
            }
            if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                ((s)(((o)object1))).skipToGroupEnd();
                return L.INSTANCE;
            }
            t t0 = w.Companion;
            w w0 = SizeKt.fillMaxWidth$default(t0, 0.0f, 1, null);
            d d0 = g.Companion;
            w w1 = ((X0)object0).align(w0, d0.getBottom());
            n0 n00 = W0.rowMeasurePolicy(Arrangement.INSTANCE.spacedBy-D5KLDUw(12.0f, d0.getCenterHorizontally()), d0.getTop(), ((o)object1), 54);
            int v1 = k.getCurrentCompositeKeyHash(((o)object1), 0);
            F f0 = ((s)(((o)object1))).getCurrentCompositionLocalMap();
            w w2 = n.materializeModifier(((s)(((o)object1))), w1);
            f f1 = androidx.compose.ui.node.g.Companion;
            a a0 = f1.getConstructor();
            if(((s)(((o)object1))).getApplier() == null) {
                k.invalidApplier();
            }
            ((s)(((o)object1))).startReusableNode();
            if(((s)(((o)object1))).getInserting()) {
                ((s)(((o)object1))).createNode(a0);
            }
            else {
                ((s)(((o)object1))).useNode();
            }
            o o0 = Updater.constructor-impl(((s)(((o)object1))));
            p p0 = z.e(f1, o0, n00, o0, f0);
            if(((s)o0).getInserting() || !A.areEqual(((s)o0).rememberedValue(), v1)) {
                z.w(v1, ((s)o0), v1, p0);
            }
            Updater.set-impl(((s)o0), w2, f1.getSetModifier());
            TextKt.Text--4IGK_g(Z.k.stringResource(Z0.HomeFragment_top_unknown_error_left, ((s)(((o)object1))), 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)(((o)object1))), 0, 0, 0x1FFFE);
            Z.CafeLottieAnimation(Y0.INSTANCE.align(t0, d0.getBottom()), (this.c ? net.daum.android.cafe.Y0.lt_logout_dark : net.daum.android.cafe.Y0.lt_logout_light), this.d, false, 1, null, d0.getBottomCenter(), ((s)(((o)object1))), 0x186C00, 0x20);
            TextKt.Text--4IGK_g(Z.k.stringResource(Z0.HomeFragment_top_unknown_error_right, ((s)(((o)object1))), 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)(((o)object1))), 0, 0, 0x1FFFE);
            ((s)(((o)object1))).endNode();
            return L.INSTANCE;
        }
        int v2 = (int)(((Integer)object2));
        A.checkNotNullParameter(((X0)object0), "$this$HomeTopLayout");
        if((v2 & 6) == 0) {
            v2 |= (((s)(((o)object1))).changed(((X0)object0)) ? 4 : 2);
        }
        if((v2 & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        Z.CafeLottieAnimation(((X0)object0).align(SizeKt.fillMaxHeight$default(w.Companion, 0.0f, 1, null), g.Companion.getBottom()), (this.c ? net.daum.android.cafe.Y0.lt_logout_dark : net.daum.android.cafe.Y0.lt_logout_light), this.d, false, 1, null, g.Companion.getBottomCenter(), ((o)object1), 0x186C00, 0x20);
        return L.INSTANCE;
    }
}

