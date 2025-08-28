package v7;

import A7.o;
import F7.a;
import com.google.common.base.z;
import io.reactivex.internal.functions.L;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.observers.f;
import io.reactivex.internal.operators.flowable.V0;
import io.reactivex.internal.operators.flowable.W;
import io.reactivex.internal.operators.maybe.A0;
import io.reactivex.internal.operators.maybe.A;
import io.reactivex.internal.operators.maybe.C0;
import io.reactivex.internal.operators.maybe.C;
import io.reactivex.internal.operators.maybe.D;
import io.reactivex.internal.operators.maybe.E0;
import io.reactivex.internal.operators.maybe.E;
import io.reactivex.internal.operators.maybe.F;
import io.reactivex.internal.operators.maybe.G0;
import io.reactivex.internal.operators.maybe.G;
import io.reactivex.internal.operators.maybe.I0;
import io.reactivex.internal.operators.maybe.I;
import io.reactivex.internal.operators.maybe.K0;
import io.reactivex.internal.operators.maybe.M0;
import io.reactivex.internal.operators.maybe.MaybeCallbackObserver;
import io.reactivex.internal.operators.maybe.MaybeToPublisher;
import io.reactivex.internal.operators.maybe.O0;
import io.reactivex.internal.operators.maybe.O;
import io.reactivex.internal.operators.maybe.P0;
import io.reactivex.internal.operators.maybe.Q0;
import io.reactivex.internal.operators.maybe.Q;
import io.reactivex.internal.operators.maybe.R0;
import io.reactivex.internal.operators.maybe.S0;
import io.reactivex.internal.operators.maybe.T0;
import io.reactivex.internal.operators.maybe.T;
import io.reactivex.internal.operators.maybe.U0;
import io.reactivex.internal.operators.maybe.V;
import io.reactivex.internal.operators.maybe.X0;
import io.reactivex.internal.operators.maybe.X;
import io.reactivex.internal.operators.maybe.Y0;
import io.reactivex.internal.operators.maybe.Z0;
import io.reactivex.internal.operators.maybe.Z;
import io.reactivex.internal.operators.maybe.a0;
import io.reactivex.internal.operators.maybe.a1;
import io.reactivex.internal.operators.maybe.b0;
import io.reactivex.internal.operators.maybe.c1;
import io.reactivex.internal.operators.maybe.c;
import io.reactivex.internal.operators.maybe.d0;
import io.reactivex.internal.operators.maybe.d;
import io.reactivex.internal.operators.maybe.e0;
import io.reactivex.internal.operators.maybe.e1;
import io.reactivex.internal.operators.maybe.e;
import io.reactivex.internal.operators.maybe.f0;
import io.reactivex.internal.operators.maybe.g;
import io.reactivex.internal.operators.maybe.h0;
import io.reactivex.internal.operators.maybe.i;
import io.reactivex.internal.operators.maybe.j0;
import io.reactivex.internal.operators.maybe.k;
import io.reactivex.internal.operators.maybe.l;
import io.reactivex.internal.operators.maybe.m;
import io.reactivex.internal.operators.maybe.n0;
import io.reactivex.internal.operators.maybe.n;
import io.reactivex.internal.operators.maybe.p;
import io.reactivex.internal.operators.maybe.r0;
import io.reactivex.internal.operators.maybe.s0;
import io.reactivex.internal.operators.maybe.t0;
import io.reactivex.internal.operators.maybe.v0;
import io.reactivex.internal.operators.maybe.w0;
import io.reactivex.internal.operators.maybe.y0;
import io.reactivex.internal.operators.maybe.y;
import io.reactivex.internal.operators.maybe.z0;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.observers.h;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import oe.b;

public abstract class q implements w {
    public q() {
        super();
    }

    public static q amb(Iterable iterable0) {
        N.requireNonNull(iterable0, "sources is null");
        return a.onAssembly(new c(null, iterable0));
    }

    public static q ambArray(w[] arr_w) {
        switch(arr_w.length) {
            case 0: {
                return q.empty();
            }
            case 1: {
                return q.wrap(arr_w[0]);
            }
            default: {
                return a.onAssembly(new c(arr_w, null));
            }
        }
    }

