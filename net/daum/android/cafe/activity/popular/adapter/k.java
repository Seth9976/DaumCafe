package net.daum.android.cafe.activity.popular.adapter;

import Fa.O;
import Fa.Q;
import Fa.c0;
import U7.l;
import U7.p;
import U7.s;
import androidx.compose.runtime.o;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.reflect.h;
import net.daum.android.cafe.activity.popular.adapter.vh.PopularListIcon;
import net.daum.android.cafe.activity.popular.read.c;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.model.popular.PopularContent;

public final class k implements s {
    public final int b;
    public final PopularListAdapter c;

    public k(PopularListAdapter popularListAdapter0, int v) {
        this.b = v;
        this.c = popularListAdapter0;
        super();
    }

    @Override  // U7.s
    public final Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4) {
        switch(this.b) {
            case 0: {
                int v2 = (int)(((Integer)object1));
                Integer integer1 = (Integer)object2;
                int v3 = (int)(((Integer)object4));
                A.checkNotNullParameter(((PopularContent)object0), "popular");
                PopularListAdapter popularListAdapter1 = this.c;
                ReadUnreadCheckable readUnreadCheckable0 = ((PopularContent)object0).getReadUnreadCheckable();
                boolean z3 = c.rememberReadState(popularListAdapter1.d, readUnreadCheckable0, ((o)object3), 0);
                boolean z4 = ((androidx.compose.runtime.s)(((o)object3))).changedInstance(popularListAdapter1);
                Object object8 = ((androidx.compose.runtime.s)(((o)object3))).rememberedValue();
                if(z4 || object8 == o.Companion.getEmpty()) {
                    object8 = new net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.1.1.1(popularListAdapter1);
                    ((androidx.compose.runtime.s)(((o)object3))).updateRememberedValue(object8);
                }
                O.PopularImageListItem(null, ((PopularContent)object0), z3, v2, ((l)(((h)object8))), ((androidx.compose.runtime.s)(((o)object3))), v3 << 3 & 0x70 | v3 << 6 & 0x1C00, 1);
                return L.INSTANCE;
            }
            case 1: {
                int v4 = (int)(((Integer)object1));
                Integer integer2 = (Integer)object2;
                int v5 = (int)(((Integer)object4));
                A.checkNotNullParameter(((PopularContent)object0), "popular");
                PopularListAdapter popularListAdapter2 = this.c;
                boolean z5 = ((androidx.compose.runtime.s)(((o)object3))).changedInstance(popularListAdapter2);
                Object object9 = ((androidx.compose.runtime.s)(((o)object3))).rememberedValue();
                if(z5 || object9 == o.Companion.getEmpty()) {
                    object9 = new net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.2.1.1(popularListAdapter2);
                    ((androidx.compose.runtime.s)(((o)object3))).updateRememberedValue(object9);
                }
                Q.PopularNotiListItem(((PopularContent)object0), v4, ((l)object9), ((androidx.compose.runtime.s)(((o)object3))), v5 & 0x7E);
                return L.INSTANCE;
            }
            case 2: {
                int v6 = (int)(((Integer)object1));
                Integer integer3 = (Integer)object2;
                int v7 = (int)(((Integer)object4));
                A.checkNotNullParameter(((PopularContent)object0), "popular");
                PopularListAdapter popularListAdapter3 = this.c;
                boolean z6 = ((androidx.compose.runtime.s)(((o)object3))).changedInstance(popularListAdapter3);
                Object object10 = ((androidx.compose.runtime.s)(((o)object3))).rememberedValue();
                if(z6 || object10 == o.Companion.getEmpty()) {
                    object10 = new net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.3.1.1(popularListAdapter3);
                    ((androidx.compose.runtime.s)(((o)object3))).updateRememberedValue(object10);
                }
                Fa.L.PopularImageItem(null, v6, ((PopularContent)object0), ((l)(((h)object10))), ((androidx.compose.runtime.s)(((o)object3))), v7 & 0x70 | v7 << 6 & 0x380, 1);
                return L.INSTANCE;
            }
            default: {
                int v = (int)(((Integer)object1));
                Integer integer0 = (Integer)object2;
                int v1 = (int)(((Integer)object4));
                A.checkNotNullParameter(((PopularContent)object0), "popular");
                PopularListIcon popularListIcon0 = PopularListIcon.TABLE_TYPE;
                PopularListAdapter popularListAdapter0 = this.c;
                boolean z = ((androidx.compose.runtime.s)(((o)object3))).changedInstance(popularListAdapter0);
                Object object5 = ((androidx.compose.runtime.s)(((o)object3))).rememberedValue();
                if(z || object5 == o.Companion.getEmpty()) {
                    object5 = new net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.4.1.1(popularListAdapter0);
                    ((androidx.compose.runtime.s)(((o)object3))).updateRememberedValue(object5);
                }
                boolean z1 = ((androidx.compose.runtime.s)(((o)object3))).changedInstance(popularListAdapter0);
                Object object6 = ((androidx.compose.runtime.s)(((o)object3))).rememberedValue();
                if(z1 || object6 == o.Companion.getEmpty()) {
                    object6 = new net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.4.2.1(popularListAdapter0);
                    ((androidx.compose.runtime.s)(((o)object3))).updateRememberedValue(object6);
                }
                boolean z2 = ((androidx.compose.runtime.s)(((o)object3))).changedInstance(popularListAdapter0);
                Object object7 = ((androidx.compose.runtime.s)(((o)object3))).rememberedValue();
                if(z2 || object7 == o.Companion.getEmpty()) {
                    object7 = new n(popularListAdapter0);
                    ((androidx.compose.runtime.s)(((o)object3))).updateRememberedValue(object7);
                }
                c0.PopularViewListItem(null, ((PopularContent)object0), popularListIcon0, v, ((p)object5), ((l)object6), ((l)object7), ((androidx.compose.runtime.s)(((o)object3))), v1 << 3 & 0x70 | 0x180 | v1 << 6 & 0x1C00, 1);
                return L.INSTANCE;
            }
        }
    }
}

