package u0;

import android.util.Log;
import t0.b;

public final class t extends b {
    public final u a;

    public t(u u0) {
        this.a = u0;
        super();
    }

    @Override  // t0.b
    public void onIsPermissionRevocationEnabledForAppResult(boolean z, boolean z1) {
        u u0 = this.a;
        if(z) {
            if(z1) {
                u0.b.set(3);
                return;
            }
            u0.b.set(2);
            return;
        }
        u0.b.set(0);
        Log.e("PackageManagerCompat", "Unable to retrieve the permission revocation setting from the backport");
    }
}

