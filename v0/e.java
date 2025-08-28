package V0;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import java.util.Collections;
import java.util.List;

public class e {
    public e() {
        super();
    }

    public ProviderInfo getProviderInfo(ResolveInfo resolveInfo0) {
        throw new IllegalStateException("Unable to get provider info prior to API 19");
    }

    public Signature[] getSigningSignatures(PackageManager packageManager0, String s) {
        return packageManager0.getPackageInfo(s, 0x40).signatures;
    }

    public List queryIntentContentProviders(PackageManager packageManager0, Intent intent0, int v) {
        return Collections.emptyList();
    }
}

