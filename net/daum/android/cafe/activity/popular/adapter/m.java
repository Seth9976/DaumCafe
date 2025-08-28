package net.daum.android.cafe.activity.popular.adapter;

import Fa.H;
import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;

public final class m implements p {
    public final PopularListAdapter b;

    public m(PopularListAdapter popularListAdapter0) {
        super();
        this.b = popularListAdapter0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        PopularListAdapter popularListAdapter0 = this.b;
        boolean z = ((s)(((o)object0))).changedInstance(popularListAdapter0);
        Object object2 = ((s)(((o)object0))).rememberedValue();
        if(z || object2 == o.Companion.getEmpty()) {
            object2 = new net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.7.1.1(popularListAdapter0);
            ((s)(((o)object0))).updateRememberedValue(object2);
        }
        H.PopularFooterItem(((a)object2), ((s)(((o)object0))), 0);
        return L.INSTANCE;
    }
}

