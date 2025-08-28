package androidx.room.util;

import B1.b;
import B1.d;
import S7.a;
import U7.p;
import android.database.SQLException;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.Transactor.SQLiteTransactionType;
import androidx.room.t0;
import androidx.room.u0;
import com.google.common.base.z;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import kotlin.L;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.N;

public abstract class DBUtil__DBUtilKt {
    public static final String a(d d0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        int v = 0;
        do {
            if(v == 0) {
                stringBuilder0.append("Foreign key violation(s) detected in \'");
                stringBuilder0.append(d0.getText(0));
                stringBuilder0.append("\'.\n");
            }
            String s = d0.getText(3);
            if(!linkedHashMap0.containsKey(s)) {
                linkedHashMap0.put(s, d0.getText(2));
            }
            ++v;
        }
        while(d0.step());
        stringBuilder0.append("Number of different violations discovered: ");
        stringBuilder0.append(linkedHashMap0.keySet().size());
        stringBuilder0.append("\nNumber of rows in violation: ");
        stringBuilder0.append(v);
        stringBuilder0.append("\nViolation(s) detected in the following constraint(s):\n");
        for(Object object0: linkedHashMap0.entrySet()) {
            String s1 = (String)((Map.Entry)object0).getKey();
            z.z(stringBuilder0, "\tParent Table = ", ((String)((Map.Entry)object0).getValue()), ", Foreign Key Constraint Index = ", s1);
            stringBuilder0.append("\n");
        }
        return stringBuilder0.toString();
    }

    public static final void dropFtsSyncTriggers(b b0) {
        A.checkNotNullParameter(b0, "connection");
        List list0 = f0.createListBuilder();
        d d0 = b0.prepare("SELECT name FROM sqlite_master WHERE type = \'trigger\'");
        while(true) {
            try {
                if(!d0.step()) {
                    break;
                }
                list0.add(d0.getText(0));
            }
            catch(Throwable throwable0) {
                a.closeFinally(d0, throwable0);
                throw throwable0;
            }
        }
        a.closeFinally(d0, null);
        for(Object object0: f0.build(list0)) {
            String s = (String)object0;
            if(N.startsWith$default(s, "room_fts_content_sync_", false, 2, null)) {
                B1.a.execSQL(b0, "DROP TRIGGER IF EXISTS " + s);
            }
        }
    }

    public static final void foreignKeyCheck(b b0, String s) {
        A.checkNotNullParameter(b0, "db");
        A.checkNotNullParameter(s, "tableName");
        d d0 = b0.prepare("PRAGMA foreign_key_check(`" + s + "`)");
        try {
            if(d0.step()) {
                throw new SQLException(DBUtil__DBUtilKt.a(d0));
            }
        }
        catch(Throwable throwable0) {
            a.closeFinally(d0, throwable0);
            throw throwable0;
        }
        a.closeFinally(d0, null);
    }

    public static final Object internalPerform(RoomDatabase roomDatabase0, boolean z, boolean z1, p p0, kotlin.coroutines.d d0) {
        return roomDatabase0.useConnection$room_runtime_release(z, new p(z1, z, roomDatabase0, p0, null) {
            final p $block;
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
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new androidx.room.util.DBUtil__DBUtilKt.internalPerform.2(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(u0 u00, kotlin.coroutines.d d0) {
                return ((androidx.room.util.DBUtil__DBUtilKt.internalPerform.2)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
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
                            androidx.room.util.DBUtil__DBUtilKt.internalPerform.2.result.1 dBUtil__DBUtilKt$internalPerform$2$result$10 = new p(null) {
                                final p $block;
                                private Object L$0;
                                int label;

                                {
                                    this.$block = p0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                    kotlin.coroutines.d d1 = new androidx.room.util.DBUtil__DBUtilKt.internalPerform.2.result.1(this.$block, d0);
                                    d1.L$0 = object0;
                                    return d1;
                                }

                                public final Object invoke(t0 t00, kotlin.coroutines.d d0) {
                                    return ((androidx.room.util.DBUtil__DBUtilKt.internalPerform.2.result.1)this.create(t00, d0)).invokeSuspend(L.INSTANCE);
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
                                            this.label = 1;
                                            object0 = this.$block.invoke(((t0)this.L$0), this);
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

                                public final Object invokeSuspend$$forInline(Object object0) {
                                    return this.$block.invoke(((t0)this.L$0), this);
                                }
                            };
                            this.L$0 = u00;
                            this.L$1 = null;
                            this.label = 3;
                            object0 = u00.withTransaction(transactor$SQLiteTransactionType1, dBUtil__DBUtilKt$internalPerform$2$result$10, this);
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
                        object0 = this.$block.invoke(u02, this);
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

            public final Object invokeSuspend$$forInline(Object object0) {
                u0 u00 = (u0)this.L$0;
                if(this.$inTransaction) {
                    Transactor.SQLiteTransactionType transactor$SQLiteTransactionType0 = this.$isReadOnly ? Transactor.SQLiteTransactionType.DEFERRED : Transactor.SQLiteTransactionType.IMMEDIATE;
                    if(!this.$isReadOnly && !((Boolean)u00.inTransaction(this)).booleanValue()) {
                        this.$this_internalPerform.getInvalidationTracker().sync$room_runtime_release(this);
                    }
                    Object object1 = u00.withTransaction(transactor$SQLiteTransactionType0, new androidx.room.util.DBUtil__DBUtilKt.internalPerform.2.result.1(this.$block, null), this);
                    if(!this.$isReadOnly && !((Boolean)u00.inTransaction(this)).booleanValue()) {
                        this.$this_internalPerform.getInvalidationTracker().refreshAsync();
                        return object1;
                    }
                    return object1;
                }
                return this.$block.invoke(u00, this);
            }
        }, d0);
    }
}

