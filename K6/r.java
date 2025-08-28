package k6;

import N4.j;
import N4.k;
import N4.m;
import android.os.Bundle;
import com.google.firebase.messaging.FirebaseMessaging;

public final class r implements Runnable {
    public final int b;
    public final FirebaseMessaging c;
    public final k d;

    public r(FirebaseMessaging firebaseMessaging0, k k0, int v) {
        this.b = v;
        this.c = firebaseMessaging0;
        this.d = k0;
        super();
    }

    @Override
    public final void run() {
        FirebaseMessaging firebaseMessaging0 = this.c;
        k k0 = this.d;
        if(this.b != 0) {
            firebaseMessaging0.getClass();
            try {
                firebaseMessaging0.c.getClass();
                Bundle bundle0 = new Bundle();
                bundle0.putString("delete", "1");
                String s = x.b(firebaseMessaging0.c.a);
                j j0 = firebaseMessaging0.c.c(s, "*", bundle0);
                m.await(firebaseMessaging0.c.a(j0));
                FirebaseMessaging.c(firebaseMessaging0.b).deleteToken(firebaseMessaging0.d(), x.b(firebaseMessaging0.a));
                k0.setResult(null);
            }
            catch(Exception exception0) {
                k0.setException(exception0);
            }
            return;
        }
        firebaseMessaging0.getClass();
        try {
            k0.setResult(firebaseMessaging0.a());
        }
        catch(Exception exception1) {
            k0.setException(exception1);
        }
    }
}

