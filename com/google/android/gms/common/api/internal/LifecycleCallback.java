package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import t4.j;
import t4.k;
import t4.r1;
import t4.t1;
import u4.s;

public class LifecycleCallback {
    public final k b;

    public LifecycleCallback(k k0) {
        super();
        this.b = k0;
    }

    public static k a(j j0) {
        if(j0.zzd()) {
            return t1.zzc(j0.zzb());
        }
        if(!j0.zzc()) {
            throw new IllegalArgumentException("Can\'t get fragment for unexpected activity.");
        }
        return r1.zzc(j0.zza());
    }

    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    public Activity getActivity() {
        Activity activity0 = this.b.getLifecycleActivity();
        s.checkNotNull(activity0);
        return activity0;
    }

    @Keep
    private static k getChimeraLifecycleFragmentImpl(j j0) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    public static k getFragment(Activity activity0) {
        return LifecycleCallback.a(new j(activity0));
    }

    public static k getFragment(ContextWrapper contextWrapper0) {
        throw new UnsupportedOperationException();
    }

    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    public void onCreate(Bundle bundle0) {
    }

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onSaveInstanceState(Bundle bundle0) {
    }

    public void onStart() {
    }

    public void onStop() {
    }
}

