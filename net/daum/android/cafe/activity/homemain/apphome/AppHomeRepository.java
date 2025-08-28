package net.daum.android.cafe.activity.homemain.apphome;

import C9.g;
import Hb.e;
import com.google.gson.d;
import kotlin.L;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.model.apphome.AppHome;
import net.daum.android.cafe.model.homeedit.AppHomeBody;
import net.daum.android.cafe.model.homeedit.AppHomeDownloadResult;
import net.daum.android.cafe.util.setting.UserDataStoreManager;
import net.daum.android.cafe.util.z0;
import okhttp3.B0;
import okhttp3.j0;
import v7.N;
import v7.j;

public final class AppHomeRepository {
    public static final int $stable = 0;
    public static final a Companion = null;
    public static final int HAS_NOT_COMPLETED_UPLOAD = -2;
    public static final int YET_NOT_EDITED = -1;
    public final e a;
    public final RetrofitManager b;
    public final d c;
    public boolean d;

    static {
        AppHomeRepository.Companion = new a(null);
        AppHomeRepository.$stable = 8;
    }

    public AppHomeRepository() {
        super();
        this.a = v.getCafeApi();
        this.b = new RetrofitManager();
        this.c = new d();
        this.d = true;
    }

    public final B0 a() {
        j0 j00 = j0.Companion.parse("application/json");
        AppHomeBody appHomeBody0 = new AppHomeBody((z0.isTablet() ? "pad" : "phone"), UserDataStoreManager.getStringSync("apphomeJsonString"));
        String s = this.c.toJson(appHomeBody0);
        A.checkNotNullExpressionValue(s, "toJson(...)");
        return B0.Companion.create(j00, s);
    }

    public static final Object access$getLocalAppHomeJsonVersion(AppHomeRepository appHomeRepository0, kotlin.coroutines.d d0) {
        appHomeRepository0.getClass();
        return UserDataStoreManager.getInt("apphomeJsonVersion", -1, d0);
    }

    public static final Object access$hasNotCompletedUpload(AppHomeRepository appHomeRepository0, kotlin.coroutines.d d0) {
        return appHomeRepository0.b(d0);
    }

    public static final Object access$localAppHomeIsEmpty(AppHomeRepository appHomeRepository0, kotlin.coroutines.d d0) {
        return appHomeRepository0.c(d0);
    }

    public static final Object access$needDownload(AppHomeRepository appHomeRepository0, kotlin.coroutines.d d0) {
        return appHomeRepository0.d(d0);
    }

