package net.daum.android.cafe.activity.myhome;

import Eb.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;

public final class s extends a {
    public final u a;

    public s(u u0) {
        this.a = u0;
        super();
    }

    @Override  // Eb.a
    public void onSuccess(Object object0) {
        this.onSuccess(((RequestResult)object0));
    }

    public void onSuccess(RequestResult requestResult0) {
        A.checkNotNullParameter(requestResult0, "result");
        this.a.refresh();
    }
}

