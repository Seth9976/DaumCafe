package androidx.startup;

import F1.a;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.database.Cursor;
import android.net.Uri;

public class InitializationProvider extends ContentProvider {
    public InitializationProvider() {
        super();
    }

    @Override  // android.content.ContentProvider
    public final int delete(Uri uri0, String s, String[] arr_s) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override  // android.content.ContentProvider
    public final String getType(Uri uri0) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override  // android.content.ContentProvider
    public final Uri insert(Uri uri0, ContentValues contentValues0) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override  // android.content.ContentProvider
    public final boolean onCreate() {
        Context context0 = this.getContext();
        if(context0 == null) {
            throw new StartupException("Context cannot be null");
        }
        if(context0.getApplicationContext() != null) {
            a a0 = a.getInstance(context0);
            Class class0 = this.getClass();
            try {
                try {
                    androidx.tracing.a.beginSection("Startup");
                    ComponentName componentName0 = new ComponentName(a0.c, class0);
                    a0.a(a0.c.getPackageManager().getProviderInfo(componentName0, 0x80).metaData);
                }
                catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                    throw new StartupException(packageManager$NameNotFoundException0);
                }
            }
            catch(Throwable throwable0) {
                androidx.tracing.a.endSection();
                throw throwable0;
            }
            androidx.tracing.a.endSection();
            return true;
        }
        return true;
    }

    @Override  // android.content.ContentProvider
    public final Cursor query(Uri uri0, String[] arr_s, String s, String[] arr_s1, String s1) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override  // android.content.ContentProvider
    public final int update(Uri uri0, ContentValues contentValues0, String s, String[] arr_s) {
        throw new IllegalStateException("Not allowed.");
    }
}

