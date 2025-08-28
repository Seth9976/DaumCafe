package net.daum.android.cafe.external.retrofit;

import U7.q;
import com.google.gson.internal.b;
import java.lang.reflect.Type;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.data.model.EmptyDTO;
import retrofit2.h;
import retrofit2.j;

public final class ResponseCallAdapter implements j {
    public final j a;

    public ResponseCallAdapter(j j0) {
        A.checkNotNullParameter(j0, "delegate");
        super();
        this.a = j0;
    }

    @Override  // retrofit2.j
    public Object adapt(h h0) {
        return this.adapt(h0);
    }

    public kotlinx.coroutines.flow.h adapt(h h0) {
        A.checkNotNullParameter(h0, "call");
        Class class0 = b.getRawType(this.responseType());
        Object object0 = this.a.adapt(h0);
        A.checkNotNullExpressionValue(object0, "adapt(...)");
        return kotlinx.coroutines.flow.j.catch(((kotlinx.coroutines.flow.h)object0), new q(null) {
            final Class $rawDeferredType;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$rawDeferredType = class0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Throwable)object1), ((d)object2));
            }

            public final Object invoke(i i0, Throwable throwable0, d d0) {
                net.daum.android.cafe.external.retrofit.ResponseCallAdapter.adapt.1 responseCallAdapter$adapt$10 = new net.daum.android.cafe.external.retrofit.ResponseCallAdapter.adapt.1(this.$rawDeferredType, d0);
                responseCallAdapter$adapt$10.L$0 = i0;
                responseCallAdapter$adapt$10.L$1 = throwable0;
                return responseCallAdapter$adapt$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0 = (i)this.L$0;
                Throwable throwable0 = (Throwable)this.L$1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(!A.areEqual(this.$rawDeferredType, EmptyDTO.class) || !(throwable0 instanceof NullPointerException)) {
                            throw throwable0;
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return i0.emit(EmptyDTO.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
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
    }

    @Override  // retrofit2.j
    public Type responseType() {
        Type type0 = this.a.responseType();
        A.checkNotNullExpressionValue(type0, "responseType(...)");
        return type0;
    }
}

