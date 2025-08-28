package androidx.room.util;

import B1.b;
import C1.d;
import U7.l;
import U7.p;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.Transactor.SQLiteTransactionType;
import androidx.room.Z;
import androidx.room.coroutines.RunBlockingUninterruptible_androidKt;
import androidx.room.driver.a;
import androidx.room.r0;
import androidx.room.t0;
import androidx.room.u0;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.L;
import kotlin.coroutines.g;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;

public abstract class DBUtil__DBUtil_androidKt {
    @f
    public static final CancellationSignal createCancellationSignal() {
        return new CancellationSignal();
    }

    @f
    public static final void dropFtsSyncTriggers(d d0) {
        A.checkNotNullParameter(d0, "db");
        c.dropFtsSyncTriggers(new a(d0));
    }

    public static final void foreignKeyCheck(d d0, String s) {
        A.checkNotNullParameter(d0, "db");
        A.checkNotNullParameter(s, "tableName");
        c.foreignKeyCheck(new a(d0), s);
    }

    public static final Object getCoroutineContext(RoomDatabase roomDatabase0, boolean z, kotlin.coroutines.d d0) {
        if(roomDatabase0.inCompatibilityMode$room_runtime_release()) {
            r0 r00 = (r0)d0.getContext().get(r0.Key);
            if(r00 != null) {
                g g0 = r00.getTransactionDispatcher$room_runtime_release();
                if(g0 != null) {
                    Object object0 = roomDatabase0.getQueryContext().plus(g0);
                    if(object0 != null) {
                        return object0;
                    }
                }
            }
            return z ? roomDatabase0.getTransactionContext$room_runtime_release() : roomDatabase0.getQueryContext();
        }
        return roomDatabase0.getCoroutineScope().getCoroutineContext();
    }

