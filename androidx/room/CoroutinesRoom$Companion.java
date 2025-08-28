package androidx.room;

import Ac.c;
import U7.p;
import android.os.CancellationSignal;
import androidx.room.coroutines.l;
import java.util.concurrent.Callable;
import kotlin.L;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.j;

public final class CoroutinesRoom.Companion {
    public CoroutinesRoom.Companion(s s0) {
        super();
    }

    @f
    public final h createFlow(RoomDatabase roomDatabase0, boolean z, String[] arr_s, Callable callable0) {
        A.checkNotNullParameter(roomDatabase0, "db");
        A.checkNotNullParameter(arr_s, "tableNames");
        A.checkNotNullParameter(callable0, "callable");
        return l.createFlow(roomDatabase0, z, arr_s, new c(callable0, 6));
    }

    @f
    public final Object execute(RoomDatabase roomDatabase0, boolean z, CancellationSignal cancellationSignal0, Callable callable0, d d0) {
        Object object2;
        Callable callable2;
        CancellationSignal cancellationSignal2;
        androidx.room.CoroutinesRoom.Companion.execute.3 coroutinesRoom$Companion$execute$30;
        RoomDatabase roomDatabase1 = roomDatabase0;
        if(d0 instanceof androidx.room.CoroutinesRoom.Companion.execute.3) {
            coroutinesRoom$Companion$execute$30 = (androidx.room.CoroutinesRoom.Companion.execute.3)d0;
            int v = coroutinesRoom$Companion$execute$30.label;
            if((v & 0x80000000) == 0) {
                coroutinesRoom$Companion$execute$30 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        CoroutinesRoom.Companion.this = coroutinesRoom$Companion0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CoroutinesRoom.Companion.this.execute(null, false, null, null, this);
                    }
                };
            }
            else {
                coroutinesRoom$Companion$execute$30.label = v ^ 0x80000000;
            }
        }
        else {
            coroutinesRoom$Companion$execute$30 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    CoroutinesRoom.Companion.this = coroutinesRoom$Companion0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CoroutinesRoom.Companion.this.execute(null, false, null, null, this);
                }
            };
        }
        Object object0 = coroutinesRoom$Companion$execute$30.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(coroutinesRoom$Companion$execute$30.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(roomDatabase0.isOpenInternal() && roomDatabase0.inTransaction()) {
                    return callable0.call();
                }
                coroutinesRoom$Companion$execute$30.L$0 = roomDatabase1;
                cancellationSignal2 = cancellationSignal0;
                coroutinesRoom$Companion$execute$30.L$1 = cancellationSignal2;
                callable2 = callable0;
                coroutinesRoom$Companion$execute$30.L$2 = callable2;
                coroutinesRoom$Companion$execute$30.label = 1;
                object2 = androidx.room.util.c.getCoroutineContext(roomDatabase1, z, coroutinesRoom$Companion$execute$30);
                if(object2 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                Callable callable3 = (Callable)coroutinesRoom$Companion$execute$30.L$2;
                CancellationSignal cancellationSignal3 = (CancellationSignal)coroutinesRoom$Companion$execute$30.L$1;
                RoomDatabase roomDatabase3 = (RoomDatabase)coroutinesRoom$Companion$execute$30.L$0;
                r.throwOnFailure(object0);
                callable2 = callable3;
                roomDatabase1 = roomDatabase3;
                object2 = object0;
                cancellationSignal2 = cancellationSignal3;
                break;
            }
            case 2: {
                m m0 = (m)coroutinesRoom$Companion$execute$30.L$3;
                Callable callable1 = (Callable)coroutinesRoom$Companion$execute$30.L$2;
                CancellationSignal cancellationSignal1 = (CancellationSignal)coroutinesRoom$Companion$execute$30.L$1;
                RoomDatabase roomDatabase2 = (RoomDatabase)coroutinesRoom$Companion$execute$30.L$0;
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        coroutinesRoom$Companion$execute$30.L$0 = roomDatabase1;
        coroutinesRoom$Companion$execute$30.L$1 = cancellationSignal2;
        coroutinesRoom$Companion$execute$30.L$2 = callable2;
        coroutinesRoom$Companion$execute$30.L$3 = (m)object2;
        coroutinesRoom$Companion$execute$30.label = 2;
        kotlinx.coroutines.s s0 = new kotlinx.coroutines.s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(coroutinesRoom$Companion$execute$30), 1);
        s0.initCancellability();
        s0.invokeOnCancellation(new androidx.room.h(cancellationSignal2, kotlinx.coroutines.l.launch$default(roomDatabase1.getCoroutineScope(), ((m)object2), null, new p(s0, null) {
            final Callable $callable;
            final kotlinx.coroutines.r $continuation;
            int label;

            {
                this.$callable = callable0;
                this.$continuation = r0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.room.CoroutinesRoom.Companion.execute.4.job.1(this.$callable, this.$continuation, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.room.CoroutinesRoom.Companion.execute.4.job.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                try {
                    Object object1 = Result.constructor-impl(this.$callable.call());
                    this.$continuation.resumeWith(object1);
                }
                catch(Throwable throwable0) {
                    Object object2 = Result.constructor-impl(r.createFailure(throwable0));
                    this.$continuation.resumeWith(object2);
                }
                return L.INSTANCE;
            }
        }, 2, null)));
        object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(coroutinesRoom$Companion$execute$30);
        }
        return object0 == object1 ? object1 : object0;
    }

    @f
    public final Object execute(RoomDatabase roomDatabase0, boolean z, Callable callable0, d d0) {
        androidx.room.CoroutinesRoom.Companion.execute.1 coroutinesRoom$Companion$execute$10;
        if(d0 instanceof androidx.room.CoroutinesRoom.Companion.execute.1) {
            coroutinesRoom$Companion$execute$10 = (androidx.room.CoroutinesRoom.Companion.execute.1)d0;
            int v = coroutinesRoom$Companion$execute$10.label;
            if((v & 0x80000000) == 0) {
                coroutinesRoom$Companion$execute$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        CoroutinesRoom.Companion.this = coroutinesRoom$Companion0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CoroutinesRoom.Companion.this.execute(null, false, null, this);
                    }
                };
            }
            else {
                coroutinesRoom$Companion$execute$10.label = v ^ 0x80000000;
            }
        }
        else {
            coroutinesRoom$Companion$execute$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    CoroutinesRoom.Companion.this = coroutinesRoom$Companion0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CoroutinesRoom.Companion.this.execute(null, false, null, this);
                }
            };
        }
        Object object0 = coroutinesRoom$Companion$execute$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(coroutinesRoom$Companion$execute$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(roomDatabase0.isOpenInternal() && roomDatabase0.inTransaction()) {
                    return callable0.call();
                }
                coroutinesRoom$Companion$execute$10.L$0 = callable0;
                coroutinesRoom$Companion$execute$10.label = 1;
                object0 = androidx.room.util.c.getCoroutineContext(roomDatabase0, z, coroutinesRoom$Companion$execute$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                callable0 = (Callable)coroutinesRoom$Companion$execute$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        androidx.room.CoroutinesRoom.Companion.execute.2 coroutinesRoom$Companion$execute$20 = new p(null) {
            final Callable $callable;
            int label;

            {
                this.$callable = callable0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.room.CoroutinesRoom.Companion.execute.2(this.$callable, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.room.CoroutinesRoom.Companion.execute.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return this.$callable.call();
            }
        };
        coroutinesRoom$Companion$execute$10.L$0 = null;
        coroutinesRoom$Companion$execute$10.label = 2;
        object0 = j.withContext(((m)object0), coroutinesRoom$Companion$execute$20, coroutinesRoom$Companion$execute$10);
        return object0 == object1 ? object1 : object0;
    }
}

