package net.daum.android.cafe.activity.myhome;

import net.daum.android.cafe.favorite.a;
import net.daum.android.cafe.favorite.u;

public final class k implements u {
    public final a a;
    public final l b;

    public k(l l0, a a0) {
        super();
        this.a = a0;
        this.b = l0;
    }

    @Override  // net.daum.android.cafe.favorite.u
    public void onSuccess() {
        a a0 = this.a;
        boolean z = a0.getAfterState().isFavorite();
        l l0 = this.b;
        if(!z) {
            l0.getView().removeItem(a0.getFldId());
            return;
        }
        l0.getView().updateItem(a0.getFldId(), a0.getAfterState());
    }
}

