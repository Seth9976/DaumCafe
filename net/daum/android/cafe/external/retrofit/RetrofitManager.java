package net.daum.android.cafe.external.retrofit;

import A7.g;
import G7.j;
import Mb.b;
import O7.f;
import android.content.Context;
import io.reactivex.observers.d;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.s;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.view.G;
import net.daum.android.cafe.activity.write.article.o;
import net.daum.android.cafe.exception.ApiResponseContentTypeException;
import net.daum.android.cafe.exception.ApiResponseJsonParseException;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import v7.H;
import v7.M;
import v7.N;
import v7.a;
import xd.m;
import y7.c;

public final class RetrofitManager {
    public static final int $stable = 8;
    public final LinkedHashMap a;
    public final M b;
    public final M c;

    public RetrofitManager() {
        super();
        this.a = new LinkedHashMap();
        M m0 = c.mainThread();
        A.checkNotNullExpressionValue(m0, "mainThread(...)");
        this.b = m0;
        M m1 = j.io();
        A.checkNotNullExpressionValue(m1, "io(...)");
        this.c = m1;
    }

    public static void a(Throwable throwable0) {
        if(throwable0 instanceof ApiResponseJsonParseException) {
            b.sendError("JSON_PARSE_ERROR", "ANDROID_CAFE", ((ApiResponseJsonParseException)throwable0).getSendRequestURL(), "");
            return;
        }
        if(throwable0 instanceof ApiResponseContentTypeException) {
            b.sendError("CONTENT_TYPE_ERROR", "ANDROID_CAFE", ((ApiResponseContentTypeException)throwable0).getSendRequestURL(), "");
            return;
        }
        if(throwable0 instanceof NestedCafeException) {
            b.sendError(((NestedCafeException)throwable0));
        }
    }

    public static final void access$handleError(RetrofitManager retrofitManager0, Throwable throwable0) {
        retrofitManager0.getClass();
        RetrofitManager.a(throwable0);
    }

    public static final void access$unsubscribeObservable(RetrofitManager retrofitManager0, v7.A a0) {
        io.reactivex.disposables.b b0 = (io.reactivex.disposables.b)retrofitManager0.a.remove(a0);
        if(b0 != null && !b0.isDisposed()) {
            b0.dispose();
        }
    }

    public static final void access$unsubscribeObservable(RetrofitManager retrofitManager0, v7.j j0) {
        io.reactivex.disposables.b b0 = (io.reactivex.disposables.b)retrofitManager0.a.remove(j0);
        if(b0 != null && !b0.isDisposed()) {
            b0.dispose();
        }
    }

    public final void onCommonFail(Context context0, ExceptionCode exceptionCode0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(exceptionCode0, "exceptionCode");
        int v = context0.getResources().getIdentifier(exceptionCode0.name(), "string", context0.getPackageName());
        if(v == 0) {
            v = Z0.MCAFE_INTERNAL_ERROR_TMP;
        }
        String s = context0.getResources().getString(v);
        A.checkNotNullExpressionValue(s, "getString(...)");
        new m(context0, 0, 2, null).setMessage(s).setPositiveButton(Z0.ok, new G(18)).show();
    }

    public final io.reactivex.disposables.b subscribe(N n0, g g0, g g1) {
        A.checkNotNullParameter(n0, "apiInterface");
        A.checkNotNullParameter(g0, "onSuccess");
        A.checkNotNullParameter(g1, "onError");
        io.reactivex.disposables.b b0 = n0.observeOn(this.b).map(new l(net.daum.android.cafe.external.retrofit.RetrofitManager.subscribe.7.INSTANCE, 1)).subscribe(new n(new net.daum.android.cafe.external.retrofit.m(g0, this, n0), 0), new n(new net.daum.android.cafe.external.retrofit.m(this, g1, n0), 1));
        A.checkNotNullExpressionValue(b0, "subscribe(...)");
        this.a.put(n0, b0);
        return b0;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.external.retrofit.RetrofitManager.subscribe.7 extends FunctionReferenceImpl implements U7.l {
            public static final net.daum.android.cafe.external.retrofit.RetrofitManager.subscribe.7 INSTANCE;

            static {
                net.daum.android.cafe.external.retrofit.RetrofitManager.subscribe.7.INSTANCE = new net.daum.android.cafe.external.retrofit.RetrofitManager.subscribe.7();
            }

            public net.daum.android.cafe.external.retrofit.RetrofitManager.subscribe.7() {
                super(1, x.class, "validate", "validate(Ljava/lang/Object;)Ljava/lang/Object;", 0);
            }

            @Override  // U7.l
            public final Object invoke(Object object0) {
                return x.validate(object0);
            }
        }

    }

    public final void subscribe(v7.A a0, d d0) {
        A.checkNotNullParameter(a0, "apiInterface");
        A.checkNotNullParameter(d0, "subscriber");
        H h0 = a0.observeOn(this.b).subscribeOn(this.c).map(new b9.b(new o(11))).subscribeWith(new p(d0, this, a0));
        this.a.put(a0, h0);
    }

    public final void subscribe(a a0) {
        A.checkNotNullParameter(a0, "apiInterface");
        io.reactivex.disposables.b b0 = a0.observeOn(this.b).subscribe(new Na.b(2, this, a0), new C9.g(new net.daum.android.cafe.activity.setting.keyword.j(3, this, a0), 29));
        this.a.put(a0, b0);
    }

    public final void subscribe(v7.j j0, io.reactivex.subscribers.b b0) {
        A.checkNotNullParameter(j0, "apiInterface");
        A.checkNotNullParameter(b0, "subscriber");
        oe.c c0 = j0.observeOn(this.b).subscribeOn(this.c).map(new l(net.daum.android.cafe.external.retrofit.RetrofitManager.subscribe.1.INSTANCE, 0)).subscribeWith(new net.daum.android.cafe.external.retrofit.o(b0, this, j0));
        this.a.put(j0, c0);

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.external.retrofit.RetrofitManager.subscribe.1 extends FunctionReferenceImpl implements U7.l {
            public static final net.daum.android.cafe.external.retrofit.RetrofitManager.subscribe.1 INSTANCE;

            static {
                net.daum.android.cafe.external.retrofit.RetrofitManager.subscribe.1.INSTANCE = new net.daum.android.cafe.external.retrofit.RetrofitManager.subscribe.1();
            }

            public net.daum.android.cafe.external.retrofit.RetrofitManager.subscribe.1() {
                super(1, x.class, "validate", "validate(Ljava/lang/Object;)Ljava/lang/Object;", 0);
            }

            @Override  // U7.l
            public final Object invoke(Object object0) {
                return x.validate(object0);
            }
        }

    }

    public final Object subscribeSingle(N n0, kotlin.coroutines.d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        this.subscribe(n0, new q(s0), new r(s0));
        Object object0 = s0.getResult();
        if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public final void unsubscribeAll() {
        LinkedHashMap linkedHashMap0 = this.a;
        for(Object object0: linkedHashMap0.values()) {
            io.reactivex.disposables.b b0 = (io.reactivex.disposables.b)object0;
            if(b0 != null && !b0.isDisposed()) {
                b0.dispose();
            }
        }
        linkedHashMap0.clear();
    }

    public final void unsubscribeCompletable(a a0) {
        A.checkNotNullParameter(a0, "o");
        this.a.remove(a0);
    }

    public final void unsubscribeSingle(N n0) {
        A.checkNotNullParameter(n0, "o");
        this.a.remove(n0);
    }
}

