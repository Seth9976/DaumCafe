package com.kakao.sdk.user;

import U7.p;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import com.kakao.sdk.user.model.AccessTokenInfo;
import java.util.concurrent.TimeUnit;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u0000 \u000E2\u00020\u0001:\u0001\u000EB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001F\u0010\t\u001A\u00020\b2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\f\u001A\u00020\u000B8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000F"}, d2 = {"Lcom/kakao/sdk/user/AppLifecycleObserver;", "Landroidx/lifecycle/C;", "<init>", "()V", "Landroidx/lifecycle/F;", "source", "Landroidx/lifecycle/Lifecycle$Event;", "event", "Lkotlin/L;", "onStateChanged", "(Landroidx/lifecycle/F;Landroidx/lifecycle/Lifecycle$Event;)V", "", "prevTimeMillis", "J", "Companion", "user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AppLifecycleObserver implements C {
    @Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001A\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001A\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001A\u00020\u000B8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000E"}, d2 = {"Lcom/kakao/sdk/user/AppLifecycleObserver$Companion;", "", "<init>", "()V", "Lcom/kakao/sdk/user/AppLifecycleObserver;", "instance$delegate", "Lkotlin/l;", "getInstance", "()Lcom/kakao/sdk/user/AppLifecycleObserver;", "getInstance$annotations", "instance", "", "INTERVAL_HOUR", "I", "user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final AppLifecycleObserver getInstance() {
            return (AppLifecycleObserver)AppLifecycleObserver.instance$delegate.getValue();
        }

        public static void getInstance$annotations() {
        }
    }

    public static final Companion Companion = null;
    private static final int INTERVAL_HOUR = 6;
    private static final l instance$delegate;
    private long prevTimeMillis;

    static {
        AppLifecycleObserver.Companion = new Companion(null);
        AppLifecycleObserver.instance$delegate = n.lazy(AppLifecycleObserver.Companion.instance.2.INSTANCE);
    }

    public AppLifecycleObserver() {
        super();
    }

    public static final AppLifecycleObserver getInstance() {
        return AppLifecycleObserver.Companion.getInstance();
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(f0, "source");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        if(lifecycle$Event0 != Lifecycle.Event.ON_START) {
            return;
        }
        long v = System.currentTimeMillis();
        if(TimeUnit.MILLISECONDS.toHours(v - this.prevTimeMillis) < 6L) {
            return;
        }
        this.prevTimeMillis = v;
        UserApiClient.Companion.getInstance().checkAccessToken$user_release(com.kakao.sdk.user.AppLifecycleObserver.onStateChanged.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\b\u0010\u0001\u001A\u0004\u0018\u00010\u00002\b\u0010\u0003\u001A\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/kakao/sdk/user/model/AccessTokenInfo;", "<anonymous parameter 0>", "", "<anonymous parameter 1>", "Lkotlin/L;", "invoke", "(Lcom/kakao/sdk/user/model/AccessTokenInfo;Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
        final class com.kakao.sdk.user.AppLifecycleObserver.onStateChanged.1 extends Lambda implements p {
            public static final com.kakao.sdk.user.AppLifecycleObserver.onStateChanged.1 INSTANCE;

            static {
                com.kakao.sdk.user.AppLifecycleObserver.onStateChanged.1.INSTANCE = new com.kakao.sdk.user.AppLifecycleObserver.onStateChanged.1();
            }

            public com.kakao.sdk.user.AppLifecycleObserver.onStateChanged.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((AccessTokenInfo)object0), ((Throwable)object1));
                return L.INSTANCE;
            }

            public final void invoke(AccessTokenInfo accessTokenInfo0, Throwable throwable0) {
            }
        }

    }
}

