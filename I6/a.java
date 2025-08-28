package i6;

import A5.b;
import Z5.c;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import u0.h;

public final class a {
    public static final String DATA_COLLECTION_DEFAULT_ENABLED = "firebase_data_collection_default_enabled";
    public final Context a;
    public final SharedPreferences b;
    public final c c;
    public boolean d;

    public a(Context context0, String s, c c0) {
        super();
        Context context1 = h.createDeviceProtectedStorageContext(context0);
        this.a = context1;
        SharedPreferences sharedPreferences0 = context1.getSharedPreferences("com.google.firebase.common.prefs:" + s, 0);
        this.b = sharedPreferences0;
        this.c = c0;
        this.d = sharedPreferences0.contains("firebase_data_collection_default_enabled") ? sharedPreferences0.getBoolean("firebase_data_collection_default_enabled", true) : this.a();
    }

    public final boolean a() {
        try {
            Context context0 = this.a;
            PackageManager packageManager0 = context0.getPackageManager();
            if(packageManager0 != null) {
                ApplicationInfo applicationInfo0 = packageManager0.getApplicationInfo(context0.getPackageName(), 0x80);
                return applicationInfo0 == null || (applicationInfo0.metaData == null || !applicationInfo0.metaData.containsKey("firebase_data_collection_default_enabled")) ? true : applicationInfo0.metaData.getBoolean("firebase_data_collection_default_enabled");
            }
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
        }
        return true;
    }

    public final void b(boolean z) {
        __monitor_enter(this);
        try {
            if(this.d != z) {
                this.d = z;
                b b0 = new b(z);
                Z5.a a0 = new Z5.a(b.class, b0);
                this.c.publish(a0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public boolean isEnabled() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.d;
    }

    public void setEnabled(Boolean boolean0) {
        __monitor_enter(this);
        try {
            if(boolean0 == null) {
                this.b.edit().remove("firebase_data_collection_default_enabled").apply();
                this.b(this.a());
            }
            else {
                boolean z = Boolean.TRUE.equals(boolean0);
                this.b.edit().putBoolean("firebase_data_collection_default_enabled", z).apply();
                this.b(z);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }
}

