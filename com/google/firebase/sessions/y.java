package com.google.firebase.sessions;

import android.content.Context;
import androidx.datastore.core.i;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.s;
import kotlin.reflect.z;

public final class y {
    public static final z[] a;

    static {
        y.a = new z[]{G.property2(new PropertyReference2Impl(y.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};
    }

    public y(s s0) {
        super();
    }

    public static final i access$getDataStore(y y0, Context context0) {
        y0.getClass();
        return (i)SessionDatastoreImpl.f.getValue(context0, y.a[0]);
    }
}

