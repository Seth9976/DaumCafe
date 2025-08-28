package com.kakao.adfit.a;

import U7.l;
import U7.q;
import com.kakao.adfit.ads.AdException;
import com.kakao.adfit.f.f;
import kotlin.jvm.internal.A;

public abstract class i {
    public i() {
        super();
    }

    public abstract h a(b arg1, int arg2, l arg3, q arg4);

    public final void a(b b0, int v, l l0, l l1, q q0) {
        A.checkNotNullParameter(b0, "config");
        A.checkNotNullParameter(l0, "onRequest");
        A.checkNotNullParameter(l1, "onResponse");
        A.checkNotNullParameter(q0, "onError");
        try {
            h h0 = this.a(b0, v, l1, q0);
            g.a(b0.a()).a(h0);
            l0.invoke(h0);
        }
        catch(AdException adException0) {
            q0.invoke(adException0.a().getErrorCode(), "request error[" + adException0.a().getErrorCode() + ']', null);
        }
        catch(Exception exception0) {
            f.a.a(exception0);
        }
    }
}

