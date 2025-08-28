package androidx.room;

import O7.d;
import U7.p;
import android.database.SQLException;
import java.util.Set;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.T0;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1", f = "InvalidationTracker.kt", i = {0}, l = {413, 420}, m = "invokeSuspend", n = {"connection"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/room/u0;", "connection", "", "", "<anonymous>", "(Landroidx/room/u0;)Ljava/util/Set;"}, k = 3, mv = {2, 0, 0})
final class TriggerBasedInvalidationTracker.notifyInvalidation.2.invalidatedTableIds.1 extends SuspendLambda implements p {
    Object L$0;
    int label;

    public TriggerBasedInvalidationTracker.notifyInvalidation.2.invalidatedTableIds.1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker0, kotlin.coroutines.d d0) {
        TriggerBasedInvalidationTracker.this = triggerBasedInvalidationTracker0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new TriggerBasedInvalidationTracker.notifyInvalidation.2.invalidatedTableIds.1(TriggerBasedInvalidationTracker.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(u0 u00, kotlin.coroutines.d d0) {
        return ((TriggerBasedInvalidationTracker.notifyInvalidation.2.invalidatedTableIds.1)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((u0)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        u0 u00;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                u00 = (u0)this.L$0;
                this.L$0 = u00;
                this.label = 1;
                object0 = u00.inTransaction(this);
                if(object0 == object1) {
                    return object1;
                }
                goto label_12;
            }
            case 1: {
                u00 = (u0)this.L$0;
                r.throwOnFailure(object0);
            label_12:
                if(((Boolean)object0).booleanValue()) {
                    return T0.emptySet();
                }
                try {
                    androidx.room.TriggerBasedInvalidationTracker.notifyInvalidation.2.invalidatedTableIds.1.1 triggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$10 = new p(null) {
                        private Object L$0;
                        int label;

                        {
                            TriggerBasedInvalidationTracker.this = triggerBasedInvalidationTracker0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new androidx.room.TriggerBasedInvalidationTracker.notifyInvalidation.2.invalidatedTableIds.1.1(TriggerBasedInvalidationTracker.this, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        public final Object invoke(t0 t00, kotlin.coroutines.d d0) {
                            return ((androidx.room.TriggerBasedInvalidationTracker.notifyInvalidation.2.invalidatedTableIds.1.1)this.create(t00, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((t0)object0), ((kotlin.coroutines.d)object1));
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    this.label = 1;
                                    object0 = TriggerBasedInvalidationTracker.access$checkInvalidatedTables(TriggerBasedInvalidationTracker.this, ((t0)this.L$0), this);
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
                    this.L$0 = null;
                    this.label = 2;
                    object0 = u00.withTransaction(Transactor.SQLiteTransactionType.IMMEDIATE, triggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$10, this);
                    if(object0 == object1) {
                        return object1;
                    label_20:
                        r.throwOnFailure(object0);
                    }
                    return (Set)object0;
                }
                catch(SQLException unused_ex) {
                    break;
                }
            }
            case 2: {
                goto label_20;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return T0.emptySet();
    }
}

