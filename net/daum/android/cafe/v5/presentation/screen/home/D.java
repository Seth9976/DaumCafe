package net.daum.android.cafe.v5.presentation.screen.home;

import U7.p;
import android.content.Context;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.W2;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;

public final class d implements p {
    public final W2 b;
    public final CafeScrollableState c;
    public final HomeFragment d;
    public final Context e;
    public final a2 f;

    public d(W2 w20, CafeScrollableState cafeScrollableState0, HomeFragment homeFragment0, Context context0, a2 a20) {
        super();
        this.b = w20;
        this.c = cafeScrollableState0;
        this.d = homeFragment0;
        this.e = context0;
        this.f = a20;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        Object object2 = this.f.getValue();
        CafeScrollableState cafeScrollableState0 = this.c;
        LazyListState lazyListState0 = cafeScrollableState0.getLazyListState();
        HomeFragment homeFragment0 = this.d;
        boolean z = ((s)(((o)object0))).changedInstance(homeFragment0);
        Object object3 = ((s)(((o)object0))).rememberedValue();
        if(z || object3 == o.Companion.getEmpty()) {
            object3 = new net.daum.android.cafe.v5.presentation.screen.home.HomeFragment.ComposeView.3.1.1(homeFragment0);
            ((s)(((o)object0))).updateRememberedValue(object3);
        }
        boolean z1 = ((s)(((o)object0))).changedInstance(homeFragment0);
        Context context0 = this.e;
        boolean z2 = ((s)(((o)object0))).changedInstance(context0);
        Object object4 = ((s)(((o)object0))).rememberedValue();
        if((z1 | z2) != 0 || object4 == o.Companion.getEmpty()) {
            object4 = new A(1, homeFragment0, context0);
            ((s)(((o)object0))).updateRememberedValue(object4);
        }
        boolean z3 = ((s)(((o)object0))).changedInstance(homeFragment0);
        boolean z4 = ((s)(((o)object0))).changedInstance(context0);
        boolean z5 = ((s)(((o)object0))).changedInstance(cafeScrollableState0);
        Object object5 = ((s)(((o)object0))).rememberedValue();
        if((z3 | z4 | z5) != 0 || object5 == o.Companion.getEmpty()) {
            object5 = new e(homeFragment0, context0, cafeScrollableState0);
            ((s)(((o)object0))).updateRememberedValue(object5);
        }
        l.HomeScreen(((net.daum.android.cafe.v5.presentation.screen.home.s)object2), this.b, lazyListState0, ((U7.l)object3), ((U7.l)object4), ((U7.l)object5), ((s)(((o)object0))), 0);
        return L.INSTANCE;
    }
}

