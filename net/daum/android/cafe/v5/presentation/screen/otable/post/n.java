package net.daum.android.cafe.v5.presentation.screen.otable.post;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

public final class N implements l {
    public final int b;
    public final OtablePostFragment c;
    public final boolean d;

    public N(OtablePostFragment otablePostFragment0, int v, boolean z) {
        this.b = v;
        this.c = otablePostFragment0;
        this.d = z;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((OcafeProfile)object0), "it");
            OtablePostFragment.access$getViewModel(this.c).toggleUnRecommendPost(this.d);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((OcafeProfile)object0), "it");
        OtablePostFragment.access$getViewModel(this.c).toggleRecommendPost(this.d);
        return L.INSTANCE;
    }
}

