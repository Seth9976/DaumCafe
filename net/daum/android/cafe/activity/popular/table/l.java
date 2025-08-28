package net.daum.android.cafe.activity.popular.table;

import U7.a;
import U7.p;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.w;
import kotlin.L;
import kotlinx.coroutines.V;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.screen.composable.common.CafePullRefreshKt;

public final class l implements p {
    public final t b;
    public final a c;
    public final LazyListState d;
    public final a e;
    public final b f;
    public final U7.l g;
    public final V h;
    public final n i;
    public final FocusRequester j;
    public final a2 k;
    public final D0 l;

    public l(t t0, a a0, LazyListState lazyListState0, a a1, b b0, U7.l l0, V v0, n n0, FocusRequester focusRequester0, a2 a20, D0 d00) {
        super();
        this.b = t0;
        this.c = a0;
        this.d = lazyListState0;
        this.e = a1;
        this.f = b0;
        this.g = l0;
        this.h = v0;
        this.i = n0;
        this.j = focusRequester0;
        this.k = a20;
        this.l = d00;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        w w0 = SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null);
        boolean z = this.b.getDataState().isLoading();
        androidx.compose.runtime.internal.a a0 = androidx.compose.runtime.internal.b.rememberComposableLambda(0xB369E0D8, true, new m(this.b, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l), ((o)object0), 54);
        CafePullRefreshKt.CafePullRefreshContent(w0, false, z, this.c, null, a0, ((o)object0), 0x30006, 18);
        return L.INSTANCE;
    }
}

