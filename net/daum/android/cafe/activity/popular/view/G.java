package net.daum.android.cafe.activity.popular.view;

import U7.a;
import net.daum.android.cafe.activity.popular.usecase.e;

public final class g implements a {
    public final PopularFragmentViewModel b;
    public final boolean c;
    public final e d;

    public g(PopularFragmentViewModel popularFragmentViewModel0, boolean z, e e0) {
        super();
        this.b = popularFragmentViewModel0;
        this.c = z;
        this.d = e0;
    }

    @Override  // U7.a
    public final Object invoke() {
        return net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.loadListAll.2.invokeSuspend$lambda$0(this.b, this.c, this.d);
    }
}

