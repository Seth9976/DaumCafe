package y4;

import A4.c;
import android.content.Context;
import android.content.pm.PackageInfo;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public final class a {
    public a() {
        super();
    }

    @Deprecated
    public static byte[] getPackageCertificateHashBytes(Context context0, String s) {
        PackageInfo packageInfo0 = c.packageManager(context0).getPackageInfo(s, 0x40);
        if(packageInfo0.signatures != null && packageInfo0.signatures.length == 1) {
            MessageDigest messageDigest0 = a.zza("SHA1");
            return messageDigest0 == null ? null : messageDigest0.digest(packageInfo0.signatures[0].toByteArray());
        }
        return null;
    }

    public static MessageDigest zza(String s) {
        for(int v = 0; v < 2; ++v) {
            try {
                MessageDigest messageDigest0 = MessageDigest.getInstance(s);
                if(messageDigest0 != null) {
                    return messageDigest0;
                }
            }
            catch(NoSuchAlgorithmException unused_ex) {
            }
        }
        return null;
    }
}

