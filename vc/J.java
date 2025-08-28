package Vc;

import U7.a;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.w;
import com.google.common.base.z;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class j implements q {
    public final int b;
    public final q c;

    public j(q q0, int v) {
        this.b = v;
        this.c = q0;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((G)object0), "$this$HomeLayout");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.spacedBy-0680j_4(24.0f), g.Companion.getStart(), ((o)object1), 6);
                int v1 = k.getCurrentCompositeKeyHash(((o)object1), 0);
                androidx.compose.runtime.F f0 = ((s)(((o)object1))).getCurrentCompositionLocalMap();
                w w0 = n.materializeModifier(((s)(((o)object1))), w.Companion);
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
                Updater.set-impl(((s)o0), w0, f1.getSetModifier());
                this.c.invoke(H.INSTANCE, ((s)(((o)object1))), 6);
                ((s)(((o)object1))).endNode();
                return L.INSTANCE;
            }
            case 1: {
                int v2 = (int)(((Integer)object2));
                A.checkNotNullParameter(((b)object0), "$this$item");
                if((v2 & 6) == 0) {
                    v2 |= (((s)(((o)object1))).changed(((b)object0)) ? 4 : 2);
                }
                if((v2 & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                this.c.invoke(((b)object0), ((o)object1), ((int)(v2 & 14)));
                return L.INSTANCE;
            }
            case 2: {
                int v3 = (int)(((Integer)object2));
                A.checkNotNullParameter(((b)object0), "$this$item");
                if((v3 & 6) == 0) {
                    v3 |= (((s)(((o)object1))).changed(((b)object0)) ? 4 : 2);
                }
                if((v3 & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                this.c.invoke(((b)object0), ((o)object1), ((int)(v3 & 14)));
                return L.INSTANCE;
            }
            case 3: {
                int v4 = (int)(((Integer)object2));
                A.checkNotNullParameter(((b)object0), "$this$item");
                if((v4 & 6) == 0) {
                    v4 |= (((s)(((o)object1))).changed(((b)object0)) ? 4 : 2);
                }
                if((v4 & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                this.c.invoke(((b)object0), ((o)object1), ((int)(v4 & 14)));
                return L.INSTANCE;
            }
            default: {
                int v = (int)(((Integer)object2));
                A.checkNotNullParameter(((b)object0), "$this$item");
                if((v & 6) == 0) {
                    v |= (((s)(((o)object1))).changed(((b)object0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                this.c.invoke(((b)object0), ((o)object1), ((int)(v & 14)));
                return L.INSTANCE;
            }
        }
    }
}

