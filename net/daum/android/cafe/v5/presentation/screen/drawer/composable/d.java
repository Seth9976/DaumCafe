package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import kotlin.L;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.presentation.model.UserSideMenu;

public final class d implements h {
    public final h b;
    public final a c;
    public final UserSideMenu d;

    public d(h h0, a a0, UserSideMenu userSideMenu0) {
        this.b = h0;
        this.c = a0;
        this.d = userSideMenu0;
        super();
    }

    @Override  // kotlinx.coroutines.flow.h
    public Object collect(i i0, kotlin.coroutines.d d0) {
        OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1.invokeSuspend..inlined.map.1.2 ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$20 = new OcafeDrawerStateKt.rememberOcafeDrawerState.2.1.1.invokeSuspend..inlined.map.1.2(i0, this.c, this.d);
        Object object0 = this.b.collect(ocafeDrawerStateKt$rememberOcafeDrawerState$2$1$1$invokeSuspend$$inlined$map$1$20, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

