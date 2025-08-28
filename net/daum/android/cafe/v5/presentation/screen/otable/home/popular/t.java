package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import Mc.e;
import Mc.f;
import Mc.g;
import Tc.j;
import U7.a;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPost;

public final class t implements a {
    public final j b;
    public final g c;
    public final g d;

    public t(j j0, g g0, g g1) {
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
        OtablePopularPost otablePopularPost0;
        SnapshotStateList snapshotStateList0 = this.b.getItems();
        int v = 0;
        for(Object object0: snapshotStateList0) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            if(object0 instanceof OtablePopularPost && (A.areEqual(((OtablePopularPost)object0).getPostId(), this.c.getPostId()) && ((OtablePopularPost)object0).getTableId() == this.c.getTableId())) {
                g g0 = this.d;
                if(g0 instanceof e) {
                    otablePopularPost0 = OtablePopularPost.copy$default(((OtablePopularPost)object0), 0L, null, ((e)g0).getCommentCount(), 0, false, null, null, null, false, null, null, null, 0, false, 0x3FFB, null);
                }
                else {
                    otablePopularPost0 = g0 instanceof f ? OtablePopularPost.copy$default(((OtablePopularPost)object0), 0L, null, 0, ((f)g0).getRecommendCount(), ((f)g0).getDidIRecommend(), null, null, null, false, null, null, null, 0, false, 0x3FE7, null) : OtablePopularPost.copy$default(((OtablePopularPost)object0), 0L, null, 0, 0, false, null, null, null, false, null, null, null, 0, false, 0x3FFF, null);
                }
                snapshotStateList0.set(v, otablePopularPost0);
            }
            ++v;
        }
    }
}

