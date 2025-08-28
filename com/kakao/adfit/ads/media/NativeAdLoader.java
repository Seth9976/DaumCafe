package com.kakao.adfit.ads.media;

import Q3.K;
import U7.l;
import U7.q;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Base64;
import androidx.compose.animation.j0;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.y;
import com.google.common.base.z;
import com.kakao.adfit.a.h;
import com.kakao.adfit.a.j;
import com.kakao.adfit.a.n;
import com.kakao.adfit.ads.AdError;
import com.kakao.adfit.d.a1;
import com.kakao.adfit.d.b1;
import com.kakao.adfit.d.r0;
import com.kakao.adfit.d.t0;
import com.kakao.adfit.d.v0.e;
import com.kakao.adfit.d.x0;
import com.kakao.adfit.n.a0;
import com.kakao.adfit.n.f;
import com.kakao.adfit.n.k;
import com.kakao.adfit.n.r;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.s;
import kotlin.text.T;
import org.json.JSONArray;
import org.json.JSONObject;

@r
@Metadata(d1 = {"\u0000\u00B0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 b2\u00020\u0001:\u0003cd\u0017B\u001F\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\fB\u0019\b\u0016\u0012\u0006\u0010\u000E\u001A\u00020\r\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\u000FB!\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0011\u001A\u00020\u0010\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\u0012J%\u0010\u0017\u001A\u00020\u0013*\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u00062\b\u0010\u0016\u001A\u0004\u0018\u00010\u0015H\u0002\u00A2\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0017\u001A\u00020\u0013*\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u00062\b\u0010\u0016\u001A\u0004\u0018\u00010\u0006H\u0002\u00A2\u0006\u0004\b\u0017\u0010\u0019J+\u0010\u0017\u001A\u00020\u0013*\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u00062\u000E\u0010\u0016\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001AH\u0002\u00A2\u0006\u0004\b\u0017\u0010\u001BJ-\u0010\u0017\u001A\u00020!2\u0006\u0010\u001C\u001A\u00020\u00062\f\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u001D0\u001A2\u0006\u0010 \u001A\u00020\u001FH\u0002\u00A2\u0006\u0004\b\u0017\u0010\"J\u0017\u0010\u0017\u001A\u00020!2\u0006\u0010#\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u0017\u0010$J\u001D\u0010\'\u001A\u00020&2\u0006\u0010%\u001A\u00020\u00152\u0006\u0010 \u001A\u00020\u001F\u00A2\u0006\u0004\b\'\u0010(J\u001D\u0010\'\u001A\u00020&2\u0006\u0010*\u001A\u00020)2\u0006\u0010 \u001A\u00020+\u00A2\u0006\u0004\b\'\u0010,J\r\u0010-\u001A\u00020!\u00A2\u0006\u0004\b-\u0010.J\u0015\u00100\u001A\u00020!2\u0006\u0010/\u001A\u00020&\u00A2\u0006\u0004\b0\u00101J\u001F\u00104\u001A\u00020!2\u0006\u00102\u001A\u00020\u00152\b\u00103\u001A\u0004\u0018\u00010\u0001\u00A2\u0006\u0004\b4\u00105J\u0017\u00106\u001A\u0004\u0018\u00010\u00012\u0006\u00102\u001A\u00020\u0015\u00A2\u0006\u0004\b6\u00107J\u001F\u00108\u001A\u00020!2\u0006\u0010\u0014\u001A\u00020\u00062\b\u0010\u0016\u001A\u0004\u0018\u00010\u0006\u00A2\u0006\u0004\b8\u00109J\u000F\u0010;\u001A\u0004\u0018\u00010:\u00A2\u0006\u0004\b;\u0010<R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0017\u0010=R\u0014\u0010\u0007\u001A\u00020\u00068\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b>\u0010?R\u001A\u0010\u0014\u001A\u00020\u00068\u0000X\u0080\u0004\u00A2\u0006\f\n\u0004\b@\u0010?\u001A\u0004\bA\u0010BR\u0014\u0010F\u001A\u00020C8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001A\u00020G8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bH\u0010IR\u001E\u0010*\u001A\n\u0012\u0004\u0012\u00020L\u0018\u00010K8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010R\u001A\u00020O8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bP\u0010QR$\u0010V\u001A\u00020&2\u0006\u0010S\u001A\u00020&8\u0006@BX\u0086\u000E\u00A2\u0006\f\n\u0004\bT\u0010U\u001A\u0004\bV\u0010WR\u0016\u0010[\u001A\u00020X8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bY\u0010ZR\u001C\u0010_\u001A\b\u0012\u0004\u0012\u00020\\0\u001A8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010a\u001A\u00020X8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\u0017\u0010`\u00A8\u0006e"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdLoader;", "", "Landroid/content/Context;", "context", "Landroidx/lifecycle/y;", "lifecycle", "", "clientId", "<init>", "(Landroid/content/Context;Landroidx/lifecycle/y;Ljava/lang/String;)V", "Landroidx/fragment/app/O;", "activity", "(Landroidx/fragment/app/O;Ljava/lang/String;)V", "Landroidx/fragment/app/J;", "fragment", "(Landroidx/fragment/app/J;Ljava/lang/String;)V", "Landroidx/lifecycle/F;", "lifecycleOwner", "(Landroid/content/Context;Landroidx/lifecycle/F;Ljava/lang/String;)V", "Lorg/json/JSONObject;", "name", "", "value", "a", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/Integer;)Lorg/json/JSONObject;", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", "", "(Lorg/json/JSONObject;Ljava/lang/String;Ljava/util/List;)Lorg/json/JSONObject;", "responseId", "Lcom/kakao/adfit/d/x0;", "nativeAds", "Lcom/kakao/adfit/ads/media/NativeAdLoader$AdLoadListener;", "listener", "Lkotlin/L;", "(Ljava/lang/String;Ljava/util/List;Lcom/kakao/adfit/ads/media/NativeAdLoader$AdLoadListener;)V", "resultMessage", "(Ljava/lang/String;)V", "count", "", "load", "(ILcom/kakao/adfit/ads/media/NativeAdLoader$AdLoadListener;)Z", "Lcom/kakao/adfit/ads/media/NativeAdRequest;", "request", "Lcom/kakao/adfit/ads/media/NativeAdLoader$AdLoadWithRequestListener;", "(Lcom/kakao/adfit/ads/media/NativeAdRequest;Lcom/kakao/adfit/ads/media/NativeAdLoader$AdLoadWithRequestListener;)Z", "cancelLoading", "()V", "enabled", "setTestMode", "(Z)V", "key", "tag", "setTag", "(ILjava/lang/Object;)V", "getTag", "(I)Ljava/lang/Object;", "putExtra", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "getExtras", "()Landroid/os/Bundle;", "Landroidx/lifecycle/y;", "b", "Ljava/lang/String;", "c", "getName$library_kakaoRelease", "()Ljava/lang/String;", "Lcom/kakao/adfit/d/t0;", "d", "Lcom/kakao/adfit/d/t0;", "config", "Lcom/kakao/adfit/d/a1;", "e", "Lcom/kakao/adfit/d/a1;", "requester", "Lcom/kakao/adfit/a/h;", "Lcom/kakao/adfit/d/r0;", "f", "Lcom/kakao/adfit/a/h;", "Landroid/os/Handler;", "g", "Landroid/os/Handler;", "handler", "<set-?>", "h", "Z", "isLoading", "()Z", "", "i", "J", "loadingStartTime", "Lcom/kakao/adfit/n/k;", "j", "Ljava/util/List;", "preparingDisposables", "()J", "loadingElapsedTime", "Companion", "AdLoadListener", "AdLoadWithRequestListener", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class NativeAdLoader {
    @r
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J%\u0010\b\u001A\u00020\u00072\u0006\u0010\u0003\u001A\u00020\u00022\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001F\u0010\f\u001A\u00020\u00072\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u000B\u001A\u00020\nH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000E"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdLoader$AdLoadListener;", "", "Lcom/kakao/adfit/ads/media/NativeAdLoader;", "loader", "", "Lcom/kakao/adfit/ads/media/NativeAdBinder;", "binders", "Lkotlin/L;", "onAdLoaded", "(Lcom/kakao/adfit/ads/media/NativeAdLoader;Ljava/util/List;)V", "", "errorCode", "onAdLoadError", "(Lcom/kakao/adfit/ads/media/NativeAdLoader;I)V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
    public interface AdLoadListener {
        void onAdLoadError(NativeAdLoader arg1, int arg2);

        void onAdLoaded(NativeAdLoader arg1, List arg2);
    }

    @r
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J-\u0010\n\u001A\u00020\t2\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\f\u0010\b\u001A\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\n\u0010\u000BJ\'\u0010\u000E\u001A\u00020\t2\u0006\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\r\u001A\u00020\fH&¢\u0006\u0004\b\u000E\u0010\u000F¨\u0006\u0010"}, d2 = {"Lcom/kakao/adfit/ads/media/NativeAdLoader$AdLoadWithRequestListener;", "", "Lcom/kakao/adfit/ads/media/NativeAdLoader;", "loader", "Lcom/kakao/adfit/ads/media/NativeAdRequest;", "request", "", "Lcom/kakao/adfit/ads/media/NativeAdBinder;", "binders", "Lkotlin/L;", "onAdLoaded", "(Lcom/kakao/adfit/ads/media/NativeAdLoader;Lcom/kakao/adfit/ads/media/NativeAdRequest;Ljava/util/List;)V", "", "errorCode", "onAdLoadError", "(Lcom/kakao/adfit/ads/media/NativeAdLoader;Lcom/kakao/adfit/ads/media/NativeAdRequest;I)V", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
    public interface AdLoadWithRequestListener {
        void onAdLoadError(NativeAdLoader arg1, NativeAdRequest arg2, int arg3);

        void onAdLoaded(NativeAdLoader arg1, NativeAdRequest arg2, List arg3);
    }

    public static final class a {
        private a() {
            super();
        }

        public a(s s0) {
            this();
        }

        private final Activity a(J j0) {
            Activity activity0 = j0.getActivity();
            if(activity0 == null) {
                throw new IllegalStateException("Can\'t create NativeAdLoader for detached fragment.");
            }
            return activity0;
        }

        public static final Activity a(a nativeAdLoader$a0, J j0) {
            return nativeAdLoader$a0.a(j0);
        }

        private final Application a(Activity activity0) {
            Application application0 = activity0.getApplication();
            if(application0 == null) {
                throw new IllegalStateException("Can\'t create NativeAdLoader before onCreate call.");
            }
            return application0;
        }

        public static final Application a(a nativeAdLoader$a0, Activity activity0) {
            return nativeAdLoader$a0.a(activity0);
        }
    }

    public static final a Companion;
    private final y a;
    private final String b;
    private final String c;
    private final t0 d;
    private final a1 e;
    private h f;
    private final Handler g;
    private boolean h;
    private long i;
    private List j;

    static {
        NativeAdLoader.Companion = new a(null);
    }

    public NativeAdLoader(Context context0, F f0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(f0, "lifecycleOwner");
        A.checkNotNullParameter(s, "clientId");
        y y0 = f0.getLifecycle();
        A.checkNotNullExpressionValue(y0, "lifecycleOwner.lifecycle");
        this(context0, y0, s);
    }

    public NativeAdLoader(Context context0, y y0, String s) {
        static final class b extends Lambda implements U7.a {
            final NativeAdLoader a;

            public b(NativeAdLoader nativeAdLoader0) {
                this.a = nativeAdLoader0;
                super(0);
            }

            public final Boolean a() {
                return Boolean.valueOf(NativeAdLoader.access$getLifecycle$p(this.a).getCurrentState().isAtLeast(Lifecycle.State.STARTED));
            }

            @Override  // U7.a
            public Object invoke() {
                return this.a();
            }
        }

        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(y0, "lifecycle");
        A.checkNotNullParameter(s, "clientId");
        super();
        this.a = y0;
        this.b = s;
        a0.a.b(context0);
        String s1 = "NativeAdLoader(\"" + s + "\")@" + this.hashCode();
        this.c = s1;
        t0 t00 = new t0(context0);
        if(T.isBlank(s)) {
            s = null;
        }
        if(s == null) {
            throw new IllegalArgumentException("Client ID is blank");
        }
        t00.a(s);
        t00.a(new b(this));
        this.d = t00;
        this.e = new a1();
        this.g = new Handler(Looper.getMainLooper());
        this.j = h0.emptyList();
        f.a((s1 + " is created."));
    }

    public NativeAdLoader(J j0, String s) {
        A.checkNotNullParameter(j0, "fragment");
        A.checkNotNullParameter(s, "clientId");
        Activity activity0 = a.a(NativeAdLoader.Companion, j0);
        this(a.a(NativeAdLoader.Companion, activity0), j0, s);
    }

    public NativeAdLoader(O o0, String s) {
        A.checkNotNullParameter(o0, "activity");
        A.checkNotNullParameter(s, "clientId");
        this(a.a(NativeAdLoader.Companion, o0), o0, s);
    }

    private final long a() {
        return SystemClock.elapsedRealtime() - this.i;
    }

    private final JSONObject a(JSONObject jSONObject0, String s, Integer integer0) {
        if(integer0 != null) {
            jSONObject0.put(s, ((int)integer0));
        }
        return jSONObject0;
    }

    private final JSONObject a(JSONObject jSONObject0, String s, String s1) {
        if(s1 != null) {
            jSONObject0.put(s, s1);
        }
        return jSONObject0;
    }

    private final JSONObject a(JSONObject jSONObject0, String s, List list0) {
        if(list0 != null) {
            JSONArray jSONArray0 = new JSONArray();
            for(Object object0: list0) {
                jSONArray0.put(object0.toString());
            }
            jSONObject0.put(s, jSONArray0);
        }
        return jSONObject0;
    }

    private static final void a(NativeAdLoader nativeAdLoader0, com.kakao.adfit.d.b1.a b1$a0, AdLoadListener nativeAdLoader$AdLoadListener0) {
        A.checkNotNullParameter(nativeAdLoader0, "this$0");
        A.checkNotNullParameter(nativeAdLoader$AdLoadListener0, "$listener");
        if(nativeAdLoader0.a.getCurrentState() == Lifecycle.State.DESTROYED) {
            nativeAdLoader0.a(j0.r(new StringBuilder(), nativeAdLoader0.c, " owner is destroyed."));
            return;
        }
        nativeAdLoader0.a(b1$a0.c(), b1$a0.a(), nativeAdLoader$AdLoadListener0);
    }

    private final void a(String s) {
        this.h = false;
        this.f = null;
        this.j = h0.emptyList();
        StringBuilder stringBuilder0 = new StringBuilder();
        z.z(stringBuilder0, this.c, " loading is finished. ", s, " [elapsed = ");
        stringBuilder0.append(this.a());
        stringBuilder0.append("ms]");
        f.a(stringBuilder0.toString());
    }

    private final void a(String s, List list0, AdLoadListener nativeAdLoader$AdLoadListener0) {
        public static final class g implements e {
            final Ref.BooleanRef a;
            final ArrayList b;
            final Ref.IntRef c;
            final List d;
            final NativeAdLoader e;
            final AdLoadListener f;
            final String g;

            public g(Ref.BooleanRef ref$BooleanRef0, ArrayList arrayList0, Ref.IntRef ref$IntRef0, List list0, NativeAdLoader nativeAdLoader0, AdLoadListener nativeAdLoader$AdLoadListener0, String s) {
                this.a = ref$BooleanRef0;
                this.b = arrayList0;
                this.c = ref$IntRef0;
                this.d = list0;
                this.e = nativeAdLoader0;
                this.f = nativeAdLoader$AdLoadListener0;
                this.g = s;
                super();
            }

            @Override  // com.kakao.adfit.d.v0$e
            public void a() {
                this.d();
            }

            @Override  // com.kakao.adfit.d.v0$e
            public void a(k k0) {
                A.checkNotNullParameter(k0, "preparingDisposer");
                if(!this.a.element) {
                    this.b.add(k0);
                }
            }

            @Override  // com.kakao.adfit.d.v0$e
            public void b() {
                this.a.element = true;
            }

            @Override  // com.kakao.adfit.d.v0$e
            public void c() {
                this.d();
            }

            private final void d() {
                Ref.BooleanRef ref$BooleanRef0 = this.a;
                if(!ref$BooleanRef0.element) {
                    int v = this.c.element - 1;
                    this.c.element = v;
                    if(v == 0) {
                        ref$BooleanRef0.element = true;
                        ArrayList arrayList0 = new ArrayList();
                        for(Object object0: this.d) {
                            if(((NativeAdBinder)object0).isMediaImagePrepared$library_kakaoRelease()) {
                                arrayList0.add(object0);
                            }
                        }
                        if(!arrayList0.isEmpty()) {
                            NativeAdLoader.access$onLoadingFinished(this.e, "Native ad is prepared. [count=" + arrayList0.size() + ']');
                            if(NativeAdLoader.access$getLifecycle$p(this.e).getCurrentState() != Lifecycle.State.DESTROYED) {
                                this.f.onAdLoaded(this.e, this.d);
                            }
                            return;
                        }
                        b1.a.a(NativeAdLoader.access$getClientId$p(this.e), this.g);
                        NativeAdLoader.access$onLoadingFinished(this.e, "Preparing failed.");
                        if(NativeAdLoader.access$getLifecycle$p(this.e).getCurrentState() != Lifecycle.State.DESTROYED) {
                            this.f.onAdLoadError(this.e, AdError.NO_AD.getErrorCode());
                        }
                    }
                }
            }
        }

        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            arrayList0.add(new NativeAdBinder(this.d.a(), this.a, ((x0)object0)));
        }
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        ref$IntRef0.element = arrayList0.size();
        ArrayList arrayList1 = new ArrayList(ref$IntRef0.element);
        this.j = arrayList1;
        g nativeAdLoader$g0 = new g(ref$BooleanRef0, arrayList1, ref$IntRef0, arrayList0, this, nativeAdLoader$AdLoadListener0, s);
        for(Object object1: arrayList0) {
            ((NativeAdBinder)object1).prepareImage$library_kakaoRelease(nativeAdLoader$g0);
        }
    }

    public static void b(NativeAdLoader nativeAdLoader0, com.kakao.adfit.d.b1.a b1$a0, AdLoadListener nativeAdLoader$AdLoadListener0) {
        NativeAdLoader.a(nativeAdLoader0, b1$a0, nativeAdLoader$AdLoadListener0);
    }

    public final void cancelLoading() {
        if(this.h) {
            h h0 = this.f;
            if(h0 != null) {
                h0.a();
            }
            for(Object object0: this.j) {
                ((k)object0).a();
            }
            this.a("Request canceled.");
        }
    }

    public final Bundle getExtras() {
        return this.d.l();
    }

    public final String getName$library_kakaoRelease() {
        return this.c;
    }

    public final Object getTag(int v) {
        return this.d.a(v);
    }

    public final boolean isLoading() {
        return this.h;
    }

    public final boolean load(int v, AdLoadListener nativeAdLoader$AdLoadListener0) {
        static final class c extends Lambda implements l {
            final NativeAdLoader a;

            public c(NativeAdLoader nativeAdLoader0) {
                this.a = nativeAdLoader0;
                super(1);
            }

            public final void a(h h0) {
                A.checkNotNullParameter(h0, "it");
                f.d((this.a.getName$library_kakaoRelease() + " request native ads. [url = " + h0.q() + ']'));
                this.a.f = h0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((h)object0));
                return L.INSTANCE;
            }
        }


        static final class d extends Lambda implements l {
            final NativeAdLoader a;
            final int b;
            final AdLoadListener c;

            public d(NativeAdLoader nativeAdLoader0, int v, AdLoadListener nativeAdLoader$AdLoadListener0) {
                this.a = nativeAdLoader0;
                this.b = v;
                this.c = nativeAdLoader$AdLoadListener0;
                super(1);
            }

            public final void a(j j0) {
                static final class com.kakao.adfit.ads.media.NativeAdLoader.d.a extends Lambda implements U7.a {
                    final NativeAdLoader a;
                    final String b;

                    public com.kakao.adfit.ads.media.NativeAdLoader.d.a(NativeAdLoader nativeAdLoader0, String s) {
                        this.a = nativeAdLoader0;
                        this.b = s;
                        super(0);
                    }

                    public final void a() {
                        b1.a.a(this.a.b, this.b);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.a();
                        return L.INSTANCE;
                    }
                }


                static final class com.kakao.adfit.ads.media.NativeAdLoader.d.b extends Lambda implements U7.a {
                    final NativeAdLoader a;
                    final String b;

                    public com.kakao.adfit.ads.media.NativeAdLoader.d.b(NativeAdLoader nativeAdLoader0, String s) {
                        this.a = nativeAdLoader0;
                        this.b = s;
                        super(0);
                    }

                    public final void a() {
                        b1.a.a(this.a.b, this.b);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        this.a();
                        return L.INSTANCE;
                    }
                }

                A.checkNotNullParameter(j0, "response");
                if(this.a.a.getCurrentState() == Lifecycle.State.DESTROYED) {
                    this.a.a(this.a.getName$library_kakaoRelease() + " owner is destroyed.");
                    return;
                }
                String s = j0.c();
                List list0 = j0.a();
                n n0 = j0.d();
                NativeAdLoader nativeAdLoader0 = this.a;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                int v = 0;
                for(Object object0: list0) {
                    if(v < 0) {
                        h0.throwIndexOverflow();
                    }
                    arrayList0.add(x0.x.a(nativeAdLoader0.d.a(), nativeAdLoader0.b, s, v, ((r0)object0), n0, false));
                    ++v;
                }
                Long long0 = n0 == null ? null : n0.a();
                if(long0 != null && ((long)long0) > 0L) {
                    b1.a.a(this.a.b, s, arrayList0, ((long)long0));
                    NativeAdLoader nativeAdLoader1 = this.a;
                    for(Object object1: arrayList0) {
                        com.kakao.adfit.a.c c0 = ((x0)object1).i();
                        c0.f().b(new com.kakao.adfit.ads.media.NativeAdLoader.d.a(nativeAdLoader1, s));
                        c0.d().b(new com.kakao.adfit.ads.media.NativeAdLoader.d.b(nativeAdLoader1, s));
                    }
                }
                f.d((this.a.getName$library_kakaoRelease() + " receive native ad. [count = " + arrayList0.size() + '/' + this.b + "] [elapsed = " + this.a.a() + "ms]"));
                this.a.a(s, arrayList0, this.c);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.a(((j)object0));
                return L.INSTANCE;
            }
        }


        static final class com.kakao.adfit.ads.media.NativeAdLoader.e extends Lambda implements q {
            final NativeAdLoader a;
            final AdLoadListener b;

            public com.kakao.adfit.ads.media.NativeAdLoader.e(NativeAdLoader nativeAdLoader0, AdLoadListener nativeAdLoader$AdLoadListener0) {
                this.a = nativeAdLoader0;
                this.b = nativeAdLoader$AdLoadListener0;
                super(3);
            }

            public final void a(int v, String s, n n0) {
                A.checkNotNullParameter(s, "message");
                this.a.a("Request failed. [error = " + v + ", " + s + ']');
                if(this.a.a.getCurrentState() != Lifecycle.State.DESTROYED) {
                    this.b.onAdLoadError(this.a, v);
                }
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.a(((Number)object0).intValue(), ((String)object1), ((n)object2));
                return L.INSTANCE;
            }
        }

        A.checkNotNullParameter(nativeAdLoader$AdLoadListener0, "listener");
        if(v <= 0) {
            throw new IllegalArgumentException("Invalid Count: " + v);
        }
        if(this.h) {
            f.e((this.c + " loading is already started."));
            return false;
        }
        if(this.a.getCurrentState() == Lifecycle.State.DESTROYED) {
            f.b((this.c + " owner is destroyed."));
            return false;
        }
        this.h = true;
        this.i = SystemClock.elapsedRealtime();
        com.kakao.adfit.d.b1.a b1$a0 = b1.a.a(this.b);
        if(b1$a0 != null) {
            f.a((b1$a0.b() + " is cached."));
            K k0 = new K(this, 9, b1$a0, nativeAdLoader$AdLoadListener0);
            this.g.post(k0);
            return true;
        }
        f.a((this.c + " loading is started."));
        c nativeAdLoader$c0 = new c(this);
        d nativeAdLoader$d0 = new d(this, v, nativeAdLoader$AdLoadListener0);
        com.kakao.adfit.ads.media.NativeAdLoader.e nativeAdLoader$e0 = new com.kakao.adfit.ads.media.NativeAdLoader.e(this, nativeAdLoader$AdLoadListener0);
        this.e.a(this.d, v, nativeAdLoader$c0, nativeAdLoader$d0, nativeAdLoader$e0);
        return true;
    }

    public final boolean load(NativeAdRequest nativeAdRequest0, AdLoadWithRequestListener nativeAdLoader$AdLoadWithRequestListener0) {
        public static final class com.kakao.adfit.ads.media.NativeAdLoader.f implements AdLoadListener {
            final String a;
            final NativeAdLoader b;
            final String c;
            final AdLoadWithRequestListener d;
            final NativeAdRequest e;

            public com.kakao.adfit.ads.media.NativeAdLoader.f(String s, NativeAdLoader nativeAdLoader0, String s1, AdLoadWithRequestListener nativeAdLoader$AdLoadWithRequestListener0, NativeAdRequest nativeAdRequest0) {
                this.a = s;
                this.b = nativeAdLoader0;
                this.c = s1;
                this.d = nativeAdLoader$AdLoadWithRequestListener0;
                this.e = nativeAdRequest0;
                super();
            }

            @Override  // com.kakao.adfit.ads.media.NativeAdLoader$AdLoadListener
            public void onAdLoadError(NativeAdLoader nativeAdLoader0, int v) {
                A.checkNotNullParameter(nativeAdLoader0, "loader");
                this.d.onAdLoadError(nativeAdLoader0, this.e, v);
            }

            @Override  // com.kakao.adfit.ads.media.NativeAdLoader$AdLoadListener
            public void onAdLoaded(NativeAdLoader nativeAdLoader0, List list0) {
                A.checkNotNullParameter(nativeAdLoader0, "loader");
                A.checkNotNullParameter(list0, "binders");
                if(this.a != null && !T.isBlank(this.a) == 1) {
                    this.b.d.a("ukeyword", null);
                }
                if(this.c != null && !T.isBlank(this.c) == 1) {
                    this.b.d.a("exckeywords", null);
                }
                this.b.d.m().clear();
                this.d.onAdLoaded(nativeAdLoader0, this.e, list0);
            }
        }

        A.checkNotNullParameter(nativeAdRequest0, "request");
        A.checkNotNullParameter(nativeAdLoader$AdLoadWithRequestListener0, "listener");
        if(nativeAdRequest0.getAdCount() <= 0) {
            throw new IllegalArgumentException("Invalid AD Count: " + nativeAdRequest0.getAdCount());
        }
        if(this.h) {
            f.e((this.c + " loading is already started."));
            return false;
        }
        if(this.a.getCurrentState() == Lifecycle.State.DESTROYED) {
            f.b((this.c + " owner is destroyed."));
            return false;
        }
        String s = nativeAdRequest0.getKeyword();
        if(s != null && !T.isBlank(s) == 1) {
            this.d.a("ukeyword", s);
        }
        String s1 = nativeAdRequest0.getExcludeKeyword();
        if(s1 != null && !T.isBlank(s1) == 1) {
            this.d.a("exckeywords", s1);
        }
        Content nativeAdRequest$Content0 = nativeAdRequest0.getContent();
        if(nativeAdRequest$Content0 != null) {
            String s2 = this.a(this.a(this.a(this.a(this.a(this.a(this.a(this.a(new JSONObject(), "id", nativeAdRequest$Content0.getId()), "url", nativeAdRequest$Content0.getUrl()), "title", nativeAdRequest$Content0.getTitle()), "search", nativeAdRequest$Content0.getSearchKeyword()), "kwarray", nativeAdRequest$Content0.getKeywords()), "cattax", nativeAdRequest$Content0.getCategoryTaxonomies()), "cat", nativeAdRequest$Content0.getCategories()), "sectioncat", nativeAdRequest$Content0.getSectionCategories()).toString();
            A.checkNotNullExpressionValue(s2, "it");
            byte[] arr_b = s2.getBytes(kotlin.text.e.UTF_8);
            A.checkNotNullExpressionValue(arr_b, "this as java.lang.String).getBytes(charset)");
            String s3 = Base64.encodeToString(arr_b, 2);
            A.checkNotNullExpressionValue(s3, "JSONObject()\n           …UTF_8), Base64.NO_WRAP) }");
            this.d.m().put("X-KAKAO-CONTENT", s3);
        }
        User nativeAdRequest$User0 = nativeAdRequest0.getUser();
        if(nativeAdRequest$User0 != null) {
            String s4 = this.a(new JSONObject(), "kwarray", nativeAdRequest$User0.getKeywords()).toString();
            A.checkNotNullExpressionValue(s4, "it");
            byte[] arr_b1 = s4.getBytes(kotlin.text.e.UTF_8);
            A.checkNotNullExpressionValue(arr_b1, "this as java.lang.String).getBytes(charset)");
            String s5 = Base64.encodeToString(arr_b1, 2);
            A.checkNotNullExpressionValue(s5, "JSONObject()\n           …UTF_8), Base64.NO_WRAP) }");
            this.d.m().put("X-KAKAO-USER", s5);
        }
        return this.load(nativeAdRequest0.getAdCount(), new com.kakao.adfit.ads.media.NativeAdLoader.f(s, this, s1, nativeAdLoader$AdLoadWithRequestListener0, nativeAdRequest0));
    }

    public final void putExtra(String s, String s1) {
        A.checkNotNullParameter(s, "name");
        this.d.a(s, s1);
    }

    public final void setTag(int v, Object object0) {
        this.d.a(v, object0);
    }

    public final void setTestMode(boolean z) {
        this.d.a(z);
    }
}

