package net.daum.android.cafe.activity.myfeed.subscribe;

import Ib.h1;
import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.subscribe.widget.LockableLinearLayoutManager;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import qa.g;

public final class i implements l {
    public final int b;
    public final Object c;
    public final Object d;

    public i(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.d;
        Object object2 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((RequestResult)object0), "it");
            ((SubscribeViewModel)object2).d(((g)object1));
            return L.INSTANCE;
        }
        if(((ErrorLayoutType)object0) == null) {
            ((h1)object2).errorLayout.hide();
        }
        else {
            ((h1)object2).errorLayout.show(((ErrorLayoutType)object0));
        }
        boolean z = false;
        ((h1)object2).swipeRefreshLayout.setEnabled(((ErrorLayoutType)object0) == null);
        if(((ErrorLayoutType)object0) == null) {
            z = true;
        }
        ((LockableLinearLayoutManager)object1).setScrollEnabled(z);
        return L.INSTANCE;
    }
}

