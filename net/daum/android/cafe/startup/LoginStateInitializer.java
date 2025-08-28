package net.daum.android.cafe.startup;

import F1.b;
import O7.i;
import U7.p;
import Yb.f;
import Yb.g;
import Yb.h;
import android.content.Context;
import androidx.lifecycle.h0;
import androidx.lifecycle.y;
import cc.a;
import cc.c;
import com.kakao.adfit.AdFitSdk;
import com.kakao.emoticon.KakaoEmoticon;
import com.kakao.tiara.TiaraSettings;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.F;
import net.daum.android.cafe.activity.homemain.apphome.AppHomeMigrationRepository;
import net.daum.android.cafe.activity.homemain.apphome.AppHomeRepository;
import net.daum.android.cafe.activity.homemain.apphome.AppHomeRepositoryCleaner;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.feature.login.CafeLoginInitializer;
import net.daum.android.cafe.push.NotificationController;
import net.daum.android.cafe.util.AppStateSender;
import net.daum.android.cafe.util.PushManager;
import net.daum.android.cafe.util.W;
import net.daum.android.cafe.util.setting.UserDataStoreManager;
import net.daum.android.cafe.v5.data.repository.U;
import net.daum.android.cafe.v5.data.repository.VisitLogRepositoryImpl;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010)\u001A\u00020\u00022\u0006\u0010*\u001A\u00020+H\u0016J\u001A\u0010,\u001A\u00020\u00022\u0006\u0010*\u001A\u00020+2\b\u0010-\u001A\u0004\u0018\u00010.H\u0002J\u001A\u0010/\u001A\u0014\u0012\u0010\u0012\u000E\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010100H\u0016R\u001E\u0010\u0005\u001A\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001E\u0010\u000B\u001A\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u001E\u0010\u0011\u001A\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001E\u0010\u0017\u001A\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR\u001E\u0010\u001D\u001A\u00020\u001E8\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"R\u001E\u0010#\u001A\u00020$8\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b%\u0010&\"\u0004\b\'\u0010(¨\u00062"}, d2 = {"Lnet/daum/android/cafe/startup/LoginStateInitializer;", "Landroidx/startup/Initializer;", "", "<init>", "()V", "getLoginStateChangedUseCase", "Lnet/daum/android/cafe/login/domain/usecase/GetLoginStateChangedUseCase;", "getGetLoginStateChangedUseCase", "()Lnet/daum/android/cafe/login/domain/usecase/GetLoginStateChangedUseCase;", "setGetLoginStateChangedUseCase", "(Lnet/daum/android/cafe/login/domain/usecase/GetLoginStateChangedUseCase;)V", "getExceptionStateUseCase", "Lnet/daum/android/cafe/login/domain/usecase/GetExceptionStateUseCase;", "getGetExceptionStateUseCase", "()Lnet/daum/android/cafe/login/domain/usecase/GetExceptionStateUseCase;", "setGetExceptionStateUseCase", "(Lnet/daum/android/cafe/login/domain/usecase/GetExceptionStateUseCase;)V", "getLastLoginUserIdUseCase", "Lnet/daum/android/cafe/login/domain/usecase/GetLastLoginUserIdUseCase;", "getGetLastLoginUserIdUseCase", "()Lnet/daum/android/cafe/login/domain/usecase/GetLastLoginUserIdUseCase;", "setGetLastLoginUserIdUseCase", "(Lnet/daum/android/cafe/login/domain/usecase/GetLastLoginUserIdUseCase;)V", "appHomeRepository", "Lnet/daum/android/cafe/activity/homemain/apphome/AppHomeRepository;", "getAppHomeRepository", "()Lnet/daum/android/cafe/activity/homemain/apphome/AppHomeRepository;", "setAppHomeRepository", "(Lnet/daum/android/cafe/activity/homemain/apphome/AppHomeRepository;)V", "appHomeMigrationRepository", "Lnet/daum/android/cafe/activity/homemain/apphome/AppHomeMigrationRepository;", "getAppHomeMigrationRepository", "()Lnet/daum/android/cafe/activity/homemain/apphome/AppHomeMigrationRepository;", "setAppHomeMigrationRepository", "(Lnet/daum/android/cafe/activity/homemain/apphome/AppHomeMigrationRepository;)V", "visitLogClearRepository", "Lnet/daum/android/cafe/v5/data/repository/VisitLogClearRepository;", "getVisitLogClearRepository", "()Lnet/daum/android/cafe/v5/data/repository/VisitLogClearRepository;", "setVisitLogClearRepository", "(Lnet/daum/android/cafe/v5/data/repository/VisitLogClearRepository;)V", "create", "context", "Landroid/content/Context;", "setOrClearByLoginAccount", "loginAccount", "Lnet/daum/android/cafe/feature/login/domain/model/LoginAccountModel;", "dependencies", "", "Ljava/lang/Class;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class LoginStateInitializer implements b {
    public static final int $stable = 8;
    public AppHomeMigrationRepository appHomeMigrationRepository;
    public AppHomeRepository appHomeRepository;
    public a getExceptionStateUseCase;
    public cc.b getLastLoginUserIdUseCase;
    public c getLoginStateChangedUseCase;
    public U visitLogClearRepository;

    public LoginStateInitializer() {
        super();
    }

    public static final void access$setOrClearByLoginAccount(LoginStateInitializer loginStateInitializer0, Context context0, g g0) {
        L l0;
        String s;
        loginStateInitializer0.getClass();
        W w0 = W.INSTANCE;
        if(g0 == null) {
            s = "";
        }
        else {
            s = g0.getUserId();
            if(s == null) {
                s = "";
            }
        }
        w0.setUserId(s);
        String s1 = null;
        UserDataStoreManager.INSTANCE.setOrClear((g0 == null ? null : g0.getUserId()));
        if(g0 == null) {
            l0 = null;
        }
        else {
            String s2 = g0.getKakaoAccountId();
            if(s2 == null) {
                l0 = null;
            }
            else {
                AdFitSdk.setKakaoAccountId(context0, s2);
                l0 = L.INSTANCE;
            }
        }
        if(l0 == null) {
            AdFitSdk.clearKakaoAccountInfo();
        }
        t.INSTANCE.getInstance().getSettings().setAccountId((g0 == null ? null : g0.getKakaoAccountId()));
        TiaraSettings tiaraSettings0 = t.INSTANCE.getInstance().getSettings();
        if(g0 != null) {
            s1 = g0.getUserId();
        }
        tiaraSettings0.setDaumUserId(s1);
    }

    @Override  // F1.b
    public Object create(Context context0) {
        this.create(context0);
        return L.INSTANCE;
    }

    public void create(Context context0) {
        A.checkNotNullParameter(context0, "context");
        ((F)net.daum.android.cafe.startup.b.Companion.resolve(context0)).inject(this);
        y y0 = h0.Companion.get().getLifecycle();
        FlowKt.launchWithLifecycle$default(this.getGetLoginStateChangedUseCase().invoke(), y0, null, new p(context0, null) {
            final Context $context;
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                LoginStateInitializer.this = loginStateInitializer0;
                this.$context = context0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.startup.LoginStateInitializer.create.1(LoginStateInitializer.this, this.$context, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(f f0, d d0) {
                return ((net.daum.android.cafe.startup.LoginStateInitializer.create.1)this.create(f0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((f)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object2;
                int v3;
                f f2;
                Yb.b b1;
                PushManager pushManager0;
                f f3;
                int v7;
                LoginStateInitializer loginStateInitializer1;
                int v6;
                f f5;
                int v8;
                f f0 = (f)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int v = 0;
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        LoginStateInitializer loginStateInitializer2 = LoginStateInitializer.this;
                        Context context0 = this.$context;
                        if(f0 instanceof Yb.a) {
                            LoginStateInitializer.access$setOrClearByLoginAccount(loginStateInitializer2, context0, ((Yb.a)f0).getData());
                            PushManager.registerByFirebaseMessagingInstance$default(PushManager.INSTANCE, null, null, 3, null);
                            AppHomeRepository appHomeRepository0 = loginStateInitializer2.getAppHomeRepository();
                            this.L$0 = null;
                            this.L$1 = f0;
                            this.L$2 = loginStateInitializer2;
                            this.L$3 = null;
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.label = 1;
                            if(appHomeRepository0.sync(this) == object1) {
                                return object1;
                            }
                            f5 = f0;
                            v7 = 0;
                            loginStateInitializer1 = loginStateInitializer2;
                            v8 = 0;
                        label_61:
                            AppHomeMigrationRepository appHomeMigrationRepository0 = loginStateInitializer1.getAppHomeMigrationRepository();
                            this.L$0 = null;
                            this.L$1 = f5;
                            this.L$2 = loginStateInitializer1;
                            this.L$3 = null;
                            this.I$0 = v7;
                            this.I$1 = v8;
                            this.label = 2;
                            if(appHomeMigrationRepository0.migrateAppHome(this) == object1) {
                                return object1;
                            }
                            v6 = v8;
                            f3 = f5;
                        label_73:
                            U u0 = loginStateInitializer1.getVisitLogClearRepository();
                            this.L$0 = null;
                            this.L$1 = f3;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.I$0 = v7;
                            this.I$1 = v6;
                            this.label = 3;
                            if(((VisitLogRepositoryImpl)u0).removeLogsExceptForMine(this) == object1) {
                                return object1;
                            }
                        label_83:
                            KakaoEmoticon.updateSessionState();
                            NotificationController.INSTANCE.clear();
                            f2 = f3;
                        }
                        else {
                            f2 = f0;
                        }
                        LoginStateInitializer loginStateInitializer3 = LoginStateInitializer.this;
                        Context context1 = this.$context;
                        if(f2 instanceof Yb.b) {
                            LoginStateInitializer.access$setOrClearByLoginAccount(loginStateInitializer3, context1, ((Yb.b)f2).getData());
                            PushManager pushManager1 = PushManager.INSTANCE;
                            cc.b b2 = loginStateInitializer3.getGetLastLoginUserIdUseCase();
                            this.L$0 = null;
                            this.L$1 = f2;
                            this.L$2 = i.nullOutSpilledVariable(((Yb.b)f2));
                            this.L$3 = pushManager1;
                            this.I$0 = 0;
                            this.I$1 = 0;
                            this.label = 4;
                            object2 = b2.invoke(this);
                            if(object2 == object1) {
                                return object1;
                            }
                            pushManager0 = pushManager1;
                            b1 = (Yb.b)f2;
                            v3 = 0;
                        label_107:
                            pushManager0.unsubscribe(((String)object2));
                            AppHomeRepositoryCleaner appHomeRepositoryCleaner0 = new AppHomeRepositoryCleaner();
                            this.L$0 = null;
                            this.L$1 = f2;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.I$0 = v;
                            this.I$1 = v3;
                            this.label = 5;
                            if(appHomeRepositoryCleaner0.invoke(this) == object1) {
                                return object1;
                            }
                            KakaoEmoticon.updateSessionState();
                            NotificationController.INSTANCE.clear();
                        }
                        break;
                    }
                    case 1: {
                        v8 = this.I$1;
                        v7 = this.I$0;
                        g g2 = (g)this.L$3;
                        loginStateInitializer1 = (LoginStateInitializer)this.L$2;
                        f5 = (f)this.L$1;
                        r.throwOnFailure(object0);
                        goto label_61;
                    }
                    case 2: {
                        int v4 = this.I$1;
                        int v5 = this.I$0;
                        g g1 = (g)this.L$3;
                        LoginStateInitializer loginStateInitializer0 = (LoginStateInitializer)this.L$2;
                        f f4 = (f)this.L$1;
                        r.throwOnFailure(object0);
                        v6 = v4;
                        f3 = f4;
                        loginStateInitializer1 = loginStateInitializer0;
                        v7 = v5;
                        goto label_73;
                    }
                    case 3: {
                        g g0 = (g)this.L$2;
                        f3 = (f)this.L$1;
                        r.throwOnFailure(object0);
                        goto label_83;
                    }
                    case 4: {
                        int v1 = this.I$1;
                        int v2 = this.I$0;
                        pushManager0 = (PushManager)this.L$3;
                        b1 = (Yb.b)this.L$2;
                        f2 = (f)this.L$1;
                        r.throwOnFailure(object0);
                        v3 = v1;
                        v = v2;
                        object2 = object0;
                        goto label_107;
                    }
                    case 5: {
                        Yb.b b0 = (Yb.b)this.L$2;
                        f f1 = (f)this.L$1;
                        r.throwOnFailure(object0);
                        KakaoEmoticon.updateSessionState();
                        NotificationController.INSTANCE.clear();
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.getGetExceptionStateUseCase().invoke(), y0, null, new p() {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.startup.LoginStateInitializer.create.2(d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(h h0, d d0) {
                return ((net.daum.android.cafe.startup.LoginStateInitializer.create.2)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((h)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                h h0 = (h)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                AppStateSender.INSTANCE.sendLoginSdkError(h0);
                return L.INSTANCE;
            }
        }, 2, null);
    }

    @Override  // F1.b
    public List dependencies() {
        return kotlin.collections.h0.listOf(new Class[]{DependencyGraphInitializer.class, CafeInitializer.class, CafeLoginInitializer.class});
    }

    public final AppHomeMigrationRepository getAppHomeMigrationRepository() {
        AppHomeMigrationRepository appHomeMigrationRepository0 = this.appHomeMigrationRepository;
        if(appHomeMigrationRepository0 != null) {
            return appHomeMigrationRepository0;
        }
        A.throwUninitializedPropertyAccessException("appHomeMigrationRepository");
        return null;
    }

    public final AppHomeRepository getAppHomeRepository() {
        AppHomeRepository appHomeRepository0 = this.appHomeRepository;
        if(appHomeRepository0 != null) {
            return appHomeRepository0;
        }
        A.throwUninitializedPropertyAccessException("appHomeRepository");
        return null;
    }

    public final a getGetExceptionStateUseCase() {
        a a0 = this.getExceptionStateUseCase;
        if(a0 != null) {
            return a0;
        }
        A.throwUninitializedPropertyAccessException("getExceptionStateUseCase");
        return null;
    }

    public final cc.b getGetLastLoginUserIdUseCase() {
        cc.b b0 = this.getLastLoginUserIdUseCase;
        if(b0 != null) {
            return b0;
        }
        A.throwUninitializedPropertyAccessException("getLastLoginUserIdUseCase");
        return null;
    }

    public final c getGetLoginStateChangedUseCase() {
        c c0 = this.getLoginStateChangedUseCase;
        if(c0 != null) {
            return c0;
        }
        A.throwUninitializedPropertyAccessException("getLoginStateChangedUseCase");
        return null;
    }

    public final U getVisitLogClearRepository() {
        U u0 = this.visitLogClearRepository;
        if(u0 != null) {
            return u0;
        }
        A.throwUninitializedPropertyAccessException("visitLogClearRepository");
        return null;
    }

    public final void setAppHomeMigrationRepository(AppHomeMigrationRepository appHomeMigrationRepository0) {
        A.checkNotNullParameter(appHomeMigrationRepository0, "<set-?>");
        this.appHomeMigrationRepository = appHomeMigrationRepository0;
    }

    public final void setAppHomeRepository(AppHomeRepository appHomeRepository0) {
        A.checkNotNullParameter(appHomeRepository0, "<set-?>");
        this.appHomeRepository = appHomeRepository0;
    }

    public final void setGetExceptionStateUseCase(a a0) {
        A.checkNotNullParameter(a0, "<set-?>");
        this.getExceptionStateUseCase = a0;
    }

    public final void setGetLastLoginUserIdUseCase(cc.b b0) {
        A.checkNotNullParameter(b0, "<set-?>");
        this.getLastLoginUserIdUseCase = b0;
    }

    public final void setGetLoginStateChangedUseCase(c c0) {
        A.checkNotNullParameter(c0, "<set-?>");
        this.getLoginStateChangedUseCase = c0;
    }

    public final void setVisitLogClearRepository(U u0) {
        A.checkNotNullParameter(u0, "<set-?>");
        this.visitLogClearRepository = u0;
    }
}

