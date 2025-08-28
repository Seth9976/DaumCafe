package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.Y0;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class s implements p {
    public final int b;
    public final Object c;
    public final Object d;

    public s(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    public s(w w0, q q0) {
        this.b = 3;
        super();
        this.d = w0;
        this.c = q0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((androidx.compose.runtime.s)(((o)object0))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                ((q)this.c).invoke(((Y0)this.d), ((o)object0), 0);
                return L.INSTANCE;
            }
            case 1: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((androidx.compose.runtime.s)(((o)object0))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                ((q)this.c).invoke(((X0)this.d), ((o)object0), 0);
                return L.INSTANCE;
            }
            case 2: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((androidx.compose.runtime.s)(((o)object0))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                IconKt.Icon-ww6aTOc(((Painter)this.c), ((String)this.d), null, 0L, ((o)object0), 0, 12);
                return L.INSTANCE;
            }
            case 3: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((androidx.compose.runtime.s)(((o)object0))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w0 = ScrollKt.verticalScroll$default(IntrinsicKt.width(((w)this.d), IntrinsicSize.Max), ScrollKt.rememberScrollState(0, ((o)object0), 0, 1), false, null, false, 14, null);
                n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), ((o)object0), 0);
                int v = k.getCurrentCompositeKeyHash(((o)object0), 0);
                androidx.compose.runtime.F f0 = ((androidx.compose.runtime.s)(((o)object0))).getCurrentCompositionLocalMap();
                w w1 = n.materializeModifier(((androidx.compose.runtime.s)(((o)object0))), w0);
                f f1 = androidx.compose.ui.node.g.Companion;
                a a0 = f1.getConstructor();
                if(((androidx.compose.runtime.s)(((o)object0))).getApplier() == null) {
                    k.invalidApplier();
                }
                ((androidx.compose.runtime.s)(((o)object0))).startReusableNode();
                if(((androidx.compose.runtime.s)(((o)object0))).getInserting()) {
                    ((androidx.compose.runtime.s)(((o)object0))).createNode(a0);
                }
                else {
                    ((androidx.compose.runtime.s)(((o)object0))).useNode();
                }
                o o0 = Updater.constructor-impl(((androidx.compose.runtime.s)(((o)object0))));
                p p0 = z.e(f1, o0, n00, o0, f0);
                if(((androidx.compose.runtime.s)o0).getInserting() || !A.areEqual(((androidx.compose.runtime.s)o0).rememberedValue(), v)) {
                    z.w(v, ((androidx.compose.runtime.s)o0), v, p0);
                }
                Updater.set-impl(((androidx.compose.runtime.s)o0), w1, f1.getSetModifier());
                ((q)this.c).invoke(H.INSTANCE, ((androidx.compose.runtime.s)(((o)object0))), 6);
                ((androidx.compose.runtime.s)(((o)object0))).endNode();
                return L.INSTANCE;
            }
            case 4: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((androidx.compose.runtime.s)(((o)object0))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                ((q)this.c).invoke(((H)this.d), ((o)object0), 0);
                return L.INSTANCE;
            }
            default: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((androidx.compose.runtime.s)(((o)object0))).getSkipping()) {
                    ((androidx.compose.runtime.s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                o0.CafeNavigationBar(null, ((NavigationBarTemplate)this.c), null, ((e)this.d), ((o)object0), 0, 5);
                return L.INSTANCE;
            }
        }
    }
}

