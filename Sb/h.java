package Sb;

import kotlin.io.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.retrofit.x;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeErrorCompatException;
import okhttp3.H0;
import retrofit2.s;

public final class h implements s {
    public final s a;

    public h(s s0) {
        super();
        this.a = s0;
    }

    @Override  // retrofit2.s
    public final Object convert(Object object0) {
        Object object1;
        H0 h00 = (H0)object0;
        A.checkNotNullParameter(h00, "value");
        try {
            try {
                object1 = x.validate((this.a == null ? null : this.a.convert(h00)));
                goto label_12;
            }
            catch(Exception exception0) {
            }
            throw new CafeErrorCompatException(exception0, false);
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            c.closeFinally(h00, throwable0);
            throw throwable1;
        }
    label_12:
        c.closeFinally(h00, null);
        return object1;
    }
}

