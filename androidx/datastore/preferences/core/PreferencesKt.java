package androidx.datastore.preferences.core;

import U7.p;
import androidx.datastore.core.i;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;

public abstract class PreferencesKt {
    public static final Object edit(i i0, p p0, d d0) {
        return i0.updateData(new p(p0, null) {
            final p $transform;
            Object L$0;
            int label;

            {
                this.$transform = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.datastore.preferences.core.PreferencesKt.edit.2(this.$transform, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(e e0, d d0) {
                return ((androidx.datastore.preferences.core.PreferencesKt.edit.2)this.create(e0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((e)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        MutablePreferences mutablePreferences0 = ((e)this.L$0).toMutablePreferences();
                        this.L$0 = mutablePreferences0;
                        this.label = 1;
                        return this.$transform.invoke(mutablePreferences0, this) == object1 ? object1 : mutablePreferences0;
                    }
                    case 1: {
                        Object object2 = (MutablePreferences)this.L$0;
                        r.throwOnFailure(object0);
                        return object2;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
    }
}

