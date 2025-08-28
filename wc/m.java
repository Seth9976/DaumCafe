package Wc;

import U7.a;
import U7.p;
import U7.q;
import Vc.u0;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.F;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.H;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.k;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.g;
import androidx.compose.ui.input.nestedscroll.b;
import androidx.compose.ui.layout.n0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.platform.W0;
import androidx.compose.ui.semantics.l;
import androidx.compose.ui.t;
import androidx.compose.ui.w;
import androidx.room.S;
import com.google.common.base.z;
import kotlin.L;
import kotlin.h;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendCafeItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendTableItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyColumnKt;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.c0;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.l0;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.y;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable.e;

public final class m implements q {
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public m(q q0, O0 o00, q q1, q q2) {
        this.b = 0;
        super();
        this.c = q0;
        this.f = o00;
        this.d = q1;
        this.e = q2;
    }

    public m(Object object0, Object object1, Object object2, h h0, int v) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        this.e = object2;
        this.f = h0;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        switch(this.b) {
            case 0: {
                int v = (int)(((Integer)object2));
                A.checkNotNullParameter(((G)object0), "$this$Card");
                if((v & 6) == 0) {
                    v |= (((s)(((o)object1))).changed(((G)object0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                q q0 = (q)this.c;
                if(q0 == null) {
                    ((s)(((o)object1))).startReplaceGroup(0x9CE47994);
                    i1.Spacer(SizeKt.height-3ABfNKs(w.Companion, 24.0f), ((s)(((o)object1))), 6);
                }
                else {
                    ((s)(((o)object1))).startReplaceGroup(-1662786026);
                    q0.invoke(((G)object0), ((s)(((o)object1))), ((int)(v & 14)));
                }
                ((s)(((o)object1))).endReplaceGroup();
                t t0 = w.Companion;
                w w1 = PaddingKt.padding(t0, ((O0)this.f));
                n0 n00 = F.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), g.Companion.getStart(), ((o)object1), 0);
                int v1 = k.getCurrentCompositeKeyHash(((o)object1), 0);
                androidx.compose.runtime.F f0 = ((s)(((o)object1))).getCurrentCompositionLocalMap();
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
                ((q)this.d).invoke(H.INSTANCE, ((s)(((o)object1))), 6);
                ((s)(((o)object1))).endNode();
                q q1 = (q)this.e;
                if(q1 != null) {
                    ((s)(((o)object1))).startReplaceGroup(0x9CE797B5);
                    q1.invoke(((G)object0), ((s)(((o)object1))), ((int)(v & 14)));
                    ((s)(((o)object1))).endReplaceGroup();
                    return L.INSTANCE;
                }
                ((s)(((o)object1))).startReplaceGroup(0x9CE82EF4);
                i1.Spacer(SizeKt.height-3ABfNKs(t0, 24.0f), ((s)(((o)object1))), 6);
                ((s)(((o)object1))).endReplaceGroup();
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object2).intValue();
                A.checkNotNullParameter(((w)object0), "$this$composed");
                ((s)(((o)object1))).startReplaceGroup(-2020897495);
                t t1 = w.Companion;
                androidx.compose.foundation.interaction.o o1 = (androidx.compose.foundation.interaction.o)this.c;
                if(o1 == null) {
                    ((s)(((o)object1))).startReplaceGroup(-2000556334);
                    Object object4 = ((s)(((o)object1))).rememberedValue();
                    if(object4 == o.Companion.getEmpty()) {
                        object4 = androidx.compose.foundation.interaction.n.MutableInteractionSource();
                        ((s)(((o)object1))).updateRememberedValue(object4);
                    }
                    o1 = (androidx.compose.foundation.interaction.o)object4;
                }
                else {
                    ((s)(((o)object1))).startReplaceGroup(0xD2DCF4A5);
                }
                ((s)(((o)object1))).endReplaceGroup();
                Object object5 = ((w)object0).then(ClickableKt.clickable-O2vRcR0$default(t1, o1, null, false, ((String)this.d), ((l)this.e), ((a)this.f), 4, null));
                ((s)(((o)object1))).endReplaceGroup();
                return object5;
            }
            case 2: {
                A.checkNotNullParameter(((G)object0), "$this$HomeLayout");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                c0.c(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), ((HomeRecommendCafeItem)this.c), ((U7.l)this.d), ((U7.l)this.e), ((a)this.f), ((o)object1), 6);
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((G)object0), "$this$HomeLayout");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                l0.a(SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null), ((HomeRecommendTableItem)this.c).getTables(), ((U7.l)this.d), ((U7.l)this.e), ((a)this.f), ((o)object1), 6);
                return L.INSTANCE;
            }
            case 4: {
                A.checkNotNullParameter(((C)object0), "$this$CafePullRefreshContent");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w3 = b.nestedScroll$default(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), W0.rememberNestedScrollInteropConnection(null, ((o)object1), 0, 1), null, 2, null);
                a a1 = (a)this.e;
                boolean z2 = ((s)(((o)object1))).changed(a1);
                Object object6 = ((s)(((o)object1))).rememberedValue();
                if(z2 || object6 == o.Companion.getEmpty()) {
                    object6 = new S(a1, 11);
                    ((s)(((o)object1))).updateRememberedValue(object6);
                }
                Tc.l l2 = (Tc.l)this.d;
                androidx.compose.runtime.internal.a a2 = androidx.compose.runtime.internal.b.rememberComposableLambda(1672293302, true, new u0(l2, 20), ((s)(((o)object1))), 54);
                U7.l l3 = (U7.l)this.f;
                boolean z3 = ((s)(((o)object1))).changed(l3);
                Object object7 = ((s)(((o)object1))).rememberedValue();
                if(z3 || object7 == o.Companion.getEmpty()) {
                    object7 = new y(l3, 5);
                    ((s)(((o)object1))).updateRememberedValue(object7);
                }
                CafeLazyColumnKt.CafeLazyColumn(w3, ((LazyListState)this.c), l2, false, null, ((U7.l)object6), null, a2, ((p)object7), ((s)(((o)object1))), 0xC00000, 88);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((C)object0), "$this$CafePullRefreshContent");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                w w0 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
                U7.l l0 = (U7.l)this.e;
                boolean z = ((s)(((o)object1))).changed(l0);
                U7.l l1 = (U7.l)this.f;
                boolean z1 = ((s)(((o)object1))).changed(l1);
                Object object3 = ((s)(((o)object1))).rememberedValue();
                if((z | z1) != 0 || object3 == o.Companion.getEmpty()) {
                    object3 = new e(l0, l1, 1);
                    ((s)(((o)object1))).updateRememberedValue(object3);
                }
                CafeLazyColumnKt.CafeLazyColumn(w0, ((LazyListState)this.c), ((Tc.l)this.d), false, null, null, null, null, ((p)object3), ((s)(((o)object1))), 6, 0xF8);
                return L.INSTANCE;
            }
        }
    }
}

