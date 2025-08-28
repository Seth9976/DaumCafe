package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

public final class f implements l {
    public final int b;
    public final OcafeProfileListFragment c;

    public f(OcafeProfileListFragment ocafeProfileListFragment0, int v) {
        this.b = v;
        this.c = ocafeProfileListFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((OcafeProfile)object0), "it");
            this.c.n(((OcafeProfile)object0));
            CafeBaseFragment.clickCode$default(this.c, Layer.open_profile_list, null, null, null, 14, null);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((OcafeProfile)object0), "it");
        this.c.n(((OcafeProfile)object0));
        CafeBaseFragment.clickCode$default(this.c, Layer.verify_profile_list, null, null, null, 14, null);
        return L.INSTANCE;
    }
}

