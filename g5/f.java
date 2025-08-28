package G5;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class f implements g {
    public final Class a;

    public f(Class class0) {
        super();
        this.a = class0;
    }

    public List retrieve(Context context0) {
        try {
            Class class0 = this.a;
            Bundle bundle0 = null;
            PackageManager packageManager0 = context0.getPackageManager();
            if(packageManager0 == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            }
            else {
                ServiceInfo serviceInfo0 = packageManager0.getServiceInfo(new ComponentName(context0, class0), 0x80);
                if(serviceInfo0 == null) {
                    Log.w("ComponentDiscovery", class0 + " has no service info.");
                }
                else {
                    bundle0 = serviceInfo0.metaData;
                }
            }
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if(bundle0 == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            return Collections.emptyList();
        }
        List list0 = new ArrayList();
        for(Object object0: bundle0.keySet()) {
            String s = (String)object0;
            if("com.google.firebase.components.ComponentRegistrar".equals(bundle0.get(s)) && s.startsWith("com.google.firebase.components:")) {
                ((ArrayList)list0).add(s.substring(0x1F));
            }
        }
        return list0;
    }

    @Override  // G5.g
    public List retrieve(Object object0) {
        return this.retrieve(((Context)object0));
    }
}

