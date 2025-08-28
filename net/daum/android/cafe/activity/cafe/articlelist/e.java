package net.daum.android.cafe.activity.cafe.articlelist;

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
import p9.a;
import p9.b;

public final class e implements q {
    public final ArticleListViewModel b;
    public final ArticleListFragment c;
    public final int d;

    public e(ArticleListViewModel articleListViewModel0, ArticleListFragment articleListFragment0, int v) {
        super();
        this.b = articleListViewModel0;
        this.c = articleListFragment0;
        this.d = v;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        int v = (int)(((Integer)object2));
        A.checkNotNullParameter(((d)object0), "mainTabBarState");
        a2 a20 = FlowKt.collectAsStateWithLifecycle(this.b.getBottomTabBarState(), null, null, ((o)object1), 0, 3);
        Boolean boolean0 = Boolean.valueOf(((b)a20.getValue()).isVisible());
        ArticleListFragment articleListFragment0 = this.c;
        boolean z = ((s)(((o)object1))).changedInstance(articleListFragment0);
        boolean z1 = ((s)(((o)object1))).changed(a20);
        int v1 = this.d;
        boolean z2 = ((s)(((o)object1))).changed(v1);
        Object object3 = ((s)(((o)object1))).rememberedValue();
        if((z | z1 | z2) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new ArticleListFragment.initObserve.3.6.1.1(articleListFragment0, v1, a20, null);
            ((s)(((o)object1))).updateRememberedValue(object3);
        }
        EffectsKt.LaunchedEffect(boolean0, ((p)object3), ((s)(((o)object1))), 0);
        b b0 = (b)a20.getValue();
        boolean z3 = ((s)(((o)object1))).changedInstance(articleListFragment0);
        Object object4 = ((s)(((o)object1))).rememberedValue();
        if(z3 || object4 == o.Companion.getEmpty()) {
            object4 = new net.daum.android.cafe.activity.cafe.articlelist.d(articleListFragment0, 4);
            ((s)(((o)object1))).updateRememberedValue(object4);
        }
        a.CafeHomeBottomTabBar(b0, ((d)object0), ((l)object4), ((s)(((o)object1))), v << 3 & 0x70);
        return L.INSTANCE;
    }
}

