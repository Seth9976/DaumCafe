package net.daum.android.cafe.v5.domain.usecase.compat;

import U7.l;
import io.reactivex.disposables.b;
import kotlin.L;

public final class c implements l {
    public final b b;

    public c(b b0) {
        super();
        this.b = b0;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((Throwable)object0));
        return L.INSTANCE;
    }

    public final void invoke(Throwable throwable0) {
        if(throwable0 != null) {
            this.b.dispose();
        }
    }
}

