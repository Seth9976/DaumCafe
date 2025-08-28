package z0;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.core.os.h;

public final class f {
    public final Context a;

    public f(Context context0) {
        super();
        this.a = context0;
    }

    public void authenticate(e e0, int v, CancellationSignal cancellationSignal0, c c0, Handler handler0) {
        FingerprintManager fingerprintManager0 = b.getFingerprintManagerOrNull(this.a);
        if(fingerprintManager0 != null) {
            b.a(fingerprintManager0, b.wrapCryptoObject(e0), cancellationSignal0, v, new a(c0), handler0);
        }
    }

    @Deprecated
    public void authenticate(e e0, int v, h h0, c c0, Handler handler0) {
        this.authenticate(e0, v, (h0 == null ? null : ((CancellationSignal)h0.getCancellationSignalObject())), c0, handler0);
    }

    public static f from(Context context0) {
        return new f(context0);
    }

    public boolean hasEnrolledFingerprints() {
        FingerprintManager fingerprintManager0 = b.getFingerprintManagerOrNull(this.a);
        return fingerprintManager0 != null && b.c(fingerprintManager0);
    }

    public boolean isHardwareDetected() {
        FingerprintManager fingerprintManager0 = b.getFingerprintManagerOrNull(this.a);
        return fingerprintManager0 != null && b.d(fingerprintManager0);
    }
}