    public final q ambWith(w w0) {
        N.requireNonNull(w0, "other is null");
        return q.ambArray(new w[]{this, w0});
    }

    public final Object as(r r0) {
        z.y(N.requireNonNull(r0, "converter is null"));
        throw null;
    }

    public final Object blockingGet() {
        f f0 = new f();
        this.subscribe(f0);
        return f0.blockingGet();
    }

    public final Object blockingGet(Object object0) {
        N.requireNonNull(object0, "defaultValue is null");
        f f0 = new f();
        this.subscribe(f0);
        return f0.blockingGet(object0);
    }

    public final q cache() {
        return a.onAssembly(new d(this));
    }

    public final q cast(Class class0) {
        N.requireNonNull(class0, "clazz is null");
        return this.map(L.castFunction(class0));
    }

    public final q compose(x x0) {
        z.y(N.requireNonNull(x0, "transformer is null"));
        throw null;
    }

    public static j concat(Iterable iterable0) {
        N.requireNonNull(iterable0, "sources is null");
        return a.onAssembly(new g(iterable0));
    }

    public static j concat(b b0) {
        return q.concat(b0, 2);
    }

    public static j concat(b b0, int v) {
        N.requireNonNull(b0, "sources is null");
        N.verifyPositive(v, "prefetch");
        return a.onAssembly(new W(b0, MaybeToPublisher.instance(), v, ErrorMode.IMMEDIATE));
    }

