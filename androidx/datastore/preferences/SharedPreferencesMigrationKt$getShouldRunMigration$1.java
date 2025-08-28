package androidx.datastore.preferences;

import O7.a;
import O7.d;
import U7.p;
import androidx.datastore.preferences.core.c;
import androidx.datastore.preferences.core.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getShouldRunMigration$1", f = "SharedPreferencesMigration.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0003\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/preferences/core/e;", "prefs", "", "<anonymous>", "(Landroidx/datastore/preferences/core/e;)Z"}, k = 3, mv = {1, 8, 0})
final class SharedPreferencesMigrationKt.getShouldRunMigration.1 extends SuspendLambda implements p {
    final Set $keysToMigrate;
    Object L$0;
    int label;

    public SharedPreferencesMigrationKt.getShouldRunMigration.1(Set set0, kotlin.coroutines.d d0) {
        this.$keysToMigrate = set0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SharedPreferencesMigrationKt.getShouldRunMigration.1(this.$keysToMigrate, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(e e0, kotlin.coroutines.d d0) {
        return ((SharedPreferencesMigrationKt.getShouldRunMigration.1)this.create(e0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((e)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        Iterable iterable0 = ((e)this.L$0).asMap().keySet();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object1: iterable0) {
            arrayList0.add(((c)object1).getName());
        }
        if(this.$keysToMigrate != o.getMIGRATE_ALL_KEYS()) {
            Iterable iterable1 = this.$keysToMigrate;
            if(!(iterable1 instanceof Collection) || !((Collection)iterable1).isEmpty()) {
                for(Object object2: iterable1) {
                    if(arrayList0.contains(((String)object2))) {
                        continue;
                    }
                    return a.boxBoolean(true);
                }
            }
            return a.boxBoolean(false);
        }
        return a.boxBoolean(true);
    }
}

