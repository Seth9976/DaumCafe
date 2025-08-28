package net.daum.android.cafe.util.setting;

import U7.p;
import androidx.datastore.core.i;
import androidx.datastore.preferences.core.c;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.L;
import kotlin.Pair;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.T;
import kotlinx.coroutines.C0;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o1;
import net.daum.android.cafe.MainApplication;
import net.daum.android.cafe.v5.data.base.BaseDataStore;

public final class UserDataStoreManager implements BaseDataStore {
    public static final int $stable;
    public static final UserDataStoreManager INSTANCE;
    public static i a;
    public static V b;
    public static final P c;
    public static final HashMap d;
    public static final V e;
    public static final ConcurrentHashMap f;

    static {
        UserDataStoreManager.INSTANCE = new UserDataStoreManager();  // 初始化器: Ljava/lang/Object;-><init>()V
        UserDataStoreManager.c = f0.MutableStateFlow(v.INSTANCE);
        UserDataStoreManager.d = new HashMap();
        V v0 = W.CoroutineScope(((JobSupport)o1.SupervisorJob$default(null, 1, null)).plus(j0.getIO()));
        UserDataStoreManager.e = v0;
        UserDataStoreManager.f = new ConcurrentHashMap();
        l.launch$default(v0, null, null, new UserDataStoreManager.1(null), 3, null);
        UserDataStoreManager.$stable = 8;
    }

    public static final h access$connectSrcToDestValueFlow(UserDataStoreManager userDataStoreManager0, e0 e00) {
        userDataStoreManager0.getClass();
        return j.onEach(e00, new UserDataStoreManager.connectSrcToDestValueFlow.1(null));
    }

    public static final V access$getFlowConnectScope$p() {
        return UserDataStoreManager.e;
    }

    public static final ConcurrentHashMap access$getFlowConnectorMap$p() {
        return UserDataStoreManager.f;
    }

    public static final P access$getUserIdState$p() {
        return UserDataStoreManager.c;
    }

