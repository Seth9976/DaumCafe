package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.OtablePostRecommendResultModel;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPost;

public final class u implements l {
    public final int b;
    public final OtablePopularPost c;
    public final Object d;

    public u(Object object0, OtablePopularPost otablePopularPost0, int v) {
        this.b = v;
        this.d = object0;
        this.c = otablePopularPost0;
        super();
    }

    public u(OtablePopularPost otablePopularPost0, OtablePostRecommendResultModel otablePostRecommendResultModel0) {
        this.b = 0;
        super();
        this.c = otablePopularPost0;
        this.d = otablePostRecommendResultModel0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.d;
        OtablePopularPost otablePopularPost0 = this.c;
        switch(this.b) {
            case 0: {
                return net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.toggleRecommendPost.2.invokeSuspend$lambda$2(otablePopularPost0, ((OtablePostRecommendResultModel)object1), ((p)object0));
            }
            case 1: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                ((OtablePopularPostFragment)object1).o().toggleRecommendPost(otablePopularPost0);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((OtablePopularPost)object0), "it");
                ((l)object1).invoke(new net.daum.android.cafe.v5.presentation.screen.otable.home.popular.A(otablePopularPost0));
                return L.INSTANCE;
            }
        }
    }
}

