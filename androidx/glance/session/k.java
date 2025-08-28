package androidx.glance.session;

import android.content.Context;
import kotlin.coroutines.a;
import kotlin.coroutines.m;
import kotlinx.coroutines.M;
import kotlinx.coroutines.N;
import kotlinx.coroutines.l;

public final class k extends a implements N {
    public final q b;
    public final Session c;
    public final Context d;

    public k(M m0, q q0, Session session0, Context context0) {
        this.b = q0;
        this.c = session0;
        this.d = context0;
        super(m0);
    }

    @Override  // kotlinx.coroutines.N
    public void handleException(m m0, Throwable throwable0) {
        SessionWorkerKt.runSession.effectExceptionHandler.1.1 sessionWorkerKt$runSession$effectExceptionHandler$1$10 = new SessionWorkerKt.runSession.effectExceptionHandler.1.1(this.c, this.d, throwable0, this.b, null);
        l.launch$default(this.b, null, null, sessionWorkerKt$runSession$effectExceptionHandler$1$10, 3, null);
    }
}

