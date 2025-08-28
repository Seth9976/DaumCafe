package androidx.room;

import B.e;
import B1.b;
import Ca.c;
import U7.a;
import U7.l;
import U7.p;
import com.google.common.base.z;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.S0;
import kotlin.collections.T0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.t;
import kotlin.text.N;
import kotlinx.coroutines.U;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;

public final class TriggerBasedInvalidationTracker {
    public static final w0 Companion;
    public final RoomDatabase a;
    public final Map b;
    public final Map c;
    public final boolean d;
    public final l e;
    public final LinkedHashMap f;
    public final String[] g;
    public final E h;
    public final ObservedTableVersions i;
    public final AtomicBoolean j;
    public a k;
    public static final String[] l;

    static {
        TriggerBasedInvalidationTracker.Companion = new w0(null);
        TriggerBasedInvalidationTracker.l = new String[]{"INSERT", "UPDATE", "DELETE"};
    }

    public TriggerBasedInvalidationTracker(RoomDatabase roomDatabase0, Map map0, Map map1, String[] arr_s, boolean z, l l0) {
        A.checkNotNullParameter(roomDatabase0, "database");
        String s2;
        A.checkNotNullParameter(map0, "shadowTablesMap");
        A.checkNotNullParameter(map1, "viewTables");
        A.checkNotNullParameter(arr_s, "tableNames");
        A.checkNotNullParameter(l0, "onInvalidatedTablesIds");
        super();
        this.a = roomDatabase0;
        this.b = map0;
        this.c = map1;
        this.d = z;
        this.e = l0;
        this.j = new AtomicBoolean(false);
        this.k = new c(13);
        this.f = new LinkedHashMap();
        String[] arr_s1 = new String[arr_s.length];
        for(int v = 0; v < arr_s.length; ++v) {
            Locale locale0 = Locale.ROOT;
            String s = arr_s[v].toLowerCase(locale0);
            A.checkNotNullExpressionValue(s, "toLowerCase(...)");
            this.f.put(s, v);
            String s1 = (String)this.b.get(arr_s[v]);
            if(s1 == null) {
                s2 = null;
            }
            else {
                s2 = s1.toLowerCase(locale0);
                A.checkNotNullExpressionValue(s2, "toLowerCase(...)");
            }
            if(s2 != null) {
                s = s2;
            }
            arr_s1[v] = s;
        }
        this.g = arr_s1;
        for(Object object0: this.b.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            String s3 = (String)map$Entry0.getValue();
            Locale locale1 = Locale.ROOT;
            String s4 = s3.toLowerCase(locale1);
            A.checkNotNullExpressionValue(s4, "toLowerCase(...)");
            if(this.f.containsKey(s4)) {
                String s5 = ((String)map$Entry0.getKey()).toLowerCase(locale1);
                A.checkNotNullExpressionValue(s5, "toLowerCase(...)");
                Object object1 = G0.getValue(this.f, s4);
                this.f.put(s5, object1);
            }
        }
        this.h = new E(this.g.length);
        this.i = new ObservedTableVersions(this.g.length);
    }

