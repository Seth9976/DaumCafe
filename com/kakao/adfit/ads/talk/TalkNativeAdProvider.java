package com.kakao.adfit.ads.talk;

import B.e;
import Q3.k;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import com.google.common.base.z;
import com.kakao.adfit.ads.AdError;
import com.kakao.adfit.d.c1;
import com.kakao.adfit.d.d;
import com.kakao.adfit.d.f;
import com.kakao.adfit.d.h1;
import com.kakao.adfit.d.i1;
import com.kakao.adfit.d.j1;
import com.kakao.adfit.d.k1;
import com.kakao.adfit.d.m1.b;
import com.kakao.adfit.d.m1;
import com.kakao.adfit.d.n0;
import com.kakao.adfit.d.n1;
import com.kakao.adfit.d.n;
import com.kakao.adfit.d.o1;
import com.kakao.adfit.d.r0.h;
import com.kakao.adfit.d.r0;
import com.kakao.adfit.d.t0;
import com.kakao.adfit.d.v0.c;
import com.kakao.adfit.d.v0;
import com.kakao.adfit.m.g;
import com.kakao.adfit.n.a0;
import com.kakao.adfit.n.d0;
import com.kakao.adfit.n.r;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.s;
import kotlin.text.T;

@r
@Metadata(d1 = {"\u0000\u009A\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\t\n\u0002\b\n\b\u0007\u0018\u0000 g2\u00020\u0001:\u0002hgB!\b\u0002\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\r\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b\u000B\u0010\fJ\r\u0010\r\u001A\u00020\n\u00A2\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001A\u00020\n2\u0006\u0010\u000F\u001A\u00020\u000E\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u001F\u0010\u0015\u001A\u00020\n2\u0006\u0010\u0013\u001A\u00020\u00122\b\u0010\u0014\u001A\u0004\u0018\u00010\u0001\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001A\u00020\u0012\u00A2\u0006\u0004\b\u0017\u0010\u0018J\u001F\u0010\u001B\u001A\u00020\n2\u0006\u0010\u0019\u001A\u00020\u00062\b\u0010\u001A\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u000F\u0010\u001E\u001A\u0004\u0018\u00010\u001D\u00A2\u0006\u0004\b\u001E\u0010\u001FJ\r\u0010 \u001A\u00020\n\u00A2\u0006\u0004\b \u0010\fJ\r\u0010!\u001A\u00020\n\u00A2\u0006\u0004\b!\u0010\fJ\u0017\u0010#\u001A\u00020\n2\u0006\u0010\"\u001A\u00020\u0012H\u0002\u00A2\u0006\u0004\b#\u0010$J\u0017\u0010%\u001A\u00020\n2\u0006\u0010\"\u001A\u00020\u0012H\u0002\u00A2\u0006\u0004\b%\u0010$J\u000F\u0010&\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b&\u0010\fJ\'\u0010#\u001A\u00020\n2\u0006\u0010(\u001A\u00020\'2\u0006\u0010*\u001A\u00020)2\u0006\u0010+\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b#\u0010,J\'\u0010#\u001A\u00020\n2\u0006\u0010(\u001A\u00020\'2\u0006\u0010.\u001A\u00020-2\u0006\u0010+\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b#\u0010/J\'\u0010#\u001A\u00020\n2\u0006\u0010(\u001A\u00020\'2\u0006\u00101\u001A\u0002002\u0006\u0010+\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b#\u00102J\u000F\u00103\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b3\u0010\fJ\'\u0010#\u001A\u00020\n2\u0006\u0010(\u001A\u00020\'2\u0006\u00105\u001A\u0002042\u0006\u0010+\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b#\u00106J\u000F\u00107\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b7\u0010\fJ\u001F\u0010#\u001A\u00020\n2\u0006\u00108\u001A\u00020\u00122\u0006\u00109\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b#\u0010:J\u0017\u0010;\u001A\u00020\n2\u0006\u00108\u001A\u00020\u0012H\u0002\u00A2\u0006\u0004\b;\u0010$J\'\u0010#\u001A\u00020\n2\u0006\u0010=\u001A\u00020<2\u0006\u0010>\u001A\u00020\u000E2\u0006\u0010?\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b#\u0010@J\u000F\u0010;\u001A\u00020\u000EH\u0002\u00A2\u0006\u0004\b;\u0010AJ\u000F\u0010B\u001A\u00020\nH\u0002\u00A2\u0006\u0004\bB\u0010\fJ\u000F\u0010#\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b#\u0010\fJ\u000F\u0010C\u001A\u00020\nH\u0002\u00A2\u0006\u0004\bC\u0010\fR\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b#\u0010DR\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b%\u0010ER\u0014\u0010\u0007\u001A\u00020\u00068\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b;\u0010FR\u0014\u0010\u0019\u001A\u00020\u00068\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b3\u0010FR\u0014\u0010I\u001A\u00020G8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b&\u0010HR\u0014\u0010L\u001A\u00020J8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b7\u0010KR\u0014\u0010O\u001A\u00020M8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bC\u0010NR\u0014\u0010R\u001A\u00020P8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bB\u0010QR$\u0010Z\u001A\u0004\u0018\u00010S8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\bT\u0010U\u001A\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010^\u001A\u00020\u000E2\u0006\u0010[\u001A\u00020\u000E8\u0006@BX\u0086\u000E\u00A2\u0006\f\n\u0004\b\\\u0010]\u001A\u0004\b^\u0010AR\u0016\u0010b\u001A\u00020_8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001A\u00020_8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bc\u0010aR\u0014\u0010f\u001A\u00020_8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b%\u0010e\u00A8\u0006i"}, d2 = {"Lcom/kakao/adfit/ads/talk/TalkNativeAdProvider;", "", "Landroid/content/Context;", "context", "Landroidx/lifecycle/y;", "lifecycle", "", "adUnitId", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/y;Ljava/lang/String;)V", "Lkotlin/L;", "load", "()V", "firstLoad", "", "enabled", "setTestMode", "(Z)V", "", "key", "tag", "setTag", "(ILjava/lang/Object;)V", "getTag", "(I)Ljava/lang/Object;", "name", "value", "putExtra", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "getExtras", "()Landroid/os/Bundle;", "cancelLoading", "clear", "requestType", "a", "(I)V", "b", "e", "Lcom/kakao/adfit/d/m1$b;", "item", "Lcom/kakao/adfit/d/r0$d;", "mainImage", "isNotBackFill", "(Lcom/kakao/adfit/d/m1$b;Lcom/kakao/adfit/d/r0$d;Z)V", "Lcom/kakao/adfit/d/r0$h;", "motion", "(Lcom/kakao/adfit/d/m1$b;Lcom/kakao/adfit/d/r0$h;Z)V", "Lcom/kakao/adfit/d/r0$b;", "custom", "(Lcom/kakao/adfit/d/m1$b;Lcom/kakao/adfit/d/r0$b;Z)V", "d", "Lcom/kakao/adfit/d/d;", "imageAsset", "(Lcom/kakao/adfit/d/m1$b;Lcom/kakao/adfit/d/d;Z)V", "f", "resultCode", "message", "(ILjava/lang/String;)V", "c", "Lcom/kakao/adfit/d/n1;", "model", "isAnimated", "resultMessage", "(Lcom/kakao/adfit/d/n1;ZLjava/lang/String;)V", "()Z", "h", "g", "Landroid/content/Context;", "Landroidx/lifecycle/y;", "Ljava/lang/String;", "Lcom/kakao/adfit/d/t0;", "Lcom/kakao/adfit/d/t0;", "config", "Lcom/kakao/adfit/d/f;", "Lcom/kakao/adfit/d/f;", "requester", "Lcom/kakao/adfit/d/c1;", "Lcom/kakao/adfit/d/c1;", "requestCondition", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "Lcom/kakao/adfit/ads/talk/TalkNativeAdProvider$AdLoadListener;", "i", "Lcom/kakao/adfit/ads/talk/TalkNativeAdProvider$AdLoadListener;", "getAdLoadedListener", "()Lcom/kakao/adfit/ads/talk/TalkNativeAdProvider$AdLoadListener;", "setAdLoadedListener", "(Lcom/kakao/adfit/ads/talk/TalkNativeAdProvider$AdLoadListener;)V", "adLoadedListener", "<set-?>", "j", "Z", "isLoading", "", "k", "J", "loadingStartTime", "l", "waitingStartTime", "()J", "loadingElapsedTime", "Companion", "AdLoadListener", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class TalkNativeAdProvider {
    @r
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\'\u0010\t\u001A\u00020\b2\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/adfit/ads/talk/TalkNativeAdProvider$AdLoadListener;", "", "Lcom/kakao/adfit/ads/talk/TalkNativeAdProvider;", "provider", "Lcom/kakao/adfit/ads/talk/TalkNativeAdBinder;", "binder", "", "isAnimated", "Lkotlin/L;", "onAdLoadingFinished", "(Lcom/kakao/adfit/ads/talk/TalkNativeAdProvider;Lcom/kakao/adfit/ads/talk/TalkNativeAdBinder;Z)V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
    public interface AdLoadListener {
        void onAdLoadingFinished(TalkNativeAdProvider arg1, TalkNativeAdBinder arg2, boolean arg3);
    }

    @r
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000B\u001A\u00020\n2\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0007\u001A\u00020\u00062\u0006\u0010\t\u001A\u00020\b¢\u0006\u0004\b\u000B\u0010\fR\u0014\u0010\u000E\u001A\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000E\u0010\u000FR\u0014\u0010\u0010\u001A\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000FR\u0014\u0010\u0011\u001A\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000FR\u0014\u0010\u0012\u001A\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000FR\u0014\u0010\u0013\u001A\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000FR\u0014\u0010\u0014\u001A\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000FR\u0014\u0010\u0015\u001A\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000FR\u0014\u0010\u0016\u001A\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000F¨\u0006\u0017"}, d2 = {"Lcom/kakao/adfit/ads/talk/TalkNativeAdProvider$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroidx/lifecycle/y;", "lifecycle", "", "adUnitId", "Lcom/kakao/adfit/ads/talk/TalkNativeAdProvider;", "create", "(Landroid/content/Context;Landroidx/lifecycle/y;Ljava/lang/String;)Lcom/kakao/adfit/ads/talk/TalkNativeAdProvider;", "", "MSG_ID_WAITING_TIMEOUT", "I", "REQ_TYPE_AUTO", "REQ_TYPE_FIRST", "REQ_TYPE_NORMAL", "RESULT_CODE_BLOCKED", "RESULT_CODE_ETC", "RESULT_CODE_LOADED", "RESULT_CODE_TIMEOUT", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final TalkNativeAdProvider create(Context context0, y y0, String s) {
            A.checkNotNullParameter(context0, "context");
            A.checkNotNullParameter(y0, "lifecycle");
            A.checkNotNullParameter(s, "adUnitId");
            Context context1 = context0.getApplicationContext();
            if(context1 == null) {
                throw new IllegalStateException("Can\'t create TalkNativeAdProvider before onCreate call.");
            }
            if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new IllegalStateException("Can\'t create TalkNativeAdProvider after lifecycle destroyed.");
            }
            if(T.isBlank(s)) {
                throw new IllegalArgumentException("Can\'t create TalkNativeAdProvider with blank adUnitId");
            }
            a0.a.b(context0);
            g.d.b(context0);
            return new TalkNativeAdProvider(context1, y0, s, null);
        }
    }

    public static final Companion Companion;
    private final Context a;
    private final y b;
    private final String c;
    private final String d;
    private final t0 e;
    private final f f;
    private final c1 g;
    private final Handler h;
    private AdLoadListener i;
    private boolean j;
    private long k;
    private long l;

    static {
        TalkNativeAdProvider.Companion = new Companion(null);
    }

    private TalkNativeAdProvider(Context context0, y y0, String s) {
        static final class a extends Lambda implements U7.a {
            final TalkNativeAdProvider a;

            public a(TalkNativeAdProvider talkNativeAdProvider0) {
                this.a = talkNativeAdProvider0;
                super(0);
            }

            public final Boolean a() {
                return Boolean.valueOf(TalkNativeAdProvider.access$getLifecycle$p(this.a).getCurrentState().isAtLeast(Lifecycle.State.STARTED));
            }

            @Override  // U7.a
            public Object invoke() {
                return this.a();
            }
        }

        super();
        this.a = context0;
        this.b = y0;
        this.c = s;
        StringBuilder stringBuilder0 = e.y("TalkNativeAdProvider(\"", s, "\")@");
        stringBuilder0.append(this.hashCode());
        String s1 = stringBuilder0.toString();
        this.d = s1;
        t0 t00 = new t0(context0);
        t00.a(s);
        t00.a(new a(this));
        this.e = t00;
        this.f = new f(s1, t00, true);
        this.g = new c1(context0, s);
        this.h = new Handler(Looper.getMainLooper(), new k(this, 2));
        com.kakao.adfit.n.f.a((s1 + " is created."));
    }

    public TalkNativeAdProvider(Context context0, y y0, String s, s s1) {
        this(context0, y0, s);
    }

    private final void a() {
        this.l = 0L;
        this.h.removeMessages(100);
    }

    private final void a(int v) {
        switch(v) {
            case 0: {
                g.d.a(this.c, "AP001");
                break;
            }
            case 1: {
                g.d.a(this.c, "APF001");
                break;
            }
            case 2: {
                g.d.a(this.c, "APA001");
            }
        }
        o1 o10 = o1.a;
        i1 i10 = o10.a(this.c);
        if(i10 != null) {
            if(i10.z() && !i10.C()) {
                com.kakao.adfit.n.f.a((i10.getName() + " is cached."));
                switch(v) {
                    case 0: {
                        com.kakao.adfit.m.g.a g$a0 = g.d;
                        g$a0.a(this.c, "AC002");
                        if(i10.B()) {
                            if(i10.D()) {
                                g$a0.a(this.c, "AC009");
                            }
                            else {
                                g$a0.a(this.c, "AC008");
                            }
                        }
                        else if(!i10.D()) {
                            g$a0.a(this.c, "AC003");
                        }
                        else {
                            g$a0.a(this.c, "AC004");
                        }
                        break;
                    }
                    case 1: {
                        g.d.a(this.c, "ACF002");
                        break;
                    }
                    case 2: {
                        g.d.a(this.c, "ACA002");
                    }
                }
                this.a(i10, false, "[result = cached ad]");
                return;
            }
            if(!i10.z()) {
                if(i10.A() && !i10.D() && d0.a.b().a() - i10.y() < 86400000L) {
                    if(i10.B()) {
                        g.d.a(this.c, "AC007");
                    }
                    else {
                        g.d.a(this.c, "AC001");
                    }
                }
                o10.a(this.c, i10.w());
                m1.b.a(this.a, this.c).h(i10.w());
            }
        }
        if(v == 1) {
            this.e();
            this.d();
            return;
        }
        this.b(v);
    }

    private final void a(int v, String s) {
        this.j = false;
        StringBuilder stringBuilder0 = new StringBuilder();
        z.z(stringBuilder0, this.d, " loading is finished. ", s, " [elapsed = ");
        stringBuilder0.append(this.b());
        stringBuilder0.append("ms]");
        com.kakao.adfit.n.f.a(stringBuilder0.toString());
        this.c(v);
    }

    private final void a(b m1$b0, d d0, boolean z) {
        String s = m1$b0.c();
        i1 i10 = new i1(this.a, this.c, s, m1$b0.d(), m1$b0.e(), m1$b0.b(), d0, m1$b0.f(), m1$b0.a(), false);
        if(i10.x()) {
            if(z) {
                o1.a.b(this.c, i10);
                this.a(0, "House ad is prepared. [id = " + s + ']');
                return;
            }
            o1 o10 = o1.a;
            if(o10.b(this.c) == null) {
                o10.b(this.c, i10);
            }
            return;
        }
        if(z) {
            o1.a.a(this.c, i10);
            this.a(0, "Native ad is prepared. [id = " + s + ']');
            return;
        }
        o1 o11 = o1.a;
        i1 i11 = o11.a(this.c);
        if(i11 == null || !i11.z()) {
            o11.a(this.c, i10);
        }
    }

    private final void a(b m1$b0, com.kakao.adfit.d.r0.b r0$b0, boolean z) {
        public static final class com.kakao.adfit.ads.talk.TalkNativeAdProvider.b implements c {
            final Ref.IntRef a;
            final v0 b;
            final com.kakao.adfit.d.r0.b c;
            final boolean d;
            final TalkNativeAdProvider e;
            final b f;

            public com.kakao.adfit.ads.talk.TalkNativeAdProvider.b(Ref.IntRef ref$IntRef0, v0 v00, com.kakao.adfit.d.r0.b r0$b0, boolean z, TalkNativeAdProvider talkNativeAdProvider0, b m1$b0) {
                this.a = ref$IntRef0;
                this.b = v00;
                this.c = r0$b0;
                this.d = z;
                this.e = talkNativeAdProvider0;
                this.f = m1$b0;
                super();
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s) {
                com.kakao.adfit.d.v0.c.a.a(this, s);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Bitmap bitmap0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(bitmap0, "image");
                int v = this.a.element - 1;
                this.a.element = v;
                if(v != 0) {
                    return;
                }
                Bitmap bitmap1 = this.b.a(this.c.a().c());
                Bitmap bitmap2 = this.b.a(this.c.c().c());
                com.kakao.adfit.d.r0.d r0$d0 = this.c.b();
                Bitmap bitmap3 = r0$d0 == null ? null : this.b.a(r0$d0.c());
                if(bitmap1 != null && bitmap2 != null && (this.c.b() == null || bitmap3 != null)) {
                    n n0 = new n(this.c, bitmap1, bitmap2, bitmap3);
                    TalkNativeAdProvider.access$onNativeAdPrepared(this.e, this.f, n0, false);
                    return;
                }
                Ref.IntRef ref$IntRef0 = this.a;
                int v1 = ref$IntRef0.element - 1;
                ref$IntRef0.element = v1;
                if(v1 >= 0) {
                    ref$IntRef0.element = 0;
                    if(this.d) {
                        TalkNativeAdProvider.access$onLoadingFinished(this.e, 3, "Preparing failed. [id = " + this.f.c() + ']');
                    }
                }
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, com.kakao.adfit.n.k k0) {
                com.kakao.adfit.d.v0.c.a.a(this, s, k0);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Exception exception0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(exception0, "e");
                Ref.IntRef ref$IntRef0 = this.a;
                int v = ref$IntRef0.element - 1;
                ref$IntRef0.element = v;
                if(v < 0) {
                    return;
                }
                ref$IntRef0.element = 0;
                if(this.d) {
                    TalkNativeAdProvider.access$onLoadingFinished(this.e, 3, "Preparing failed. [id = " + this.f.c() + ']');
                }
            }
        }

        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        ref$IntRef0.element = 2;
        ArrayList arrayList0 = new ArrayList(3);
        arrayList0.add(r0$b0.a().c());
        arrayList0.add(r0$b0.c().c());
        if(r0$b0.b() != null) {
            ++ref$IntRef0.element;
            arrayList0.add(r0$b0.b().c());
        }
        v0 v00 = new v0(this.e.a(), arrayList0);
        com.kakao.adfit.ads.talk.TalkNativeAdProvider.b talkNativeAdProvider$b0 = new com.kakao.adfit.ads.talk.TalkNativeAdProvider.b(ref$IntRef0, v00, r0$b0, z, this, m1$b0);
        for(Object object0: arrayList0) {
            v00.a(((String)object0), talkNativeAdProvider$b0);
        }
    }

    private final void a(b m1$b0, com.kakao.adfit.d.r0.d r0$d0, boolean z) {
        public static final class com.kakao.adfit.ads.talk.TalkNativeAdProvider.c implements c {
            final boolean a;
            final TalkNativeAdProvider b;
            final com.kakao.adfit.d.r0.d c;
            final b d;

            public com.kakao.adfit.ads.talk.TalkNativeAdProvider.c(boolean z, TalkNativeAdProvider talkNativeAdProvider0, com.kakao.adfit.d.r0.d r0$d0, b m1$b0) {
                this.a = z;
                this.b = talkNativeAdProvider0;
                this.c = r0$d0;
                this.d = m1$b0;
                super();
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s) {
                com.kakao.adfit.d.v0.c.a.a(this, s);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Bitmap bitmap0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(bitmap0, "image");
                if(this.a) {
                    g.d.a(TalkNativeAdProvider.access$getAdUnitId$p(this.b), "AC006");
                }
                com.kakao.adfit.d.e e0 = new com.kakao.adfit.d.e(this.c, bitmap0);
                TalkNativeAdProvider.access$onNativeAdPrepared(this.b, this.d, e0, this.a);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, com.kakao.adfit.n.k k0) {
                com.kakao.adfit.d.v0.c.a.a(this, s, k0);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Exception exception0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(exception0, "e");
                if(this.a) {
                    TalkNativeAdProvider.access$onLoadingFinished(this.b, 3, "Preparing failed. [id = " + this.d.c() + ']');
                }
            }
        }

        new v0(this.a, r0$d0.c()).a(r0$d0.c(), new com.kakao.adfit.ads.talk.TalkNativeAdProvider.c(z, this, r0$d0, m1$b0));
    }

    private final void a(b m1$b0, h r0$h0, boolean z) {
        public static final class com.kakao.adfit.ads.talk.TalkNativeAdProvider.d implements c {
            final Ref.IntRef a;
            final v0 b;
            final h c;
            final boolean d;
            final TalkNativeAdProvider e;
            final b f;

            public com.kakao.adfit.ads.talk.TalkNativeAdProvider.d(Ref.IntRef ref$IntRef0, v0 v00, h r0$h0, boolean z, TalkNativeAdProvider talkNativeAdProvider0, b m1$b0) {
                this.a = ref$IntRef0;
                this.b = v00;
                this.c = r0$h0;
                this.d = z;
                this.e = talkNativeAdProvider0;
                this.f = m1$b0;
                super();
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s) {
                com.kakao.adfit.d.v0.c.a.a(this, s);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Bitmap bitmap0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(bitmap0, "image");
                int v = this.a.element - 1;
                this.a.element = v;
                if(v != 0) {
                    return;
                }
                com.kakao.adfit.d.r0.d r0$d0 = this.c.f().a();
                A.checkNotNull(r0$d0);
                Bitmap bitmap1 = this.b.a(r0$d0.c());
                Bitmap bitmap2 = this.b.a(this.c.a().c());
                Bitmap bitmap3 = this.b.a(this.c.e().c());
                v0 v00 = this.b;
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: this.c.d()) {
                    Bitmap bitmap4 = v00.a(((com.kakao.adfit.d.r0.d)object0).c());
                    if(bitmap4 != null) {
                        arrayList0.add(bitmap4);
                    }
                }
                if(bitmap1 != null && bitmap2 != null && bitmap3 != null && arrayList0.size() == this.c.d().size()) {
                    n0 n00 = new n0(this.c, bitmap1, bitmap2, bitmap3, arrayList0);
                    TalkNativeAdProvider.access$onNativeAdPrepared(this.e, this.f, n00, false);
                    return;
                }
                Ref.IntRef ref$IntRef0 = this.a;
                int v1 = ref$IntRef0.element - 1;
                ref$IntRef0.element = v1;
                if(v1 >= 0) {
                    ref$IntRef0.element = 0;
                    if(this.d) {
                        TalkNativeAdProvider.access$onLoadingFinished(this.e, 3, "Preparing failed. [id = " + this.f.c() + ']');
                    }
                }
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, com.kakao.adfit.n.k k0) {
                com.kakao.adfit.d.v0.c.a.a(this, s, k0);
            }

            @Override  // com.kakao.adfit.d.v0$c
            public void a(String s, Exception exception0) {
                A.checkNotNullParameter(s, "url");
                A.checkNotNullParameter(exception0, "e");
                Ref.IntRef ref$IntRef0 = this.a;
                int v = ref$IntRef0.element - 1;
                ref$IntRef0.element = v;
                if(v < 0) {
                    return;
                }
                ref$IntRef0.element = 0;
                if(this.d) {
                    TalkNativeAdProvider.access$onLoadingFinished(this.e, 3, "Preparing failed. [id = " + this.f.c() + ']');
                }
            }
        }

        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        ref$IntRef0.element = r0$h0.d().size() + 3;
        ArrayList arrayList0 = new ArrayList(ref$IntRef0.element);
        com.kakao.adfit.d.r0.d r0$d0 = r0$h0.f().a();
        A.checkNotNull(r0$d0);
        arrayList0.add(r0$d0.c());
        arrayList0.add(r0$h0.a().c());
        arrayList0.add(r0$h0.e().c());
        for(Object object0: r0$h0.d()) {
            arrayList0.add(((com.kakao.adfit.d.r0.d)object0).c());
        }
        v0 v00 = new v0(this.e.a(), arrayList0);
        com.kakao.adfit.ads.talk.TalkNativeAdProvider.d talkNativeAdProvider$d0 = new com.kakao.adfit.ads.talk.TalkNativeAdProvider.d(ref$IntRef0, v00, r0$h0, z, this, m1$b0);
        for(Object object1: arrayList0) {
            v00.a(((String)object1), talkNativeAdProvider$d0);
        }
    }

    private final void a(n1 n10, boolean z, String s) {
        if(!this.c()) {
            return;
        }
        long v = d0.a.b().a() - this.l;
        StringBuilder stringBuilder0 = new StringBuilder();
        z.z(stringBuilder0, this.d, " waiting is finished. ", s, " [elapsed = ");
        stringBuilder0.append(v);
        stringBuilder0.append("ms]");
        com.kakao.adfit.n.f.a(stringBuilder0.toString());
        this.a();
        AdLoadListener talkNativeAdProvider$AdLoadListener0 = this.i;
        if(talkNativeAdProvider$AdLoadListener0 != null) {
            talkNativeAdProvider$AdLoadListener0.onAdLoadingFinished(this, new k1(this.a, n10, null, 4, null), z);
        }
    }

    private static final boolean a(TalkNativeAdProvider talkNativeAdProvider0, Message message0) {
        A.checkNotNullParameter(talkNativeAdProvider0, "this$0");
        A.checkNotNullParameter(message0, "it");
        if(message0.what == 100) {
            talkNativeAdProvider0.g();
        }
        return true;
    }

    public static final t0 access$getConfig$p(TalkNativeAdProvider talkNativeAdProvider0) {
        return talkNativeAdProvider0.e;
    }

    public static final y access$getLifecycle$p(TalkNativeAdProvider talkNativeAdProvider0) {
        return talkNativeAdProvider0.b;
    }

    public static final void access$onNativeAdPrepared(TalkNativeAdProvider talkNativeAdProvider0, b m1$b0, d d0, boolean z) {
        talkNativeAdProvider0.a(m1$b0, d0, z);
    }

    private final long b() {
        return SystemClock.elapsedRealtime() - this.k;
    }

    private final void b(int v) {
        public static final class com.kakao.adfit.ads.talk.TalkNativeAdProvider.e implements com.kakao.adfit.d.f.a {
            final int a;
            final TalkNativeAdProvider b;

            public com.kakao.adfit.ads.talk.TalkNativeAdProvider.e(int v, TalkNativeAdProvider talkNativeAdProvider0) {
                this.a = v;
                this.b = talkNativeAdProvider0;
                super();
            }

            @Override  // com.kakao.adfit.d.f$a
            public void a() {
                switch(this.a) {
                    case 0: {
                        g.d.a(this.b.c, "SR001");
                        g.d.a(this.b.c, "AR001");
                        break;
                    }
                    case 1: {
                        g.d.a(this.b.c, "SRF001");
                        g.d.a(this.b.c, "ARF001");
                        break;
                    }
                    case 2: {
                        g.d.a(this.b.c, "SRA001");
                        g.d.a(this.b.c, "ARA001");
                    }
                }
                this.b.g.g();
            }

            @Override  // com.kakao.adfit.d.f$a
            public void a(int v, String s, com.kakao.adfit.a.n n0) {
                A.checkNotNullParameter(s, "message");
                if(v == AdError.NO_AD.getErrorCode()) {
                    g.d.a(this.b.c, "SR003");
                    if(n0 != null) {
                        this.b.g.a(n0);
                    }
                }
                else if(v == AdError.INVALID_AD.getErrorCode()) {
                    g.d.a(this.b.c, "SR004");
                }
                else {
                    g.d.a(this.b.c, "SR005");
                }
                this.b.a(3, s);
            }

            @Override  // com.kakao.adfit.d.f$a
            public void a(com.kakao.adfit.d.f.b f$b0, String s) {
                A.checkNotNullParameter(f$b0, "response");
                A.checkNotNullParameter(s, "message");
                i1 i10 = new i1(this.b.a, this.b.c, f$b0.b(), f$b0.d(), f$b0.e(), f$b0.a(), f$b0.c(), null, null, false, 0x180, null);
                com.kakao.adfit.m.g.a g$a0 = g.d;
                g$a0.a(this.b.c, "SR002");
                this.b.g.a(f$b0.e());
                if(i10.x()) {
                    g$a0.a(this.b.c, "AR012");
                    o1.a.b(this.b.c, i10);
                }
                else {
                    g$a0.a(this.b.c, "AR002");
                    o1.a.a(this.b.c, i10);
                    m1.b.a(this.b.a, this.b.c).a(i10.w(), f$b0.f(), f$b0.a());
                }
                this.b.a(0, s);
            }
        }

        if(this.b.getCurrentState() == Lifecycle.State.DESTROYED) {
            com.kakao.adfit.n.f.b((this.d + " owner is destroyed."));
            return;
        }
        if(this.j) {
            com.kakao.adfit.n.f.e((this.d + " loading is already started."));
            switch(v) {
                case 0: {
                    g.d.a(this.c, "AP005");
                    return;
                }
                case 1: {
                    g.d.a(this.c, "APF005");
                    return;
                }
                case 2: {
                    g.d.a(this.c, "APA005");
                    return;
                }
                default: {
                    return;
                }
            }
        }
        this.f();
        String s = null;
        if(c1.a(this.g, 0L, 1, null)) {
            switch(v) {
                case 0: {
                    g.d.a(this.c, "AP004");
                    break;
                }
                case 1: {
                    g.d.a(this.c, "APF004");
                    break;
                }
                case 2: {
                    g.d.a(this.c, "APA004");
                }
            }
            this.a(2, "Request is blocked.");
            return;
        }
        t0 t00 = this.e;
        switch(v) {
            case 0: {
                break;
            }
            case 1: {
                s = "first";
                break;
            }
            case 2: {
                s = "auto";
                break;
            }
            default: {
                s = "unknown";
            }
        }
        t00.a("reqType", s);
        com.kakao.adfit.ads.talk.TalkNativeAdProvider.e talkNativeAdProvider$e0 = new com.kakao.adfit.ads.talk.TalkNativeAdProvider.e(v, this);
        this.f.a(talkNativeAdProvider$e0);
    }

    public static boolean b(TalkNativeAdProvider talkNativeAdProvider0, Message message0) {
        return TalkNativeAdProvider.a(talkNativeAdProvider0, message0);
    }

    private final void c(int v) {
        if(!this.c()) {
            return;
        }
        switch(v) {
            case 0: {
                g.d.a(this.c, "AP006");
                break;
            }
            case 1: {
                g.d.a(this.c, "AP007");
                break;
            }
            case 2: {
                g.d.a(this.c, "AP008");
                break;
            }
            default: {
                if(v == 3) {
                    g.d.a(this.c, "AP008");
                }
            }
        }
        o1 o10 = o1.a;
        i1 i10 = o10.a(this.c);
        if(i10 != null && i10.z()) {
            if(!i10.C()) {
                this.a(i10, v != 2, "[result = new ad]");
                return;
            }
            this.a(i10, v != 2, "[result = reserved ad]");
            return;
        }
        i1 i11 = o10.b(this.c);
        if(i11 != null) {
            this.a(i11, v != 2, "[result = house ad]");
            return;
        }
        this.a(new h1(this.a, this.c), v != 2, "[result = default ad]");
    }

    private final boolean c() {
        return this.l > 0L;
    }

    public final void cancelLoading() {
    }

    public final void clear() {
    }

    private final void d() {
        if(o1.a.b(this.c) != null) {
            return;
        }
        m1.b.b(this.a, this.c).a();
    }

    private final void e() {
        com.kakao.adfit.d.m1.a m1$a0 = m1.b;
        b m1$b0 = m1$a0.a(this.a, this.c).b();
        if(m1$b0 == null) {
            this.b(1);
            return;
        }
        if(this.j) {
            com.kakao.adfit.n.f.e((this.d + " loading is already started."));
            g.d.a(this.c, "APF005");
            return;
        }
        String s = m1$b0.c();
        j1 j10 = new j1(m1$b0.e(), m1$b0.f());
        int v = j10.a();
        if(v == 2) {
            long v1 = d0.a.b().a() - j10.b();
            if(!j10.d() && 0L <= v1 && v1 < 86400000L) {
                g.d.a(this.c, "AC007");
            }
            m1$a0.a(this.a, this.c).h(s);
            this.b(1);
            return;
        }
        r0 r00 = m1$b0.d();
        com.kakao.adfit.d.r0.d r0$d0 = r00.p();
        if(r0$d0 == null) {
            m1$a0.a(this.a, this.c).h(s);
            this.b(1);
            return;
        }
        boolean z = !r00.C() && v == 0;
        if(z) {
            g.d.a(this.c, "ACF002");
            this.f();
        }
        else {
            this.b(1);
        }
        h r0$h0 = r00.u();
        if(r0$h0 != null) {
            this.a(m1$b0, r0$h0, z);
            return;
        }
        com.kakao.adfit.d.r0.b r0$b0 = r00.k();
        if(r0$b0 != null) {
            this.a(m1$b0, r0$b0, z);
            return;
        }
        this.a(m1$b0, r0$d0, z);
    }

    private final void f() {
        this.j = true;
        this.k = SystemClock.elapsedRealtime();
        com.kakao.adfit.n.f.a((this.d + " loading is started."));
    }

    public final void firstLoad() {
        this.a(1);
    }

    private final void g() {
        if(!this.c()) {
            return;
        }
        long v = this.l;
        long v1 = this.g.f() + v - d0.a.b().a();
        if(v1 > 0L) {
            this.h.removeMessages(100);
            this.h.sendEmptyMessageDelayed(100, v1);
            return;
        }
        this.c(1);
    }

    public final AdLoadListener getAdLoadedListener() {
        return this.i;
    }

    public final Bundle getExtras() {
        return this.e.l();
    }

    public final Object getTag(int v) {
        return this.e.a(v);
    }

    private final void h() {
        this.l = d0.a.b().a();
        this.h.removeMessages(100);
        long v = this.g.f();
        this.h.sendEmptyMessageDelayed(100, v);
    }

    public final boolean isLoading() {
        return this.j;
    }

    public final void load() {
        this.h();
        this.a(0);
    }

    public final void putExtra(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        this.e.a(s, s1);
    }

    public final void setAdLoadedListener(AdLoadListener talkNativeAdProvider$AdLoadListener0) {
        this.i = talkNativeAdProvider$AdLoadListener0;
    }

    public final void setTag(int v, Object object0) {
        this.e.a(v, object0);
    }

    public final void setTestMode(boolean z) {
        this.e.a(z);
    }
}