    public static final Object performBlocking(RoomDatabase roomDatabase0, boolean z, boolean z1, l l0) {
        A.checkNotNullParameter(roomDatabase0, "db");
        A.checkNotNullParameter(l0, "block");
        roomDatabase0.assertNotMainThread();
        roomDatabase0.assertNotSuspendingTransaction();
        return RunBlockingUninterruptible_androidKt.runBlockingUninterruptible(new p(roomDatabase0, z1, z, l0, null) {
            final l $block;
            final RoomDatabase $db;
            final boolean $inTransaction;
            final boolean $isReadOnly;
            int label;

            {
                this.$db = roomDatabase0;
                this.$inTransaction = z;
                this.$isReadOnly = z1;
                this.$block = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.util.DBUtil__DBUtil_androidKt.performBlocking.1(this.$db, this.$inTransaction, this.$isReadOnly, this.$block, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.util.DBUtil__DBUtil_androidKt.performBlocking.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.room.util.DBUtil__DBUtil_androidKt.performBlocking.1.invokeSuspend..inlined.internalPerform.1 dBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$10 = new p(this.$isReadOnly, this.$db, null, this.$block) {
                            final l $block$inlined;
                            final boolean $inTransaction;
                            final boolean $isReadOnly;
                            final RoomDatabase $this_internalPerform;
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$inTransaction = z;
                                this.$isReadOnly = z1;
                                this.$this_internalPerform = roomDatabase0;
                                this.$block$inlined = l0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new androidx.room.util.DBUtil__DBUtil_androidKt.performBlocking.1.invokeSuspend..inlined.internalPerform.1(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, d0, this.$block$inlined);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(u0 u00, kotlin.coroutines.d d0) {
                                return ((androidx.room.util.DBUtil__DBUtil_androidKt.performBlocking.1.invokeSuspend..inlined.internalPerform.1)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((u0)object0), ((kotlin.coroutines.d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object2;
                                u0 u00;
                                Transactor.SQLiteTransactionType transactor$SQLiteTransactionType1;
                                Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0;
                                u0 u02;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        u0 u03 = (u0)this.L$0;
                                        if(this.$inTransaction) {
                                            transactor$SQLiteTransactionType1 = this.$isReadOnly ? Transactor.SQLiteTransactionType.DEFERRED : Transactor.SQLiteTransactionType.IMMEDIATE;
                                            if(this.$isReadOnly) {
                                                u00 = u03;
                                            }
                                            else {
                                                this.L$0 = u03;
                                                this.L$1 = transactor$SQLiteTransactionType1;
                                                this.label = 1;
                                                Object object3 = u03.inTransaction(this);
                                                if(object3 == object1) {
                                                    return object1;
                                                }
                                                u02 = u03;
                                                object0 = object3;
                                                transactor$SQLiteTransactionType0 = transactor$SQLiteTransactionType1;
                                            label_33:
                                                if(!((Boolean)object0).booleanValue()) {
                                                    InvalidationTracker invalidationTracker0 = this.$this_internalPerform.getInvalidationTracker();
                                                    this.L$0 = u02;
                                                    this.L$1 = transactor$SQLiteTransactionType0;
                                                    this.label = 2;
                                                    if(invalidationTracker0.sync$room_runtime_release(this) == object1) {
                                                        return object1;
                                                    }
                                                }
                                                transactor$SQLiteTransactionType1 = transactor$SQLiteTransactionType0;
                                                u00 = u02;
                                            }
                                        label_47:
                                            androidx.room.util.DBUtil__DBUtil_androidKt.performBlocking.1.invokeSuspend..inlined.internalPerform.1.1 dBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1$10 = new p(this.$block$inlined) {
                                                final l $block$inlined;
                                                private Object L$0;
                                                int label;

                                                {
                                                    this.$block$inlined = l0;
                                                    super(2, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                    kotlin.coroutines.d d1 = new androidx.room.util.DBUtil__DBUtil_androidKt.performBlocking.1.invokeSuspend..inlined.internalPerform.1.1(d0, this.$block$inlined);
                                                    d1.L$0 = object0;
                                                    return d1;
                                                }

                                                public final Object invoke(t0 t00, kotlin.coroutines.d d0) {
                                                    return ((androidx.room.util.DBUtil__DBUtil_androidKt.performBlocking.1.invokeSuspend..inlined.internalPerform.1.1)this.create(t00, d0)).invokeSuspend(L.INSTANCE);
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    return this.invoke(((t0)object0), ((kotlin.coroutines.d)object1));
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    if(this.label != 0) {
                                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                    }
                                                    r.throwOnFailure(object0);
                                                    t0 t00 = (t0)this.L$0;
                                                    A.checkNotNull(t00, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                                                    b b0 = ((androidx.room.coroutines.p)t00).getRawConnection();
                                                    return this.$block$inlined.invoke(b0);
                                                }
                                            };
                                            this.L$0 = u00;
                                            this.L$1 = null;
                                            this.label = 3;
                                            object0 = u00.withTransaction(transactor$SQLiteTransactionType1, dBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1$10, this);
                                            if(object0 == object1) {
                                                return object1;
                                            }
                                        label_54:
                                            if(!this.$isReadOnly) {
                                                this.L$0 = object0;
                                                this.label = 4;
                                                Object object4 = u00.inTransaction(this);
                                                if(object4 == object1) {
                                                    return object1;
                                                }
                                                object2 = object0;
                                                object0 = object4;
                                            label_62:
                                                if(!((Boolean)object0).booleanValue()) {
                                                    this.$this_internalPerform.getInvalidationTracker().refreshAsync();
                                                }
                                                return object2;
                                            }
                                            return object0;
                                        }
                                        A.checkNotNull(u03, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                                        b b0 = ((androidx.room.coroutines.p)u03).getRawConnection();
                                        return this.$block$inlined.invoke(b0);
                                    }
                                    case 1: {
                                        transactor$SQLiteTransactionType0 = (Transactor.SQLiteTransactionType)this.L$1;
                                        u02 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                        goto label_33;
                                    }
                                    case 2: {
                                        transactor$SQLiteTransactionType0 = (Transactor.SQLiteTransactionType)this.L$1;
                                        u0 u01 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                        transactor$SQLiteTransactionType1 = transactor$SQLiteTransactionType0;
                                        u00 = u01;
                                        goto label_47;
                                    }
                                    case 3: {
                                        u00 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                        goto label_54;
                                    }
                                    case 4: {
                                        object2 = this.L$0;
                                        r.throwOnFailure(object0);
                                        goto label_62;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        this.label = 1;
                        object0 = this.$db.useConnection$room_runtime_release(this.$isReadOnly, dBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$10, this);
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
        });
    }

    // 去混淆评级： 低(20)
    public static final Object performInTransactionSuspending(RoomDatabase roomDatabase0, l l0, kotlin.coroutines.d d0) {
        return roomDatabase0.inCompatibilityMode$room_runtime_release() ? Z.withTransactionContext(roomDatabase0, new l(roomDatabase0, l0, null) {
            final l $block;
            final RoomDatabase $db;
            int label;

            {
                this.$db = roomDatabase0;
                this.$block = l0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.2(this.$db, this.$block, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.2.invokeSuspend..inlined.internalPerform.1 dBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$10 = new p(false, this.$db, null, this.$block) {
                            final l $block$inlined;
                            final boolean $inTransaction;
                            final boolean $isReadOnly;
                            final RoomDatabase $this_internalPerform;
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$inTransaction = z;
                                this.$isReadOnly = z1;
                                this.$this_internalPerform = roomDatabase0;
                                this.$block$inlined = l0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.2.invokeSuspend..inlined.internalPerform.1(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, d0, this.$block$inlined);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(u0 u00, kotlin.coroutines.d d0) {
                                return ((androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.2.invokeSuspend..inlined.internalPerform.1)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((u0)object0), ((kotlin.coroutines.d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object2;
                                u0 u00;
                                u0 u01;
                                Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        u0 u02 = (u0)this.L$0;
                                        if(this.$inTransaction) {
                                            Transactor.SQLiteTransactionType transactor$SQLiteTransactionType1 = this.$isReadOnly ? Transactor.SQLiteTransactionType.DEFERRED : Transactor.SQLiteTransactionType.IMMEDIATE;
                                            if(this.$isReadOnly) {
                                                u00 = u02;
                                            }
                                            else {
                                                this.L$0 = u02;
                                                this.L$1 = transactor$SQLiteTransactionType1;
                                                this.label = 1;
                                                Object object3 = u02.inTransaction(this);
                                                if(object3 == object1) {
                                                    return object1;
                                                }
                                                u01 = u02;
                                                object0 = object3;
                                                transactor$SQLiteTransactionType0 = transactor$SQLiteTransactionType1;
                                            label_33:
                                                if(!((Boolean)object0).booleanValue()) {
                                                    InvalidationTracker invalidationTracker0 = this.$this_internalPerform.getInvalidationTracker();
                                                    this.L$0 = u01;
                                                    this.L$1 = transactor$SQLiteTransactionType0;
                                                    this.label = 2;
                                                    if(invalidationTracker0.sync$room_runtime_release(this) == object1) {
                                                        return object1;
                                                    }
                                                }
                                            label_40:
                                                transactor$SQLiteTransactionType1 = transactor$SQLiteTransactionType0;
                                                u00 = u01;
                                            }
                                            androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.2.invokeSuspend..inlined.internalPerform.1.1 dBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1$10 = new p(this.$block$inlined) {
                                                final l $block$inlined;
                                                private Object L$0;
                                                int label;

                                                {
                                                    this.$block$inlined = l0;
                                                    super(2, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                    kotlin.coroutines.d d1 = new androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.2.invokeSuspend..inlined.internalPerform.1.1(d0, this.$block$inlined);
                                                    d1.L$0 = object0;
                                                    return d1;
                                                }

                                                public final Object invoke(t0 t00, kotlin.coroutines.d d0) {
                                                    return ((androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.2.invokeSuspend..inlined.internalPerform.1.1)this.create(t00, d0)).invokeSuspend(L.INSTANCE);
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    return this.invoke(((t0)object0), ((kotlin.coroutines.d)object1));
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                    switch(this.label) {
                                                        case 0: {
                                                            r.throwOnFailure(object0);
                                                            t0 t00 = (t0)this.L$0;
                                                            this.label = 1;
                                                            object0 = this.$block$inlined.invoke(this);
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
                                            };
                                            this.L$0 = u00;
                                            this.L$1 = null;
                                            this.label = 3;
                                            object0 = u00.withTransaction(transactor$SQLiteTransactionType1, dBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1$10, this);
                                            if(object0 == object1) {
                                                return object1;
                                            }
                                        label_51:
                                            if(!this.$isReadOnly) {
                                                this.L$0 = object0;
                                                this.label = 4;
                                                Object object4 = u00.inTransaction(this);
                                                if(object4 == object1) {
                                                    return object1;
                                                }
                                                object2 = object0;
                                                object0 = object4;
                                            label_59:
                                                if(!((Boolean)object0).booleanValue()) {
                                                    this.$this_internalPerform.getInvalidationTracker().refreshAsync();
                                                }
                                                return object2;
                                            }
                                            return object0;
                                        }
                                        this.label = 5;
                                        object0 = this.$block$inlined.invoke(this);
                                        return object0 == object1 ? object1 : object0;
                                    }
                                    case 1: {
                                        transactor$SQLiteTransactionType0 = (Transactor.SQLiteTransactionType)this.L$1;
                                        u01 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                        goto label_33;
                                    }
                                    case 2: {
                                        transactor$SQLiteTransactionType0 = (Transactor.SQLiteTransactionType)this.L$1;
                                        u01 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                        goto label_40;
                                    }
                                    case 3: {
                                        u00 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                        goto label_51;
                                    }
                                    case 4: {
                                        object2 = this.L$0;
                                        r.throwOnFailure(object0);
                                        goto label_59;
                                    }
                                    case 5: {
                                        r.throwOnFailure(object0);
                                        return object0;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        this.label = 1;
                        object0 = this.$db.useConnection$room_runtime_release(false, dBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$10, this);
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
        }, d0) : j.withContext(roomDatabase0.getCoroutineScope().getCoroutineContext(), new p(roomDatabase0, l0, null) {
            final l $block;
            final RoomDatabase $db;
            int label;

            {
                this.$db = roomDatabase0;
                this.$block = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.3(this.$db, this.$block, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.3.invokeSuspend..inlined.internalPerform.1 dBUtil__DBUtil_androidKt$performInTransactionSuspending$3$invokeSuspend$$inlined$internalPerform$10 = new p(false, this.$db, null, this.$block) {
                            final l $block$inlined;
                            final boolean $inTransaction;
                            final boolean $isReadOnly;
                            final RoomDatabase $this_internalPerform;
                            Object L$0;
                            Object L$1;
                            int label;

                            {
                                this.$inTransaction = z;
                                this.$isReadOnly = z1;
                                this.$this_internalPerform = roomDatabase0;
                                this.$block$inlined = l0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.3.invokeSuspend..inlined.internalPerform.1(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, d0, this.$block$inlined);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(u0 u00, kotlin.coroutines.d d0) {
                                return ((androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.3.invokeSuspend..inlined.internalPerform.1)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((u0)object0), ((kotlin.coroutines.d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object2;
                                u0 u00;
                                u0 u01;
                                Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        u0 u02 = (u0)this.L$0;
                                        if(this.$inTransaction) {
                                            Transactor.SQLiteTransactionType transactor$SQLiteTransactionType1 = this.$isReadOnly ? Transactor.SQLiteTransactionType.DEFERRED : Transactor.SQLiteTransactionType.IMMEDIATE;
                                            if(this.$isReadOnly) {
                                                u00 = u02;
                                            }
                                            else {
                                                this.L$0 = u02;
                                                this.L$1 = transactor$SQLiteTransactionType1;
                                                this.label = 1;
                                                Object object3 = u02.inTransaction(this);
                                                if(object3 == object1) {
                                                    return object1;
                                                }
                                                u01 = u02;
                                                object0 = object3;
                                                transactor$SQLiteTransactionType0 = transactor$SQLiteTransactionType1;
                                            label_33:
                                                if(!((Boolean)object0).booleanValue()) {
                                                    InvalidationTracker invalidationTracker0 = this.$this_internalPerform.getInvalidationTracker();
                                                    this.L$0 = u01;
                                                    this.L$1 = transactor$SQLiteTransactionType0;
                                                    this.label = 2;
                                                    if(invalidationTracker0.sync$room_runtime_release(this) == object1) {
                                                        return object1;
                                                    }
                                                }
                                            label_40:
                                                transactor$SQLiteTransactionType1 = transactor$SQLiteTransactionType0;
                                                u00 = u01;
                                            }
                                            androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.3.invokeSuspend..inlined.internalPerform.1.1 dBUtil__DBUtil_androidKt$performInTransactionSuspending$3$invokeSuspend$$inlined$internalPerform$1$10 = new p(this.$block$inlined) {
                                                final l $block$inlined;
                                                private Object L$0;
                                                int label;

                                                {
                                                    this.$block$inlined = l0;
                                                    super(2, d0);
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                    kotlin.coroutines.d d1 = new androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.3.invokeSuspend..inlined.internalPerform.1.1(d0, this.$block$inlined);
                                                    d1.L$0 = object0;
                                                    return d1;
                                                }

                                                public final Object invoke(t0 t00, kotlin.coroutines.d d0) {
                                                    return ((androidx.room.util.DBUtil__DBUtil_androidKt.performInTransactionSuspending.3.invokeSuspend..inlined.internalPerform.1.1)this.create(t00, d0)).invokeSuspend(L.INSTANCE);
                                                }

                                                @Override  // U7.p
                                                public Object invoke(Object object0, Object object1) {
                                                    return this.invoke(((t0)object0), ((kotlin.coroutines.d)object1));
                                                }

                                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                public final Object invokeSuspend(Object object0) {
                                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                                    switch(this.label) {
                                                        case 0: {
                                                            r.throwOnFailure(object0);
                                                            t0 t00 = (t0)this.L$0;
                                                            this.label = 1;
                                                            object0 = this.$block$inlined.invoke(this);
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
                                            };
                                            this.L$0 = u00;
                                            this.L$1 = null;
                                            this.label = 3;
                                            object0 = u00.withTransaction(transactor$SQLiteTransactionType1, dBUtil__DBUtil_androidKt$performInTransactionSuspending$3$invokeSuspend$$inlined$internalPerform$1$10, this);
                                            if(object0 == object1) {
                                                return object1;
                                            }
                                        label_51:
                                            if(!this.$isReadOnly) {
                                                this.L$0 = object0;
                                                this.label = 4;
                                                Object object4 = u00.inTransaction(this);
                                                if(object4 == object1) {
                                                    return object1;
                                                }
                                                object2 = object0;
                                                object0 = object4;
                                            label_59:
                                                if(!((Boolean)object0).booleanValue()) {
                                                    this.$this_internalPerform.getInvalidationTracker().refreshAsync();
                                                }
                                                return object2;
                                            }
                                            return object0;
                                        }
                                        this.label = 5;
                                        object0 = this.$block$inlined.invoke(this);
                                        return object0 == object1 ? object1 : object0;
                                    }
                                    case 1: {
                                        transactor$SQLiteTransactionType0 = (Transactor.SQLiteTransactionType)this.L$1;
                                        u01 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                        goto label_33;
                                    }
                                    case 2: {
                                        transactor$SQLiteTransactionType0 = (Transactor.SQLiteTransactionType)this.L$1;
                                        u01 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                        goto label_40;
                                    }
                                    case 3: {
                                        u00 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                        goto label_51;
                                    }
                                    case 4: {
                                        object2 = this.L$0;
                                        r.throwOnFailure(object0);
                                        goto label_59;
                                    }
                                    case 5: {
                                        r.throwOnFailure(object0);
                                        return object0;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        this.label = 1;
                        object0 = this.$db.useConnection$room_runtime_release(false, dBUtil__DBUtil_androidKt$performInTransactionSuspending$3$invokeSuspend$$inlined$internalPerform$10, this);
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
        }, d0);
    }

    public static final Object performSuspending(RoomDatabase roomDatabase0, boolean z, boolean z1, l l0, kotlin.coroutines.d d0) {
        boolean z3;
        RoomDatabase roomDatabase1;
        boolean z2;
        l l1;
        androidx.room.util.DBUtil__DBUtil_androidKt.performSuspending.1 dBUtil__DBUtil_androidKt$performSuspending$10;
        if(d0 instanceof androidx.room.util.DBUtil__DBUtil_androidKt.performSuspending.1) {
            dBUtil__DBUtil_androidKt$performSuspending$10 = (androidx.room.util.DBUtil__DBUtil_androidKt.performSuspending.1)d0;
            int v = dBUtil__DBUtil_androidKt$performSuspending$10.label;
            if((v & 0x80000000) == 0) {
                dBUtil__DBUtil_androidKt$performSuspending$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    boolean Z$0;
                    boolean Z$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return c.performSuspending(null, false, false, null, this);
                    }
                };
            }
            else {
                dBUtil__DBUtil_androidKt$performSuspending$10.label = v ^ 0x80000000;
            }
        }
        else {
            dBUtil__DBUtil_androidKt$performSuspending$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                boolean Z$0;
                boolean Z$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return c.performSuspending(null, false, false, null, this);
                }
            };
        }
        Object object0 = dBUtil__DBUtil_androidKt$performSuspending$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(dBUtil__DBUtil_androidKt$performSuspending$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(roomDatabase0.inCompatibilityMode$room_runtime_release() && roomDatabase0.isOpenInternal() && roomDatabase0.inTransaction()) {
                    androidx.room.util.DBUtil__DBUtil_androidKt.performSuspending.lambda.1..inlined.internalPerform.1 dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$10 = new p(z1, z, roomDatabase0, null, l0) {
                        final l $block$inlined;
                        final boolean $inTransaction;
                        final boolean $isReadOnly;
                        final RoomDatabase $this_internalPerform;
                        Object L$0;
                        Object L$1;
                        int label;

                        {
                            this.$inTransaction = z;
                            this.$isReadOnly = z1;
                            this.$this_internalPerform = roomDatabase0;
                            this.$block$inlined = l0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new androidx.room.util.DBUtil__DBUtil_androidKt.performSuspending.lambda.1..inlined.internalPerform.1(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, d0, this.$block$inlined);
                            d1.L$0 = object0;
                            return d1;
                        }

                        public final Object invoke(u0 u00, kotlin.coroutines.d d0) {
                            return ((androidx.room.util.DBUtil__DBUtil_androidKt.performSuspending.lambda.1..inlined.internalPerform.1)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((u0)object0), ((kotlin.coroutines.d)object1));
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object2;
                            u0 u00;
                            Transactor.SQLiteTransactionType transactor$SQLiteTransactionType1;
                            Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0;
                            u0 u02;
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    u0 u03 = (u0)this.L$0;
                                    if(this.$inTransaction) {
                                        transactor$SQLiteTransactionType1 = this.$isReadOnly ? Transactor.SQLiteTransactionType.DEFERRED : Transactor.SQLiteTransactionType.IMMEDIATE;
                                        if(this.$isReadOnly) {
                                            u00 = u03;
                                        }
                                        else {
                                            this.L$0 = u03;
                                            this.L$1 = transactor$SQLiteTransactionType1;
                                            this.label = 1;
                                            Object object3 = u03.inTransaction(this);
                                            if(object3 == object1) {
                                                return object1;
                                            }
                                            u02 = u03;
                                            object0 = object3;
                                            transactor$SQLiteTransactionType0 = transactor$SQLiteTransactionType1;
                                        label_33:
                                            if(!((Boolean)object0).booleanValue()) {
                                                InvalidationTracker invalidationTracker0 = this.$this_internalPerform.getInvalidationTracker();
                                                this.L$0 = u02;
                                                this.L$1 = transactor$SQLiteTransactionType0;
                                                this.label = 2;
                                                if(invalidationTracker0.sync$room_runtime_release(this) == object1) {
                                                    return object1;
                                                }
                                            }
                                            transactor$SQLiteTransactionType1 = transactor$SQLiteTransactionType0;
                                            u00 = u02;
                                        }
                                    label_47:
                                        androidx.room.util.DBUtil__DBUtil_androidKt.performSuspending.lambda.1..inlined.internalPerform.1.1 dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1$10 = new p(this.$block$inlined) {
                                            final l $block$inlined;
                                            private Object L$0;
                                            int label;

                                            {
                                                this.$block$inlined = l0;
                                                super(2, d0);
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                                kotlin.coroutines.d d1 = new androidx.room.util.DBUtil__DBUtil_androidKt.performSuspending.lambda.1..inlined.internalPerform.1.1(d0, this.$block$inlined);
                                                d1.L$0 = object0;
                                                return d1;
                                            }

                                            public final Object invoke(t0 t00, kotlin.coroutines.d d0) {
                                                return ((androidx.room.util.DBUtil__DBUtil_androidKt.performSuspending.lambda.1..inlined.internalPerform.1.1)this.create(t00, d0)).invokeSuspend(L.INSTANCE);
                                            }

                                            @Override  // U7.p
                                            public Object invoke(Object object0, Object object1) {
                                                return this.invoke(((t0)object0), ((kotlin.coroutines.d)object1));
                                            }

                                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                            public final Object invokeSuspend(Object object0) {
                                                if(this.label != 0) {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                                r.throwOnFailure(object0);
                                                t0 t00 = (t0)this.L$0;
                                                A.checkNotNull(t00, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                                                b b0 = ((androidx.room.coroutines.p)t00).getRawConnection();
                                                return this.$block$inlined.invoke(b0);
                                            }
                                        };
                                        this.L$0 = u00;
                                        this.L$1 = null;
                                        this.label = 3;
                                        object0 = u00.withTransaction(transactor$SQLiteTransactionType1, dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1$10, this);
                                        if(object0 == object1) {
                                            return object1;
                                        }
                                    label_54:
                                        if(!this.$isReadOnly) {
                                            this.L$0 = object0;
                                            this.label = 4;
                                            Object object4 = u00.inTransaction(this);
                                            if(object4 == object1) {
                                                return object1;
                                            }
                                            object2 = object0;
                                            object0 = object4;
                                        label_62:
                                            if(!((Boolean)object0).booleanValue()) {
                                                this.$this_internalPerform.getInvalidationTracker().refreshAsync();
                                            }
                                            return object2;
                                        }
                                        return object0;
                                    }
                                    A.checkNotNull(u03, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                                    b b0 = ((androidx.room.coroutines.p)u03).getRawConnection();
                                    return this.$block$inlined.invoke(b0);
                                }
                                case 1: {
                                    transactor$SQLiteTransactionType0 = (Transactor.SQLiteTransactionType)this.L$1;
                                    u02 = (u0)this.L$0;
                                    r.throwOnFailure(object0);
                                    goto label_33;
                                }
                                case 2: {
                                    transactor$SQLiteTransactionType0 = (Transactor.SQLiteTransactionType)this.L$1;
                                    u0 u01 = (u0)this.L$0;
                                    r.throwOnFailure(object0);
                                    transactor$SQLiteTransactionType1 = transactor$SQLiteTransactionType0;
                                    u00 = u01;
                                    goto label_47;
                                }
                                case 3: {
                                    u00 = (u0)this.L$0;
                                    r.throwOnFailure(object0);
                                    goto label_54;
                                }
                                case 4: {
                                    object2 = this.L$0;
                                    r.throwOnFailure(object0);
                                    goto label_62;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    };
                    dBUtil__DBUtil_androidKt$performSuspending$10.label = 1;
                    object0 = roomDatabase0.useConnection$room_runtime_release(z, dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$10, dBUtil__DBUtil_androidKt$performSuspending$10);
                    return object0 == object1 ? object1 : object0;
                }
                dBUtil__DBUtil_androidKt$performSuspending$10.L$0 = roomDatabase0;
                dBUtil__DBUtil_androidKt$performSuspending$10.L$1 = l0;
                dBUtil__DBUtil_androidKt$performSuspending$10.Z$0 = z;
                dBUtil__DBUtil_androidKt$performSuspending$10.Z$1 = z1;
                dBUtil__DBUtil_androidKt$performSuspending$10.label = 2;
                Object object2 = c.getCoroutineContext(roomDatabase0, z1, dBUtil__DBUtil_androidKt$performSuspending$10);
                if(object2 == object1) {
                    return object1;
                }
                l1 = l0;
                z2 = z1;
                object0 = object2;
                roomDatabase1 = roomDatabase0;
                z3 = z;
                break;
            }
            case 2: {
                boolean z4 = dBUtil__DBUtil_androidKt$performSuspending$10.Z$1;
                boolean z5 = dBUtil__DBUtil_androidKt$performSuspending$10.Z$0;
                l l2 = (l)dBUtil__DBUtil_androidKt$performSuspending$10.L$1;
                RoomDatabase roomDatabase2 = (RoomDatabase)dBUtil__DBUtil_androidKt$performSuspending$10.L$0;
                r.throwOnFailure(object0);
                z2 = z4;
                z3 = z5;
                l1 = l2;
                roomDatabase1 = roomDatabase2;
                break;
            }
            case 1: 
            case 3: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        androidx.room.util.DBUtil__DBUtil_androidKt.performSuspending..inlined.compatCoroutineExecute.DBUtil__DBUtil_androidKt.1 dBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$10 = new p(null, roomDatabase1, z3, z2, l1) {
            final l $block$inlined;
            final RoomDatabase $db$inlined;
            final boolean $inTransaction$inlined;
            final boolean $isReadOnly$inlined;
            int label;

            {
                this.$db$inlined = roomDatabase0;
                this.$isReadOnly$inlined = z;
                this.$inTransaction$inlined = z1;
                this.$block$inlined = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new androidx.room.util.DBUtil__DBUtil_androidKt.performSuspending..inlined.compatCoroutineExecute.DBUtil__DBUtil_androidKt.1(d0, this.$db$inlined, this.$isReadOnly$inlined, this.$inTransaction$inlined, this.$block$inlined);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((androidx.room.util.DBUtil__DBUtil_androidKt.performSuspending..inlined.compatCoroutineExecute.DBUtil__DBUtil_androidKt.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.room.util.DBUtil__DBUtil_androidKt.performSuspending.lambda.1..inlined.internalPerform.1 dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$10 = new androidx.room.util.DBUtil__DBUtil_androidKt.performSuspending.lambda.1..inlined.internalPerform.1(this.$inTransaction$inlined, this.$isReadOnly$inlined, this.$db$inlined, null, this.$block$inlined);
                        this.label = 1;
                        object0 = this.$db$inlined.useConnection$room_runtime_release(this.$isReadOnly$inlined, dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$10, this);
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
        };
        dBUtil__DBUtil_androidKt$performSuspending$10.L$0 = null;
        dBUtil__DBUtil_androidKt$performSuspending$10.L$1 = null;
        dBUtil__DBUtil_androidKt$performSuspending$10.label = 3;
        object0 = j.withContext(((m)object0), dBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$10, dBUtil__DBUtil_androidKt$performSuspending$10);
        return object0 == object1 ? object1 : object0;
    }

    @f
    public static final Cursor query(RoomDatabase roomDatabase0, C1.m m0, boolean z) {
        A.checkNotNullParameter(roomDatabase0, "db");
        A.checkNotNullParameter(m0, "sqLiteQuery");
        return c.query(roomDatabase0, m0, z, null);
    }

    public static final Cursor query(RoomDatabase roomDatabase0, C1.m m0, boolean z, CancellationSignal cancellationSignal0) {
        A.checkNotNullParameter(roomDatabase0, "db");
        A.checkNotNullParameter(m0, "sqLiteQuery");
        Cursor cursor0 = roomDatabase0.query(m0, cancellationSignal0);
        if(z && cursor0 instanceof AbstractWindowedCursor) {
            int v = ((AbstractWindowedCursor)cursor0).getCount();
            return (((AbstractWindowedCursor)cursor0).hasWindow() ? ((AbstractWindowedCursor)cursor0).getWindow().getNumRows() : v) >= v ? cursor0 : androidx.room.util.b.copyAndClose(cursor0);
        }
        return cursor0;
    }

    public static final int readVersion(File file0) {
        int v;
        A.checkNotNullParameter(file0, "databaseFile");
        FileChannel fileChannel0 = new FileInputStream(file0).getChannel();
        try {
            ByteBuffer byteBuffer0 = ByteBuffer.allocate(4);
            fileChannel0.tryLock(60L, 4L, true);
            fileChannel0.position(60L);
            if(fileChannel0.read(byteBuffer0) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBuffer0.rewind();
            v = byteBuffer0.getInt();
        }
        catch(Throwable throwable0) {
            kotlin.io.c.closeFinally(fileChannel0, throwable0);
            throw throwable0;
        }
        kotlin.io.c.closeFinally(fileChannel0, null);
        return v;
    }

    public static final b toSQLiteConnection(d d0) {
        A.checkNotNullParameter(d0, "db");
        return new a(d0);
    }
}

