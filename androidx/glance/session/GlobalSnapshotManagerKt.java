package androidx.glance.session;

import U7.l;
import androidx.compose.runtime.snapshots.f;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.g;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.channels.t;

public abstract class GlobalSnapshotManagerKt {
    public static final Object globalSnapshotMonitor(d d0) {
        AtomicBoolean atomicBoolean1;
        m m0;
        f f0;
        A a0;
        androidx.glance.session.GlobalSnapshotManagerKt.globalSnapshotMonitor.1 globalSnapshotManagerKt$globalSnapshotMonitor$10;
        if(d0 instanceof androidx.glance.session.GlobalSnapshotManagerKt.globalSnapshotMonitor.1) {
            globalSnapshotManagerKt$globalSnapshotMonitor$10 = (androidx.glance.session.GlobalSnapshotManagerKt.globalSnapshotMonitor.1)d0;
            int v = globalSnapshotManagerKt$globalSnapshotMonitor$10.label;
            if((v & 0x80000000) == 0) {
                globalSnapshotManagerKt$globalSnapshotMonitor$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return GlobalSnapshotManagerKt.globalSnapshotMonitor(this);
                    }
                };
            }
            else {
                globalSnapshotManagerKt$globalSnapshotMonitor$10.label = v ^ 0x80000000;
            }
        }
        else {
            globalSnapshotManagerKt$globalSnapshotMonitor$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return GlobalSnapshotManagerKt.globalSnapshotMonitor(this);
                }
            };
        }
        Object object0 = globalSnapshotManagerKt$globalSnapshotMonitor$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(globalSnapshotManagerKt$globalSnapshotMonitor$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                a0 = n.Channel$default(1, null, null, 6, null);
                AtomicBoolean atomicBoolean0 = new AtomicBoolean(false);
                androidx.glance.session.GlobalSnapshotManagerKt.globalSnapshotMonitor.observerHandle.1 globalSnapshotManagerKt$globalSnapshotMonitor$observerHandle$10 = new l(atomicBoolean0, ((k)a0)) {
                    final k $channel;
                    final AtomicBoolean $sent;

                    {
                        this.$sent = atomicBoolean0;
                        this.$channel = k0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(object0);
                        return L.INSTANCE;
                    }

                    public final void invoke(Object object0) {
                        if(this.$sent.compareAndSet(false, true)) {
                            this.$channel.trySend-JP2dKIU(L.INSTANCE);
                        }
                    }
                };
                f0 = androidx.compose.runtime.snapshots.l.Companion.registerGlobalWriteObserver(globalSnapshotManagerKt$globalSnapshotMonitor$observerHandle$10);
                try {
                    m0 = a0.iterator();
                    atomicBoolean1 = atomicBoolean0;
                    goto label_31;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                m m1 = (m)globalSnapshotManagerKt$globalSnapshotMonitor$10.L$3;
                a0 = (A)globalSnapshotManagerKt$globalSnapshotMonitor$10.L$2;
                f0 = (f)globalSnapshotManagerKt$globalSnapshotMonitor$10.L$1;
                atomicBoolean1 = (AtomicBoolean)globalSnapshotManagerKt$globalSnapshotMonitor$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    while(true) {
                        if(!((Boolean)object0).booleanValue()) {
                            goto label_43;
                        }
                        m0 = (g)m1;
                        L l0 = (L)((g)m0).next();
                        atomicBoolean1.set(false);
                        androidx.compose.runtime.snapshots.l.Companion.sendApplyNotifications();
                    label_31:
                        globalSnapshotManagerKt$globalSnapshotMonitor$10.L$0 = atomicBoolean1;
                        globalSnapshotManagerKt$globalSnapshotMonitor$10.L$1 = f0;
                        globalSnapshotManagerKt$globalSnapshotMonitor$10.L$2 = a0;
                        globalSnapshotManagerKt$globalSnapshotMonitor$10.L$3 = m0;
                        globalSnapshotManagerKt$globalSnapshotMonitor$10.label = 1;
                        m1 = (g)m0;
                        object0 = ((g)m1).hasNext(globalSnapshotManagerKt$globalSnapshotMonitor$10);
                        if(object0 != object1) {
                            continue;
                        }
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            t.cancelConsumed(a0, throwable0);
            throw throwable0;
        label_43:
            t.cancelConsumed(a0, null);
        }
        catch(Throwable throwable1) {
            f0.dispose();
            throw throwable1;
        }
        f0.dispose();
        return L.INSTANCE;
    }
}

