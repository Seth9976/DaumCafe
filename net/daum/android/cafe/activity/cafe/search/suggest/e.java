package net.daum.android.cafe.activity.cafe.search.suggest;

import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class e implements l {
    public final int b;
    public final f c;

    public e(f f0, int v) {
        this.b = v;
        this.c = f0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            ((Boolean)object0).booleanValue();
            this.c.getSearchHistory();
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((List)object0), "searchHistories");
        ((i)this.c.a).setHistories(((List)object0));
        return L.INSTANCE;
    }
}

