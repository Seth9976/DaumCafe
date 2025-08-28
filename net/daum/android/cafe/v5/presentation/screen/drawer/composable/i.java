package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import U7.l;
import U7.q;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import java.util.Map;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.UserSideMenu;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.d;

public final class i implements q {
    public final LazyListState b;
    public final UserSideMenu c;
    public final Map d;
    public final boolean e;
    public final l f;

    public i(LazyListState lazyListState0, UserSideMenu userSideMenu0, Map map0, boolean z, l l0) {
        super();
        this.b = lazyListState0;
        this.c = userSideMenu0;
        this.d = map0;
        this.e = z;
        this.f = l0;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        A.checkNotNullParameter(((C)object0), "$this$CafePullRefreshContent");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        w w0 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
        UserSideMenu userSideMenu0 = this.c;
        boolean z = ((s)(((o)object1))).changedInstance(userSideMenu0);
        Map map0 = this.d;
        boolean z1 = ((s)(((o)object1))).changedInstance(map0);
        boolean z2 = this.e;
        boolean z3 = ((s)(((o)object1))).changed(z2);
        l l0 = this.f;
        boolean z4 = ((s)(((o)object1))).changed(l0);
        Object object3 = ((s)(((o)object1))).rememberedValue();
        if((z | z1 | z3 | z4) != 0 || object3 == o.Companion.getEmpty()) {
            object3 = new d(userSideMenu0, map0, z2, l0);
            ((s)(((o)object1))).updateRememberedValue(object3);
        }
        LazyDslKt.LazyColumn(w0, this.b, null, false, null, null, null, false, ((l)object3), ((s)(((o)object1))), 6, 0xFC);
        return L.INSTANCE;
    }
}

