package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import Mc.e;
import Mc.f;
import Mc.g;
import Tc.j;
import U7.a;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.LatestPost;

public final class w implements a {
    public final j b;
    public final g c;
    public final g d;

    public w(j j0, g g0, g g1) {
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
        LatestPost latestPost0;
        SnapshotStateList snapshotStateList0 = this.b.getItems();
        int v = 0;
        for(Object object0: snapshotStateList0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            if(object0 instanceof LatestPost && (A.areEqual(((LatestPost)object0).getPostId(), this.c.getPostId()) && ((LatestPost)object0).getTableId() == this.c.getTableId())) {
                g g0 = this.d;
                if(g0 instanceof e) {
                    latestPost0 = LatestPost.copy$default(((LatestPost)object0), null, 0L, ((e)g0).getCommentCount(), 0, false, null, null, null, null, null, null, false, null, null, null, false, 0, false, null, null, null, 0x1FFFFB, null);
                }
                else {
                    latestPost0 = g0 instanceof f ? LatestPost.copy$default(((LatestPost)object0), null, 0L, 0, ((f)g0).getRecommendCount(), ((f)g0).getDidIRecommend(), null, null, null, null, null, null, false, null, null, null, false, 0, false, null, null, null, 0x1FFFE7, null) : LatestPost.copy$default(((LatestPost)object0), null, 0L, 0, 0, false, null, null, null, null, null, null, false, null, null, null, false, 0, false, null, null, null, 0x1FFFFF, null);
                }
                snapshotStateList0.set(v, latestPost0);
            }
            ++v;
        }
    }
}