    public static j concat(w w0, w w1) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        return q.concatArray(new w[]{w0, w1});
    }

    public static j concat(w w0, w w1, w w2) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        N.requireNonNull(w2, "source3 is null");
        return q.concatArray(new w[]{w0, w1, w2});
    }

    public static j concat(w w0, w w1, w w2, w w3) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        N.requireNonNull(w2, "source3 is null");
        N.requireNonNull(w3, "source4 is null");
        return q.concatArray(new w[]{w0, w1, w2, w3});
    }

    public static j concatArray(w[] arr_w) {
        N.requireNonNull(arr_w, "sources is null");
        if(arr_w.length == 0) {
            return j.empty();
        }
        return arr_w.length == 1 ? a.onAssembly(new U0(arr_w[0])) : a.onAssembly(new e(arr_w));
    }

    public static j concatArrayDelayError(w[] arr_w) {
        switch(arr_w.length) {
            case 0: {
                return j.empty();
            }
            case 1: {
                return a.onAssembly(new U0(arr_w[0]));
            }
            default: {
                return a.onAssembly(new io.reactivex.internal.operators.maybe.f(arr_w));
            }
        }
    }

    public static j concatArrayEager(w[] arr_w) {
        return j.fromArray(arr_w).concatMapEager(MaybeToPublisher.instance());
    }

    public static j concatDelayError(Iterable iterable0) {
        N.requireNonNull(iterable0, "sources is null");
        return j.fromIterable(iterable0).concatMapDelayError(MaybeToPublisher.instance());
    }

    public static j concatDelayError(b b0) {
        return j.fromPublisher(b0).concatMapDelayError(MaybeToPublisher.instance());
    }

    public static j concatEager(Iterable iterable0) {
        return j.fromIterable(iterable0).concatMapEager(MaybeToPublisher.instance());
    }

    public static j concatEager(b b0) {
        return j.fromPublisher(b0).concatMapEager(MaybeToPublisher.instance());
    }

    public final q concatMap(o o0) {
        N.requireNonNull(o0, "mapper is null");
        return a.onAssembly(new Z(this, o0));
    }

    public final j concatWith(w w0) {
        N.requireNonNull(w0, "other is null");
        return q.concat(this, w0);
    }

    public final v7.N contains(Object object0) {
        N.requireNonNull(object0, "item is null");
        return a.onAssembly(new i(this, object0));
    }

    public final v7.N count() {
        return a.onAssembly(new k(this));
    }

    public static q create(u u0) {
        N.requireNonNull(u0, "onSubscribe is null");
        return a.onAssembly(new l(u0));
    }

    public final q defaultIfEmpty(Object object0) {
        N.requireNonNull(object0, "defaultItem is null");
        return this.switchIfEmpty(q.just(object0));
    }

    public static q defer(Callable callable0) {
        N.requireNonNull(callable0, "maybeSupplier is null");
        return a.onAssembly(new m(callable0));
    }

    public final q delay(long v, TimeUnit timeUnit0) {
        return this.delay(v, timeUnit0, G7.j.computation());
    }

    public final q delay(long v, TimeUnit timeUnit0, M m0) {
        N.requireNonNull(timeUnit0, "unit is null");
        N.requireNonNull(m0, "scheduler is null");
        return a.onAssembly(new n(this, Math.max(0L, v), timeUnit0, m0));
    }

    public final q delay(b b0) {
        N.requireNonNull(b0, "delayIndicator is null");
        return a.onAssembly(new p(this, b0));
    }

    public final q delaySubscription(long v, TimeUnit timeUnit0) {
        return this.delaySubscription(v, timeUnit0, G7.j.computation());
    }

    public final q delaySubscription(long v, TimeUnit timeUnit0, M m0) {
        return this.delaySubscription(j.timer(v, timeUnit0, m0));
    }

    public final q delaySubscription(b b0) {
        N.requireNonNull(b0, "subscriptionIndicator is null");
        return a.onAssembly(new io.reactivex.internal.operators.maybe.r(this, b0));
    }

    public final q doAfterSuccess(A7.g g0) {
        N.requireNonNull(g0, "onAfterSuccess is null");
        return a.onAssembly(new io.reactivex.internal.operators.maybe.x(this, g0));
    }

    public final q doAfterTerminate(A7.a a0) {
        Object object0 = N.requireNonNull(a0, "onAfterTerminate is null");
        return a.onAssembly(new I0(this, L.emptyConsumer(), L.emptyConsumer(), L.emptyConsumer(), L.EMPTY_ACTION, ((A7.a)object0), L.EMPTY_ACTION));
    }

    public final q doFinally(A7.a a0) {
        N.requireNonNull(a0, "onFinally is null");
        return a.onAssembly(new y(this, a0));
    }

    public final q doOnComplete(A7.a a0) {
        return a.onAssembly(new I0(this, L.emptyConsumer(), L.emptyConsumer(), L.emptyConsumer(), ((A7.a)N.requireNonNull(a0, "onComplete is null")), L.EMPTY_ACTION, L.EMPTY_ACTION));
    }

    public final q doOnDispose(A7.a a0) {
        Object object0 = N.requireNonNull(a0, "onDispose is null");
        return a.onAssembly(new I0(this, L.emptyConsumer(), L.emptyConsumer(), L.emptyConsumer(), L.EMPTY_ACTION, L.EMPTY_ACTION, ((A7.a)object0)));
    }

    public final q doOnError(A7.g g0) {
        return a.onAssembly(new I0(this, L.emptyConsumer(), L.emptyConsumer(), ((A7.g)N.requireNonNull(g0, "onError is null")), L.EMPTY_ACTION, L.EMPTY_ACTION, L.EMPTY_ACTION));
    }

    public final q doOnEvent(A7.b b0) {
        N.requireNonNull(b0, "onEvent is null");
        return a.onAssembly(new A(this, b0));
    }

    public final q doOnSubscribe(A7.g g0) {
        return a.onAssembly(new I0(this, ((A7.g)N.requireNonNull(g0, "onSubscribe is null")), L.emptyConsumer(), L.emptyConsumer(), L.EMPTY_ACTION, L.EMPTY_ACTION, L.EMPTY_ACTION));
    }

    public final q doOnSuccess(A7.g g0) {
        return a.onAssembly(new I0(this, L.emptyConsumer(), ((A7.g)N.requireNonNull(g0, "onSuccess is null")), L.emptyConsumer(), L.EMPTY_ACTION, L.EMPTY_ACTION, L.EMPTY_ACTION));
    }

    public final q doOnTerminate(A7.a a0) {
        N.requireNonNull(a0, "onTerminate is null");
        return a.onAssembly(new C(this, a0));
    }

    public static q empty() {
        return a.onAssembly(D.INSTANCE);
    }

    public static q error(Throwable throwable0) {
        N.requireNonNull(throwable0, "exception is null");
        return a.onAssembly(new F(throwable0));
    }

    public static q error(Callable callable0) {
        N.requireNonNull(callable0, "errorSupplier is null");
        return a.onAssembly(new G(callable0));
    }

    public final q filter(A7.q q0) {
        N.requireNonNull(q0, "predicate is null");
        return a.onAssembly(new I(this, q0));
    }

    public final q flatMap(o o0) {
        N.requireNonNull(o0, "mapper is null");
        return a.onAssembly(new Z(this, o0));
    }

    public final q flatMap(o o0, A7.c c0) {
        N.requireNonNull(o0, "mapper is null");
        N.requireNonNull(c0, "resultSelector is null");
        return a.onAssembly(new io.reactivex.internal.operators.maybe.M(this, o0, c0));
    }

    public final q flatMap(o o0, o o1, Callable callable0) {
        N.requireNonNull(o0, "onSuccessMapper is null");
        N.requireNonNull(o1, "onErrorMapper is null");
        N.requireNonNull(callable0, "onCompleteSupplier is null");
        return a.onAssembly(new T(this, o0, o1, callable0));
    }

    public final v7.a flatMapCompletable(o o0) {
        N.requireNonNull(o0, "mapper is null");
        return a.onAssembly(new io.reactivex.internal.operators.maybe.N(this, o0));
    }

    public final v7.A flatMapObservable(o o0) {
        N.requireNonNull(o0, "mapper is null");
        return a.onAssembly(new io.reactivex.internal.operators.mixed.k(this, o0));
    }

    public final j flatMapPublisher(o o0) {
        N.requireNonNull(o0, "mapper is null");
        return a.onAssembly(new io.reactivex.internal.operators.mixed.l(this, o0));
    }

    public final v7.N flatMapSingle(o o0) {
        N.requireNonNull(o0, "mapper is null");
        return a.onAssembly(new V(this, o0));
    }

    public final q flatMapSingleElement(o o0) {
        N.requireNonNull(o0, "mapper is null");
        return a.onAssembly(new X(this, o0));
    }

    public final j flattenAsFlowable(o o0) {
        N.requireNonNull(o0, "mapper is null");
        return a.onAssembly(new O(this, o0));
    }

    public final v7.A flattenAsObservable(o o0) {
        N.requireNonNull(o0, "mapper is null");
        return a.onAssembly(new Q(this, o0));
    }

    public static q fromAction(A7.a a0) {
        N.requireNonNull(a0, "run is null");
        return a.onAssembly(new a0(a0));
    }

    public static q fromCallable(Callable callable0) {
        N.requireNonNull(callable0, "callable is null");
        return a.onAssembly(new b0(callable0));
    }

    public static q fromCompletable(v7.g g0) {
        N.requireNonNull(g0, "completableSource is null");
        return a.onAssembly(new d0(g0));
    }

    public static q fromFuture(Future future0) {
        N.requireNonNull(future0, "future is null");
        return a.onAssembly(new e0(future0, 0L, null));
    }

    public static q fromFuture(Future future0, long v, TimeUnit timeUnit0) {
        N.requireNonNull(future0, "future is null");
        N.requireNonNull(timeUnit0, "unit is null");
        return a.onAssembly(new e0(future0, v, timeUnit0));
    }

    public static q fromRunnable(Runnable runnable0) {
        N.requireNonNull(runnable0, "run is null");
        return a.onAssembly(new f0(runnable0));
    }

    public static q fromSingle(U u0) {
        N.requireNonNull(u0, "singleSource is null");
        return a.onAssembly(new h0(u0));
    }

    public final q hide() {
        return a.onAssembly(new j0(this));
    }

    public final v7.a ignoreElement() {
        return a.onAssembly(new n0(this));
    }

    public final v7.N isEmpty() {
        return a.onAssembly(new r0(this));
    }

    public static q just(Object object0) {
        N.requireNonNull(object0, "item is null");
        return a.onAssembly(new s0(object0));
    }

    public final q lift(v v0) {
        N.requireNonNull(v0, "lift is null");
        return a.onAssembly(new t0(this, v0));
    }

    public final q map(o o0) {
        N.requireNonNull(o0, "mapper is null");
        return a.onAssembly(new v0(this, o0));
    }

    public final v7.N materialize() {
        return a.onAssembly(new w0(this));
    }

    public static j merge(Iterable iterable0) {
        return q.merge(j.fromIterable(iterable0));
    }

    public static j merge(b b0) {
        return q.merge(b0, 0x7FFFFFFF);
    }

    public static j merge(b b0, int v) {
        N.requireNonNull(b0, "source is null");
        N.verifyPositive(v, "maxConcurrency");
        return a.onAssembly(new V0(b0, MaybeToPublisher.instance(), false, v, 1));
    }

    public static j merge(w w0, w w1) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        return q.mergeArray(new w[]{w0, w1});
    }

    public static j merge(w w0, w w1, w w2) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        N.requireNonNull(w2, "source3 is null");
        return q.mergeArray(new w[]{w0, w1, w2});
    }

    public static j merge(w w0, w w1, w w2, w w3) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        N.requireNonNull(w2, "source3 is null");
        N.requireNonNull(w3, "source4 is null");
        return q.mergeArray(new w[]{w0, w1, w2, w3});
    }

    public static q merge(w w0) {
        N.requireNonNull(w0, "source is null");
        return a.onAssembly(new Z(w0, L.identity()));
    }

    public static j mergeArray(w[] arr_w) {
        N.requireNonNull(arr_w, "sources is null");
        if(arr_w.length == 0) {
            return j.empty();
        }
        return arr_w.length == 1 ? a.onAssembly(new U0(arr_w[0])) : a.onAssembly(new y0(arr_w));
    }

    public static j mergeArrayDelayError(w[] arr_w) {
        return arr_w.length == 0 ? j.empty() : j.fromArray(arr_w).flatMap(MaybeToPublisher.instance(), true, arr_w.length);
    }

    public static j mergeDelayError(Iterable iterable0) {
        return j.fromIterable(iterable0).flatMap(MaybeToPublisher.instance(), true);
    }

    public static j mergeDelayError(b b0) {
        return q.mergeDelayError(b0, 0x7FFFFFFF);
    }

    public static j mergeDelayError(b b0, int v) {
        N.requireNonNull(b0, "source is null");
        N.verifyPositive(v, "maxConcurrency");
        return a.onAssembly(new V0(b0, MaybeToPublisher.instance(), true, v, 1));
    }

    public static j mergeDelayError(w w0, w w1) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        return q.mergeArrayDelayError(new w[]{w0, w1});
    }

    public static j mergeDelayError(w w0, w w1, w w2) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        N.requireNonNull(w2, "source3 is null");
        return q.mergeArrayDelayError(new w[]{w0, w1, w2});
    }

    public static j mergeDelayError(w w0, w w1, w w2, w w3) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        N.requireNonNull(w2, "source3 is null");
        N.requireNonNull(w3, "source4 is null");
        return q.mergeArrayDelayError(new w[]{w0, w1, w2, w3});
    }

    public final j mergeWith(w w0) {
        N.requireNonNull(w0, "other is null");
        return q.merge(this, w0);
    }

    public static q never() {
        return a.onAssembly(z0.INSTANCE);
    }

    public final q observeOn(M m0) {
        N.requireNonNull(m0, "scheduler is null");
        return a.onAssembly(new A0(this, m0));
    }

    public final q ofType(Class class0) {
        N.requireNonNull(class0, "clazz is null");
        return this.filter(L.isInstanceOf(class0)).cast(class0);
    }

    public final q onErrorComplete() {
        return this.onErrorComplete(L.alwaysTrue());
    }

    public final q onErrorComplete(A7.q q0) {
        N.requireNonNull(q0, "predicate is null");
        return a.onAssembly(new C0(this, q0));
    }

    public final q onErrorResumeNext(o o0) {
        N.requireNonNull(o0, "resumeFunction is null");
        return a.onAssembly(new E0(this, o0, true));
    }

    public final q onErrorResumeNext(w w0) {
        N.requireNonNull(w0, "next is null");
        return this.onErrorResumeNext(L.justFunction(w0));
    }

    public final q onErrorReturn(o o0) {
        N.requireNonNull(o0, "valueSupplier is null");
        return a.onAssembly(new G0(this, o0));
    }

    public final q onErrorReturnItem(Object object0) {
        N.requireNonNull(object0, "item is null");
        return this.onErrorReturn(L.justFunction(object0));
    }

    public final q onExceptionResumeNext(w w0) {
        N.requireNonNull(w0, "next is null");
        return a.onAssembly(new E0(this, L.justFunction(w0), false));
    }

    public final q onTerminateDetach() {
        return a.onAssembly(new io.reactivex.internal.operators.maybe.v(this));
    }

    public final j repeat() {
        return this.repeat(0x7FFFFFFFFFFFFFFFL);
    }

    public final j repeat(long v) {
        return this.toFlowable().repeat(v);
    }

    public final j repeatUntil(A7.e e0) {
        return this.toFlowable().repeatUntil(e0);
    }

    public final j repeatWhen(o o0) {
        return this.toFlowable().repeatWhen(o0);
    }

    public final q retry() {
        return this.retry(0x7FFFFFFFFFFFFFFFL, L.alwaysTrue());
    }

    public final q retry(long v) {
        return this.retry(v, L.alwaysTrue());
    }

    public final q retry(long v, A7.q q0) {
        return this.toFlowable().retry(v, q0).singleElement();
    }

    public final q retry(A7.d d0) {
        return this.toFlowable().retry(d0).singleElement();
    }

    public final q retry(A7.q q0) {
        return this.retry(0x7FFFFFFFFFFFFFFFL, q0);
    }

    public final q retryUntil(A7.e e0) {
        N.requireNonNull(e0, "stop is null");
        return this.retry(0x7FFFFFFFFFFFFFFFL, L.predicateReverseFor(e0));
    }

    public final q retryWhen(o o0) {
        return this.toFlowable().retryWhen(o0).singleElement();
    }

    public static v7.N sequenceEqual(w w0, w w1) {
        return q.sequenceEqual(w0, w1, N.equalsPredicate());
    }

    public static v7.N sequenceEqual(w w0, w w1, A7.d d0) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        N.requireNonNull(d0, "isEqual is null");
        return a.onAssembly(new E(w0, w1, d0));
    }

    public final io.reactivex.disposables.b subscribe() {
        return this.subscribe(L.emptyConsumer(), L.ON_ERROR_MISSING, L.EMPTY_ACTION);
    }

    public final io.reactivex.disposables.b subscribe(A7.g g0) {
        return this.subscribe(g0, L.ON_ERROR_MISSING, L.EMPTY_ACTION);
    }

    public final io.reactivex.disposables.b subscribe(A7.g g0, A7.g g1) {
        return this.subscribe(g0, g1, L.EMPTY_ACTION);
    }

    public final io.reactivex.disposables.b subscribe(A7.g g0, A7.g g1, A7.a a0) {
        N.requireNonNull(g0, "onSuccess is null");
        N.requireNonNull(g1, "onError is null");
        N.requireNonNull(a0, "onComplete is null");
        return (io.reactivex.disposables.b)this.subscribeWith(new MaybeCallbackObserver(g0, g1, a0));
    }

    @Override  // v7.w
    public final void subscribe(t t0) {
        N.requireNonNull(t0, "observer is null");
        t t1 = a.onSubscribe(this, t0);
        N.requireNonNull(t1, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            this.subscribeActual(t1);
        }
        catch(NullPointerException nullPointerException0) {
            throw nullPointerException0;
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            NullPointerException nullPointerException1 = new NullPointerException("subscribeActual failed");
            nullPointerException1.initCause(throwable0);
            throw nullPointerException1;
        }
    }

    public abstract void subscribeActual(t arg1);

    public final q subscribeOn(M m0) {
        N.requireNonNull(m0, "scheduler is null");
        return a.onAssembly(new K0(this, m0));
    }

    public final t subscribeWith(t t0) {
        this.subscribe(t0);
        return t0;
    }

    public final v7.N switchIfEmpty(U u0) {
        N.requireNonNull(u0, "other is null");
        return a.onAssembly(new O0(this, u0));
    }

    public final q switchIfEmpty(w w0) {
        N.requireNonNull(w0, "other is null");
        return a.onAssembly(new M0(this, w0));
    }

    public final q takeUntil(b b0) {
        N.requireNonNull(b0, "other is null");
        return a.onAssembly(new Q0(this, b0));
    }

    public final q takeUntil(w w0) {
        N.requireNonNull(w0, "other is null");
        return a.onAssembly(new P0(this, w0));
    }

    public final h test() {
        h h0 = new h();
        this.subscribe(h0);
        return h0;
    }

    public final h test(boolean z) {
        h h0 = new h();
        if(z) {
            h0.cancel();
        }
        this.subscribe(h0);
        return h0;
    }

    public final q timeout(long v, TimeUnit timeUnit0) {
        return this.timeout(v, timeUnit0, G7.j.computation());
    }

    public final q timeout(long v, TimeUnit timeUnit0, M m0) {
        return this.timeout(q.timer(v, timeUnit0, m0));
    }

    public final q timeout(long v, TimeUnit timeUnit0, M m0, w w0) {
        N.requireNonNull(w0, "fallback is null");
        return this.timeout(q.timer(v, timeUnit0, m0), w0);
    }

    public final q timeout(long v, TimeUnit timeUnit0, w w0) {
        N.requireNonNull(w0, "fallback is null");
        return this.timeout(v, timeUnit0, G7.j.computation(), w0);
    }

    public final q timeout(b b0) {
        N.requireNonNull(b0, "timeoutIndicator is null");
        return a.onAssembly(new S0(this, b0, null));
    }

    public final q timeout(b b0, w w0) {
        N.requireNonNull(b0, "timeoutIndicator is null");
        N.requireNonNull(w0, "fallback is null");
        return a.onAssembly(new S0(this, b0, w0));
    }

    public final q timeout(w w0) {
        N.requireNonNull(w0, "timeoutIndicator is null");
        return a.onAssembly(new R0(this, w0, null));
    }

    public final q timeout(w w0, w w1) {
        N.requireNonNull(w0, "timeoutIndicator is null");
        N.requireNonNull(w1, "fallback is null");
        return a.onAssembly(new R0(this, w0, w1));
    }

    public static q timer(long v, TimeUnit timeUnit0) {
        return q.timer(v, timeUnit0, G7.j.computation());
    }

    public static q timer(long v, TimeUnit timeUnit0, M m0) {
        N.requireNonNull(timeUnit0, "unit is null");
        N.requireNonNull(m0, "scheduler is null");
        return a.onAssembly(new T0(Math.max(0L, v), timeUnit0, m0));
    }

    public final Object to(o o0) {
        try {
            return ((o)N.requireNonNull(o0, "convert is null")).apply(this);
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            throw io.reactivex.internal.util.h.wrapOrThrow(throwable0);
        }
    }

    // 去混淆评级： 低(20)
    public final j toFlowable() {
        return this instanceof C7.b ? ((C7.b)this).fuseToFlowable() : a.onAssembly(new U0(this));
    }

    // 去混淆评级： 低(20)
    public final v7.A toObservable() {
        return this instanceof C7.d ? ((C7.d)this).fuseToObservable() : a.onAssembly(new io.reactivex.internal.operators.maybe.V0(this));
    }

    public final v7.N toSingle() {
        return a.onAssembly(new X0(this, null));
    }

    public final v7.N toSingle(Object object0) {
        N.requireNonNull(object0, "defaultValue is null");
        return a.onAssembly(new X0(this, object0));
    }

    public static q unsafeCreate(w w0) {
        if(w0 instanceof q) {
            throw new IllegalArgumentException("unsafeCreate(Maybe) should be upgraded");
        }
        N.requireNonNull(w0, "onSubscribe is null");
        return a.onAssembly(new Y0(w0));
    }

    public final q unsubscribeOn(M m0) {
        N.requireNonNull(m0, "scheduler is null");
        return a.onAssembly(new Z0(this, m0));
    }

    public static q using(Callable callable0, o o0, A7.g g0) {
        return q.using(callable0, o0, g0, true);
    }

    public static q using(Callable callable0, o o0, A7.g g0, boolean z) {
        N.requireNonNull(callable0, "resourceSupplier is null");
        N.requireNonNull(o0, "sourceSupplier is null");
        N.requireNonNull(g0, "disposer is null");
        return a.onAssembly(new a1(callable0, o0, g0, z));
    }

    public static q wrap(w w0) {
        if(w0 instanceof q) {
            return a.onAssembly(((q)w0));
        }
        N.requireNonNull(w0, "onSubscribe is null");
        return a.onAssembly(new Y0(w0));
    }

    public static q zip(Iterable iterable0, o o0) {
        N.requireNonNull(o0, "zipper is null");
        N.requireNonNull(iterable0, "sources is null");
        return a.onAssembly(new e1(iterable0, o0));
    }

    public static q zip(w w0, w w1, A7.c c0) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        return q.zipArray(L.toFunction(c0), new w[]{w0, w1});
    }

    public static q zip(w w0, w w1, w w2, A7.h h0) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        N.requireNonNull(w2, "source3 is null");
        return q.zipArray(L.toFunction(h0), new w[]{w0, w1, w2});
    }

    public static q zip(w w0, w w1, w w2, w w3, A7.i i0) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        N.requireNonNull(w2, "source3 is null");
        N.requireNonNull(w3, "source4 is null");
        return q.zipArray(L.toFunction(i0), new w[]{w0, w1, w2, w3});
    }

    public static q zip(w w0, w w1, w w2, w w3, w w4, A7.j j0) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        N.requireNonNull(w2, "source3 is null");
        N.requireNonNull(w3, "source4 is null");
        N.requireNonNull(w4, "source5 is null");
        return q.zipArray(L.toFunction(j0), new w[]{w0, w1, w2, w3, w4});
    }

    public static q zip(w w0, w w1, w w2, w w3, w w4, w w5, A7.k k0) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        N.requireNonNull(w2, "source3 is null");
        N.requireNonNull(w3, "source4 is null");
        N.requireNonNull(w4, "source5 is null");
        N.requireNonNull(w5, "source6 is null");
        return q.zipArray(L.toFunction(k0), new w[]{w0, w1, w2, w3, w4, w5});
    }

    public static q zip(w w0, w w1, w w2, w w3, w w4, w w5, w w6, A7.l l0) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        N.requireNonNull(w2, "source3 is null");
        N.requireNonNull(w3, "source4 is null");
        N.requireNonNull(w4, "source5 is null");
        N.requireNonNull(w5, "source6 is null");
        N.requireNonNull(w6, "source7 is null");
        return q.zipArray(L.toFunction(l0), new w[]{w0, w1, w2, w3, w4, w5, w6});
    }

    public static q zip(w w0, w w1, w w2, w w3, w w4, w w5, w w6, w w7, A7.m m0) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        N.requireNonNull(w2, "source3 is null");
        N.requireNonNull(w3, "source4 is null");
        N.requireNonNull(w4, "source5 is null");
        N.requireNonNull(w5, "source6 is null");
        N.requireNonNull(w6, "source7 is null");
        N.requireNonNull(w7, "source8 is null");
        return q.zipArray(L.toFunction(m0), new w[]{w0, w1, w2, w3, w4, w5, w6, w7});
    }

    public static q zip(w w0, w w1, w w2, w w3, w w4, w w5, w w6, w w7, w w8, A7.n n0) {
        N.requireNonNull(w0, "source1 is null");
        N.requireNonNull(w1, "source2 is null");
        N.requireNonNull(w2, "source3 is null");
        N.requireNonNull(w3, "source4 is null");
        N.requireNonNull(w4, "source5 is null");
        N.requireNonNull(w5, "source6 is null");
        N.requireNonNull(w6, "source7 is null");
        N.requireNonNull(w7, "source8 is null");
        N.requireNonNull(w8, "source9 is null");
        return q.zipArray(L.toFunction(n0), new w[]{w0, w1, w2, w3, w4, w5, w6, w7, w8});
    }

    public static q zipArray(o o0, w[] arr_w) {
        N.requireNonNull(arr_w, "sources is null");
        if(arr_w.length == 0) {
            return q.empty();
        }
        N.requireNonNull(o0, "zipper is null");
        return a.onAssembly(new c1(arr_w, o0));
    }

    public final q zipWith(w w0, A7.c c0) {
        N.requireNonNull(w0, "other is null");
        return q.zip(this, w0, c0);
    }
}

