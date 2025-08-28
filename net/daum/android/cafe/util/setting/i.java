package net.daum.android.cafe.util.setting;

import S0.b;
import X7.f;
import android.content.Context;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.s;
import kotlin.reflect.z;

public final class i {
    public static final int $stable;
    public static final h Companion;
    public final String a;
    public final f b;
    public static final z[] c;

    static {
        i.c = new z[]{G.property2(new PropertyReference2Impl(i.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};
        i.Companion = new h(null);
        i.$stable = 8;
    }

    public i() {
        this(null, 1, null);
    }

    public i(String s) {
        A.checkNotNullParameter(s, "userId");
        super();
        this.a = s;
        this.b = PreferenceDataStoreDelegateKt.preferencesDataStore$default((s.length() <= 0 ? "data_store" : "data_store_" + s), new b(new net.daum.android.cafe.util.setting.f()), new g(this), null, 8, null);  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public i(String s, int v, s s1) {
        if((v & 1) != 0) {
            s = "";
        }
        this(s);
    }

    public final androidx.datastore.core.i create(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return (androidx.datastore.core.i)this.b.getValue(context0, i.c[0]);
    }

    public final String getUserId() {
        return this.a;
    }
}

