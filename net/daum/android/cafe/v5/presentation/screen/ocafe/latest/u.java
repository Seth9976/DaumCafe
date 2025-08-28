package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import Tc.n;
import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.OtablePostRecommendResultModel;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

public final class u implements l {
    public final int b;
    public final Object c;
    public final Object d;

    public u(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    public u(OcafeLatestPostFragment ocafeLatestPostFragment0, LatestPost latestPost0) {
        this.b = 1;
        super();
        this.d = ocafeLatestPostFragment0;
        this.c = latestPost0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.d;
        Object object2 = this.c;
        switch(this.b) {
            case 0: {
                return net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel.toggleRecommendPost.2.invokeSuspend$lambda$2(((LatestPost)object2), ((OtablePostRecommendResultModel)object1), ((h)object0));
            }
            case 1: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                ((OcafeLatestPostFragment)object1).p().toggleRecommendPost(((LatestPost)object2));
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((h)object0), "$this$setState");
                return h.copy$default(((h)object0), null, ((n)((h)object0).getLatestPostItems().replaceAll(((List)object2), ((List)object1))), 1, null);
            }
        }
    }
}

