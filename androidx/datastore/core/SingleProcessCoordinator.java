package androidx.datastore.core;

import O7.a;
import U7.l;
import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public final class SingleProcessCoordinator implements u {
    public final b a;
    public final c b;
    public final h c;

    public SingleProcessCoordinator(String s) {
        A.checkNotNullParameter(s, "filePath");
        super();
        this.a = MutexKt.Mutex$default(false, 1, null);
        this.b = new c(0);
        this.c = j.flow(new p() {
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.datastore.core.SingleProcessCoordinator.updateNotifications.1(d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((androidx.datastore.core.SingleProcessCoordinator.updateNotifications.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
        });
    }

    @Override  // androidx.datastore.core.u
    public h getUpdateNotifications() {
        return this.c;
    }

    @Override  // androidx.datastore.core.u
    public Object getVersion(d d0) {
        return a.boxInt(this.b.get());
    }

    @Override  // androidx.datastore.core.u
    public Object incrementAndGetVersion(d d0) {
        return a.boxInt(this.b.incrementAndGet());
    }

    @Override  // androidx.datastore.core.u
    public Object lock(l l0, d d0) {
        b b2;
        Throwable throwable1;
        Object object2;
        b b0;
        androidx.datastore.core.SingleProcessCoordinator.lock.1 singleProcessCoordinator$lock$10;
        if(d0 instanceof androidx.datastore.core.SingleProcessCoordinator.lock.1) {
            singleProcessCoordinator$lock$10 = (androidx.datastore.core.SingleProcessCoordinator.lock.1)d0;
            int v = singleProcessCoordinator$lock$10.label;
            if((v & 0x80000000) == 0) {
                singleProcessCoordinator$lock$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        SingleProcessCoordinator.this = singleProcessCoordinator0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SingleProcessCoordinator.this.lock(null, this);
                    }
                };
            }
            else {
                singleProcessCoordinator$lock$10.label = v ^ 0x80000000;
            }
        }
        else {
            singleProcessCoordinator$lock$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    SingleProcessCoordinator.this = singleProcessCoordinator0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SingleProcessCoordinator.this.lock(null, this);
                }
            };
        }
        Object object0 = singleProcessCoordinator$lock$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(singleProcessCoordinator$lock$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                singleProcessCoordinator$lock$10.L$0 = l0;
                b0 = this.a;
                singleProcessCoordinator$lock$10.L$1 = b0;
                singleProcessCoordinator$lock$10.label = 1;
                if(b0.lock(null, singleProcessCoordinator$lock$10) == object1) {
                    return object1;
                }
                goto label_25;
            }
            case 1: {
                b b1 = (b)singleProcessCoordinator$lock$10.L$1;
                l l1 = (l)singleProcessCoordinator$lock$10.L$0;
                r.throwOnFailure(object0);
                b0 = b1;
                l0 = l1;
                try {
                label_25:
                    singleProcessCoordinator$lock$10.L$0 = b0;
                    singleProcessCoordinator$lock$10.L$1 = null;
                    singleProcessCoordinator$lock$10.label = 2;
                    object2 = l0.invoke(singleProcessCoordinator$lock$10);
                }
                catch(Throwable throwable0) {
                    throwable1 = throwable0;
                    b2 = b0;
                    b2.unlock(null);
                    throw throwable1;
                }
                if(object2 == object1) {
                    return object1;
                }
                object0 = object2;
                b2 = b0;
                break;
            }
            case 2: {
                b2 = (b)singleProcessCoordinator$lock$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable1) {
                }
                b2.unlock(null);
                throw throwable1;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        b2.unlock(null);
        return object0;
    }

    @Override  // androidx.datastore.core.u
    public Object tryLock(p p0, d d0) {
        boolean z1;
        Throwable throwable1;
        b b1;
        Object object2;
        androidx.datastore.core.SingleProcessCoordinator.tryLock.1 singleProcessCoordinator$tryLock$10;
        if(d0 instanceof androidx.datastore.core.SingleProcessCoordinator.tryLock.1) {
            singleProcessCoordinator$tryLock$10 = (androidx.datastore.core.SingleProcessCoordinator.tryLock.1)d0;
            int v = singleProcessCoordinator$tryLock$10.label;
            if((v & 0x80000000) == 0) {
                singleProcessCoordinator$tryLock$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    boolean Z$0;
                    int label;
                    Object result;

                    {
                        SingleProcessCoordinator.this = singleProcessCoordinator0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return SingleProcessCoordinator.this.tryLock(null, this);
                    }
                };
            }
            else {
                singleProcessCoordinator$tryLock$10.label = v ^ 0x80000000;
            }
        }
        else {
            singleProcessCoordinator$tryLock$10 = new ContinuationImpl(d0) {
                Object L$0;
                boolean Z$0;
                int label;
                Object result;

                {
                    SingleProcessCoordinator.this = singleProcessCoordinator0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return SingleProcessCoordinator.this.tryLock(null, this);
                }
            };
        }
        Object object0 = singleProcessCoordinator$tryLock$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(singleProcessCoordinator$tryLock$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                b b0 = this.a;
                boolean z = b0.tryLock(null);
                try {
                    singleProcessCoordinator$tryLock$10.L$0 = b0;
                    singleProcessCoordinator$tryLock$10.Z$0 = z;
                    singleProcessCoordinator$tryLock$10.label = 1;
                    object2 = p0.invoke(a.boxBoolean(z), singleProcessCoordinator$tryLock$10);
                }
                catch(Throwable throwable0) {
                    b1 = b0;
                    throwable1 = throwable0;
                    z1 = z;
                    goto label_37;
                }
                if(object2 == object1) {
                    return object1;
                }
                b1 = b0;
                object0 = object2;
                z1 = z;
                break;
            }
            case 1: {
                z1 = singleProcessCoordinator$tryLock$10.Z$0;
                b1 = (b)singleProcessCoordinator$tryLock$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable1) {
                }
            label_37:
                if(z1) {
                    b1.unlock(null);
                }
                throw throwable1;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(z1) {
            b1.unlock(null);
        }
        return object0;
    }
}

