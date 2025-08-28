package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import Mc.e;
import Mc.f;
import Mc.g;
import Tc.j;
import U7.a;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class n implements a {
    public final j b;
    public final g c;
    public final g d;

    public n(j j0, g g0, g g1) {
        this.b = j0;
        this.c = g0;
        this.d = g1;
        super();
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        c c0;
        SnapshotStateList snapshotStateList0 = this.b.getItems();
        int v = 0;
        for(Object object0: snapshotStateList0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            if(object0 instanceof c && (A.areEqual(((c)object0).getPost().getPostId(), this.c.getPostId()) && ((c)object0).getTable().getTableId() == this.c.getTableId())) {
                g g0 = this.d;
                if(g0 instanceof e) {
                    c0 = c.copy$default(((c)object0), net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.e.copy$default(((c)object0).getPost(), null, null, ((e)g0).getCommentCount(), 0, false, null, null, false, 0xFB, null), null, null, 6, null);
                }
                else {
                    c0 = g0 instanceof f ? c.copy$default(((c)object0), net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.e.copy$default(((c)object0).getPost(), null, null, 0, ((f)g0).getRecommendCount(), false, null, null, false, 0xF7, null), null, null, 6, null) : c.copy$default(((c)object0), null, null, null, 7, null);
                }
                snapshotStateList0.set(v, c0);
            }
            ++v;
        }
    }
}

