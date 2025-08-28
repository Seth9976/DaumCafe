package androidx.room;

import java.util.Collection;
import java.util.Set;
import kotlin.L;
import kotlin.collections.S0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlin.text.N;
import kotlinx.coroutines.flow.i;

public final class MultiInstanceInvalidationClient.createFlow..inlined.mapNotNull.1.2 implements i {
    public final i b;
    public final String[] c;

    public MultiInstanceInvalidationClient.createFlow..inlined.mapNotNull.1.2(i i0, String[] arr_s) {
        this.b = i0;
        this.c = arr_s;
        super();
    }

    @Override  // kotlinx.coroutines.flow.i
    public final Object emit(Object object0, d d0) {
        androidx.room.MultiInstanceInvalidationClient.createFlow..inlined.mapNotNull.1.2.1 multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$10;
        if(d0 instanceof androidx.room.MultiInstanceInvalidationClient.createFlow..inlined.mapNotNull.1.2.1) {
            multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$10 = (androidx.room.MultiInstanceInvalidationClient.createFlow..inlined.mapNotNull.1.2.1)d0;
            int v = multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$10.label;
            if((v & 0x80000000) == 0) {
                multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        MultiInstanceInvalidationClient.createFlow..inlined.mapNotNull.1.2.this = multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return MultiInstanceInvalidationClient.createFlow..inlined.mapNotNull.1.2.this.emit(null, this);
                    }
                };
            }
            else {
                multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$10.label = v ^ 0x80000000;
            }
        }
        else {
            multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    MultiInstanceInvalidationClient.createFlow..inlined.mapNotNull.1.2.this = multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return MultiInstanceInvalidationClient.createFlow..inlined.mapNotNull.1.2.this.emit(null, this);
                }
            };
        }
        Object object1 = multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Set set0 = S0.createSetBuilder();
                String[] arr_s = this.c;
                for(int v1 = 0; v1 < arr_s.length; ++v1) {
                    String s = arr_s[v1];
                    for(Object object3: ((Set)object0)) {
                        if(N.equals(s, ((String)object3), true)) {
                            set0.add(s);
                        }
                    }
                }
                Collection collection0 = S0.build(set0);
                if(collection0.isEmpty()) {
                    collection0 = null;
                }
                if(collection0 != null) {
                    multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$10.label = 1;
                    if(this.b.emit(collection0, multiInstanceInvalidationClient$createFlow$$inlined$mapNotNull$1$2$10) == object2) {
                        return object2;
                    }
                }
                return L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object1);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

