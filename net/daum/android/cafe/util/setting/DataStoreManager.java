package net.daum.android.cafe.util.setting;

import U7.p;
import android.content.Context;
import androidx.datastore.core.i;
import androidx.datastore.preferences.core.c;
import androidx.datastore.preferences.core.g;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.C0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o1;
import net.daum.android.cafe.v5.data.base.BaseDataStore;

public final class DataStoreManager implements BaseDataStore {
    public static final int $stable;
    public static final DataStoreManager INSTANCE;
    public static final V a;
    public static i dataStore;

    static {
        DataStoreManager.INSTANCE = new DataStoreManager();  // 初始化器: Ljava/lang/Object;-><init>()V
        ExecutorService executorService0 = Executors.newSingleThreadExecutor();
        A.checkNotNullExpressionValue(executorService0, "newSingleThreadExecutor(...)");
        DataStoreManager.a = W.CoroutineScope(C0.from(executorService0).plus(o1.SupervisorJob$default(null, 1, null)));
        DataStoreManager.$stable = 8;
    }

    public static final void clear() {
        l.launch$default(DataStoreManager.INSTANCE.getJobScope(), null, null, new p(null) {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.util.setting.DataStoreManager.clear.1(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.util.setting.DataStoreManager.clear.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
                        this.label = 1;
                        return DataStoreManager.INSTANCE.clear(i0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object clear(i i0, d d0) {
        return BaseDataStore.super.clear(i0, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public void destroyCache(i i0) {
        BaseDataStore.super.destroyCache(i0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object get(i i0, String s, Object object0, d d0) {
        return BaseDataStore.super.get(i0, s, object0, d0);
    }

    public static final Object getBoolean(String s, boolean z, d d0) {
        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
        return DataStoreManager.INSTANCE.get(i0, s, O7.a.boxBoolean(z), d0);
    }

    public final h getBooleanFlow(String s, boolean z) {
        A.checkNotNullParameter(s, "name");
        return this.getValueFlow(this.getDataStore$app_prodRelease(), g.booleanKey(s), Boolean.valueOf(z));
    }

    public static final boolean getBooleanSync(String s) {
        A.checkNotNullParameter(s, "name");
        return DataStoreManager.getBooleanSync(s, false);
    }

    public static final boolean getBooleanSync(String s, boolean z) {
        A.checkNotNullParameter(s, "name");
        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
        return ((Boolean)DataStoreManager.INSTANCE.getSync(i0, s, Boolean.valueOf(z))).booleanValue();
    }

    public final i getDataStore$app_prodRelease() {
        i i0 = DataStoreManager.dataStore;
        if(i0 != null) {
            return i0;
        }
        A.throwUninitializedPropertyAccessException("dataStore");
        return null;
    }

    public static final Object getInt(String s, int v, d d0) {
        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
        return DataStoreManager.INSTANCE.get(i0, s, O7.a.boxInt(v), d0);
    }

    public final h getIntFlow(String s, int v) {
        A.checkNotNullParameter(s, "name");
        return this.getValueFlow(this.getDataStore$app_prodRelease(), g.intKey(s), v);
    }

    public static final int getIntSync(String s, int v) {
        A.checkNotNullParameter(s, "name");
        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
        return ((Number)DataStoreManager.INSTANCE.getSync(i0, s, v)).intValue();
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public V getJobScope() {
        return DataStoreManager.a;
    }

    public final Object getLong(String s, long v, d d0) {
        return this.get(this.getDataStore$app_prodRelease(), s, O7.a.boxLong(v), d0);
    }

    public final h getLongFlow(String s, long v) {
        A.checkNotNullParameter(s, "name");
        return this.getValueFlow(this.getDataStore$app_prodRelease(), g.longKey(s), v);
    }

    public static final long getLongSync(String s, long v) {
        A.checkNotNullParameter(s, "name");
        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
        return ((Number)DataStoreManager.INSTANCE.getSync(i0, s, v)).longValue();
    }

    public final Object getString(String s, String s1, d d0) {
        return this.get(this.getDataStore$app_prodRelease(), s, s1, d0);
    }

    public final h getStringFlow(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "defValue");
        return this.getValueFlow(this.getDataStore$app_prodRelease(), g.stringKey(s), s1);
    }

    public static final String getStringSync(String s) {
        A.checkNotNullParameter(s, "name");
        return DataStoreManager.getStringSync(s, "");
    }

    public static final String getStringSync(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "defValue");
        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
        return (String)DataStoreManager.INSTANCE.getSync(i0, s, s1);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object getSync(i i0, String s, Object object0) {
        return BaseDataStore.super.getSync(i0, s, object0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public h getValueFlow(i i0, c c0, Object object0) {
        return BaseDataStore.super.getValueFlow(i0, c0, object0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public h getValueFlow(i i0, String s, Object object0) {
        return BaseDataStore.super.getValueFlow(i0, s, object0);
    }

    public final void init(Context context0) {
        A.checkNotNullParameter(context0, "applicationContext");
        this.setDataStore$app_prodRelease(new net.daum.android.cafe.util.setting.i(null, 1, null).create(context0));
        l.launch$default(this.getJobScope(), null, null, new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.util.setting.DataStoreManager.init.1(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.util.setting.DataStoreManager.init.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
                        this.label = 1;
                        return DataStoreManager.INSTANCE.initDataMapForCache(i0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object initDataMapForCache(i i0, d d0) {
        return BaseDataStore.super.initDataMapForCache(i0, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object migrateBooleanNames(i i0, String[] arr_s, String[] arr_s1, d d0) {
        return BaseDataStore.super.migrateBooleanNames(i0, arr_s, arr_s1, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object migrateIntNames(i i0, String[] arr_s, String[] arr_s1, d d0) {
        return BaseDataStore.super.migrateIntNames(i0, arr_s, arr_s1, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object migrateLongNames(i i0, String[] arr_s, String[] arr_s1, d d0) {
        return BaseDataStore.super.migrateLongNames(i0, arr_s, arr_s1, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object migrateStringNames(i i0, String[] arr_s, String[] arr_s1, d d0) {
        return BaseDataStore.super.migrateStringNames(i0, arr_s, arr_s1, d0);
    }

    public final Object put(String s, int v, d d0) {
        this.put(this.getDataStore$app_prodRelease(), s, O7.a.boxInt(v));
        return L.INSTANCE;
    }

    public final Object put(String s, long v, d d0) {
        this.put(this.getDataStore$app_prodRelease(), s, O7.a.boxLong(v));
        return L.INSTANCE;
    }

    public final Object put(String s, String s1, d d0) {
        this.put(this.getDataStore$app_prodRelease(), s, s1);
        return L.INSTANCE;
    }

    public final Object put(String s, boolean z, d d0) {
        this.put(this.getDataStore$app_prodRelease(), s, O7.a.boxBoolean(z));
        return L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public void put(i i0, String s, Object object0) {
        BaseDataStore.super.put(i0, s, object0);
    }

    public static final void putSync(String s, int v) {
        A.checkNotNullParameter(s, "name");
        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
        DataStoreManager.INSTANCE.put(i0, s, v);
    }

    public static final void putSync(String s, long v) {
        A.checkNotNullParameter(s, "name");
        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
        DataStoreManager.INSTANCE.put(i0, s, v);
    }

    public static final void putSync(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "value");
        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
        DataStoreManager.INSTANCE.put(i0, s, s1);
    }

    public static final void putSync(String s, boolean z) {
        A.checkNotNullParameter(s, "name");
        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
        DataStoreManager.INSTANCE.put(i0, s, Boolean.valueOf(z));
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object putValue(i i0, c c0, Object object0, d d0) {
        return BaseDataStore.super.putValue(i0, c0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object removeBoolean(i i0, String s, d d0) {
        return BaseDataStore.super.removeBoolean(i0, s, d0);
    }

    public static final Object removeInt(String s, d d0) {
        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
        Object object0 = DataStoreManager.INSTANCE.removeInt(i0, s, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object removeInt(i i0, String s, d d0) {
        return BaseDataStore.super.removeInt(i0, s, d0);
    }

    public static final void removeString(String s) {
        A.checkNotNullParameter(s, "name");
        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
        DataStoreManager.INSTANCE.removeString(i0, s);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public void removeString(i i0, String s) {
        BaseDataStore.super.removeString(i0, s);
    }

    public static final void removeStrings(String[] arr_s) {
        A.checkNotNullParameter(arr_s, "names");
        i i0 = DataStoreManager.INSTANCE.getDataStore$app_prodRelease();
        String[] arr_s1 = (String[])Arrays.copyOf(arr_s, arr_s.length);
        DataStoreManager.INSTANCE.removeStrings(i0, arr_s1);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public void removeStrings(i i0, String[] arr_s) {
        BaseDataStore.super.removeStrings(i0, arr_s);
    }

    public final void setDataStore$app_prodRelease(i i0) {
        A.checkNotNullParameter(i0, "<set-?>");
        DataStoreManager.dataStore = i0;
    }
}

