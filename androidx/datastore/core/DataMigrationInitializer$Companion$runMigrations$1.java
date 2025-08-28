package androidx.datastore.core;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "androidx.datastore.core.DataMigrationInitializer$Companion", f = "DataMigrationInitializer.kt", i = {0, 1}, l = {42, 57}, m = "runMigrations", n = {"cleanUps", "cleanUpFailure"}, s = {"L$0", "L$0"})
@Metadata(k = 3, mv = {1, 8, 0}, xi = 0x30)
final class DataMigrationInitializer.Companion.runMigrations.1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    Object result;

    public DataMigrationInitializer.Companion.runMigrations.1(DataMigrationInitializer.Companion dataMigrationInitializer$Companion0, kotlin.coroutines.d d0) {
        DataMigrationInitializer.Companion.this = dataMigrationInitializer$Companion0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return DataMigrationInitializer.Companion.access$runMigrations(DataMigrationInitializer.Companion.this, null, null, this);
    }
}

