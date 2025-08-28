package net.daum.android.cafe.activity.comment;

import U7.l;
import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import id.a;
import id.b;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.domain.feature.d;

public final class v implements q {
    public final CommentsFragment b;

    public v(CommentsFragment commentsFragment0) {
        super();
        this.b = commentsFragment0;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        int v = (int)(((Integer)object2));
        A.checkNotNullParameter(((d)object0), "mainTabBarState");
        CommentsFragment commentsFragment0 = this.b;
        b b0 = (b)FlowKt.collectAsStateWithLifecycle(commentsFragment0.n().getBottomTabBarState(), null, null, ((o)object1), 0, 3).getValue();
        boolean z = ((s)(((o)object1))).changedInstance(commentsFragment0);
        Object object3 = ((s)(((o)object1))).rememberedValue();
        if(z || object3 == o.Companion.getEmpty()) {
            object3 = new f(commentsFragment0, 3);
            ((s)(((o)object1))).updateRememberedValue(object3);
        }
        a.CommentsBottomTabBar(b0, ((d)object0), ((l)object3), ((s)(((o)object1))), v << 3 & 0x70);
        return L.INSTANCE;
    }
}

