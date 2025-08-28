package v;

import androidx.lifecycle.X;
import com.bumptech.glide.load.engine.o;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import z0.c;
import z0.d;
import z0.e;

public final class a extends c {
    public final o a;

    public a(o o0) {
        this.a = o0;
        super();
    }

    @Override  // z0.c
    public void onAuthenticationError(int v, CharSequence charSequence0) {
        ((N)this.a.c).a(v, charSequence0);
    }

    @Override  // z0.c
    public void onAuthenticationFailed() {
        WeakReference weakReference0 = ((N)this.a.c).a;
        if(weakReference0.get() != null && ((Q)weakReference0.get()).o) {
            Q q0 = (Q)weakReference0.get();
            if(q0.v == null) {
                q0.v = new X();
            }
            Q.f(q0.v, Boolean.TRUE);
        }
    }

    @Override  // z0.c
    public void onAuthenticationHelp(int v, CharSequence charSequence0) {
        WeakReference weakReference0 = ((N)this.a.c).a;
        if(weakReference0.get() != null) {
            Q q0 = (Q)weakReference0.get();
            if(q0.u == null) {
                q0.u = new X();
            }
            Q.f(q0.u, charSequence0);
        }
    }

    @Override  // z0.c
    public void onAuthenticationSucceeded(d d0) {
        H h0 = null;
        if(d0 != null) {
            e e0 = d0.getCryptoObject();
            if(e0 != null) {
                Cipher cipher0 = e0.getCipher();
                if(cipher0 == null) {
                    Signature signature0 = e0.getSignature();
                    if(signature0 == null) {
                        Mac mac0 = e0.getMac();
                        if(mac0 != null) {
                            h0 = new H(mac0);
                        }
                    }
                    else {
                        h0 = new H(signature0);
                    }
                }
                else {
                    h0 = new H(cipher0);
                }
            }
        }
        G g0 = new G(h0, 2);
        ((N)this.a.c).b(g0);
    }
}

