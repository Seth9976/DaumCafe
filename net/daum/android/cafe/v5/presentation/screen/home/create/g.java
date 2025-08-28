package net.daum.android.cafe.v5.presentation.screen.home.create;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.composable.common.o0;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class g implements p {
    public final a b;

    public g(a a0) {
        super();
        this.b = a0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        NavigationBarTemplate navigationBarTemplate0 = NavigationBarTemplate.NO_TITLE_WITH_LEFT_BACK;
        a a0 = this.b;
        boolean z = ((s)(((o)object0))).changed(a0);
        Object object2 = ((s)(((o)object0))).rememberedValue();
        if(z || object2 == o.Companion.getEmpty()) {
            object2 = new j(a0);
            ((s)(((o)object0))).updateRememberedValue(object2);
        }
        o0.CafeNavigationBar(null, navigationBarTemplate0, null, ((e)object2), ((s)(((o)object0))), 0x30, 5);
        return L.INSTANCE;
    }
}

