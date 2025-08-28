package net.daum.android.cafe.activity.write.article.draftlist;

import Ib.x;
import U7.a;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

public final class f implements a {
    public final int b;
    public final DraftListActivity c;
    public final x d;

    public f(x x0, DraftListActivity draftListActivity0) {
        this.b = 0;
        super();
        this.d = x0;
        this.c = draftListActivity0;
    }

    public f(DraftListActivity draftListActivity0, x x0) {
        this.b = 1;
        super();
        this.c = draftListActivity0;
        this.d = x0;
    }

    @Override  // U7.a
    public final Object invoke() {
        x x0 = this.d;
        DraftListActivity draftListActivity0 = this.c;
        if(this.b != 0) {
            m m0 = draftListActivity0.h();
            DraftAdapter draftAdapter0 = draftListActivity0.r;
            if(draftAdapter0 == null) {
                A.throwUninitializedPropertyAccessException("draftAdapter");
                draftAdapter0 = null;
            }
            m0.requestRemove(draftAdapter0.getSelectedIds(), new f(x0, draftListActivity0));
            return L.INSTANCE;
        }
        String s = draftListActivity0.getString(Z0.acc_be_deleted);
        x0.btnDelete.announceForAccessibility(s);
        return L.INSTANCE;
    }
}

