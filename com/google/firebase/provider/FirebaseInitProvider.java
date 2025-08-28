package com.google.firebase.provider;

import A5.i;
import A5.q;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import u4.s;

public class FirebaseInitProvider extends ContentProvider {
    public static final q b;
    public static final AtomicBoolean c;

    static {
        FirebaseInitProvider.b = q.now();
        FirebaseInitProvider.c = new AtomicBoolean(false);
    }

    public FirebaseInitProvider() {
        super();
    }

    @Override  // android.content.ContentProvider
    public void attachInfo(Context context0, ProviderInfo providerInfo0) {
        s.checkNotNull(providerInfo0, "FirebaseInitProvider ProviderInfo cannot be null.");
        if("com.google.firebase.firebaseinitprovider".equals(providerInfo0.authority)) {
            throw new IllegalStateException("Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application\'s build.gradle.");
        }
        super.attachInfo(context0, providerInfo0);
    }

    @Override  // android.content.ContentProvider
    public int delete(Uri uri0, String s, String[] arr_s) {
        return 0;
    }

    public static q getStartupTime() {
        return FirebaseInitProvider.b;
    }

    @Override  // android.content.ContentProvider
    public String getType(Uri uri0) {
        return null;
    }

    @Override  // android.content.ContentProvider
    public Uri insert(Uri uri0, ContentValues contentValues0) {
        return null;
    }

    public static boolean isCurrentlyInitializing() {
        return FirebaseInitProvider.c.get();
    }

    @Override  // android.content.ContentProvider
    public boolean onCreate() {
        AtomicBoolean atomicBoolean0;
        try {
            atomicBoolean0 = FirebaseInitProvider.c;
            atomicBoolean0.set(true);
            if(i.initializeApp(this.getContext()) == null) {
                Log.i("FirebaseInitProvider", "FirebaseApp initialization unsuccessful");
            }
            else {
                Log.i("FirebaseInitProvider", "FirebaseApp initialization successful");
            }
        }
        catch(Throwable throwable0) {
            atomicBoolean0.set(false);
            throw throwable0;
        }
        atomicBoolean0.set(false);
        return false;
    }

    @Override  // android.content.ContentProvider
    public Cursor query(Uri uri0, String[] arr_s, String s, String[] arr_s1, String s1) {
        return null;
    }

    @Override  // android.content.ContentProvider
    public int update(Uri uri0, ContentValues contentValues0, String s, String[] arr_s) {
        return 0;
    }
}

