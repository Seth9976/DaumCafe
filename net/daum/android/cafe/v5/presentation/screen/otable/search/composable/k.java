package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import U7.a;
import U7.l;
import U7.q;
import Vc.i;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.search.result.error.SearchResultErrorAcceptor.ErrorType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class k implements q {
    public final int b;
    public final String c;
    public final SearchResultErrorAcceptor.ErrorType d;
    public final l e;

    public k(String s, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0, l l0, int v) {
        this.b = v;
        this.c = s;
        this.d = searchResultErrorAcceptor$ErrorType0;
        this.e = l0;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        if(this.b != 0) {
            int v = (int)(((Integer)object2));
            A.checkNotNullParameter(((ErrorLayoutType)object0), "errorLayout");
            if((v & 6) == 0) {
                v |= (((s)(((o)object1))).changed(((ErrorLayoutType)object0).ordinal()) ? 4 : 2);
            }
            if((v & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
                ((s)(((o)object1))).skipToGroupEnd();
                return L.INSTANCE;
            }
            l l0 = this.e;
            boolean z = ((s)(((o)object1))).changed(l0);
            Object object3 = ((s)(((o)object1))).rememberedValue();
            if(z || object3 == o.Companion.getEmpty()) {
                object3 = new z(l0, 0);
                ((s)(((o)object1))).updateRememberedValue(object3);
            }
            boolean z1 = ((s)(((o)object1))).changed(l0);
            Object object4 = ((s)(((o)object1))).rememberedValue();
            if(z1 || object4 == o.Companion.getEmpty()) {
                object4 = new z(l0, 1);
                ((s)(((o)object1))).updateRememberedValue(object4);
            }
            boolean z2 = ((s)(((o)object1))).changed(l0);
            Object object5 = ((s)(((o)object1))).rememberedValue();
            if(z2 || object5 == o.Companion.getEmpty()) {
                object5 = new z(l0, 2);
                ((s)(((o)object1))).updateRememberedValue(object5);
            }
            net.daum.android.cafe.v5.presentation.screen.otable.search.composable.A.OtableSearchErrorContent(((ErrorLayoutType)object0), this.c, this.d, ((a)object3), ((a)object4), ((a)object5), ((s)(((o)object1))), v & 14, 0);
            return L.INSTANCE;
        }
        int v1 = (int)(((Integer)object2));
        A.checkNotNullParameter(((ErrorLayoutType)object0), "errorLayout");
        if((v1 & 6) == 0) {
            v1 |= (((s)(((o)object1))).changed(((ErrorLayoutType)object0).ordinal()) ? 4 : 2);
        }
        if((v1 & 19) == 18 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        l l1 = this.e;
        boolean z3 = ((s)(((o)object1))).changed(l1);
        Object object6 = ((s)(((o)object1))).rememberedValue();
        if(z3 || object6 == o.Companion.getEmpty()) {
            object6 = new i(l1, 29);
            ((s)(((o)object1))).updateRememberedValue(object6);
        }
        boolean z4 = ((s)(((o)object1))).changed(l1);
        Object object7 = ((s)(((o)object1))).rememberedValue();
        if(z4 || object7 == o.Companion.getEmpty()) {
            object7 = new i(l1, 27);
            ((s)(((o)object1))).updateRememberedValue(object7);
        }
        boolean z5 = ((s)(((o)object1))).changed(l1);
        Object object8 = ((s)(((o)object1))).rememberedValue();
        if(z5 || object8 == o.Companion.getEmpty()) {
            object8 = new i(l1, 28);
            ((s)(((o)object1))).updateRememberedValue(object8);
        }
        net.daum.android.cafe.v5.presentation.screen.otable.search.composable.A.OtableSearchErrorContent(((ErrorLayoutType)object0), this.c, this.d, ((a)object6), ((a)object7), ((a)object8), ((s)(((o)object1))), v1 & 14, 0);
        return L.INSTANCE;
    }
}