    public final Object b(kotlin.coroutines.d d0) {
        int v1;
        AppHomeRepository.hasNotCompletedUpload.1 appHomeRepository$hasNotCompletedUpload$10;
        if(d0 instanceof AppHomeRepository.hasNotCompletedUpload.1) {
            appHomeRepository$hasNotCompletedUpload$10 = (AppHomeRepository.hasNotCompletedUpload.1)d0;
            int v = appHomeRepository$hasNotCompletedUpload$10.label;
            if((v & 0x80000000) == 0) {
                appHomeRepository$hasNotCompletedUpload$10 = new AppHomeRepository.hasNotCompletedUpload.1(this, d0);
            }
            else {
                appHomeRepository$hasNotCompletedUpload$10.label = v ^ 0x80000000;
            }
        }
        else {
            appHomeRepository$hasNotCompletedUpload$10 = new AppHomeRepository.hasNotCompletedUpload.1(this, d0);
        }
        Object object0 = appHomeRepository$hasNotCompletedUpload$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch(appHomeRepository$hasNotCompletedUpload$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                appHomeRepository$hasNotCompletedUpload$10.I$0 = -2;
                appHomeRepository$hasNotCompletedUpload$10.label = 1;
                Object object2 = UserDataStoreManager.getInt("apphomeJsonVersion", -1, appHomeRepository$hasNotCompletedUpload$10);
                if(object2 == object1) {
                    return object1;
                }
                v1 = -2;
                object0 = object2;
                break;
            }
            case 1: {
                v1 = appHomeRepository$hasNotCompletedUpload$10.I$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(v1 != ((Number)object0).intValue()) {
            z = false;
        }
        return O7.a.boxBoolean(z);
    }

    public final Object c(kotlin.coroutines.d d0) {
        AppHomeRepository.localAppHomeIsEmpty.1 appHomeRepository$localAppHomeIsEmpty$10;
        if(d0 instanceof AppHomeRepository.localAppHomeIsEmpty.1) {
            appHomeRepository$localAppHomeIsEmpty$10 = (AppHomeRepository.localAppHomeIsEmpty.1)d0;
            int v = appHomeRepository$localAppHomeIsEmpty$10.label;
            if((v & 0x80000000) == 0) {
                appHomeRepository$localAppHomeIsEmpty$10 = new AppHomeRepository.localAppHomeIsEmpty.1(this, d0);
            }
            else {
                appHomeRepository$localAppHomeIsEmpty$10.label = v ^ 0x80000000;
            }
        }
        else {
            appHomeRepository$localAppHomeIsEmpty$10 = new AppHomeRepository.localAppHomeIsEmpty.1(this, d0);
        }
        Object object0 = appHomeRepository$localAppHomeIsEmpty$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch(appHomeRepository$localAppHomeIsEmpty$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                appHomeRepository$localAppHomeIsEmpty$10.label = 1;
                object0 = UserDataStoreManager.getInt("apphomeJsonVersion", -1, appHomeRepository$localAppHomeIsEmpty$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((Number)object0).intValue() != -1) {
            z = false;
        }
        return O7.a.boxBoolean(z);
    }

    public final Object d(kotlin.coroutines.d d0) {
        AppHomeRepository.needDownload.1 appHomeRepository$needDownload$10;
        if(d0 instanceof AppHomeRepository.needDownload.1) {
            appHomeRepository$needDownload$10 = (AppHomeRepository.needDownload.1)d0;
            int v = appHomeRepository$needDownload$10.label;
            if((v & 0x80000000) == 0) {
                appHomeRepository$needDownload$10 = new AppHomeRepository.needDownload.1(this, d0);
            }
            else {
                appHomeRepository$needDownload$10.label = v ^ 0x80000000;
            }
        }
        else {
            appHomeRepository$needDownload$10 = new AppHomeRepository.needDownload.1(this, d0);
        }
        Object object0 = appHomeRepository$needDownload$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch(appHomeRepository$needDownload$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                appHomeRepository$needDownload$10.label = 1;
                object0 = this.c(appHomeRepository$needDownload$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(!((Boolean)object0).booleanValue() && !this.d) {
            z = false;
        }
        return O7.a.boxBoolean(z);
    }

    public final boolean requestUpdateAppHome(AppHomeDownloadResult appHomeDownloadResult0) {
        AppHome appHome0;
        A.checkNotNullParameter(appHomeDownloadResult0, "appHomeDownloadResult");
        AppHomeBody appHomeBody0 = appHomeDownloadResult0.getAppHome();
        String s = appHomeBody0.getView();
        d d0 = this.c;
        if(s == null) {
            appHome0 = null;
        }
        else {
            Object object0 = d0.fromJson(s, AppHome.class);
            A.checkNotNullExpressionValue(object0, "fromJson(...)");
            appHome0 = (AppHome)object0;
        }
        int v = appHomeBody0.getVersion();
        if(v > UserDataStoreManager.getIntSync("apphomeJsonVersion", -1) || -2 == v) {
            String s1 = d0.toJson(appHome0);
            A.checkNotNullExpressionValue(s1, "toJson(...)");
            UserDataStoreManager.putSync("apphomeJsonVersion", v);
            UserDataStoreManager.putSync("apphomeJsonString", s1);
            return true;
        }
        return false;
    }

    public final Object sync(kotlin.coroutines.d d0) {
        net.daum.android.cafe.activity.homemain.apphome.AppHomeRepository.sync.1 appHomeRepository$sync$10;
        if(d0 instanceof net.daum.android.cafe.activity.homemain.apphome.AppHomeRepository.sync.1) {
            appHomeRepository$sync$10 = (net.daum.android.cafe.activity.homemain.apphome.AppHomeRepository.sync.1)d0;
            int v = appHomeRepository$sync$10.label;
            if((v & 0x80000000) == 0) {
                appHomeRepository$sync$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        AppHomeRepository.this = appHomeRepository0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return AppHomeRepository.this.sync(this);
                    }
                };
            }
            else {
                appHomeRepository$sync$10.label = v ^ 0x80000000;
            }
        }
        else {
            appHomeRepository$sync$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    AppHomeRepository.this = appHomeRepository0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return AppHomeRepository.this.sync(this);
                }
            };
        }
        Object object0 = appHomeRepository$sync$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        RetrofitManager retrofitManager0 = this.b;
        e e0 = this.a;
        switch(appHomeRepository$sync$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                appHomeRepository$sync$10.label = 1;
                object0 = this.b(appHomeRepository$sync$10);
                if(object0 == object1) {
                    return object1;
                }
                goto label_21;
            }
            case 1: {
                r.throwOnFailure(object0);
            label_21:
                if(((Boolean)object0).booleanValue()) {
                    N n0 = e0.uploadAppHome(this.a());
                    A.checkNotNullExpressionValue(n0, "uploadAppHome(...)");
                    retrofitManager0.subscribe(n0, new g(this, 16), new Bd.d(4));
                    return L.INSTANCE;
                }
                appHomeRepository$sync$10.label = 2;
                object0 = this.d(appHomeRepository$sync$10);
                if(object0 == object1) {
                    return object1;
                }
                goto label_31;
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        r.throwOnFailure(object0);
    label_31:
        if(((Boolean)object0).booleanValue()) {
            j j0 = e0.downloadAppHome((z0.isTablet() ? "pad" : "phone"));
            A.checkNotNullExpressionValue(j0, "downloadAppHome(...)");
            retrofitManager0.subscribe(j0, new b(this));
        }
        return L.INSTANCE;
    }

    public final void unsubscribe() {
        this.b.unsubscribeAll();
    }

    public final void upload(A7.g g0, A7.g g1) {
        A.checkNotNullParameter(g0, "successCallback");
        A.checkNotNullParameter(g1, "errorCallback");
        B0 b00 = this.a();
        N n0 = this.a.uploadAppHome(b00);
        A.checkNotNullExpressionValue(n0, "uploadAppHome(...)");
        this.b.subscribe(n0, g0, g1);
    }
}

