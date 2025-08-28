package net.daum.android.cafe.appwidget.popular;

import U7.l;
import U7.q;
import android.content.Context;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.glance.appwidget.lazy.LazyListKt;
import androidx.glance.layout.PaddingKt;
import androidx.glance.layout.RowKt;
import androidx.glance.layout.SpacerKt;
import androidx.glance.layout.f;
import androidx.glance.layout.t;
import androidx.glance.layout.u;
import androidx.glance.layout.v;
import androidx.glance.text.TextKt;
import androidx.glance.text.g;
import androidx.glance.text.m;
import androidx.glance.y;
import f1.c;
import g0.E;
import g0.F;
import g0.j;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.popular.PopularPage;

public final class e implements q {
    public final int b;
    public final PopularPage c;

    public e(PopularPage popularPage0, int v) {
        this.b = v;
        this.c = popularPage0;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        if(this.b != 0) {
            ((Integer)object2).intValue();
            A.checkNotNullParameter(((t)object0), "$this$Row");
            y y0 = PaddingKt.padding-qDBjuR0$default(y.Companion, 10.0f, 0.0f, 0.0f, 0.0f, 14, null);
            String s = ((Context)((s)(((o)object1))).consume(AndroidCompositionLocals_androidKt.getLocalContext())).getString(Z0.popular);
            A.checkNotNullExpressionValue(s, "getString(...)");
            TextKt.Text(s, y0, new m(c.ColorProvider(Q0.type_1), E.box-impl(F.getSp(18)), g.box-impl(g.Companion.getBold-WjrlUT0()), null, null, null, null, 120, null), 1, ((s)(((o)object1))), 0xC00, 0);
            SpacerKt.Spacer(((u)(((t)object0))).defaultWeight(y.Companion), ((s)(((o)object1))), 0, 0);
            TextKt.Text(this.c.getCategory().getCategoryTitle(((Context)((s)(((o)object1))).consume(AndroidCompositionLocals_androidKt.getLocalContext()))), null, new m(c.ColorProvider(Q0.type_2), E.box-impl(F.getSp(13)), g.box-impl(g.Companion.getBold-WjrlUT0()), null, null, null, null, 120, null), 0, ((s)(((o)object1))), 0, 10);
            return L.INSTANCE;
        }
        ((Integer)object2).intValue();
        A.checkNotNullParameter(((androidx.glance.layout.g)object0), "$this$Column");
        y y1 = PaddingKt.padding-qDBjuR0$default(v.fillMaxWidth(y.Companion), 0.0f, 0.0f, 0.0f, 4.0f, 7, null);
        PopularPage popularPage0 = this.c;
        boolean z = true;
        a a0 = b.rememberComposableLambda(0x2FE3E1E4, true, new e(popularPage0, 1), ((o)object1), 54);
        RowKt.Row-lMAjyxE(y1, 0, f.Companion.getCenterVertically-mnfRV0w(), a0, ((o)object1), 0xC00, 2);
        if(j.compareTo-0680j_4(g0.q.getWidth-D9Ej5fM(((g0.q)((s)(((o)object1))).consume(androidx.glance.m.getLocalSize())).unbox-impl()), g0.q.getWidth-D9Ej5fM(PopularWidget.Companion.getBIG_SQUARE-MYxV2XQ())) <= 0) {
            z = false;
        }
        boolean z1 = ((s)(((o)object1))).changedInstance(popularPage0);
        boolean z2 = ((s)(((o)object1))).changed(z);
        Object object3 = ((s)(((o)object1))).rememberedValue();
        if((z1 | z2) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new S9.c(popularPage0, z, 3);
            ((s)(((o)object1))).updateRememberedValue(object3);
        }
        LazyListKt.LazyColumn-EiNPFjs(null, 0, ((l)object3), ((s)(((o)object1))), 0, 3);
        return L.INSTANCE;
    }
}

