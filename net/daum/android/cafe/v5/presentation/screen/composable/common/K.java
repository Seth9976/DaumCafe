package net.daum.android.cafe.v5.presentation.screen.composable.common;

import Ad.h;
import Fa.M;
import Tc.e;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.G;
import androidx.compose.foundation.layout.X0;
import androidx.compose.material3.NavigationBarKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.r1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.t;
import androidx.compose.ui.text.k0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.feature.d;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;
import ud.c;

public final class k implements q {
    public final int b;
    public final Object c;
    public final Object d;

    public k(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    public k(String s, String s1) {
        this.b = 2;
        super();
        this.d = s;
        this.c = s1;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((G)object0), "$this$CafeBottomSheetScaffold");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                m.CafeBottomSheetTopBar(((a)this.c), ((String)this.d), ((o)object1), 0);
                return L.INSTANCE;
            }
            case 1: {
                int v4 = (int)(((Integer)object2));
                A.checkNotNullParameter(((X0)object0), "$this$Button");
                if((v4 & 6) == 0) {
                    v4 |= (((s)(((o)object1))).changed(((X0)object0)) ? 4 : 2);
                }
                if((v4 & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(0xB78D250B, true, new net.daum.android.cafe.v5.presentation.screen.composable.common.s(1, ((q)this.d), ((X0)object0)), ((o)object1), 54);
                TextKt.ProvideTextStyle(((k0)this.c), a1, ((o)object1), 0x30);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((X0)object0), "$this$CafeButton");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                t t0 = w.Companion;
                String s = (String)this.d;
                boolean z5 = ((s)(((o)object1))).changed(s);
                Object object5 = ((s)(((o)object1))).rememberedValue();
                if(z5 || object5 == o.Companion.getEmpty()) {
                    object5 = new M(s, 13);
                    ((s)(((o)object1))).updateRememberedValue(object5);
                }
                w w0 = androidx.compose.ui.semantics.q.semantics$default(t0, false, ((l)object5), 1, null);
                TextKt.Text--4IGK_g(((String)this.c), w0, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)(((o)object1))), 0, 0, 0x1FFFC);
                return L.INSTANCE;
            }
            default: {
                int v = (int)(((Integer)object2));
                A.checkNotNullParameter(((X0)object0), "$this$NavigationBar");
                if((v & 6) == 0) {
                    v |= (((s)(((o)object1))).changed(((X0)object0)) ? 4 : 2);
                }
                if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                d d0 = (d)this.c;
                for(Object object3: d0.getMainTabItems()) {
                    MainTab mainTab0 = ((h)object3).component1();
                    boolean z = ((h)object3).component2();
                    boolean z1 = d0.getSelectedTab() == mainTab0;
                    p p0 = (p)this.d;
                    boolean z2 = ((s)(((o)object1))).changed(p0);
                    boolean z3 = ((s)(((o)object1))).changed(mainTab0.ordinal());
                    boolean z4 = ((s)(((o)object1))).changed(z1);
                    Object object4 = ((s)(((o)object1))).rememberedValue();
                    if((z2 | z3 | z4) != 0 || object4 == o.Companion.getEmpty()) {
                        object4 = new e(p0, mainTab0, z1, 1);
                        ((s)(((o)object1))).updateRememberedValue(object4);
                    }
                    androidx.compose.runtime.internal.a a0 = b.rememberComposableLambda(0xF7C1AD0D, true, new b0(mainTab0, z1, z), ((s)(((o)object1))), 54);
                    long v1 = c.INSTANCE.getColors(((s)(((o)object1))), 6).getTabbarMainIcActive(((s)(((o)object1))), 0);
                    long v2 = c.INSTANCE.getColors(((s)(((o)object1))), 6).getTabbarMainIcInactive(((s)(((o)object1))), 0);
                    long v3 = androidx.compose.ui.graphics.b0.Companion.getTransparent-0d7_KjU();
                    NavigationBarKt.NavigationBarItem(((X0)object0), z1, ((a)object4), a0, null, false, null, false, r1.INSTANCE.colors-69fazGs(v1, 0L, v3, v2, 0L, 0L, 0L, ((s)(((o)object1))), r1.$stable << 21 | 0x180, 0x72), net.daum.android.cafe.extension.L.INSTANCE, ((s)(((o)object1))), v & 14 | 0x30000C00, 120);
                }
                return L.INSTANCE;
            }
        }
    }
}

