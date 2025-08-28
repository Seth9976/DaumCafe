package net.daum.android.cafe.activity.popular.table;

import U7.a;
import U7.l;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.activity.popular.read.b;

public final class p implements U7.p {
    public final PopularTableListLayerFragment b;
    public final a2 c;

    public p(PopularTableListLayerFragment popularTableListLayerFragment0, a2 a20) {
        super();
        this.b = popularTableListLayerFragment0;
        this.c = a20;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        Object object2 = this.c.getValue();
        PopularTableListLayerFragment popularTableListLayerFragment0 = this.b;
        PopularTableListViewModel popularTableListViewModel0 = popularTableListLayerFragment0.getViewModel();
        boolean z = ((s)(((o)object0))).changedInstance(popularTableListViewModel0);
        Object object3 = ((s)(((o)object0))).rememberedValue();
        if(z || object3 == o.Companion.getEmpty()) {
            object3 = new net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment.ComposeView.2.1.1(popularTableListViewModel0);
            ((s)(((o)object0))).updateRememberedValue(object3);
        }
        b b0 = new b(((l)object3), null, 2, null);
        PopularTableListViewModel popularTableListViewModel1 = popularTableListLayerFragment0.getViewModel();
        boolean z1 = ((s)(((o)object0))).changedInstance(popularTableListViewModel1);
        Object object4 = ((s)(((o)object0))).rememberedValue();
        if(z1 || object4 == o.Companion.getEmpty()) {
            object4 = new net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment.ComposeView.2.2.1(popularTableListViewModel1);
            ((s)(((o)object0))).updateRememberedValue(object4);
        }
        PopularTableListViewModel popularTableListViewModel2 = popularTableListLayerFragment0.getViewModel();
        boolean z2 = ((s)(((o)object0))).changedInstance(popularTableListViewModel2);
        Object object5 = ((s)(((o)object0))).rememberedValue();
        if(z2 || object5 == o.Companion.getEmpty()) {
            object5 = new net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment.ComposeView.2.3.1(popularTableListViewModel2);
            ((s)(((o)object0))).updateRememberedValue(object5);
        }
        boolean z3 = ((s)(((o)object0))).changedInstance(popularTableListLayerFragment0);
        Object object6 = ((s)(((o)object0))).rememberedValue();
        if(z3 || object6 == o.Companion.getEmpty()) {
            object6 = new h(popularTableListLayerFragment0, 1);
            ((s)(((o)object0))).updateRememberedValue(object6);
        }
        PopularTableItemListScreenKt.PopularTableItemListScreen(((t)object2), b0, ((a)(((kotlin.reflect.h)object5))), ((a)(((kotlin.reflect.h)object4))), ((l)object6), ((s)(((o)object0))), 0);
        return L.INSTANCE;
    }
}

