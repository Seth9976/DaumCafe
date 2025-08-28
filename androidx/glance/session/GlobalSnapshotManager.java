package androidx.glance.session;

import U7.p;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.g;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.channels.t;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;

public final class GlobalSnapshotManager {
    public static final int $stable;
    public static final GlobalSnapshotManager INSTANCE;
    public static final AtomicBoolean a;
    public static final AtomicBoolean b;

    static {
        GlobalSnapshotManager.INSTANCE = new GlobalSnapshotManager();  // 初始化器: Ljava/lang/Object;-><init>()V
        GlobalSnapshotManager.a = new AtomicBoolean(false);
        GlobalSnapshotManager.b = new AtomicBoolean(false);
        GlobalSnapshotManager.$stable = 8;
    }

    public final void ensureStarted() {
        if(GlobalSnapshotManager.a.compareAndSet(false, true)) {
            k k0 = n.Channel$default(1, null, null, 6, null);
            l.launch$default(W.CoroutineScope(j0.getDefault()), null, null, new p(null) {
                final k $channel;
                Object L$0;
                Object L$1;
                int label;

                {
                    this.$channel = k0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.glance.session.GlobalSnapshotManager.ensureStarted.1(this.$channel, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.glance.session.GlobalSnapshotManager.ensureStarted.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    m m0;
                    A a0;
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            a0 = this.$channel;
                            try {
                                m0 = a0.iterator();
                                goto label_15;
                            }
                            catch(Throwable throwable0) {
                                break;
                            }
                        }
                        case 1: {
                            m m1 = (m)this.L$1;
                            a0 = (A)this.L$0;
                            try {
                                r.throwOnFailure(object0);
                                while(true) {
                                    if(!((Boolean)object0).booleanValue()) {
                                        goto label_25;
                                    }
                                    m0 = (g)m1;
                                    L l0 = (L)((g)m0).next();
                                    GlobalSnapshotManager.b.set(false);
                                    androidx.compose.runtime.snapshots.l.Companion.sendApplyNotifications();
                                label_15:
                                    this.L$0 = a0;
                                    this.L$1 = m0;
                                    this.label = 1;
                                    m1 = (g)m0;
                                    object0 = ((g)m1).hasNext(this);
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
                    t.cancelConsumed(a0, throwable0);
                    throw throwable0;
                label_25:
                    t.cancelConsumed(a0, null);
                    return L.INSTANCE;
                }
            }, 3, null);
            androidx.glance.session.GlobalSnapshotManager.ensureStarted.2 globalSnapshotManager$ensureStarted$20 = new U7.l() {
                final k $channel;

                {
                    this.$channel = k0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(object0);
                    return L.INSTANCE;
                }

                public final void invoke(Object object0) {
                    if(GlobalSnapshotManager.b.compareAndSet(false, true)) {
                        this.$channel.trySend-JP2dKIU(L.INSTANCE);
                    }
                }
            };
            androidx.compose.runtime.snapshots.l.Companion.registerGlobalWriteObserver(globalSnapshotManager$ensureStarted$20);
        }
    }
}

