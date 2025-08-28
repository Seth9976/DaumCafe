package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import Tc.j;
import U7.a;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.OtablePostRecommendResultModel;
import net.daum.android.cafe.v5.presentation.model.LatestPost;

public final class v implements a {
    public final j b;
    public final LatestPost c;
    public final OtablePostRecommendResultModel d;

    public v(j j0, LatestPost latestPost0, OtablePostRecommendResultModel otablePostRecommendResultModel0) {
        this.b = j0;
        this.c = latestPost0;
        this.d = otablePostRecommendResultModel0;
        super();
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        SnapshotStateList snapshotStateList0 = this.b.getItems();
        int v = 0;
        for(Object object0: snapshotStateList0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            if(object0 instanceof LatestPost && (A.areEqual(((LatestPost)object0).getPostId(), this.c.getPostId()) && ((LatestPost)object0).getTableId() == this.c.getTableId())) {
                snapshotStateList0.set(v, LatestPost.copy$default(((LatestPost)object0), null, 0L, 0, this.d.getRecommendCount(), this.d.getDidIRecommend(), null, null, null, null, null, null, false, null, null, null, false, 0, false, null, null, null, 0x1FFFE7, null));
            }
            ++v;
        }
    }
}

