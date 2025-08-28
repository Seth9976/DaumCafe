package d6;

import android.text.TextUtils;
import com.google.firebase.installations.FirebaseInstallationsException.Status;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.a;
import f6.f;
import java.io.IOException;
import java.util.Iterator;

public final class c implements Runnable {
    public final int b;
    public final a c;
    public final boolean d;

    public c(a a0, boolean z, int v) {
        this.b = v;
        this.c = a0;
        this.d = z;
        super();
    }

    @Override
    public final void run() {
        f f1;
        if(this.b != 0) {
            a a0 = this.c;
            boolean z = this.d;
            f f0 = a0.c();
            try {
                if(f0.isErrored() || f0.isUnregistered()) {
                    f1 = a0.f(f0);
                }
                else {
                    if(z || a0.d.isAuthTokenExpired(f0)) {
                        f1 = a0.b(f0);
                        goto label_13;
                    }
                    return;
                }
            }
            catch(FirebaseInstallationsException firebaseInstallationsException0) {
                a0.g(firebaseInstallationsException0);
                return;
            }
        label_13:
            a0.d(f1);
            __monitor_enter(a0);
            try {
                if(a0.k.size() != 0 && !TextUtils.equals(f0.getFirebaseInstallationId(), f1.getFirebaseInstallationId())) {
                    Iterator iterator0 = a0.k.iterator();
                    if(iterator0.hasNext()) {
                        Object object0 = iterator0.next();
                        if(object0 != null) {
                            throw new ClassCastException();
                        }
                        f1.getFirebaseInstallationId();
                        throw null;
                    }
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(a0);
                throw throwable0;
            }
            __monitor_exit(a0);
            if(f1.isRegistered()) {
                __monitor_enter(a0);
                a0.j = f1.getFirebaseInstallationId();
                __monitor_exit(a0);
            }
            if(f1.isErrored()) {
                a0.g(new FirebaseInstallationsException(Status.BAD_CONFIG));
                return;
            }
            if(f1.isNotGenerated()) {
                a0.g(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                return;
            }
            a0.h(f1);
            return;
        }
        this.c.a(this.d);
    }
}

