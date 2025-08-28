package net.daum.android.cafe.activity.popular.adapter;

import Ca.c;
import Fa.j;
import U7.a;
import U7.q;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.model.popular.PopularCategoryType;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.i;

public final class l implements q {
    public final int b;
    public final PopularListAdapter c;

    public l(PopularListAdapter popularListAdapter0, int v) {
        this.b = v;
        this.c = popularListAdapter0;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        s s0;
        int v = (int)(((Integer)object2));
        if(this.b != 0) {
            if((v & 6) == 0) {
                v |= (((s)(((o)object1))).changed(((i)object0)) ? 4 : 2);
            }
            if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                ((s)(((o)object1))).skipToGroupEnd();
                return L.INSTANCE;
            }
            PopularListAdapter popularListAdapter0 = this.c;
            if(popularListAdapter0.b != PopularCategoryType.CATEGORY_DAILY || ((i)object0) == null) {
                s0 = (s)(((o)object1));
                s0.startReplaceGroup(1347060565);
            }
            else {
                s0 = (s)(((o)object1));
                s0.startReplaceGroup(1351412500);
                Object object3 = s0.rememberedValue();
                n n0 = o.Companion;
                if(object3 == n0.getEmpty()) {
                    object3 = new c(18);
                    s0.updateRememberedValue(object3);
                }
                boolean z = s0.changedInstance(popularListAdapter0);
                Object object4 = s0.rememberedValue();
                if(z || object4 == n0.getEmpty()) {
                    object4 = new net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.6.2.1(popularListAdapter0);
                    s0.updateRememberedValue(object4);
                }
                j.PopularAdBannerItem(((i)object0), ((a)object3), ((a)object4), s0, v & 14 | 0x30);
            }
            s0.endReplaceGroup();
            return L.INSTANCE;
        }
        if((v & 6) == 0) {
            v |= (((s)(((o)object1))).changed(((i)object0)) ? 4 : 2);
        }
        if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        if(((i)object0) == null) {
            ((s)(((o)object1))).startReplaceGroup(0x67BF1A36);
        }
        else {
            ((s)(((o)object1))).startReplaceGroup(0x67F8C9F5);
            Object object5 = ((s)(((o)object1))).rememberedValue();
            n n1 = o.Companion;
            if(object5 == n1.getEmpty()) {
                object5 = new c(19);
                ((s)(((o)object1))).updateRememberedValue(object5);
            }
            PopularListAdapter popularListAdapter1 = this.c;
            boolean z1 = ((s)(((o)object1))).changedInstance(popularListAdapter1);
            Object object6 = ((s)(((o)object1))).rememberedValue();
            if(z1 || object6 == n1.getEmpty()) {
                object6 = new net.daum.android.cafe.activity.popular.adapter.PopularListAdapter.onCreateViewHolder.5.2.1(popularListAdapter1);
                ((s)(((o)object1))).updateRememberedValue(object6);
            }
            Fa.o.PopularAdNativeItem(((i)object0), ((a)object5), ((a)object6), ((s)(((o)object1))), v & 14 | 0x30);
        }
        ((s)(((o)object1))).endReplaceGroup();
        return L.INSTANCE;
    }
}

