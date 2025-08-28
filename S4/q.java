package s4;

import B4.b;
import B4.c;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import u4.p0;
import u4.q0;
import u4.s;

public abstract class q extends p0 {
    public final int a;

    public q(byte[] arr_b) {
        super();
        s.checkArgument(arr_b.length == 25);
        this.a = Arrays.hashCode(arr_b);
    }

    public static byte[] b(String s) {
        try {
            return s.getBytes("ISO-8859-1");
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            throw new AssertionError(unsupportedEncodingException0);
        }
    }

    public abstract byte[] c();

    @Override
    public final boolean equals(Object object0) {
        if(object0 != null && object0 instanceof q0) {
            try {
                if(((q0)object0).zzc() != this.a) {
                    return false;
                }
                b b0 = ((q0)object0).zzd();
                if(b0 == null) {
                    return false;
                }
                byte[] arr_b = (byte[])c.unwrap(b0);
                return Arrays.equals(this.c(), arr_b);
            }
            catch(RemoteException remoteException0) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", remoteException0);
            }
        }
        return false;
    }

    @Override
    public final int hashCode() {
        return this.a;
    }

    @Override  // u4.p0
    public final int zzc() {
        return this.a;
    }

    @Override  // u4.p0
    public final b zzd() {
        return c.wrap(this.c());
    }
}

