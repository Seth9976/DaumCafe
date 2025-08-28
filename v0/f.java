package V0;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import java.util.List;

public class f extends e {
    public f() {
        super();
    }

    @Override  // V0.e
    public ProviderInfo getProviderInfo(ResolveInfo resolveInfo0) {
        return resolveInfo0.providerInfo;
    }

    @Override  // V0.e
    public List queryIntentContentProviders(PackageManager packageManager0, Intent intent0, int v) {
        return packageManager0.queryIntentContentProviders(intent0, v);
    }
}

