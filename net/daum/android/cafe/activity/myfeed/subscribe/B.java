package net.daum.android.cafe.activity.myfeed.subscribe;

import U7.a;
import kotlin.L;

public final class b implements a {
    public final int b;
    public final Object c;

    public b(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                return ((w)object0).getViewModelStoreOwner();
            }
            case 1: {
                ((w)object0).m().setReloadAdEventByOriginList();
                return L.INSTANCE;
            }
            case 2: {
                ((w)object0).m().loadMore();
                return L.INSTANCE;
            }
            case 3: {
                ((w)object0).m().loadMore();
                return L.INSTANCE;
            }
            default: {
                return net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.1.invokeSuspend$lambda$0(((SubscribeViewModel)object0));
            }
        }
    }
}

