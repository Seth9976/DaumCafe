package androidx.datastore.core;

import O7.d;
import U7.l;
import U7.p;
import androidx.datastore.migrations.SharedPreferencesMigration;
import java.util.Iterator;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2", f = "DataMigrationInitializer.kt", i = {0, 0}, l = {44, 46}, m = "invokeSuspend", n = {"migration", "data"}, s = {"L$2", "L$3"})
@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0003\u0010\u0000\u001A\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001A\u0002H\u0001H\u008A@"}, d2 = {"<anonymous>", "T", "startingData"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DataMigrationInitializer.Companion.runMigrations.2 extends SuspendLambda implements p {
    final List $cleanUps;
    final List $migrations;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    public DataMigrationInitializer.Companion.runMigrations.2(List list0, List list1, kotlin.coroutines.d d0) {
        this.$migrations = list0;
        this.$cleanUps = list1;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new DataMigrationInitializer.Companion.runMigrations.2(this.$migrations, this.$cleanUps, d0);
        d1.L$0 = object0;
        return d1;
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(object0, ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(Object object0, kotlin.coroutines.d d0) {
        return ((DataMigrationInitializer.Companion.runMigrations.2)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        g g1;
        Iterator iterator1;
        Object object2;
        Iterator iterator0;
        List list0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                object0 = this.L$0;
                list0 = this.$cleanUps;
                iterator0 = this.$migrations.iterator();
                break;
            }
            case 1: {
                object2 = this.L$3;
                g g0 = (g)this.L$2;
                iterator1 = (Iterator)this.L$1;
                List list1 = (List)this.L$0;
                r.throwOnFailure(object0);
                g1 = g0;
                list0 = list1;
                goto label_33;
            }
            case 2: {
                iterator0 = (Iterator)this.L$1;
                list0 = (List)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(iterator0.hasNext()) {
            Object object3 = iterator0.next();
            this.L$0 = list0;
            this.L$1 = iterator0;
            this.L$2 = (g)object3;
            this.L$3 = object0;
            this.label = 1;
            Object object4 = ((SharedPreferencesMigration)(((g)object3))).shouldMigrate(object0, this);
            if(object4 == object1) {
                return object1;
            }
            object2 = object0;
            object0 = object4;
            g1 = (SharedPreferencesMigration)(((g)object3));
            iterator1 = iterator0;
        label_33:
            if(((Boolean)object0).booleanValue()) {
                list0.add(new l(null) {
                    final g $migration;
                    int label;

                    {
                        this.$migration = g0;
                        super(1, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                        return new androidx.datastore.core.DataMigrationInitializer.Companion.runMigrations.2.1.1(this.$migration, d0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((kotlin.coroutines.d)object0));
                    }

                    public final Object invoke(kotlin.coroutines.d d0) {
                        return ((androidx.datastore.core.DataMigrationInitializer.Companion.runMigrations.2.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return ((SharedPreferencesMigration)this.$migration).cleanUp(this) == object1 ? object1 : L.INSTANCE;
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
                });
                this.L$0 = list0;
                this.L$1 = iterator1;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                object0 = ((SharedPreferencesMigration)g1).migrate(object2, this);
                if(object0 == object1) {
                    return object1;
                }
            }
            else {
                object0 = object2;
            }
            iterator0 = iterator1;
        }
        return object0;
    }
}

