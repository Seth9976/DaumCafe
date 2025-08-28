package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import Tc.j;
import U7.a;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.OtablePostRecommendResultModel;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPost;

public final class v implements a {
    public final j b;
    public final OtablePopularPost c;
    public final OtablePostRecommendResultModel d;

    public v(j j0, OtablePopularPost otablePopularPost0, OtablePostRecommendResultModel otablePostRecommendResultModel0) {
        this.b = j0;
        this.c = otablePopularPost0;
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
            if(object0 instanceof OtablePopularPost && (A.areEqual(((OtablePopularPost)object0).getPostId(), this.c.getPostId()) && ((OtablePopularPost)object0).getTableId() == this.c.getTableId())) {
                snapshotStateList0.set(v, OtablePopularPost.copy$default(((OtablePopularPost)object0), 0L, null, 0, this.d.getRecommendCount(), this.d.getDidIRecommend(), null, null, null, false, null, null, null, 0, false, 0x3FE7, null));
            }
            ++v;
        }
    }
}

