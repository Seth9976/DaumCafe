package net.daum.android.cafe.activity.popular.view;

import U7.a;
import net.daum.android.cafe.activity.popular.usecase.e;

public final class f implements a {
    public final PopularFragmentViewModel b;
    public final String c;
    public final String d;
    public final int e;
    public final e f;

    public f(PopularFragmentViewModel popularFragmentViewModel0, String s, String s1, int v, e e0) {
        super();
        this.b = popularFragmentViewModel0;
        this.c = s;
        this.d = s1;
        this.e = v;
        this.f = e0;
    }

    @Override  // U7.a
    public final Object invoke() {
        return net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.loadList.2.invokeSuspend$lambda$0(this.b, this.c, this.d, this.e, this.f);
    }
}

