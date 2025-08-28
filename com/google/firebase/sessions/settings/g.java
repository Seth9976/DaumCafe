package com.google.firebase.sessions.settings;

import A5.c;
import A5.o;
import android.content.Context;
import androidx.datastore.core.i;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.s;
import kotlin.reflect.z;

public final class g {
    public static final z[] a;

    static {
        g.a = new z[]{G.property2(new PropertyReference2Impl(g.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};
    }

    public g(s s0) {
        super();
    }

    public static final i access$getDataStore(g g0, Context context0) {
        g0.getClass();
        return (i)SessionsSettings.c.getValue(context0, g.a[0]);
    }

    public final SessionsSettings getInstance() {
        Object object0 = o.getApp(c.INSTANCE).get(SessionsSettings.class);
        A.checkNotNullExpressionValue(object0, "Firebase.app[SessionsSettings::class.java]");
        return (SessionsSettings)object0;
    }
}