    public final Object a(d d0) {
        Object object2;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker0;
        z1.a a1;
        TriggerBasedInvalidationTracker.notifyInvalidation.1 triggerBasedInvalidationTracker$notifyInvalidation$10;
        if(d0 instanceof TriggerBasedInvalidationTracker.notifyInvalidation.1) {
            triggerBasedInvalidationTracker$notifyInvalidation$10 = (TriggerBasedInvalidationTracker.notifyInvalidation.1)d0;
            int v = triggerBasedInvalidationTracker$notifyInvalidation$10.label;
            if((v & 0x80000000) == 0) {
                triggerBasedInvalidationTracker$notifyInvalidation$10 = new TriggerBasedInvalidationTracker.notifyInvalidation.1(this, d0);
            }
            else {
                triggerBasedInvalidationTracker$notifyInvalidation$10.label = v ^ 0x80000000;
            }
        }
        else {
            triggerBasedInvalidationTracker$notifyInvalidation$10 = new TriggerBasedInvalidationTracker.notifyInvalidation.1(this, d0);
        }
        Object object0 = triggerBasedInvalidationTracker$notifyInvalidation$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(triggerBasedInvalidationTracker$notifyInvalidation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                RoomDatabase roomDatabase0 = this.a;
                z1.a a0 = roomDatabase0.getCloseBarrier$room_runtime_release();
                if(a0.block$room_runtime_release()) {
                    try {
                        if(this.j.compareAndSet(true, false)) {
                            if(((Boolean)this.k.invoke()).booleanValue()) {
                                TriggerBasedInvalidationTracker.notifyInvalidation.2.invalidatedTableIds.1 triggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$10 = new TriggerBasedInvalidationTracker.notifyInvalidation.2.invalidatedTableIds.1(this, null);
                                triggerBasedInvalidationTracker$notifyInvalidation$10.L$0 = this;
                                triggerBasedInvalidationTracker$notifyInvalidation$10.L$1 = a0;
                                triggerBasedInvalidationTracker$notifyInvalidation$10.label = 1;
                                object0 = roomDatabase0.useConnection$room_runtime_release(false, triggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$10, triggerBasedInvalidationTracker$notifyInvalidation$10);
                                goto label_28;
                            }
                            goto label_33;
                        }
                        goto label_35;
                    }
                    catch(Throwable throwable0) {
                        a1 = a0;
                        break;
                    }
                label_28:
                    if(object0 == object1) {
                        return object1;
                    }
                    triggerBasedInvalidationTracker0 = this;
                    a1 = a0;
                    goto label_41;
                label_33:
                    a0.unblock$room_runtime_release();
                    return T0.emptySet();
                label_35:
                    a0.unblock$room_runtime_release();
                    return T0.emptySet();
                }
                return T0.emptySet();
            }
            case 1: {
                a1 = (z1.a)triggerBasedInvalidationTracker$notifyInvalidation$10.L$1;
                triggerBasedInvalidationTracker0 = (TriggerBasedInvalidationTracker)triggerBasedInvalidationTracker$notifyInvalidation$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_41:
                    object2 = (Set)object0;
                    if(!((Collection)object2).isEmpty()) {
                        triggerBasedInvalidationTracker0.i.increment(((Set)object2));
                        triggerBasedInvalidationTracker0.e.invoke(object2);
                    }
                    goto label_49;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        a1.unblock$room_runtime_release();
        throw throwable0;
    label_49:
        a1.unblock$room_runtime_release();
        return object2;
    }

    public static final Object access$checkInvalidatedTables(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker0, G g0, d d0) {
        TriggerBasedInvalidationTracker.checkInvalidatedTables.1 triggerBasedInvalidationTracker$checkInvalidatedTables$10;
        triggerBasedInvalidationTracker0.getClass();
        if(d0 instanceof TriggerBasedInvalidationTracker.checkInvalidatedTables.1) {
            triggerBasedInvalidationTracker$checkInvalidatedTables$10 = (TriggerBasedInvalidationTracker.checkInvalidatedTables.1)d0;
            int v = triggerBasedInvalidationTracker$checkInvalidatedTables$10.label;
            if((v & 0x80000000) == 0) {
                triggerBasedInvalidationTracker$checkInvalidatedTables$10 = new TriggerBasedInvalidationTracker.checkInvalidatedTables.1(triggerBasedInvalidationTracker0, d0);
            }
            else {
                triggerBasedInvalidationTracker$checkInvalidatedTables$10.label = v ^ 0x80000000;
            }
        }
        else {
            triggerBasedInvalidationTracker$checkInvalidatedTables$10 = new TriggerBasedInvalidationTracker.checkInvalidatedTables.1(triggerBasedInvalidationTracker0, d0);
        }
        Object object0 = triggerBasedInvalidationTracker$checkInvalidatedTables$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(triggerBasedInvalidationTracker$checkInvalidatedTables$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                F9.d d1 = new F9.d(22);
                triggerBasedInvalidationTracker$checkInvalidatedTables$10.L$0 = g0;
                triggerBasedInvalidationTracker$checkInvalidatedTables$10.label = 1;
                object0 = g0.usePrepared("SELECT * FROM room_table_modification_log WHERE invalidated = 1", d1, triggerBasedInvalidationTracker$checkInvalidatedTables$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                g0 = (G)triggerBasedInvalidationTracker$checkInvalidatedTables$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                Set set0 = (Set)triggerBasedInvalidationTracker$checkInvalidatedTables$10.L$0;
                r.throwOnFailure(object0);
                return set0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(!((Set)object0).isEmpty()) {
            triggerBasedInvalidationTracker$checkInvalidatedTables$10.L$0 = (Set)object0;
            triggerBasedInvalidationTracker$checkInvalidatedTables$10.label = 2;
            return v0.execSQL(g0, "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1", triggerBasedInvalidationTracker$checkInvalidatedTables$10) != object1 ? ((Set)object0) : object1;
        }
        return (Set)object0;
    }

    public static final Object access$startTrackingTable(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker0, G g0, int v, d d0) {
        int v5;
        G g2;
        String s;
        int v4;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker3;
        String[] arr_s;
        TriggerBasedInvalidationTracker.startTrackingTable.1 triggerBasedInvalidationTracker$startTrackingTable$10;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker1 = triggerBasedInvalidationTracker0;
        G g1 = g0;
        int v1 = v;
        triggerBasedInvalidationTracker0.getClass();
        if(d0 instanceof TriggerBasedInvalidationTracker.startTrackingTable.1) {
            triggerBasedInvalidationTracker$startTrackingTable$10 = (TriggerBasedInvalidationTracker.startTrackingTable.1)d0;
            int v2 = triggerBasedInvalidationTracker$startTrackingTable$10.label;
            if((v2 & 0x80000000) == 0) {
                triggerBasedInvalidationTracker$startTrackingTable$10 = new TriggerBasedInvalidationTracker.startTrackingTable.1(triggerBasedInvalidationTracker1, d0);
            }
            else {
                triggerBasedInvalidationTracker$startTrackingTable$10.label = v2 ^ 0x80000000;
            }
        }
        else {
            triggerBasedInvalidationTracker$startTrackingTable$10 = new TriggerBasedInvalidationTracker.startTrackingTable.1(triggerBasedInvalidationTracker1, d0);
        }
        Object object0 = triggerBasedInvalidationTracker$startTrackingTable$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(triggerBasedInvalidationTracker$startTrackingTable$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                triggerBasedInvalidationTracker$startTrackingTable$10.L$0 = triggerBasedInvalidationTracker1;
                triggerBasedInvalidationTracker$startTrackingTable$10.L$1 = g1;
                triggerBasedInvalidationTracker$startTrackingTable$10.I$0 = v1;
                triggerBasedInvalidationTracker$startTrackingTable$10.label = 1;
                if(v0.execSQL(g1, "INSERT OR IGNORE INTO room_table_modification_log VALUES(" + v1 + ", 0)", triggerBasedInvalidationTracker$startTrackingTable$10) != object1) {
                    goto label_30;
                }
                break;
            }
            case 1: {
                int v3 = triggerBasedInvalidationTracker$startTrackingTable$10.I$0;
                g1 = (G)triggerBasedInvalidationTracker$startTrackingTable$10.L$1;
                TriggerBasedInvalidationTracker triggerBasedInvalidationTracker2 = (TriggerBasedInvalidationTracker)triggerBasedInvalidationTracker$startTrackingTable$10.L$0;
                r.throwOnFailure(object0);
                v1 = v3;
                triggerBasedInvalidationTracker1 = triggerBasedInvalidationTracker2;
            label_30:
                arr_s = TriggerBasedInvalidationTracker.l;
                triggerBasedInvalidationTracker3 = triggerBasedInvalidationTracker1;
                v4 = arr_s.length;
                s = triggerBasedInvalidationTracker1.g[v1];
                g2 = g1;
                v5 = 0;
                goto label_46;
            }
            case 2: {
                v4 = triggerBasedInvalidationTracker$startTrackingTable$10.I$2;
                v5 = triggerBasedInvalidationTracker$startTrackingTable$10.I$1;
                v1 = triggerBasedInvalidationTracker$startTrackingTable$10.I$0;
                arr_s = (String[])triggerBasedInvalidationTracker$startTrackingTable$10.L$3;
                s = (String)triggerBasedInvalidationTracker$startTrackingTable$10.L$2;
                g2 = (G)triggerBasedInvalidationTracker$startTrackingTable$10.L$1;
                triggerBasedInvalidationTracker3 = (TriggerBasedInvalidationTracker)triggerBasedInvalidationTracker$startTrackingTable$10.L$0;
                r.throwOnFailure(object0);
                while(true) {
                    ++v5;
                label_46:
                    if(v5 >= v4) {
                        return L.INSTANCE;
                    }
                    String s1 = arr_s[v5];
                    StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("CREATE ", (triggerBasedInvalidationTracker3.d ? "TEMP" : ""), " TRIGGER IF NOT EXISTS `", w0.access$getTriggerName(TriggerBasedInvalidationTracker.Companion, s, s1), "` AFTER ");
                    z.z(stringBuilder0, s1, " ON `", s, "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = ");
                    String s2 = e.l(v1, " AND invalidated = 0; END", stringBuilder0);
                    triggerBasedInvalidationTracker$startTrackingTable$10.L$0 = triggerBasedInvalidationTracker3;
                    triggerBasedInvalidationTracker$startTrackingTable$10.L$1 = g2;
                    triggerBasedInvalidationTracker$startTrackingTable$10.L$2 = s;
                    triggerBasedInvalidationTracker$startTrackingTable$10.L$3 = arr_s;
                    triggerBasedInvalidationTracker$startTrackingTable$10.I$0 = v1;
                    triggerBasedInvalidationTracker$startTrackingTable$10.I$1 = v5;
                    triggerBasedInvalidationTracker$startTrackingTable$10.I$2 = v4;
                    triggerBasedInvalidationTracker$startTrackingTable$10.label = 2;
                    if(v0.execSQL(g2, s2, triggerBasedInvalidationTracker$startTrackingTable$10) != object1) {
                        continue;
                    }
                    break alab1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return object1;
    }

    public static final Object access$stopTrackingTable(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker0, G g0, int v, d d0) {
        int v3;
        G g1;
        String[] arr_s;
        int v2;
        String s;
        TriggerBasedInvalidationTracker.stopTrackingTable.1 triggerBasedInvalidationTracker$stopTrackingTable$10;
        triggerBasedInvalidationTracker0.getClass();
        if(d0 instanceof TriggerBasedInvalidationTracker.stopTrackingTable.1) {
            triggerBasedInvalidationTracker$stopTrackingTable$10 = (TriggerBasedInvalidationTracker.stopTrackingTable.1)d0;
            int v1 = triggerBasedInvalidationTracker$stopTrackingTable$10.label;
            if((v1 & 0x80000000) == 0) {
                triggerBasedInvalidationTracker$stopTrackingTable$10 = new TriggerBasedInvalidationTracker.stopTrackingTable.1(triggerBasedInvalidationTracker0, d0);
            }
            else {
                triggerBasedInvalidationTracker$stopTrackingTable$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            triggerBasedInvalidationTracker$stopTrackingTable$10 = new TriggerBasedInvalidationTracker.stopTrackingTable.1(triggerBasedInvalidationTracker0, d0);
        }
        Object object0 = triggerBasedInvalidationTracker$stopTrackingTable$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(triggerBasedInvalidationTracker$stopTrackingTable$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                s = triggerBasedInvalidationTracker0.g[v];
                v2 = TriggerBasedInvalidationTracker.l.length;
                arr_s = TriggerBasedInvalidationTracker.l;
                g1 = g0;
                v3 = 0;
                goto label_30;
            }
            case 1: {
                v2 = triggerBasedInvalidationTracker$stopTrackingTable$10.I$1;
                v3 = triggerBasedInvalidationTracker$stopTrackingTable$10.I$0;
                String[] arr_s1 = (String[])triggerBasedInvalidationTracker$stopTrackingTable$10.L$2;
                s = (String)triggerBasedInvalidationTracker$stopTrackingTable$10.L$1;
                G g2 = (G)triggerBasedInvalidationTracker$stopTrackingTable$10.L$0;
                r.throwOnFailure(object0);
                arr_s = arr_s1;
                g1 = g2;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            ++v3;
        label_30:
            if(v3 >= v2) {
                break;
            }
            String s1 = androidx.compose.ui.contentcapture.a.h('`', "DROP TRIGGER IF EXISTS `", w0.access$getTriggerName(TriggerBasedInvalidationTracker.Companion, s, arr_s[v3]));
            triggerBasedInvalidationTracker$stopTrackingTable$10.L$0 = g1;
            triggerBasedInvalidationTracker$stopTrackingTable$10.L$1 = s;
            triggerBasedInvalidationTracker$stopTrackingTable$10.L$2 = arr_s;
            triggerBasedInvalidationTracker$stopTrackingTable$10.I$0 = v3;
            triggerBasedInvalidationTracker$stopTrackingTable$10.I$1 = v2;
            triggerBasedInvalidationTracker$stopTrackingTable$10.label = 1;
            if(v0.execSQL(g1, s1, triggerBasedInvalidationTracker$stopTrackingTable$10) != object1) {
                continue;
            }
            return object1;
        }
        return L.INSTANCE;
    }

    public final void configureConnection(b b0) {
        A.checkNotNullParameter(b0, "connection");
        B1.d d0 = b0.prepare("PRAGMA query_only");
        try {
            d0.step();
            boolean z = d0.getBoolean(0);
        }
        catch(Throwable throwable0) {
            S7.a.closeFinally(d0, throwable0);
            throw throwable0;
        }
        S7.a.closeFinally(d0, null);
        if(!z) {
            B1.a.execSQL(b0, "PRAGMA temp_store = MEMORY");
            B1.a.execSQL(b0, "PRAGMA recursive_triggers = 1");
            B1.a.execSQL(b0, "DROP TABLE IF EXISTS room_table_modification_log");
            if(this.d) {
                B1.a.execSQL(b0, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            }
            else {
                B1.a.execSQL(b0, N.replace$default("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", "", false, 4, null));
            }
            this.h.forceNeedSync$room_runtime_release();
        }
    }

    public final h createFlow$room_runtime_release(String[] arr_s, int[] arr_v, boolean z) {
        A.checkNotNullParameter(arr_s, "resolvedTableNames");
        A.checkNotNullParameter(arr_v, "tableIds");
        return j.flow(new p(arr_v, z, arr_s, null) {
            final boolean $emitInitialState;
            final String[] $resolvedTableNames;
            final int[] $tableIds;
            private Object L$0;
            int label;

            {
                TriggerBasedInvalidationTracker.this = triggerBasedInvalidationTracker0;
                this.$tableIds = arr_v;
                this.$emitInitialState = z;
                this.$resolvedTableNames = arr_s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.room.TriggerBasedInvalidationTracker.createFlow.1(TriggerBasedInvalidationTracker.this, this.$tableIds, this.$emitInitialState, this.$resolvedTableNames, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((androidx.room.TriggerBasedInvalidationTracker.createFlow.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i2;
                i i1;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        i i0 = (i)this.L$0;
                        if(TriggerBasedInvalidationTracker.this.h.onObserverAdded$room_runtime_release(this.$tableIds)) {
                            this.L$0 = i0;
                            this.label = 1;
                            Object object2 = androidx.room.util.c.getCoroutineContext(TriggerBasedInvalidationTracker.this.a, false, this);
                            if(object2 == object1) {
                                return object1;
                            }
                            i1 = i0;
                            object0 = object2;
                            goto label_18;
                        }
                        else {
                            i2 = i0;
                        }
                        goto label_28;
                    }
                    case 1: {
                        i1 = (i)this.L$0;
                        r.throwOnFailure(object0);
                    label_18:
                        androidx.room.TriggerBasedInvalidationTracker.createFlow.1.1 triggerBasedInvalidationTracker$createFlow$1$10 = new p(null) {
                            int label;

                            {
                                TriggerBasedInvalidationTracker.this = triggerBasedInvalidationTracker0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.room.TriggerBasedInvalidationTracker.createFlow.1.1(TriggerBasedInvalidationTracker.this, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.room.TriggerBasedInvalidationTracker.createFlow.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        return TriggerBasedInvalidationTracker.this.syncTriggers$room_runtime_release(this) == object1 ? object1 : L.INSTANCE;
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
                        };
                        this.L$0 = i1;
                        this.label = 2;
                        if(kotlinx.coroutines.j.withContext(((m)object0), triggerBasedInvalidationTracker$createFlow$1$10, this) == object1) {
                            return object1;
                        }
                        i2 = i1;
                        goto label_28;
                    }
                    case 2: {
                        i1 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        i2 = i1;
                        try {
                        label_28:
                            TriggerBasedInvalidationTracker.createFlow.1.2 triggerBasedInvalidationTracker$createFlow$1$20 = new TriggerBasedInvalidationTracker.createFlow.1.2(new Ref.ObjectRef(), this.$emitInitialState, i2, this.$resolvedTableNames, this.$tableIds);
                            this.L$0 = null;
                            this.label = 3;
                            if(TriggerBasedInvalidationTracker.this.i.collect(triggerBasedInvalidationTracker$createFlow$1$20, this) == object1) {
                                return object1;
                            label_33:
                                r.throwOnFailure(object0);
                            }
                            throw new KotlinNothingValueException();
                        }
                        catch(Throwable throwable0) {
                            break;
                        }
                    }
                    case 3: {
                        goto label_33;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                TriggerBasedInvalidationTracker.this.h.onObserverRemoved$room_runtime_release(this.$tableIds);
                throw throwable0;
            }
        });
    }

    public final a getOnAllowRefresh$room_runtime_release() {
        return this.k;
    }

    public final boolean onObserverAdded$room_runtime_release(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "tableIds");
        return this.h.onObserverAdded$room_runtime_release(arr_v);
    }

    public final boolean onObserverRemoved$room_runtime_release(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "tableIds");
        return this.h.onObserverRemoved$room_runtime_release(arr_v);
    }

    public final Object refreshInvalidation$room_runtime_release(String[] arr_s, a a0, a a1, d d0) {
        int[] arr_v;
        androidx.room.TriggerBasedInvalidationTracker.refreshInvalidation.1 triggerBasedInvalidationTracker$refreshInvalidation$10;
        if(d0 instanceof androidx.room.TriggerBasedInvalidationTracker.refreshInvalidation.1) {
            triggerBasedInvalidationTracker$refreshInvalidation$10 = (androidx.room.TriggerBasedInvalidationTracker.refreshInvalidation.1)d0;
            int v = triggerBasedInvalidationTracker$refreshInvalidation$10.label;
            if((v & 0x80000000) == 0) {
                triggerBasedInvalidationTracker$refreshInvalidation$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        TriggerBasedInvalidationTracker.this = triggerBasedInvalidationTracker0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TriggerBasedInvalidationTracker.this.refreshInvalidation$room_runtime_release(null, null, null, this);
                    }
                };
            }
            else {
                triggerBasedInvalidationTracker$refreshInvalidation$10.label = v ^ 0x80000000;
            }
        }
        else {
            triggerBasedInvalidationTracker$refreshInvalidation$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    TriggerBasedInvalidationTracker.this = triggerBasedInvalidationTracker0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TriggerBasedInvalidationTracker.this.refreshInvalidation$room_runtime_release(null, null, null, this);
                }
            };
        }
        Object object0 = triggerBasedInvalidationTracker$refreshInvalidation$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch(triggerBasedInvalidationTracker$refreshInvalidation$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                arr_v = (int[])this.validateTableNames$room_runtime_release(arr_s).component2();
                a0.invoke();
                try {
                    triggerBasedInvalidationTracker$refreshInvalidation$10.L$0 = a1;
                    triggerBasedInvalidationTracker$refreshInvalidation$10.L$1 = arr_v;
                    triggerBasedInvalidationTracker$refreshInvalidation$10.label = 1;
                    object0 = this.a(triggerBasedInvalidationTracker$refreshInvalidation$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    goto label_26;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                arr_v = (int[])triggerBasedInvalidationTracker$refreshInvalidation$10.L$1;
                a1 = (a)triggerBasedInvalidationTracker$refreshInvalidation$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_26:
                    if(arr_v.length != 0) {
                        int v1 = 0;
                        while(v1 < arr_v.length) {
                            if(((Set)object0).contains(O7.a.boxInt(arr_v[v1]))) {
                                goto label_39;
                            }
                            ++v1;
                        }
                        z = false;
                    }
                    else if(((Set)object0).isEmpty()) {
                        z = false;
                    }
                    goto label_39;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        a1.invoke();
        throw throwable0;
    label_39:
        a1.invoke();
        return O7.a.boxBoolean(z);
    }

    public static Object refreshInvalidation$room_runtime_release$default(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker0, String[] arr_s, a a0, a a1, d d0, int v, Object object0) {
        if((v & 2) != 0) {
            a0 = new c(9);
        }
        if((v & 4) != 0) {
            a1 = new c(10);
        }
        return triggerBasedInvalidationTracker0.refreshInvalidation$room_runtime_release(arr_s, a0, a1, d0);
    }

    public final void refreshInvalidationAsync$room_runtime_release(a a0, a a1) {
        A.checkNotNullParameter(a0, "onRefreshScheduled");
        A.checkNotNullParameter(a1, "onRefreshCompleted");
        if(this.j.compareAndSet(false, true)) {
            a0.invoke();
            kotlinx.coroutines.l.launch$default(this.a.getCoroutineScope(), new U("Room Invalidation Tracker Refresh"), null, new p(a1, null) {
                final a $onRefreshCompleted;
                int label;

                {
                    TriggerBasedInvalidationTracker.this = triggerBasedInvalidationTracker0;
                    this.$onRefreshCompleted = a0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.room.TriggerBasedInvalidationTracker.refreshInvalidationAsync.3(TriggerBasedInvalidationTracker.this, this.$onRefreshCompleted, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.room.TriggerBasedInvalidationTracker.refreshInvalidationAsync.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            try {
                                this.label = 1;
                                object0 = TriggerBasedInvalidationTracker.this.a(this);
                                if(object0 == object1) {
                                    return object1;
                                label_8:
                                    r.throwOnFailure(object0);
                                }
                                Set set0 = (Set)object0;
                                goto label_14;
                            }
                            catch(Throwable throwable0) {
                            }
                            break;
                        }
                        case 1: {
                            goto label_8;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    this.$onRefreshCompleted.invoke();
                    throw throwable0;
                label_14:
                    this.$onRefreshCompleted.invoke();
                    return L.INSTANCE;
                }
            }, 2, null);
        }
    }

    public static void refreshInvalidationAsync$room_runtime_release$default(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker0, a a0, a a1, int v, Object object0) {
        if((v & 1) != 0) {
            a0 = new c(11);
        }
        if((v & 2) != 0) {
            a1 = new c(12);
        }
        triggerBasedInvalidationTracker0.refreshInvalidationAsync$room_runtime_release(a0, a1);
    }

    public final void resetSync$room_runtime_release() {
        this.h.resetTriggerState$room_runtime_release();
    }

    public final void setOnAllowRefresh$room_runtime_release(a a0) {
        A.checkNotNullParameter(a0, "<set-?>");
        this.k = a0;
    }

    public final Object syncTriggers$room_runtime_release(d d0) {
        z1.a a1;
        androidx.room.TriggerBasedInvalidationTracker.syncTriggers.1 triggerBasedInvalidationTracker$syncTriggers$10;
        if(d0 instanceof androidx.room.TriggerBasedInvalidationTracker.syncTriggers.1) {
            triggerBasedInvalidationTracker$syncTriggers$10 = (androidx.room.TriggerBasedInvalidationTracker.syncTriggers.1)d0;
            int v = triggerBasedInvalidationTracker$syncTriggers$10.label;
            if((v & 0x80000000) == 0) {
                triggerBasedInvalidationTracker$syncTriggers$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        TriggerBasedInvalidationTracker.this = triggerBasedInvalidationTracker0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TriggerBasedInvalidationTracker.this.syncTriggers$room_runtime_release(this);
                    }
                };
            }
            else {
                triggerBasedInvalidationTracker$syncTriggers$10.label = v ^ 0x80000000;
            }
        }
        else {
            triggerBasedInvalidationTracker$syncTriggers$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    TriggerBasedInvalidationTracker.this = triggerBasedInvalidationTracker0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TriggerBasedInvalidationTracker.this.syncTriggers$room_runtime_release(this);
                }
            };
        }
        Object object0 = triggerBasedInvalidationTracker$syncTriggers$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(triggerBasedInvalidationTracker$syncTriggers$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                RoomDatabase roomDatabase0 = this.a;
                z1.a a0 = roomDatabase0.getCloseBarrier$room_runtime_release();
                if(a0.block$room_runtime_release()) {
                    try {
                        androidx.room.TriggerBasedInvalidationTracker.syncTriggers.2.1 triggerBasedInvalidationTracker$syncTriggers$2$10 = new p(null) {
                            Object L$0;
                            int label;

                            {
                                TriggerBasedInvalidationTracker.this = triggerBasedInvalidationTracker0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.room.TriggerBasedInvalidationTracker.syncTriggers.2.1(TriggerBasedInvalidationTracker.this, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(u0 u00, d d0) {
                                return ((androidx.room.TriggerBasedInvalidationTracker.syncTriggers.2.1)this.create(u00, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((u0)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                u0 u00;
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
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
                                        break;
                                    }
                                    case 1: {
                                        u00 = (u0)this.L$0;
                                        r.throwOnFailure(object0);
                                        break;
                                    }
                                    case 2: {
                                        r.throwOnFailure(object0);
                                        return L.INSTANCE;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                if(((Boolean)object0).booleanValue()) {
                                    return L.INSTANCE;
                                }
                                ObservedTableStates.ObserveOp[] arr_observedTableStates$ObserveOp = TriggerBasedInvalidationTracker.this.h.getTablesToSync$room_runtime_release();
                                if(arr_observedTableStates$ObserveOp != null) {
                                    androidx.room.TriggerBasedInvalidationTracker.syncTriggers.2.1.1 triggerBasedInvalidationTracker$syncTriggers$2$1$10 = new p(TriggerBasedInvalidationTracker.this, u00, null) {
                                        final u0 $connection;
                                        final ObservedTableStates.ObserveOp[] $tablesToSync;
                                        int I$0;
                                        int I$1;
                                        int I$2;
                                        Object L$0;
                                        Object L$1;
                                        Object L$2;
                                        int label;

                                        {
                                            this.$tablesToSync = arr_observedTableStates$ObserveOp;
                                            TriggerBasedInvalidationTracker.this = triggerBasedInvalidationTracker0;
                                            this.$connection = u00;
                                            super(2, d0);
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final d create(Object object0, d d0) {
                                            return new androidx.room.TriggerBasedInvalidationTracker.syncTriggers.2.1.1(this.$tablesToSync, TriggerBasedInvalidationTracker.this, this.$connection, d0);
                                        }

                                        public final Object invoke(t0 t00, d d0) {
                                            return ((androidx.room.TriggerBasedInvalidationTracker.syncTriggers.2.1.1)this.create(t00, d0)).invokeSuspend(L.INSTANCE);
                                        }

                                        @Override  // U7.p
                                        public Object invoke(Object object0, Object object1) {
                                            return this.invoke(((t0)object0), ((d)object1));
                                        }

                                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                        public final Object invokeSuspend(Object object0) {
                                            u0 u01;
                                            int v3;
                                            int v2;
                                            int v1;
                                            u0 u00;
                                            TriggerBasedInvalidationTracker triggerBasedInvalidationTracker0;
                                            ObservedTableStates.ObserveOp[] arr_observedTableStates$ObserveOp;
                                            int v;
                                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                            switch(this.label) {
                                                case 0: {
                                                    r.throwOnFailure(object0);
                                                    v = 0;
                                                    arr_observedTableStates$ObserveOp = this.$tablesToSync;
                                                    triggerBasedInvalidationTracker0 = TriggerBasedInvalidationTracker.this;
                                                    u00 = this.$connection;
                                                    v1 = this.$tablesToSync.length;
                                                    v2 = 0;
                                                    goto label_21;
                                                }
                                                case 1: 
                                                case 2: {
                                                    v1 = this.I$2;
                                                    v2 = this.I$1;
                                                    v3 = this.I$0;
                                                    u01 = (u0)this.L$2;
                                                    triggerBasedInvalidationTracker0 = (TriggerBasedInvalidationTracker)this.L$1;
                                                    arr_observedTableStates$ObserveOp = (ObservedTableStates.ObserveOp[])this.L$0;
                                                    r.throwOnFailure(object0);
                                                    break;
                                                }
                                                default: {
                                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                                }
                                            }
                                        alab1:
                                            while(true) {
                                                u00 = u01;
                                                v = v3;
                                            alab2:
                                                while(true) {
                                                    ++v2;
                                                label_21:
                                                    if(v2 >= v1) {
                                                        break alab1;
                                                    }
                                                    int v4 = x0.$EnumSwitchMapping$0[arr_observedTableStates$ObserveOp[v2].ordinal()];
                                                    switch(v4) {
                                                        case 1: {
                                                            ++v;
                                                            break;
                                                        }
                                                        case 2: {
                                                            break alab2;
                                                        }
                                                        default: {
                                                            if(v4 != 3) {
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            this.L$0 = arr_observedTableStates$ObserveOp;
                                                            this.L$1 = triggerBasedInvalidationTracker0;
                                                            this.L$2 = u00;
                                                            this.I$0 = v + 1;
                                                            this.I$1 = v2;
                                                            this.I$2 = v1;
                                                            this.label = 2;
                                                            if(TriggerBasedInvalidationTracker.access$stopTrackingTable(triggerBasedInvalidationTracker0, u00, v, this) != object1) {
                                                                goto label_46;
                                                            }
                                                            return object1;
                                                        }
                                                    }
                                                }
                                                this.L$0 = arr_observedTableStates$ObserveOp;
                                                this.L$1 = triggerBasedInvalidationTracker0;
                                                this.L$2 = u00;
                                                this.I$0 = v + 1;
                                                this.I$1 = v2;
                                                this.I$2 = v1;
                                                this.label = 1;
                                                if(TriggerBasedInvalidationTracker.access$startTrackingTable(triggerBasedInvalidationTracker0, u00, v, this) == object1) {
                                                    return object1;
                                                }
                                            label_46:
                                                u01 = u00;
                                                v3 = v + 1;
                                            }
                                            return L.INSTANCE;
                                        }
                                    };
                                    this.L$0 = null;
                                    this.label = 2;
                                    if(u00.withTransaction(Transactor.SQLiteTransactionType.IMMEDIATE, triggerBasedInvalidationTracker$syncTriggers$2$1$10, this) == object1) {
                                        return object1;
                                    }
                                }
                                return L.INSTANCE;
                            }
                        };
                        triggerBasedInvalidationTracker$syncTriggers$10.L$0 = a0;
                        triggerBasedInvalidationTracker$syncTriggers$10.label = 1;
                        if(roomDatabase0.useConnection$room_runtime_release(false, triggerBasedInvalidationTracker$syncTriggers$2$10, triggerBasedInvalidationTracker$syncTriggers$10) == object1) {
                            return object1;
                        }
                    }
                    catch(Throwable throwable0) {
                        a1 = a0;
                        a1.unblock$room_runtime_release();
                        throw throwable0;
                    }
                    a1 = a0;
                    break;
                }
                return L.INSTANCE;
            }
            case 1: {
                a1 = (z1.a)triggerBasedInvalidationTracker$syncTriggers$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                }
                a1.unblock$room_runtime_release();
                throw throwable0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        a1.unblock$room_runtime_release();
        return L.INSTANCE;
    }

    public final Pair validateTableNames$room_runtime_release(String[] arr_s) {
        A.checkNotNullParameter(arr_s, "names");
        Set set0 = S0.createSetBuilder();
        for(int v1 = 0; v1 < arr_s.length; ++v1) {
            String s = arr_s[v1];
            String s1 = s.toLowerCase(Locale.ROOT);
            A.checkNotNullExpressionValue(s1, "toLowerCase(...)");
            Set set1 = (Set)this.c.get(s1);
            if(set1 == null) {
                set0.add(s);
            }
            else {
                set0.addAll(set1);
            }
        }
        String[] arr_s1 = (String[])S0.build(set0).toArray(new String[0]);
        int[] arr_v = new int[arr_s1.length];
        for(int v = 0; v < arr_s1.length; ++v) {
            String s2 = arr_s1[v];
            String s3 = s2.toLowerCase(Locale.ROOT);
            A.checkNotNullExpressionValue(s3, "toLowerCase(...)");
            Integer integer0 = (Integer)this.f.get(s3);
            if(integer0 == null) {
                throw new IllegalArgumentException("There is no table with name " + s2);
            }
            arr_v[v] = (int)integer0;
        }
        return t.to(arr_s1, arr_v);
    }
}

