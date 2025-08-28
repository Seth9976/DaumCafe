package net.daum.android.cafe.v5.presentation.screen.composable.common.lazy;

import Tc.n;
import Tc.r;
import Tc.w;
import U7.l;
import U7.p;
import U7.q;
import Vc.j;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class c implements l {
    public final q b;
    public final a c;
    public final p d;
    public final List e;
    public final w f;
    public final l g;
    public final p h;
    public final n i;

    public c(q q0, a a0, p p0, List list0, w w0, l l0, p p1, n n0) {
        super();
        this.b = q0;
        this.c = a0;
        this.d = p0;
        this.e = list0;
        this.f = w0;
        this.g = l0;
        this.h = p1;
        this.i = n0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((LazyListScope)object0), "$this$LazyColumn");
        q q0 = this.b;
        if(q0 != null) {
            LazyListScope.item$default(((LazyListScope)object0), null, null, b.composableLambdaInstance(0xE3AA324B, true, new j(q0, 4)), 3, null);
        }
        if(this.c == null) {
            this.d.invoke(((LazyListScope)object0), this.e);
        }
        w w0 = this.f;
        if(!(w0.getPage() instanceof r) && w0.getCanPaginate()) {
            l l0 = this.g;
            if(l0 == null) {
                LazyListScope.item$default(((LazyListScope)object0), null, null, f.INSTANCE.getLambda$-1735630161$app_prodRelease(), 3, null);
            }
            else {
                l0.invoke(((LazyListScope)object0));
            }
        }
        p p0 = this.h;
        if(p0 != null && w0.isLoading() && this.i.isEmpty()) {
            p0.invoke(((LazyListScope)object0), w0.getRefresh());
        }
        return L.INSTANCE;
    }
}

