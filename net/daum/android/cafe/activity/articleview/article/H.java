package net.daum.android.cafe.activity.articleview.article;

import U7.l;
import U7.q;
import V8.c;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.domain.feature.d;

public final class h implements q {
    public final ArticleViewFragment b;

    public h(ArticleViewFragment articleViewFragment0) {
        super();
        this.b = articleViewFragment0;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        int v = (int)(((Integer)object2));
        A.checkNotNullParameter(((d)object0), "mainTabBarState");
        ArticleViewFragment articleViewFragment0 = this.b;
        V8.d d0 = (V8.d)FlowKt.collectAsStateWithLifecycle(articleViewFragment0.n().getBottomTabBarState(), null, null, ((o)object1), 0, 3).getValue();
        boolean z = ((s)(((o)object1))).changedInstance(articleViewFragment0);
        Object object3 = ((s)(((o)object1))).rememberedValue();
        if(z || object3 == o.Companion.getEmpty()) {
            object3 = new net.daum.android.cafe.activity.articleview.article.d(articleViewFragment0, 1);
            ((s)(((o)object1))).updateRememberedValue(object3);
        }
        c.ArticleViewBottomTabBar(d0, ((d)object0), ((l)object3), ((s)(((o)object1))), v << 3 & 0x70);
        return L.INSTANCE;
    }
}

