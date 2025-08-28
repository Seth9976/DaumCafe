package net.daum.android.cafe.activity.articleview.article.common;

import Ib.W;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.domain.feature.d;

public final class b implements q {
    public final CafeArticleViewFragment b;
    public final W c;
    public final int d;

    public b(CafeArticleViewFragment cafeArticleViewFragment0, W w0, int v) {
        super();
        this.b = cafeArticleViewFragment0;
        this.c = w0;
        this.d = v;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        int v = (int)(((Integer)object2));
        A.checkNotNullParameter(((d)object0), "mainTabBarState");
        CafeArticleViewFragment cafeArticleViewFragment0 = this.b;
        a2 a20 = FlowKt.collectAsStateWithLifecycle(cafeArticleViewFragment0.p().getBottomTabBarState(), null, null, ((o)object1), 0, 3);
        Boolean boolean0 = Boolean.valueOf(((V8.d)a20.getValue()).isVisible());
        W w0 = this.c;
        boolean z = ((s)(((o)object1))).changedInstance(w0);
        boolean z1 = ((s)(((o)object1))).changed(a20);
        int v1 = this.d;
        boolean z2 = ((s)(((o)object1))).changed(v1);
        Object object3 = ((s)(((o)object1))).rememberedValue();
        if((z | z1 | z2) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment.onViewCreated.1.1.1(w0, v1, a20, null);
            ((s)(((o)object1))).updateRememberedValue(object3);
        }
        EffectsKt.LaunchedEffect(boolean0, ((p)object3), ((s)(((o)object1))), 0);
        V8.d d0 = (V8.d)a20.getValue();
        boolean z3 = ((s)(((o)object1))).changedInstance(cafeArticleViewFragment0);
        Object object4 = ((s)(((o)object1))).rememberedValue();
        if(z3 || object4 == o.Companion.getEmpty()) {
            object4 = new c(cafeArticleViewFragment0, 1);
            ((s)(((o)object1))).updateRememberedValue(object4);
        }
        V8.c.ArticleViewBottomTabBar(d0, ((d)object0), ((l)object4), ((s)(((o)object1))), v << 3 & 0x70);
        return L.INSTANCE;
    }
}

