package kotlinx.coroutines.tasks;

import N4.e;
import N4.j;
import kotlinx.coroutines.A;
import kotlinx.coroutines.B;
import kotlinx.coroutines.L0;

public final class b implements e {
    public final int b;
    public final A c;

    public b(A a0, int v) {
        this.b = v;
        this.c = a0;
        super();
    }

    @Override  // N4.e
    public final void onComplete(j j0) {
        String s;
        if(this.b != 0) {
            kotlin.jvm.internal.A.checkNotNullParameter(j0, "it");
            if(j0.isSuccessful()) {
                Object object0 = j0.getResult();
                kotlin.jvm.internal.A.checkNotNull(object0);
                s = (String)object0;
            }
            else {
                s = "";
            }
            ((B)this.c).complete(s);
            return;
        }
        Exception exception0 = j0.getException();
        A a0 = this.c;
        if(exception0 == null) {
            if(j0.isCanceled()) {
                L0.cancel$default(a0, null, 1, null);
                return;
            }
            ((B)a0).complete(j0.getResult());
            return;
        }
        ((B)a0).completeExceptionally(exception0);
    }
}

