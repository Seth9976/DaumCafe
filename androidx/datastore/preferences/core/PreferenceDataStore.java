package androidx.datastore.preferences.core;

import U7.p;
import androidx.datastore.core.i;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;

public final class PreferenceDataStore implements i {
    public final i a;

    public PreferenceDataStore(i i0) {
        A.checkNotNullParameter(i0, "delegate");
        super();
        this.a = i0;
    }

    @Override  // androidx.datastore.core.i
    public h getData() {
        return this.a.getData();
    }

    @Override  // androidx.datastore.core.i
    public Object updateData(p p0, d d0) {
        androidx.datastore.preferences.core.PreferenceDataStore.updateData.2 preferenceDataStore$updateData$20 = new p(null) {
            final p $transform;
            Object L$0;
            int label;

            {
                this.$transform = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.datastore.preferences.core.PreferenceDataStore.updateData.2(this.$transform, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(e e0, d d0) {
                return ((androidx.datastore.preferences.core.PreferenceDataStore.updateData.2)this.create(e0, d0)).invokeSuspend(L.INSTANCE);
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
                        this.label = 1;
                        object0 = this.$transform.invoke(((e)this.L$0), this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                A.checkNotNull(((e)object0), "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
                ((MutablePreferences)(((e)object0))).freeze$datastore_preferences_core();
                return (e)object0;
            }
        };
        return this.a.updateData(preferenceDataStore$updateData$20, d0);
    }
}

