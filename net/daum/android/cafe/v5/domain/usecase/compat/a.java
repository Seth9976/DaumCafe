package net.daum.android.cafe.v5.domain.usecase.compat;

import A7.g;
import kotlinx.coroutines.s;
import net.daum.android.cafe.model.RequestResult;

public final class a implements g {
    public final s b;

    public a(s s0) {
        super();
        this.b = s0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((RequestResult)object0));
    }

    public final void accept(RequestResult requestResult0) {
        this.b.resumeWith(requestResult0);
    }
}

