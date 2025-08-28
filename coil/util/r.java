package coil.util;

import U7.l;
import java.io.IOException;
import kotlin.L;
import kotlin.Result;
import okhttp3.D0;
import okhttp3.internal.connection.j;
import okhttp3.s;

public final class r implements l, s {
    public final okhttp3.r b;
    public final kotlinx.coroutines.r c;

    public r(okhttp3.r r0, kotlinx.coroutines.r r1) {
        super();
        this.b = r0;
        this.c = r1;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((Throwable)object0));
        return L.INSTANCE;
    }

    public void invoke(Throwable throwable0) {
        try {
            ((j)this.b).cancel();
        }
        catch(Throwable unused_ex) {
        }
    }

    @Override  // okhttp3.s
    public void onFailure(okhttp3.r r0, IOException iOException0) {
        if(!((j)r0).isCanceled()) {
            Object object0 = Result.constructor-impl(kotlin.r.createFailure(iOException0));
            this.c.resumeWith(object0);
        }
    }

    @Override  // okhttp3.s
    public void onResponse(okhttp3.r r0, D0 d00) {
        this.c.resumeWith(d00);
    }
}

