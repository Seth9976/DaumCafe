package net.daum.android.cafe.v5.data.local;

import S0.b;
import android.content.Context;
import androidx.datastore.core.i;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.core.g;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.L;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.reflect.z;
import kotlinx.coroutines.C0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.o1;
import net.daum.android.cafe.activity.write.article.o;
import net.daum.android.cafe.v5.data.base.BaseDataStore;

public final class d implements BaseDataStore {
    public static final int $stable;
    public static final c Companion;
    public final i a;
    public final V b;
    public static final z[] c;

    static {
        d.c = new z[]{G.property2(new PropertyReference2Impl(d.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};
        d.Companion = new c(null);
        d.$stable = 8;
    }

    public d(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.a = (i)PreferenceDataStoreDelegateKt.preferencesDataStore$default("data_store_ocafe", new b(new o(21)), null, null, 12, null).getValue(context0, d.c[0]);
        ExecutorService executorService0 = Executors.newSingleThreadExecutor();
        A.checkNotNullExpressionValue(executorService0, "newSingleThreadExecutor(...)");
        this.b = W.CoroutineScope(C0.from(executorService0).plus(o1.SupervisorJob$default(null, 1, null)));
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object clear(i i0, kotlin.coroutines.d d0) {
        return BaseDataStore.super.clear(i0, d0);
    }

    public final Object clear(kotlin.coroutines.d d0) {
        Object object0 = this.clear(this.a, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public void destroyCache(i i0) {
        BaseDataStore.super.destroyCache(i0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object get(i i0, String s, Object object0, kotlin.coroutines.d d0) {
        return BaseDataStore.super.get(i0, s, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public V getJobScope() {
        return this.b;
    }

    public final Object getProfileGuidePutOffTime(kotlin.coroutines.d d0) {
        return this.getSync(this.a, "OCAFE_PROFILE_GUIDE_PUT_OFF_DATETIME", "");
    }

    public final h getSideMenuFoldState(String s) {
        A.checkNotNullParameter(s, "key");
        androidx.datastore.preferences.core.c c0 = g.booleanKey(s);
        return this.getValueFlow(this.a, c0, Boolean.FALSE);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object getSync(i i0, String s, Object object0) {
        return BaseDataStore.super.getSync(i0, s, object0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public h getValueFlow(i i0, androidx.datastore.preferences.core.c c0, Object object0) {
        return BaseDataStore.super.getValueFlow(i0, c0, object0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public h getValueFlow(i i0, String s, Object object0) {
        return BaseDataStore.super.getValueFlow(i0, s, object0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object initDataMapForCache(i i0, kotlin.coroutines.d d0) {
        return BaseDataStore.super.initDataMapForCache(i0, d0);
    }

    public final Object isSideMenuFold(String s, kotlin.coroutines.d d0) {
        return this.getSync(this.a, s, O7.a.boxBoolean(false));
    }

    public final h isTableEntered(String s, long v) {
        A.checkNotNullParameter(s, "userId");
        String s1 = String.format("IS_TABLE_ENTERED_%s_%d", Arrays.copyOf(new Object[]{s, v}, 2));
        A.checkNotNullExpressionValue(s1, "format(...)");
        androidx.datastore.preferences.core.c c0 = g.booleanKey(s1);
        return this.getValueFlow(this.a, c0, Boolean.FALSE);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object migrateBooleanNames(i i0, String[] arr_s, String[] arr_s1, kotlin.coroutines.d d0) {
        return BaseDataStore.super.migrateBooleanNames(i0, arr_s, arr_s1, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object migrateIntNames(i i0, String[] arr_s, String[] arr_s1, kotlin.coroutines.d d0) {
        return BaseDataStore.super.migrateIntNames(i0, arr_s, arr_s1, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object migrateLongNames(i i0, String[] arr_s, String[] arr_s1, kotlin.coroutines.d d0) {
        return BaseDataStore.super.migrateLongNames(i0, arr_s, arr_s1, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object migrateStringNames(i i0, String[] arr_s, String[] arr_s1, kotlin.coroutines.d d0) {
        return BaseDataStore.super.migrateStringNames(i0, arr_s, arr_s1, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public void put(i i0, String s, Object object0) {
        BaseDataStore.super.put(i0, s, object0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object putValue(i i0, androidx.datastore.preferences.core.c c0, Object object0, kotlin.coroutines.d d0) {
        return BaseDataStore.super.putValue(i0, c0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object removeBoolean(i i0, String s, kotlin.coroutines.d d0) {
        return BaseDataStore.super.removeBoolean(i0, s, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object removeInt(i i0, String s, kotlin.coroutines.d d0) {
        return BaseDataStore.super.removeInt(i0, s, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public void removeString(i i0, String s) {
        BaseDataStore.super.removeString(i0, s);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public void removeStrings(i i0, String[] arr_s) {
        BaseDataStore.super.removeStrings(i0, arr_s);
    }

    public final Object setProfileGuidePutOffTime(String s, kotlin.coroutines.d d0) {
        androidx.datastore.preferences.core.c c0 = g.stringKey("OCAFE_PROFILE_GUIDE_PUT_OFF_DATETIME");
        Object object0 = this.putValue(this.a, c0, s, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final Object setSideMenuFold(String s, boolean z, kotlin.coroutines.d d0) {
        this.put(this.a, s, O7.a.boxBoolean(z));
        return L.INSTANCE;
    }

    public final Object setTableEntered(String s, long v, boolean z, kotlin.coroutines.d d0) {
        String s1 = String.format("IS_TABLE_ENTERED_%s_%d", Arrays.copyOf(new Object[]{s, v}, 2));
        A.checkNotNullExpressionValue(s1, "format(...)");
        androidx.datastore.preferences.core.c c0 = g.booleanKey(s1);
        Object object0 = this.putValue(this.a, c0, O7.a.boxBoolean(z), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

