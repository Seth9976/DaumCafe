package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost;
import net.daum.android.cafe.v5.presentation.screen.composable.util.g;
import net.daum.android.cafe.v5.presentation.screen.composable.util.i;
import net.daum.android.cafe.v5.presentation.screen.composable.util.j;

public final class c implements l {
    public final int b;
    public final Object c;

    public c(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((OcafeShotSearchPost)object0), "it");
                g g0 = new g(((OcafeShotSearchPost)object0).getTableId());
                ((net.daum.android.cafe.v5.presentation.screen.composable.util.l)this.c).navigate(g0);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((OcafeShotSearchPost)object0), "it");
                j j0 = new j(((OcafeShotSearchPost)object0).getTableId(), ((OcafeShotSearchPost)object0).getPostId(), null, 4, null);
                ((net.daum.android.cafe.v5.presentation.screen.composable.util.l)this.c).navigate(j0);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((OcafeShotSearchPost)object0), "it");
                i i0 = new i(((OcafeShotSearchPost)object0).getTableId(), ((OcafeShotSearchPost)object0).getPostId());
                ((net.daum.android.cafe.v5.presentation.screen.composable.util.l)this.c).navigate(i0);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((OcafeShotSearchPost)object0), "it");
                ((l)this.c).invoke(((OcafeShotSearchPost)object0));
                return L.INSTANCE;
            }
        }
    }
}

