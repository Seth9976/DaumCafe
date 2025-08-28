package t4;

import android.util.Log;
import androidx.compose.ui.contentcapture.a;
import com.google.android.gms.common.api.Status;
import u4.s;

public final class Z0 extends d1 {
    public final e a;

    public Z0(int v, e e0) {
        super(v);
        this.a = (e)s.checkNotNull(e0, "Null methods are not runnable.");
    }

    @Override  // t4.d1
    public final void zad(Status status0) {
        try {
            this.a.setFailedResult(status0);
        }
        catch(IllegalStateException illegalStateException0) {
            Log.w("ApiCallRunner", "Exception reporting failure", illegalStateException0);
        }
    }

    @Override  // t4.d1
    public final void zae(Exception exception0) {
        String s = exception0.getClass().getSimpleName();
        String s1 = exception0.getLocalizedMessage();
        Status status0 = new Status(10, a.s(new StringBuilder(s.length() + 2 + String.valueOf(s1).length()), s, ": ", s1));
        try {
            this.a.setFailedResult(status0);
        }
        catch(IllegalStateException illegalStateException0) {
            Log.w("ApiCallRunner", "Exception reporting failure", illegalStateException0);
        }
    }

    @Override  // t4.d1
    public final void zaf(q0 q00) {
        try {
            this.a.run(q00.zaf());
        }
        catch(RuntimeException runtimeException0) {
            this.zae(runtimeException0);
        }
    }

    @Override  // t4.d1
    public final void zag(E e0, boolean z) {
        e0.a.put(this.a, Boolean.valueOf(z));
        C c0 = new C(e0, this.a);
        this.a.addStatusListener(c0);
    }
}

