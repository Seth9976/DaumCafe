package androidx.privacysandbox.ads.adservices.java.measurement;

import U7.p;
import android.net.Uri;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt;
import com.google.common.util.concurrent.l1;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import x1.f;
import x1.h;

public final class MeasurementManagerFutures.Api33Ext5JavaImpl extends b {
    public final f a;

    public MeasurementManagerFutures.Api33Ext5JavaImpl(f f0) {
        A.checkNotNullParameter(f0, "mMeasurementManager");
        super();
        this.a = f0;
    }

    @Override  // androidx.privacysandbox.ads.adservices.java.measurement.b
    public l1 deleteRegistrationsAsync(x1.b b0) {
        A.checkNotNullParameter(b0, "deletionRequest");
        return CoroutineAdapterKt.asListenableFuture$default(j.async$default(W.CoroutineScope(j0.getDefault()), null, null, new p(b0, null) {
            final x1.b $deletionRequest;
            int label;

            {
                MeasurementManagerFutures.Api33Ext5JavaImpl.this = measurementManagerFutures$Api33Ext5JavaImpl0;
                this.$deletionRequest = b0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures.Api33Ext5JavaImpl.deleteRegistrationsAsync.1(MeasurementManagerFutures.Api33Ext5JavaImpl.this, this.$deletionRequest, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures.Api33Ext5JavaImpl.deleteRegistrationsAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return MeasurementManagerFutures.Api33Ext5JavaImpl.this.a.deleteRegistrations(this.$deletionRequest, this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null), null, 1, null);
    }

    @Override  // androidx.privacysandbox.ads.adservices.java.measurement.b
    public l1 getMeasurementApiStatusAsync() {
        return CoroutineAdapterKt.asListenableFuture$default(j.async$default(W.CoroutineScope(j0.getDefault()), null, null, new p(null) {
            int label;

            {
                MeasurementManagerFutures.Api33Ext5JavaImpl.this = measurementManagerFutures$Api33Ext5JavaImpl0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures.Api33Ext5JavaImpl.getMeasurementApiStatusAsync.1(MeasurementManagerFutures.Api33Ext5JavaImpl.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures.Api33Ext5JavaImpl.getMeasurementApiStatusAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = MeasurementManagerFutures.Api33Ext5JavaImpl.this.a.getMeasurementApiStatus(this);
                        return object0 == object1 ? object1 : object0;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return object0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null), null, 1, null);
    }

    @Override  // androidx.privacysandbox.ads.adservices.java.measurement.b
    public l1 registerSourceAsync(Uri uri0, InputEvent inputEvent0) {
        A.checkNotNullParameter(uri0, "attributionSource");
        return CoroutineAdapterKt.asListenableFuture$default(j.async$default(W.CoroutineScope(j0.getDefault()), null, null, new p(uri0, inputEvent0, null) {
            final Uri $attributionSource;
            final InputEvent $inputEvent;
            int label;

            {
                MeasurementManagerFutures.Api33Ext5JavaImpl.this = measurementManagerFutures$Api33Ext5JavaImpl0;
                this.$attributionSource = uri0;
                this.$inputEvent = inputEvent0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures.Api33Ext5JavaImpl.registerSourceAsync.1(MeasurementManagerFutures.Api33Ext5JavaImpl.this, this.$attributionSource, this.$inputEvent, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures.Api33Ext5JavaImpl.registerSourceAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return MeasurementManagerFutures.Api33Ext5JavaImpl.this.a.registerSource(this.$attributionSource, this.$inputEvent, this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null), null, 1, null);
    }

    @Override  // androidx.privacysandbox.ads.adservices.java.measurement.b
    public l1 registerTriggerAsync(Uri uri0) {
        A.checkNotNullParameter(uri0, "trigger");
        return CoroutineAdapterKt.asListenableFuture$default(j.async$default(W.CoroutineScope(j0.getDefault()), null, null, new p(uri0, null) {
            final Uri $trigger;
            int label;

            {
                MeasurementManagerFutures.Api33Ext5JavaImpl.this = measurementManagerFutures$Api33Ext5JavaImpl0;
                this.$trigger = uri0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures.Api33Ext5JavaImpl.registerTriggerAsync.1(MeasurementManagerFutures.Api33Ext5JavaImpl.this, this.$trigger, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures.Api33Ext5JavaImpl.registerTriggerAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return MeasurementManagerFutures.Api33Ext5JavaImpl.this.a.registerTrigger(this.$trigger, this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null), null, 1, null);
    }

    @Override  // androidx.privacysandbox.ads.adservices.java.measurement.b
    public l1 registerWebSourceAsync(h h0) {
        A.checkNotNullParameter(h0, "request");
        return CoroutineAdapterKt.asListenableFuture$default(j.async$default(W.CoroutineScope(j0.getDefault()), null, null, new p(h0, null) {
            final h $request;
            int label;

            {
                MeasurementManagerFutures.Api33Ext5JavaImpl.this = measurementManagerFutures$Api33Ext5JavaImpl0;
                this.$request = h0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures.Api33Ext5JavaImpl.registerWebSourceAsync.1(MeasurementManagerFutures.Api33Ext5JavaImpl.this, this.$request, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures.Api33Ext5JavaImpl.registerWebSourceAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return MeasurementManagerFutures.Api33Ext5JavaImpl.this.a.registerWebSource(this.$request, this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null), null, 1, null);
    }

    @Override  // androidx.privacysandbox.ads.adservices.java.measurement.b
    public l1 registerWebTriggerAsync(x1.j j0) {
        A.checkNotNullParameter(j0, "request");
        return CoroutineAdapterKt.asListenableFuture$default(j.async$default(W.CoroutineScope(j0.getDefault()), null, null, new p(j0, null) {
            final x1.j $request;
            int label;

            {
                MeasurementManagerFutures.Api33Ext5JavaImpl.this = measurementManagerFutures$Api33Ext5JavaImpl0;
                this.$request = j0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures.Api33Ext5JavaImpl.registerWebTriggerAsync.1(MeasurementManagerFutures.Api33Ext5JavaImpl.this, this.$request, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures.Api33Ext5JavaImpl.registerWebTriggerAsync.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return MeasurementManagerFutures.Api33Ext5JavaImpl.this.a.registerWebTrigger(this.$request, this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null), null, 1, null);
    }
}