    public static final Object access$migrateUserDataStore(UserDataStoreManager userDataStoreManager0, i i0, String s, d d0) {
        String s2;
        i i2;
        UserDataStoreManager.migrateUserDataStore.1 userDataStoreManager$migrateUserDataStore$10;
        userDataStoreManager0.getClass();
        if(d0 instanceof UserDataStoreManager.migrateUserDataStore.1) {
            userDataStoreManager$migrateUserDataStore$10 = (UserDataStoreManager.migrateUserDataStore.1)d0;
            int v = userDataStoreManager$migrateUserDataStore$10.label;
            if((v & 0x80000000) == 0) {
                userDataStoreManager$migrateUserDataStore$10 = new UserDataStoreManager.migrateUserDataStore.1(userDataStoreManager0, d0);
            }
            else {
                userDataStoreManager$migrateUserDataStore$10.label = v ^ 0x80000000;
            }
        }
        else {
            userDataStoreManager$migrateUserDataStore$10 = new UserDataStoreManager.migrateUserDataStore.1(userDataStoreManager0, d0);
        }
        Object object0 = userDataStoreManager$migrateUserDataStore$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(userDataStoreManager$migrateUserDataStore$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                userDataStoreManager$migrateUserDataStore$10.L$0 = i0;
                userDataStoreManager$migrateUserDataStore$10.L$1 = s;
                userDataStoreManager$migrateUserDataStore$10.label = 1;
                object0 = userDataStoreManager0.get(i0, "userDataStoreMigrateIs", O7.a.boxBoolean(false), userDataStoreManager$migrateUserDataStore$10);
                if(object0 != object1) {
                    goto label_28;
                }
                break;
            }
            case 1: {
                s = (String)userDataStoreManager$migrateUserDataStore$10.L$1;
                i0 = (i)userDataStoreManager$migrateUserDataStore$10.L$0;
                r.throwOnFailure(object0);
            label_28:
                if(((Boolean)object0).booleanValue()) {
                    String[] arr_s = net.daum.android.cafe.util.setting.j.INSTANCE.getStringNamesFromMigrateBy(s);
                    userDataStoreManager$migrateUserDataStore$10.L$0 = i0;
                    userDataStoreManager$migrateUserDataStore$10.L$1 = s;
                    userDataStoreManager$migrateUserDataStore$10.label = 2;
                    if(userDataStoreManager0.migrateStringNames(i0, arr_s, net.daum.android.cafe.util.setting.j.INSTANCE.getStringNamesToMigrate(), userDataStoreManager$migrateUserDataStore$10) != object1) {
                        i2 = i0;
                        s2 = s;
                        goto label_40;
                    }
                }
                else {
                    goto label_79;
                }
                break;
            }
            case 2: {
                s2 = (String)userDataStoreManager$migrateUserDataStore$10.L$1;
                i2 = (i)userDataStoreManager$migrateUserDataStore$10.L$0;
                r.throwOnFailure(object0);
            label_40:
                String[] arr_s1 = net.daum.android.cafe.util.setting.j.INSTANCE.getBooleanNamesFromMigrateBy(s2);
                userDataStoreManager$migrateUserDataStore$10.L$0 = i2;
                userDataStoreManager$migrateUserDataStore$10.L$1 = s2;
                userDataStoreManager$migrateUserDataStore$10.label = 3;
                if(userDataStoreManager0.migrateBooleanNames(i2, arr_s1, net.daum.android.cafe.util.setting.j.INSTANCE.getBooleanNamesToMigrate(), userDataStoreManager$migrateUserDataStore$10) != object1) {
                    goto label_49;
                }
                break;
            }
            case 3: {
                s2 = (String)userDataStoreManager$migrateUserDataStore$10.L$1;
                i2 = (i)userDataStoreManager$migrateUserDataStore$10.L$0;
                r.throwOnFailure(object0);
            label_49:
                String[] arr_s2 = net.daum.android.cafe.util.setting.j.INSTANCE.getIntNamesFromMigrateBy(s2);
                userDataStoreManager$migrateUserDataStore$10.L$0 = i2;
                userDataStoreManager$migrateUserDataStore$10.L$1 = s2;
                userDataStoreManager$migrateUserDataStore$10.label = 4;
                if(userDataStoreManager0.migrateIntNames(i2, arr_s2, net.daum.android.cafe.util.setting.j.INSTANCE.getIntNamesToMigrate(), userDataStoreManager$migrateUserDataStore$10) != object1) {
                    goto label_58;
                }
                break;
            }
            case 4: {
                s2 = (String)userDataStoreManager$migrateUserDataStore$10.L$1;
                i2 = (i)userDataStoreManager$migrateUserDataStore$10.L$0;
                r.throwOnFailure(object0);
            label_58:
                String[] arr_s3 = net.daum.android.cafe.util.setting.j.INSTANCE.getLongNamesFromMigrateBy(s2);
                userDataStoreManager$migrateUserDataStore$10.L$0 = i2;
                userDataStoreManager$migrateUserDataStore$10.L$1 = null;
                userDataStoreManager$migrateUserDataStore$10.label = 5;
                if(userDataStoreManager0.migrateLongNames(i2, arr_s3, net.daum.android.cafe.util.setting.j.INSTANCE.getLongNamesToMigrate(), userDataStoreManager$migrateUserDataStore$10) != object1) {
                    goto label_67;
                }
                break;
            }
            case 5: {
                s2 = (String)userDataStoreManager$migrateUserDataStore$10.L$1;
                i2 = (i)userDataStoreManager$migrateUserDataStore$10.L$0;
                r.throwOnFailure(object0);
            label_67:
                userDataStoreManager$migrateUserDataStore$10.L$0 = i2;
                userDataStoreManager$migrateUserDataStore$10.L$1 = null;
                userDataStoreManager$migrateUserDataStore$10.label = 6;
                if(userDataStoreManager0.b(i2, userDataStoreManager$migrateUserDataStore$10) != object1) {
                    userDataStoreManager0.put(i2, "userDataStoreMigrateIs", O7.a.boxBoolean(true));
                    i0 = i2;
                    goto label_79;
                }
                break;
            }
            case 6: {
                s2 = (String)userDataStoreManager$migrateUserDataStore$10.L$1;
                i2 = (i)userDataStoreManager$migrateUserDataStore$10.L$0;
                r.throwOnFailure(object0);
                userDataStoreManager0.put(i2, "userDataStoreMigrateIs", O7.a.boxBoolean(true));
                i0 = i2;
            label_79:
                userDataStoreManager$migrateUserDataStore$10.L$0 = null;
                userDataStoreManager$migrateUserDataStore$10.L$1 = null;
                userDataStoreManager$migrateUserDataStore$10.label = 7;
                if(userDataStoreManager0.c(i0, userDataStoreManager$migrateUserDataStore$10) != object1) {
                    return L.INSTANCE;
                }
                break;
            }
            case 7: {
                String s1 = (String)userDataStoreManager$migrateUserDataStore$10.L$1;
                i i1 = (i)userDataStoreManager$migrateUserDataStore$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return object1;
    }

    public static final Object access$migrateUserSetting(UserDataStoreManager userDataStoreManager0, i i0, d d0) {
        return userDataStoreManager0.b(i0, d0);
    }

    public static final Object access$migrateWriteAttachImage(UserDataStoreManager userDataStoreManager0, i i0, d d0) {
        return userDataStoreManager0.c(i0, d0);
    }

    public static final h access$srcValueFlow(UserDataStoreManager userDataStoreManager0, String s, Object object0) {
        i i0 = UserDataStoreManager.a;
        if(i0 != null) {
            h h0 = userDataStoreManager0.getValueFlow(i0, s, object0);
            return h0 == null ? j.flowOf(object0) : h0;
        }
        userDataStoreManager0.getClass();
        return j.flowOf(object0);
    }

    public final Object b(i i0, d d0) {
        UserDataStoreManager.migrateUserSetting.1 userDataStoreManager$migrateUserSetting$10;
        if(d0 instanceof UserDataStoreManager.migrateUserSetting.1) {
            userDataStoreManager$migrateUserSetting$10 = (UserDataStoreManager.migrateUserSetting.1)d0;
            int v = userDataStoreManager$migrateUserSetting$10.label;
            if((v & 0x80000000) == 0) {
                userDataStoreManager$migrateUserSetting$10 = new UserDataStoreManager.migrateUserSetting.1(this, d0);
            }
            else {
                userDataStoreManager$migrateUserSetting$10.label = v ^ 0x80000000;
            }
        }
        else {
            userDataStoreManager$migrateUserSetting$10 = new UserDataStoreManager.migrateUserSetting.1(this, d0);
        }
        Object object0 = userDataStoreManager$migrateUserSetting$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(userDataStoreManager$migrateUserSetting$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                userDataStoreManager$migrateUserSetting$10.L$0 = i0;
                userDataStoreManager$migrateUserSetting$10.label = 1;
                object0 = this.get(i0, "notiWakeLockMigrateSettingIs", O7.a.boxBoolean(false), userDataStoreManager$migrateUserSetting$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                i0 = (i)userDataStoreManager$migrateUserSetting$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(!((Boolean)object0).booleanValue()) {
            this.put(i0, "wakelockNotice", O7.a.boxBoolean(true));
            this.put(i0, "notiWakeLockMigrateSettingIs", O7.a.boxBoolean(true));
        }
        return L.INSTANCE;
    }

    public final Object c(i i0, d d0) {
        UserDataStoreManager.migrateWriteAttachImage.1 userDataStoreManager$migrateWriteAttachImage$10;
        if(d0 instanceof UserDataStoreManager.migrateWriteAttachImage.1) {
            userDataStoreManager$migrateWriteAttachImage$10 = (UserDataStoreManager.migrateWriteAttachImage.1)d0;
            int v = userDataStoreManager$migrateWriteAttachImage$10.label;
            if((v & 0x80000000) == 0) {
                userDataStoreManager$migrateWriteAttachImage$10 = new UserDataStoreManager.migrateWriteAttachImage.1(this, d0);
            }
            else {
                userDataStoreManager$migrateWriteAttachImage$10.label = v ^ 0x80000000;
            }
        }
        else {
            userDataStoreManager$migrateWriteAttachImage$10 = new UserDataStoreManager.migrateWriteAttachImage.1(this, d0);
        }
        Object object0 = userDataStoreManager$migrateWriteAttachImage$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(userDataStoreManager$migrateWriteAttachImage$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                userDataStoreManager$migrateWriteAttachImage$10.L$0 = i0;
                userDataStoreManager$migrateWriteAttachImage$10.label = 1;
                object0 = this.get(i0, "isWriteAttachImageSetting", O7.a.boxInt(OldPhotoSize.NORMAL.ordinal()), userDataStoreManager$migrateWriteAttachImage$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                i0 = (i)userDataStoreManager$migrateWriteAttachImage$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        int v1 = ((Number)object0).intValue();
        OldPhotoSize oldPhotoSize0 = OldPhotoSize.NORMAL;
        if(v1 != oldPhotoSize0.ordinal()) {
            String s = OldPhotoSize.Companion.get(v1).toString();
            this.put(i0, "writeAttachImageString", PhotoSize.Companion.valueOfOrDefault(s, PhotoSize.STANDARD).toString());
            this.put(i0, "isWriteAttachImageSetting", O7.a.boxInt(oldPhotoSize0.ordinal()));
        }
        return L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object clear(i i0, d d0) {
        return BaseDataStore.super.clear(i0, d0);
    }

    public final void clear() {
        V v0 = this.getJobScope();
        if(v0 != null) {
            l.launch$default(v0, null, null, new p() {
                int label;

                {
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new net.daum.android.cafe.util.setting.UserDataStoreManager.clear.1(d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((net.daum.android.cafe.util.setting.UserDataStoreManager.clear.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            UserDataStoreManager userDataStoreManager0 = UserDataStoreManager.INSTANCE;
                            i i0 = userDataStoreManager0.getDataStore$app_prodRelease();
                            if(i0 != null) {
                                this.label = 1;
                                if(userDataStoreManager0.clear(i0, this) == object1) {
                                    return object1;
                                }
                            }
                            return L.INSTANCE;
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
        net.daum.android.cafe.util.setting.UserDataStoreManager.getBoolean.1 userDataStoreManager$getBoolean$10;
        if(d0 instanceof net.daum.android.cafe.util.setting.UserDataStoreManager.getBoolean.1) {
            userDataStoreManager$getBoolean$10 = (net.daum.android.cafe.util.setting.UserDataStoreManager.getBoolean.1)d0;
            int v = userDataStoreManager$getBoolean$10.label;
            if((v & 0x80000000) == 0) {
                userDataStoreManager$getBoolean$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    boolean Z$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return UserDataStoreManager.getBoolean(null, false, this);
                    }
                };
            }
            else {
                userDataStoreManager$getBoolean$10.label = v ^ 0x80000000;
            }
        }
        else {
            userDataStoreManager$getBoolean$10 = new ContinuationImpl(d0) {
                Object L$0;
                boolean Z$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return UserDataStoreManager.getBoolean(null, false, this);
                }
            };
        }
        Object object0 = userDataStoreManager$getBoolean$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(userDataStoreManager$getBoolean$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                i i0 = UserDataStoreManager.a;
                if(i0 != null) {
                    userDataStoreManager$getBoolean$10.L$0 = null;
                    userDataStoreManager$getBoolean$10.Z$0 = z;
                    userDataStoreManager$getBoolean$10.label = 1;
                    object0 = UserDataStoreManager.INSTANCE.get(i0, s, O7.a.boxBoolean(z), userDataStoreManager$getBoolean$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    return ((Boolean)object0).booleanValue() ? O7.a.boxBoolean(true) : O7.a.boxBoolean(false);
                }
                return z ? O7.a.boxBoolean(true) : O7.a.boxBoolean(false);
            }
            case 1: {
                String s1 = (String)userDataStoreManager$getBoolean$10.L$0;
                r.throwOnFailure(object0);
                return ((Boolean)object0).booleanValue() ? O7.a.boxBoolean(true) : O7.a.boxBoolean(false);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final boolean getBooleanSync(String s, boolean z) {
        A.checkNotNullParameter(s, "name");
        return UserDataStoreManager.a == null ? z : ((Boolean)UserDataStoreManager.INSTANCE.getSync(UserDataStoreManager.a, s, Boolean.valueOf(z))).booleanValue();
    }

    public final i getDataStore$app_prodRelease() {
        return UserDataStoreManager.a;
    }

    public static final Object getInt(String s, int v, d d0) {
        net.daum.android.cafe.util.setting.UserDataStoreManager.getInt.1 userDataStoreManager$getInt$10;
        if(d0 instanceof net.daum.android.cafe.util.setting.UserDataStoreManager.getInt.1) {
            userDataStoreManager$getInt$10 = (net.daum.android.cafe.util.setting.UserDataStoreManager.getInt.1)d0;
            int v1 = userDataStoreManager$getInt$10.label;
            if((v1 & 0x80000000) == 0) {
                userDataStoreManager$getInt$10 = new ContinuationImpl(d0) {
                    int I$0;
                    Object L$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return UserDataStoreManager.getInt(null, 0, this);
                    }
                };
            }
            else {
                userDataStoreManager$getInt$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            userDataStoreManager$getInt$10 = new ContinuationImpl(d0) {
                int I$0;
                Object L$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return UserDataStoreManager.getInt(null, 0, this);
                }
            };
        }
        Object object0 = userDataStoreManager$getInt$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(userDataStoreManager$getInt$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                i i0 = UserDataStoreManager.a;
                if(i0 != null) {
                    userDataStoreManager$getInt$10.L$0 = null;
                    userDataStoreManager$getInt$10.I$0 = v;
                    userDataStoreManager$getInt$10.label = 1;
                    object0 = UserDataStoreManager.INSTANCE.get(i0, s, O7.a.boxInt(v), userDataStoreManager$getInt$10);
                    return object0 == object1 ? object1 : O7.a.boxInt(((Number)object0).intValue());
                }
                break;
            }
            case 1: {
                String s1 = (String)userDataStoreManager$getInt$10.L$0;
                r.throwOnFailure(object0);
                v = ((Number)object0).intValue();
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return O7.a.boxInt(v);
    }

    public static final int getIntSync(String s, int v) {
        A.checkNotNullParameter(s, "name");
        return UserDataStoreManager.a == null ? v : ((Number)UserDataStoreManager.INSTANCE.getSync(UserDataStoreManager.a, s, v)).intValue();
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public V getJobScope() {
        return UserDataStoreManager.b;
    }

    public static final Object getLong(String s, long v, d d0) {
        net.daum.android.cafe.util.setting.UserDataStoreManager.getLong.1 userDataStoreManager$getLong$10;
        if(d0 instanceof net.daum.android.cafe.util.setting.UserDataStoreManager.getLong.1) {
            userDataStoreManager$getLong$10 = (net.daum.android.cafe.util.setting.UserDataStoreManager.getLong.1)d0;
            int v1 = userDataStoreManager$getLong$10.label;
            if((v1 & 0x80000000) == 0) {
                userDataStoreManager$getLong$10 = new ContinuationImpl(d0) {
                    long J$0;
                    Object L$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return UserDataStoreManager.getLong(null, 0L, this);
                    }
                };
            }
            else {
                userDataStoreManager$getLong$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            userDataStoreManager$getLong$10 = new ContinuationImpl(d0) {
                long J$0;
                Object L$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return UserDataStoreManager.getLong(null, 0L, this);
                }
            };
        }
        Object object0 = userDataStoreManager$getLong$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(userDataStoreManager$getLong$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                i i0 = UserDataStoreManager.a;
                if(i0 != null) {
                    userDataStoreManager$getLong$10.L$0 = null;
                    userDataStoreManager$getLong$10.J$0 = v;
                    userDataStoreManager$getLong$10.label = 1;
                    object0 = UserDataStoreManager.INSTANCE.get(i0, s, O7.a.boxLong(v), userDataStoreManager$getLong$10);
                    return object0 == object1 ? object1 : O7.a.boxLong(((Number)object0).longValue());
                }
                break;
            }
            case 1: {
                String s1 = (String)userDataStoreManager$getLong$10.L$0;
                r.throwOnFailure(object0);
                v = ((Number)object0).longValue();
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return O7.a.boxLong(v);
    }

    public static final long getLongSync(String s, long v) {
        A.checkNotNullParameter(s, "name");
        return UserDataStoreManager.a == null ? v : ((Number)UserDataStoreManager.INSTANCE.getSync(UserDataStoreManager.a, s, v)).longValue();
    }

    public final Object getString(String s, String s1, d d0) {
        net.daum.android.cafe.util.setting.UserDataStoreManager.getString.1 userDataStoreManager$getString$10;
        if(d0 instanceof net.daum.android.cafe.util.setting.UserDataStoreManager.getString.1) {
            userDataStoreManager$getString$10 = (net.daum.android.cafe.util.setting.UserDataStoreManager.getString.1)d0;
            int v = userDataStoreManager$getString$10.label;
            if((v & 0x80000000) == 0) {
                userDataStoreManager$getString$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        UserDataStoreManager.this = userDataStoreManager0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return UserDataStoreManager.this.getString(null, null, this);
                    }
                };
            }
            else {
                userDataStoreManager$getString$10.label = v ^ 0x80000000;
            }
        }
        else {
            userDataStoreManager$getString$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    UserDataStoreManager.this = userDataStoreManager0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return UserDataStoreManager.this.getString(null, null, this);
                }
            };
        }
        Object object0 = userDataStoreManager$getString$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(userDataStoreManager$getString$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                i i0 = UserDataStoreManager.a;
                if(i0 != null) {
                    userDataStoreManager$getString$10.L$0 = null;
                    userDataStoreManager$getString$10.L$1 = s1;
                    userDataStoreManager$getString$10.label = 1;
                    object0 = this.get(i0, s, s1, userDataStoreManager$getString$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    return ((String)object0) == null ? s1 : ((String)object0);
                }
                return s1;
            }
            case 1: {
                s1 = (String)userDataStoreManager$getString$10.L$1;
                String s2 = (String)userDataStoreManager$getString$10.L$0;
                r.throwOnFailure(object0);
                return ((String)object0) == null ? s1 : ((String)object0);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static final String getStringSync(String s) {
        A.checkNotNullParameter(s, "name");
        return UserDataStoreManager.INSTANCE.getStringSync(s, "");
    }

    public final String getStringSync(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "defValue");
        i i0 = UserDataStoreManager.a;
        if(i0 != null) {
            String s2 = (String)this.getSync(i0, s, s1);
            return s2 == null ? s1 : s2;
        }
        return s1;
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

    public final h getValueFlow(String s, Object object0) {
        A.checkNotNullParameter(s, "name");
        ConcurrentHashMap concurrentHashMap0 = UserDataStoreManager.f;
        Object object1 = concurrentHashMap0.get(s);
        if(object1 == null) {
            P p0 = f0.MutableStateFlow(null);
            t t0 = t.Companion.create(p0, s, object0);
            Object object2 = concurrentHashMap0.putIfAbsent(s, t0);
            object1 = object2 == null ? t0 : object2;
        }
        h h0 = j.filterNotNull(((t)object1).getDestValueFlow());
        A.checkNotNull(h0, "null cannot be cast to non-null type kotlinx.coroutines.flow.Flow<T of net.daum.android.cafe.util.setting.UserDataStoreManager.getValueFlow>");
        return h0;
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object initDataMapForCache(i i0, d d0) {
        return BaseDataStore.super.initDataMapForCache(i0, d0);
    }

    public final boolean isSet() {
        return UserDataStoreManager.a != null;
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

    public final Object put(String s, Object object0, d d0) {
        i i0 = UserDataStoreManager.a;
        if(i0 != null) {
            this.put(i0, s, object0);
        }
        return L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public void put(i i0, String s, Object object0) {
        BaseDataStore.super.put(i0, s, object0);
    }

    public static final void putSync(String s, int v) {
        A.checkNotNullParameter(s, "name");
        i i0 = UserDataStoreManager.a;
        if(i0 != null) {
            UserDataStoreManager.INSTANCE.put(i0, s, v);
        }
    }

    public static final void putSync(String s, long v) {
        A.checkNotNullParameter(s, "name");
        i i0 = UserDataStoreManager.a;
        if(i0 != null) {
            UserDataStoreManager.INSTANCE.put(i0, s, v);
        }
    }

    public static final void putSync(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(s1, "value");
        i i0 = UserDataStoreManager.a;
        if(i0 != null) {
            UserDataStoreManager.INSTANCE.put(i0, s, s1);
        }
    }

    public static final void putSync(String s, boolean z) {
        A.checkNotNullParameter(s, "name");
        i i0 = UserDataStoreManager.a;
        if(i0 != null) {
            UserDataStoreManager.INSTANCE.put(i0, s, Boolean.valueOf(z));
        }
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object putValue(i i0, c c0, Object object0, d d0) {
        return BaseDataStore.super.putValue(i0, c0, object0, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object removeBoolean(i i0, String s, d d0) {
        return BaseDataStore.super.removeBoolean(i0, s, d0);
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public Object removeInt(i i0, String s, d d0) {
        return BaseDataStore.super.removeInt(i0, s, d0);
    }

    public final Object removeInt(String s, d d0) {
        i i0 = UserDataStoreManager.a;
        if(i0 != null) {
            Object object0 = this.removeInt(i0, s, d0);
            return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        return L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public void removeString(i i0, String s) {
        BaseDataStore.super.removeString(i0, s);
    }

    public final void removeString(String s) {
        A.checkNotNullParameter(s, "name");
        i i0 = UserDataStoreManager.a;
        if(i0 != null) {
            this.removeString(i0, s);
        }
    }

    @Override  // net.daum.android.cafe.v5.data.base.BaseDataStore
    public void removeStrings(i i0, String[] arr_s) {
        BaseDataStore.super.removeStrings(i0, arr_s);
    }

    public final void setDataStore$app_prodRelease(i i0) {
        UserDataStoreManager.a = i0;
    }

    public void setJobScope(V v0) {
        UserDataStoreManager.b = v0;
    }

    public final void setOrClear(String s) {
        if(s != null && !T.isBlank(s)) {
            HashMap hashMap0 = UserDataStoreManager.d;
            Pair pair0 = (Pair)hashMap0.get(s);
            if(pair0 == null) {
                __monitor_enter(this);
                try {
                    pair0 = (Pair)hashMap0.get(s);
                    if(pair0 == null) {
                        i i0 = new net.daum.android.cafe.util.setting.i(s).create(MainApplication.Companion.getInstance());
                        ExecutorService executorService0 = Executors.newSingleThreadExecutor();
                        A.checkNotNullExpressionValue(executorService0, "newSingleThreadExecutor(...)");
                        pair0 = new Pair(i0, W.CoroutineScope(C0.from(executorService0).plus(o1.SupervisorJob$default(null, 1, null))));
                        hashMap0.put(s, pair0);
                    }
                }
                catch(Throwable throwable0) {
                    __monitor_exit(this);
                    throw throwable0;
                }
                __monitor_exit(this);
            }
            UserDataStoreManager.a = (i)pair0.component1();
            this.setJobScope(((V)pair0.component2()));
            V v0 = this.getJobScope();
            if(v0 != null) {
                l.launch$default(v0, null, null, new UserDataStoreManager.set.1(s, null), 3, null);
            }
            u u0 = new u(s);
            ((StateFlowImpl)UserDataStoreManager.c).tryEmit(u0);
            return;
        }
        i i1 = UserDataStoreManager.a;
        if(i1 != null) {
            this.destroyCache(i1);
        }
        UserDataStoreManager.a = null;
        ((StateFlowImpl)UserDataStoreManager.c).tryEmit(v.INSTANCE);
    }
}

