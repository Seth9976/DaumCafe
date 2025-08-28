package androidx.room;

import O7.f;
import U7.l;
import U7.p;
import java.util.Arrays;
import java.util.concurrent.RejectedExecutionException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.k;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.j;
import kotlinx.coroutines.q1;
import kotlinx.coroutines.r1;
import kotlinx.coroutines.s;

public abstract class RoomDatabaseKt__RoomDatabase_androidKt {
    public static final Object a(RoomDatabase roomDatabase0, m m0, p p0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        try {
            roomDatabase0.getTransactionExecutor().execute(new RoomDatabaseKt__RoomDatabase_androidKt.startTransactionCoroutine.2.1(m0, s0, roomDatabase0, p0));
        }
        catch(RejectedExecutionException rejectedExecutionException0) {
            s0.cancel(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", rejectedExecutionException0));
        }
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final m access$createTransactionContext(RoomDatabase roomDatabase0, g g0) {
        r0 r00 = new r0(g0);
        q1 q10 = r1.asContextElement(roomDatabase0.getSuspendingTransactionId(), System.identityHashCode(r00));
        return ((kotlin.coroutines.a)g0).plus(r00).plus(q10);
    }

    public static final Object access$startTransactionCoroutine$RoomDatabaseKt__RoomDatabase_androidKt(RoomDatabase roomDatabase0, m m0, p p0, d d0) {
        return RoomDatabaseKt__RoomDatabase_androidKt.a(roomDatabase0, m0, p0, d0);
    }

    @kotlin.f
    public static final h invalidationTrackerFlow(RoomDatabase roomDatabase0, String[] arr_s, boolean z) {
        A.checkNotNullParameter(roomDatabase0, "<this>");
        A.checkNotNullParameter(arr_s, "tables");
        return roomDatabase0.getInvalidationTracker().createFlow(((String[])Arrays.copyOf(arr_s, arr_s.length)), z);
    }

    public static h invalidationTrackerFlow$default(RoomDatabase roomDatabase0, String[] arr_s, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = true;
        }
        return Z.invalidationTrackerFlow(roomDatabase0, arr_s, z);
    }

    public static final Object withTransaction(RoomDatabase roomDatabase0, l l0, d d0) {
        return Z.withTransactionContext(roomDatabase0, new l(roomDatabase0, l0, null) {
            final l $block;
            final RoomDatabase $this_withTransaction;
            int label;

            {
                this.$this_withTransaction = roomDatabase0;
                this.$block = l0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new androidx.room.RoomDatabaseKt__RoomDatabase_androidKt.withTransaction.2(this.$this_withTransaction, this.$block, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((androidx.room.RoomDatabaseKt__RoomDatabase_androidKt.withTransaction.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.$this_withTransaction.beginTransaction();
                        try {
                            this.label = 1;
                            object0 = this.$block.invoke(this);
                            if(object0 == object1) {
                                return object1;
                            label_9:
                                r.throwOnFailure(object0);
                            }
                            this.$this_withTransaction.setTransactionSuccessful();
                            goto label_15;
                        }
                        catch(Throwable throwable0) {
                        }
                        break;
                    }
                    case 1: {
                        goto label_9;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.$this_withTransaction.endTransaction();
                throw throwable0;
            label_15:
                this.$this_withTransaction.endTransaction();
                return object0;
            }
        }, d0);
    }

    public static final Object withTransactionContext(RoomDatabase roomDatabase0, l l0, d d0) {
        g g0 = null;
        androidx.room.RoomDatabaseKt__RoomDatabase_androidKt.withTransactionContext.transactionBlock.1 roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$10 = new p(l0, null) {
            final l $block;
            private Object L$0;
            int label;

            {
                this.$block = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.room.RoomDatabaseKt__RoomDatabase_androidKt.withTransactionContext.transactionBlock.1(this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.room.RoomDatabaseKt__RoomDatabase_androidKt.withTransactionContext.transactionBlock.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Throwable throwable1;
                r0 r01;
                Object object2;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        k k0 = ((V)this.L$0).getCoroutineContext().get(r0.Key);
                        A.checkNotNull(k0);
                        r0 r00 = (r0)k0;
                        r00.acquire();
                        try {
                            this.L$0 = r00;
                            this.label = 1;
                            object2 = this.$block.invoke(this);
                        }
                        catch(Throwable throwable0) {
                            r01 = r00;
                            throwable1 = throwable0;
                            r01.release();
                            throw throwable1;
                        }
                        if(object2 == object1) {
                            return object1;
                        }
                        r01 = r00;
                        object0 = object2;
                        break;
                    }
                    case 1: {
                        r01 = (r0)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            break;
                        }
                        catch(Throwable throwable1) {
                        }
                        r01.release();
                        throw throwable1;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                r01.release();
                return object0;
            }
        };
        r0 r00 = (r0)d0.getContext().get(r0.Key);
        if(r00 != null) {
            g0 = r00.getTransactionDispatcher$room_runtime_release();
        }
        return g0 == null ? RoomDatabaseKt__RoomDatabase_androidKt.a(roomDatabase0, d0.getContext(), roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$10, d0) : j.withContext(g0, roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$10, d0);
    }
}

