package V0;

import android.content.pm.PackageManager;
import android.content.pm.Signature;

public final class g extends f {
    public g() {
        super();
    }

    @Override  // V0.e
    public Signature[] getSigningSignatures(PackageManager packageManager0, String s) {
        return packageManager0.getPackageInfo(s, 0x40).signatures;
    }
}

