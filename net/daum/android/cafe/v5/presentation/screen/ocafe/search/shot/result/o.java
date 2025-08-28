package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import Tc.j;
import U7.a;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.OtablePostRecommendResultModel;
import net.daum.android.cafe.v5.presentation.model.OcafeShotSearchPost;

public final class o implements a {
    public final j b;
    public final OcafeShotSearchPost c;
    public final OtablePostRecommendResultModel d;

    public o(j j0, OcafeShotSearchPost ocafeShotSearchPost0, OtablePostRecommendResultModel otablePostRecommendResultModel0) {
        this.b = j0;
        this.c = ocafeShotSearchPost0;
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
            if(object0 instanceof OcafeShotSearchPost && (A.areEqual(((OcafeShotSearchPost)object0).getPostId(), this.c.getPostId()) && ((OcafeShotSearchPost)object0).getTableId() == this.c.getTableId())) {
                snapshotStateList0.set(v, OcafeShotSearchPost.copy$default(((OcafeShotSearchPost)object0), 0L, null, null, null, null, null, false, this.d.getRecommendCount(), 0, this.d.getDidIRecommend(), null, null, null, null, false, 0x7D7F, null));
            }
            ++v;
        }
    }
}

