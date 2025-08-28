package androidx.datastore.core;

import U7.l;
import U7.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.s;
import kotlin.r;

public final class DataMigrationInitializer.Companion {
    public DataMigrationInitializer.Companion(s s0) {
        super();
    }

    public static final Object access$runMigrations(DataMigrationInitializer.Companion dataMigrationInitializer$Companion0, List list0, t t0, d d0) {
        Ref.ObjectRef ref$ObjectRef1;
        Iterator iterator0;
        List list1;
        DataMigrationInitializer.Companion.runMigrations.1 dataMigrationInitializer$Companion$runMigrations$10;
        dataMigrationInitializer$Companion0.getClass();
        if(d0 instanceof DataMigrationInitializer.Companion.runMigrations.1) {
            dataMigrationInitializer$Companion$runMigrations$10 = (DataMigrationInitializer.Companion.runMigrations.1)d0;
            int v = dataMigrationInitializer$Companion$runMigrations$10.label;
            if((v & 0x80000000) == 0) {
                dataMigrationInitializer$Companion$runMigrations$10 = new DataMigrationInitializer.Companion.runMigrations.1(dataMigrationInitializer$Companion0, d0);
            }
            else {
                dataMigrationInitializer$Companion$runMigrations$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataMigrationInitializer$Companion$runMigrations$10 = new DataMigrationInitializer.Companion.runMigrations.1(dataMigrationInitializer$Companion0, d0);
        }
        Object object0 = dataMigrationInitializer$Companion$runMigrations$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dataMigrationInitializer$Companion$runMigrations$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                ArrayList arrayList0 = new ArrayList();
                DataMigrationInitializer.Companion.runMigrations.2 dataMigrationInitializer$Companion$runMigrations$20 = new DataMigrationInitializer.Companion.runMigrations.2(list0, arrayList0, null);
                dataMigrationInitializer$Companion$runMigrations$10.L$0 = arrayList0;
                dataMigrationInitializer$Companion$runMigrations$10.label = 1;
                if(((DataStoreImpl.InitDataStore.doRun.initData.1.api.1)t0).updateData(dataMigrationInitializer$Companion$runMigrations$20, dataMigrationInitializer$Companion$runMigrations$10) != object1) {
                    list1 = arrayList0;
                    goto label_25;
                }
                return object1;
            }
            case 1: {
                list1 = (List)dataMigrationInitializer$Companion$runMigrations$10.L$0;
                r.throwOnFailure(object0);
            label_25:
                Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                iterator0 = list1.iterator();
                ref$ObjectRef1 = ref$ObjectRef0;
                break;
            }
            case 2: {
                iterator0 = (Iterator)dataMigrationInitializer$Companion$runMigrations$10.L$1;
                ref$ObjectRef1 = (Ref.ObjectRef)dataMigrationInitializer$Companion$runMigrations$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                    goto label_41;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(iterator0.hasNext()) {
            Object object2 = iterator0.next();
            l l0 = (l)object2;
            try {
                dataMigrationInitializer$Companion$runMigrations$10.L$0 = ref$ObjectRef1;
                dataMigrationInitializer$Companion$runMigrations$10.L$1 = iterator0;
                dataMigrationInitializer$Companion$runMigrations$10.label = 2;
                if(l0.invoke(dataMigrationInitializer$Companion$runMigrations$10) != object1) {
                    continue;
                }
            }
            catch(Throwable throwable0) {
            label_41:
                Object object3 = ref$ObjectRef1.element;
                if(object3 == null) {
                    ref$ObjectRef1.element = throwable0;
                    continue;
                }
                A.checkNotNull(object3);
                g.addSuppressed(((Throwable)object3), throwable0);
                continue;
            }
            return object1;
        }
        Throwable throwable1 = (Throwable)ref$ObjectRef1.element;
        if(throwable1 != null) {
            throw throwable1;
        }
        return L.INSTANCE;
    }

    public final p getInitializer(List list0) {
        A.checkNotNullParameter(list0, "migrations");
        return new p(null) {
            final List $migrations;
            Object L$0;
            int label;

            {
                this.$migrations = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.datastore.core.DataMigrationInitializer.Companion.getInitializer.1(this.$migrations, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(t t0, d d0) {
                return ((androidx.datastore.core.DataMigrationInitializer.Companion.getInitializer.1)this.create(t0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((t)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return DataMigrationInitializer.Companion.access$runMigrations(h.Companion, this.$migrations, ((t)this.L$0), this) == object1 ? object1 : L.INSTANCE;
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
    }
}

