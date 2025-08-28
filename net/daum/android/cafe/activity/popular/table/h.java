package net.daum.android.cafe.activity.popular.table;

import U7.a;
import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.popular.PopularContent;
import net.daum.android.cafe.v5.presentation.screen.composable.util.i;

public final class h implements l {
    public final int b;
    public final Object c;

    public h(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((PopularContent)object0), "popularContent");
            ((PopularTableListLayerFragment)this.c).getViewModel().setRead(((PopularContent)object0));
            net.daum.android.cafe.v5.presentation.screen.composable.util.l l0 = ((PopularTableListLayerFragment)this.c).getNavigator();
            Long long0 = ((PopularContent)object0).getTableId();
            A.checkNotNull(long0);
            String s = ((PopularContent)object0).getPostId();
            A.checkNotNull(s);
            l0.navigate(new i(((long)long0), s));
            return L.INSTANCE;
        }
        Integer integer0 = (Integer)object0;
        ((a)this.c).invoke();
        return L.INSTANCE;
    }
}

