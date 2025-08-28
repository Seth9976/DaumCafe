package s4;

import java.security.MessageDigest;
import java.util.concurrent.Callable;
import u4.s;
import y4.a;
import y4.k;

public final class o implements Callable {
    public final boolean zza;
    public final String zzb;
    public final q zzc;

    public o(boolean z, String s, q q0) {
        super();
        this.zza = z;
        this.zzb = s;
        this.zzc = q0;
    }

    @Override
    public final Object call() {
        String s = this.zza || !t.a(this.zzb, this.zzc, true, false).a ? "not allowed" : "debug cert rejected";
        MessageDigest messageDigest0 = a.zza("SHA-256");
        s.checkNotNull(messageDigest0);
        return s + ": pkg=" + this.zzb + ", sha256=" + k.bytesToStringLowercase(messageDigest0.digest(this.zzc.c())) + ", atk=" + this.zza + ", ver=12451000.false";
    }
}

