package androidx.datastore.preferences;

import O7.d;
import U7.q;
import androidx.datastore.migrations.c;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.e;
import androidx.datastore.preferences.core.g;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1", f = "SharedPreferencesMigration.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/datastore/migrations/c;", "sharedPrefs", "Landroidx/datastore/preferences/core/e;", "currentData", "<anonymous>", "(Landroidx/datastore/migrations/c;Landroidx/datastore/preferences/core/e;)Landroidx/datastore/preferences/core/e;"}, k = 3, mv = {1, 8, 0})
final class SharedPreferencesMigrationKt.getMigrationFunction.1 extends SuspendLambda implements q {
    Object L$0;
    Object L$1;
    int label;

    public SharedPreferencesMigrationKt.getMigrationFunction.1(kotlin.coroutines.d d0) {
        super(3, d0);
    }

    public final Object invoke(c c0, e e0, kotlin.coroutines.d d0) {
        SharedPreferencesMigrationKt.getMigrationFunction.1 sharedPreferencesMigrationKt$getMigrationFunction$10 = new SharedPreferencesMigrationKt.getMigrationFunction.1(d0);
        sharedPreferencesMigrationKt$getMigrationFunction$10.L$0 = c0;
        sharedPreferencesMigrationKt$getMigrationFunction$10.L$1 = e0;
        return sharedPreferencesMigrationKt$getMigrationFunction$10.invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((c)object0), ((e)object1), ((kotlin.coroutines.d)object2));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        c c0 = (c)this.L$0;
        e e0 = (e)this.L$1;
        Iterable iterable0 = e0.asMap().keySet();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object1: iterable0) {
            arrayList0.add(((androidx.datastore.preferences.core.c)object1).getName());
        }
        Map map0 = c0.getAll();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object2: map0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object2;
            if(!arrayList0.contains(((String)map$Entry0.getKey()))) {
                linkedHashMap0.put(map$Entry0.getKey(), map$Entry0.getValue());
            }
        }
        MutablePreferences mutablePreferences0 = e0.toMutablePreferences();
        for(Object object3: linkedHashMap0.entrySet()) {
            String s = (String)((Map.Entry)object3).getKey();
            Object object4 = ((Map.Entry)object3).getValue();
            if(object4 instanceof Boolean) {
                mutablePreferences0.set(g.booleanKey(s), object4);
            }
            else if(object4 instanceof Float) {
                mutablePreferences0.set(g.floatKey(s), object4);
            }
            else if(object4 instanceof Integer) {
                mutablePreferences0.set(g.intKey(s), object4);
            }
            else if(object4 instanceof Long) {
                mutablePreferences0.set(g.longKey(s), object4);
            }
            else if(object4 instanceof String) {
                mutablePreferences0.set(g.stringKey(s), object4);
            }
            else if(object4 instanceof Set) {
                androidx.datastore.preferences.core.c c1 = g.stringSetKey(s);
                A.checkNotNull(object4, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                mutablePreferences0.set(c1, ((Set)object4));
            }
        }
        return mutablePreferences0.toPreferences();
    }
}

