package net.daum.android.cafe.favorite;

import A7.g;
import Eb.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.util.x0;

public final class o implements g {
    public final int b;
    public final q c;

    public o(q q0, int v) {
        this.b = v;
        this.c = q0;
        super();
    }

    @Override  // A7.g
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((RequestResult)object0), "requestResult");
                this.c.c(((RequestResult)object0));
                this.c.c.onSuccess(((RequestResult)object0));
                this.c.c.onFinish();
                return;
            }
            case 1: {
                A.checkNotNullParameter(((Throwable)object0), "throwable");
                q q0 = this.c;
                a a0 = q0.c;
                if(!(((Throwable)object0) instanceof NestedCafeException)) {
                    A.checkNotNull(((Throwable)object0), "null cannot be cast to non-null type java.lang.Exception");
                    a0.onFailed(((Exception)(((Throwable)object0))));
                    q0.b();
                }
                else if(A.areEqual(((NestedCafeException)(((Throwable)object0))).getInternalResultCode(), "20067")) {
                    x0.showToast(q0.a, Z0.error_code_20067);
                }
                else {
                    a0.onFailed(((Exception)(((Throwable)object0))));
                    q0.b();
                }
                q0.c.onFinish();
                return;
            }
            case 2: {
                A.checkNotNullParameter(((RequestResult)object0), "requestResult");
                this.c.c(((RequestResult)object0));
                this.c.c.onSuccess(((RequestResult)object0));
                this.c.c.onFinish();
                return;
            }
            case 3: {
                A.checkNotNullParameter(((Throwable)object0), "throwable");
                this.c.a(((Throwable)object0), this.c.c);
                this.c.c.onFinish();
                return;
            }
            case 4: {
                A.checkNotNullParameter(((RequestResult)object0), "requestResult");
                this.c.c(((RequestResult)object0));
                this.c.c.onSuccess(((RequestResult)object0));
                this.c.c.onFinish();
                return;
            }
            default: {
                A.checkNotNullParameter(((Throwable)object0), "throwable");
                this.c.a(((Throwable)object0), this.c.c);
                this.c.c.onFinish();
            }
        }
    }
}

