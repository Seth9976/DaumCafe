package v;

import android.hardware.biometrics.BiometricPrompt.AuthenticationCallback;
import android.hardware.biometrics.BiometricPrompt.AuthenticationResult;
import android.hardware.biometrics.BiometricPrompt.CryptoObject;
import android.os.Build.VERSION;
import android.security.identity.IdentityCredential;
import androidx.lifecycle.X;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

public final class b extends BiometricPrompt.AuthenticationCallback {
    public final e a;

    public b(e e0) {
        this.a = e0;
        super();
    }

    @Override  // android.hardware.biometrics.BiometricPrompt$AuthenticationCallback
    public void onAuthenticationError(int v, CharSequence charSequence0) {
        this.a.a(v, charSequence0);
    }

    @Override  // android.hardware.biometrics.BiometricPrompt$AuthenticationCallback
    public void onAuthenticationFailed() {
        WeakReference weakReference0 = ((N)this.a).a;
        if(weakReference0.get() != null && ((Q)weakReference0.get()).o) {
            Q q0 = (Q)weakReference0.get();
            if(q0.v == null) {
                q0.v = new X();
            }
            Q.f(q0.v, Boolean.TRUE);
        }
    }

    @Override  // android.hardware.biometrics.BiometricPrompt$AuthenticationCallback
    public void onAuthenticationHelp(int v, CharSequence charSequence0) {
    }

    @Override  // android.hardware.biometrics.BiometricPrompt$AuthenticationCallback
    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult biometricPrompt$AuthenticationResult0) {
        H h0 = null;
        if(biometricPrompt$AuthenticationResult0 != null) {
            BiometricPrompt.CryptoObject biometricPrompt$CryptoObject0 = biometricPrompt$AuthenticationResult0.getCryptoObject();
            if(biometricPrompt$CryptoObject0 != null) {
                Cipher cipher0 = W.d(biometricPrompt$CryptoObject0);
                if(cipher0 == null) {
                    Signature signature0 = W.f(biometricPrompt$CryptoObject0);
                    if(signature0 == null) {
                        Mac mac0 = W.e(biometricPrompt$CryptoObject0);
                        if(mac0 != null) {
                            h0 = new H(mac0);
                        }
                        else if(Build.VERSION.SDK_INT >= 30) {
                            IdentityCredential identityCredential0 = v.X.b(biometricPrompt$CryptoObject0);
                            if(identityCredential0 != null) {
                                h0 = new H(identityCredential0);
                            }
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
        int v = Build.VERSION.SDK_INT;
        int v1 = -1;
        if(v < 30) {
            if(v != 29) {
                v1 = 2;
            }
        }
        else if(biometricPrompt$AuthenticationResult0 != null) {
            v1 = d.a(biometricPrompt$AuthenticationResult0);
        }
        G g0 = new G(h0, v1);
        this.a.b(g0);
    }
}

