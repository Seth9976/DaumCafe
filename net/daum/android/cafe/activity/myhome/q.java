package net.daum.android.cafe.activity.myhome;

import G1.o;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import kotlin.jvm.internal.A;

public final class q implements o, c {
    public final u b;

    public q(u u0) {
        this.b = u0;
        super();
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        A.checkNotNullParameter(((ActivityResult)object0), "result");
        if(((ActivityResult)object0).getResultCode() == -1) {
            this.b.refresh();
        }
    }

    @Override  // G1.o
    public void onRefresh() {
        this.b.refresh();
    }
}

