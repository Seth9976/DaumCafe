package net.daum.android.cafe.appwidget.trend;

import U7.l;
import U7.q;
import android.content.Context;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import androidx.glance.layout.g;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.H0;
import ud.k;

public final class c implements q {
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public c(int v, int v1, int v2, Object object0) {
        this.b = v2;
        this.e = object0;
        this.c = v;
        this.d = v1;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        if(this.b != 0) {
            A.checkNotNullParameter(((C)object0), "$this$CafeBadgedBox");
            if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                ((s)(((o)object1))).skipToGroupEnd();
                return L.INSTANCE;
            }
            w w0 = PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 0.0f, 6.0f, 0.0f, 11, null);
            Context context0 = (Context)this.e;
            boolean z = ((s)(((o)object1))).changedInstance(context0);
            int v = this.c;
            boolean z1 = ((s)(((o)object1))).changed(v);
            int v1 = this.d;
            boolean z2 = ((s)(((o)object1))).changed(v1);
            Object object3 = ((s)(((o)object1))).rememberedValue();
            if((z | z1 | z2) != 0 || object3 == o.Companion.getEmpty()) {
                object3 = new H0(context0, v, v1);
                ((s)(((o)object1))).updateRememberedValue(object3);
            }
            TextKt.Text--4IGK_g(String.valueOf(v), androidx.compose.ui.semantics.q.semantics$default(w0, false, ((l)object3), 1, null), 0L, 0L, null, null, k.getRobotoFont(), 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)(((o)object1))), 0x180000, 0, 0x1FFBC);
            return L.INSTANCE;
        }
        ((Integer)object2).intValue();
        A.checkNotNullParameter(((g)object0), "$this$Column");
        net.daum.android.cafe.appwidget.trend.k.c(s0.take(((HomeTrendKeywordItem)this.e).getSearchTerms(), this.c), this.d, false, false, ((o)object1), 0, 12);
        return L.INSTANCE;
    }
}

