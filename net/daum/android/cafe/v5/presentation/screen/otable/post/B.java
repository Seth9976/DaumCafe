package net.daum.android.cafe.v5.presentation.screen.otable.post;

import U7.a;
import U7.p;
import androidx.compose.runtime.n;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;

public final class b implements p {
    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        Object object2 = ((s)(((o)object0))).rememberedValue();
        n n0 = o.Companion;
        if(object2 == n0.getEmpty()) {
            object2 = new c(0);
            ((s)(((o)object0))).updateRememberedValue(object2);
        }
        Object object3 = ((s)(((o)object0))).rememberedValue();
        if(object3 == n0.getEmpty()) {
            object3 = new c(1);
            ((s)(((o)object0))).updateRememberedValue(object3);
        }
        w.OcafePostFavoriteGuidePopupScreen(null, "판교역 맛집", ((a)object2), ((a)object3), ((s)(((o)object0))), 0xDB0, 1);
        return L.INSTANCE;
    }
}

