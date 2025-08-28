package androidx.room;

import java.util.Arrays;
import java.util.Set;
import kotlin.L;
import kotlin.collections.T0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public final class MultiInstanceInvalidationClient.invalidationCallback.1 extends p {
    public final B a;

    public MultiInstanceInvalidationClient.invalidationCallback.1(B b0) {
        this.a = b0;
        super();
    }

    @Override  // androidx.room.p
    public void onInvalidation(String[] arr_s) {
        A.checkNotNullParameter(arr_s, "tables");
        l.launch$default(this.a.d, null, null, new U7.p(this.a, null) {
            final String[] $tables;
            Object L$0;
            int label;

            {
                this.$tables = arr_s;
                B.this = b0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.room.MultiInstanceInvalidationClient.invalidationCallback.1.onInvalidation.1(this.$tables, B.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.room.MultiInstanceInvalidationClient.invalidationCallback.1.onInvalidation.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Set set1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        Set set0 = T0.setOf(Arrays.copyOf(this.$tables, this.$tables.length));
                        this.L$0 = set0;
                        this.label = 1;
                        if(B.this.h.emit(set0, this) == object1) {
                            return object1;
                        }
                        set1 = set0;
                        break;
                    }
                    case 1: {
                        set1 = (Set)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                B.this.getInvalidationTracker().notifyObserversByTableNames$room_runtime_release(set1);
                return L.INSTANCE;
            }
        }, 3, null);
    }
}

