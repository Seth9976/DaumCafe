package v;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt.AuthenticationCallback;
import android.hardware.biometrics.BiometricPrompt.Builder;
import android.hardware.biometrics.BiometricPrompt.CryptoObject;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build.VERSION;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.A0;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.N0;
import androidx.lifecycle.X;
import com.bumptech.glide.h;
import com.bumptech.glide.load.engine.o;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import z0.e;
import z0.f;

public class z extends J {
    public final Handler b;
    public Q c;

    public z() {
        super();
        this.b = new Handler(Looper.getMainLooper());
    }

    public final void dismiss() {
        this.c.n = false;
        this.g();
        if(!this.c.p && this.isAdded()) {
            this.getParentFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
        }
        Context context0 = this.getContext();
        if(context0 != null) {
            String s = Build.MODEL;
            if(Build.VERSION.SDK_INT == 29) {
                int v1 = h0.delay_showing_prompt_models;
                if(s != null) {
                    String[] arr_s = context0.getResources().getStringArray(v1);
                    for(int v = 0; v < arr_s.length; ++v) {
                        if(s.equals(arr_s[v])) {
                            this.c.q = true;
                            x x0 = new x(this.c);
                            this.b.postDelayed(x0, 600L);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void f(int v) {
        if(v != 3 && this.c.r) {
            return;
        }
        if(this.i()) {
            this.c.m = v;
            if(v == 1) {
                this.l(10, h.C(this.getContext(), 10));
            }
        }
        Q q0 = this.c;
        if(q0.j == null) {
            q0.j = new o();
        }
        o o0 = q0.j;
        CancellationSignal cancellationSignal0 = (CancellationSignal)o0.b;
        if(cancellationSignal0 != null) {
            try {
                T.a(cancellationSignal0);
            }
            catch(NullPointerException nullPointerException0) {
                Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", nullPointerException0);
            }
            o0.b = null;
        }
        androidx.core.os.h h0 = (androidx.core.os.h)o0.c;
        if(h0 != null) {
            try {
                h0.cancel();
            }
            catch(NullPointerException nullPointerException1) {
                Log.e("CancelSignalProvider", "Got NPE while canceling fingerprint authentication.", nullPointerException1);
            }
            o0.c = null;
        }
    }

    public final void g() {
        this.c.n = false;
        if(this.isAdded()) {
            A0 a00 = this.getParentFragmentManager();
            e0 e00 = (e0)a00.findFragmentByTag("androidx.biometric.FingerprintDialogFragment");
            if(e00 != null) {
                if(e00.isAdded()) {
                    e00.dismissAllowingStateLoss();
                    return;
                }
                a00.beginTransaction().remove(e00).commitAllowingStateLoss();
            }
        }
    }

    public final boolean h() {
        return Build.VERSION.SDK_INT <= 28 && h.M(this.c.a());
    }

    public final boolean i() {
        int v = Build.VERSION.SDK_INT;
        O o0 = this.getActivity();
        if(o0 != null && this.c.h != null) {
            String s = Build.MANUFACTURER;
            String s1 = Build.MODEL;
            if(v == 28) {
                int v1 = h0.crypto_fingerprint_fallback_vendors;
                if(s != null) {
                    String[] arr_s = o0.getResources().getStringArray(v1);
                    for(int v2 = 0; v2 < arr_s.length; ++v2) {
                        if(s.equalsIgnoreCase(arr_s[v2])) {
                            return true;
                        }
                    }
                }
                int v3 = h0.crypto_fingerprint_fallback_prefixes;
                if(s1 != null) {
                    String[] arr_s1 = o0.getResources().getStringArray(v3);
                    int v4 = 0;
                    while(v4 < arr_s1.length) {
                        if(!s1.startsWith(arr_s1[v4])) {
                            ++v4;
                            continue;
                        }
                        return true;
                    }
                }
            }
        }
        if(Build.VERSION.SDK_INT == 28) {
            Context context0 = this.getContext();
            return context0 == null || context0.getPackageManager() == null || !g0.a(context0.getPackageManager());
        }
        return false;
    }

    public final void j() {
        O o0 = this.getActivity();
        if(o0 == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager keyguardManager0 = f0.a(o0);
        if(keyguardManager0 == null) {
            this.k(12, this.getString(m0.generic_error_no_keyguard));
            return;
        }
        v.J j0 = this.c.g;
        CharSequence charSequence0 = null;
        CharSequence charSequence1 = j0 == null ? null : j0.getTitle();
        v.J j1 = this.c.g;
        CharSequence charSequence2 = j1 == null ? null : j1.getSubtitle();
        v.J j2 = this.c.g;
        if(j2 != null) {
            charSequence0 = j2.getDescription();
        }
        if(charSequence2 == null) {
            charSequence2 = charSequence0;
        }
        Intent intent0 = r.a(keyguardManager0, charSequence1, charSequence2);
        if(intent0 == null) {
            this.k(14, this.getString(m0.generic_error_no_device_credential));
            return;
        }
        this.c.p = true;
        if(this.i()) {
            this.g();
        }
        intent0.setFlags(0x8080000);
        this.startActivityForResult(intent0, 1);
    }

    public final void k(int v, CharSequence charSequence0) {
        this.l(v, charSequence0);
        this.dismiss();
    }

    public final void l(int v, CharSequence charSequence0) {
        Q q0 = this.c;
        if(q0.p) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if(!q0.o) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        q0.o = false;
        Executor executor0 = q0.e;
        if(executor0 == null) {
            executor0 = new v.O();
        }
        executor0.execute(new g(this, v, charSequence0));
    }

    public final void m(G g0) {
        Q q0 = this.c;
        if(q0.o) {
            q0.o = false;
            Executor executor0 = q0.e;
            if(executor0 == null) {
                executor0 = new v.O();
            }
            executor0.execute(new q(this, g0));
        }
        else {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        }
        this.dismiss();
    }

    public final void n(CharSequence charSequence0) {
        if(charSequence0 == null) {
            charSequence0 = this.getString(m0.default_error_msg);
        }
        this.c.d(2);
        this.c.c(charSequence0);
    }

    public final void o() {
        int v;
        if(!this.c.n) {
            if(this.getContext() == null) {
                Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
                return;
            }
            this.c.n = true;
            this.c.o = true;
            boolean z = false;
            e e0 = null;
            if(!this.i()) {
                goto label_70;
            }
            Context context0 = this.requireContext().getApplicationContext();
            f f0 = f.from(context0);
            if(f0.isHardwareDetected()) {
                v = f0.hasEnrolledFingerprints() ? 0 : 11;
            }
            else {
                v = 12;
            }
            if(v != 0) {
                this.k(v, h.C(context0, v));
                return;
            }
            if(this.isAdded()) {
                this.c.x = true;
                String s = Build.MODEL;
                if(Build.VERSION.SDK_INT == 28) {
                    int v1 = h0.hide_fingerprint_instantly_prefixes;
                    if(s != null) {
                        String[] arr_s = context0.getResources().getStringArray(v1);
                        int v2 = 0;
                        while(v2 < arr_s.length) {
                            if(s.startsWith(arr_s[v2])) {
                                goto label_33;
                            }
                            ++v2;
                        }
                    }
                }
                v.o o0 = new v.o(this);
                this.b.postDelayed(o0, 500L);
                new e0().show(this.getParentFragmentManager(), "androidx.biometric.FingerprintDialogFragment");
            label_33:
                this.c.m = 0;
                H h0 = this.c.h;
                if(h0 != null) {
                    Cipher cipher0 = h0.getCipher();
                    if(cipher0 == null) {
                        Signature signature0 = h0.getSignature();
                        if(signature0 == null) {
                            Mac mac0 = h0.getMac();
                            if(mac0 != null) {
                                e0 = new e(mac0);
                            }
                            else if(Build.VERSION.SDK_INT >= 30 && h0.getIdentityCredential() != null) {
                                Log.e("CryptoObjectUtils", "Identity credential is not supported by FingerprintManager.");
                            }
                        }
                        else {
                            e0 = new e(signature0);
                        }
                    }
                    else {
                        e0 = new e(cipher0);
                    }
                }
                Q q0 = this.c;
                if(q0.j == null) {
                    q0.j = new o();
                }
                o o1 = q0.j;
                if(((androidx.core.os.h)o1.c) == null) {
                    o1.c = ((S)o1.a).getFingerprintCancellationSignal();
                }
                androidx.core.os.h h1 = (androidx.core.os.h)o1.c;
                Q q1 = this.c;
                if(q1.i == null) {
                    q1.i = new o(new N(q1));
                }
                o o2 = q1.i;
                if(((a)o2.b) == null) {
                    o2.b = new a(o2);
                }
                a a0 = (a)o2.b;
                try {
                    f0.authenticate(e0, 0, h1, a0, null);
                }
                catch(NullPointerException nullPointerException0) {
                    Log.e("BiometricFragment", "Got NPE while authenticating with fingerprint.", nullPointerException0);
                    this.k(1, h.C(context0, 1));
                }
                return;
            label_70:
                BiometricPrompt.Builder biometricPrompt$Builder0 = s.d(this.requireContext().getApplicationContext());
                v.J j0 = this.c.g;
                CharSequence charSequence0 = j0 == null ? null : j0.getTitle();
                v.J j1 = this.c.g;
                CharSequence charSequence1 = j1 == null ? null : j1.getSubtitle();
                v.J j2 = this.c.g;
                CharSequence charSequence2 = j2 == null ? null : j2.getDescription();
                if(charSequence0 != null) {
                    s.h(biometricPrompt$Builder0, charSequence0);
                }
                if(charSequence1 != null) {
                    s.g(biometricPrompt$Builder0, charSequence1);
                }
                if(charSequence2 != null) {
                    s.e(biometricPrompt$Builder0, charSequence2);
                }
                Q q2 = this.c;
                String s1 = q2.l;
                if(s1 == null) {
                    v.J j3 = q2.g;
                    if(j3 != null) {
                        e0 = j3.getNegativeButtonText();
                    }
                }
                else {
                    e0 = s1;
                }
                if(!TextUtils.isEmpty(((CharSequence)e0))) {
                    Executor executor0 = this.c.e;
                    if(executor0 == null) {
                        executor0 = new v.O();
                    }
                    Q q3 = this.c;
                    if(q3.k == null) {
                        q3.k = new P(q3);
                    }
                    s.f(biometricPrompt$Builder0, ((CharSequence)e0), executor0, q3.k);
                }
                int v3 = Build.VERSION.SDK_INT;
                if(v3 >= 29) {
                    v.J j4 = this.c.g;
                    if(j4 == null || j4.isConfirmationRequired()) {
                        z = true;
                    }
                    t.a(biometricPrompt$Builder0, z);
                }
                int v4 = this.c.a();
                if(v3 >= 30) {
                    u.a(biometricPrompt$Builder0, v4);
                }
                else if(v3 >= 29) {
                    t.b(biometricPrompt$Builder0, h.M(v4));
                }
                BiometricPrompt biometricPrompt0 = s.c(biometricPrompt$Builder0);
                Context context1 = this.getContext();
                BiometricPrompt.CryptoObject biometricPrompt$CryptoObject0 = kotlin.jvm.internal.z.z(this.c.h);
                Q q4 = this.c;
                if(q4.j == null) {
                    q4.j = new o();
                }
                o o3 = q4.j;
                if(((CancellationSignal)o3.b) == null) {
                    o3.b = ((S)o3.a).getBiometricCancellationSignal();
                }
                CancellationSignal cancellationSignal0 = (CancellationSignal)o3.b;
                v v5 = new v();
                Q q5 = this.c;
                if(q5.i == null) {
                    q5.i = new o(new N(q5));
                }
                o o4 = q5.i;
                if(((BiometricPrompt.AuthenticationCallback)o4.a) == null) {
                    o4.a = c.a(((N)o4.c));
                }
                BiometricPrompt.AuthenticationCallback biometricPrompt$AuthenticationCallback0 = (BiometricPrompt.AuthenticationCallback)o4.a;
                try {
                    if(biometricPrompt$CryptoObject0 == null) {
                        s.b(biometricPrompt0, cancellationSignal0, v5, biometricPrompt$AuthenticationCallback0);
                        return;
                    }
                    s.a(biometricPrompt0, biometricPrompt$CryptoObject0, cancellationSignal0, v5, biometricPrompt$AuthenticationCallback0);
                    return;
                }
                catch(NullPointerException nullPointerException1) {
                }
                Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", nullPointerException1);
                this.k(1, (context1 == null ? "" : context1.getString(m0.default_error_msg)));
            }
        }
    }

    @Override  // androidx.fragment.app.J
    public void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        if(v == 1) {
            this.c.p = false;
            if(v1 == -1) {
                this.m(new G(null, 1));
                return;
            }
            this.k(10, this.getString(m0.generic_error_user_canceled));
        }
    }

    @Override  // androidx.fragment.app.J
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        if(this.getActivity() != null) {
            Q q0 = (Q)new N0(this.getActivity()).get(Q.class);
            this.c = q0;
            if(q0.s == null) {
                q0.s = new X();
            }
            q0.s.observe(this, new i(this));
            Q q1 = this.c;
            if(q1.t == null) {
                q1.t = new X();
            }
            q1.t.observe(this, new j(this));
            Q q2 = this.c;
            if(q2.u == null) {
                q2.u = new X();
            }
            q2.u.observe(this, new k(this));
            Q q3 = this.c;
            if(q3.v == null) {
                q3.v = new X();
            }
            q3.v.observe(this, new l(this));
            Q q4 = this.c;
            if(q4.w == null) {
                q4.w = new X();
            }
            q4.w.observe(this, new m(this));
            Q q5 = this.c;
            if(q5.y == null) {
                q5.y = new X();
            }
            q5.y.observe(this, new n(this));
        }
    }

    @Override  // androidx.fragment.app.J
    public void onStart() {
        super.onStart();
        if(Build.VERSION.SDK_INT == 29 && h.M(this.c.a())) {
            this.c.r = true;
            y y0 = new y(this.c);
            this.b.postDelayed(y0, 0xFAL);
        }
    }

    @Override  // androidx.fragment.app.J
    public void onStop() {
        super.onStop();
        if(Build.VERSION.SDK_INT < 29 && !this.c.p) {
            O o0 = this.getActivity();
            if(o0 == null || !o0.isChangingConfigurations()) {
                this.f(0);
            }
        }
    }
}

