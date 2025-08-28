package net.daum.android.cafe.v5.presentation.base;

import O7.i;
import U7.p;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;

public final class ErrorHandlerList implements p {
    public static final int $stable = 8;
    public final List b;

    public ErrorHandlerList(p[] arr_p) {
        A.checkNotNullParameter(arr_p, "param");
        super();
        this.b = b0.toMutableList(arr_p);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((Api)object0), ((d)object1));
    }

    public Object invoke(Api ocafeError$Api0, d d0) {
        int v1;
        Iterator iterator0;
        net.daum.android.cafe.v5.presentation.base.ErrorHandlerList.invoke.1 errorHandlerList$invoke$10;
        if(d0 instanceof net.daum.android.cafe.v5.presentation.base.ErrorHandlerList.invoke.1) {
            errorHandlerList$invoke$10 = (net.daum.android.cafe.v5.presentation.base.ErrorHandlerList.invoke.1)d0;
            int v = errorHandlerList$invoke$10.label;
            if((v & 0x80000000) == 0) {
                errorHandlerList$invoke$10 = new ContinuationImpl(d0) {
                    int I$0;
                    int I$1;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        ErrorHandlerList.this = errorHandlerList0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ErrorHandlerList.this.invoke(null, this);
                    }
                };
            }
            else {
                errorHandlerList$invoke$10.label = v ^ 0x80000000;
            }
        }
        else {
            errorHandlerList$invoke$10 = new ContinuationImpl(d0) {
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    ErrorHandlerList.this = errorHandlerList0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ErrorHandlerList.this.invoke(null, this);
                }
            };
        }
        Object object0 = errorHandlerList$invoke$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(errorHandlerList$invoke$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Iterable iterable0 = this.b;
                if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
                    iterator0 = iterable0.iterator();
                    v1 = 0;
                    goto label_31;
                }
                break;
            }
            case 1: {
                int v2 = errorHandlerList$invoke$10.I$0;
                p p0 = (p)errorHandlerList$invoke$10.L$4;
                iterator0 = (Iterator)errorHandlerList$invoke$10.L$2;
                Iterable iterable1 = (Iterable)errorHandlerList$invoke$10.L$1;
                Api ocafeError$Api1 = (Api)errorHandlerList$invoke$10.L$0;
                r.throwOnFailure(object0);
                net.daum.android.cafe.v5.presentation.base.ErrorHandlerList.invoke.1 errorHandlerList$invoke$11 = errorHandlerList$invoke$10;
                int v3 = v2;
                ocafeError$Api0 = ocafeError$Api1;
                while(true) {
                    if(((Boolean)object0).booleanValue()) {
                        return O7.a.boxBoolean(true);
                    }
                    v1 = v3;
                    errorHandlerList$invoke$10 = errorHandlerList$invoke$11;
                label_31:
                    if(!iterator0.hasNext()) {
                        break alab1;
                    }
                    Object object2 = iterator0.next();
                    errorHandlerList$invoke$10.L$0 = ocafeError$Api0;
                    errorHandlerList$invoke$10.L$1 = null;
                    errorHandlerList$invoke$10.L$2 = iterator0;
                    errorHandlerList$invoke$10.L$3 = null;
                    errorHandlerList$invoke$10.L$4 = i.nullOutSpilledVariable(((p)object2));
                    errorHandlerList$invoke$10.I$0 = v1;
                    errorHandlerList$invoke$10.I$1 = 0;
                    errorHandlerList$invoke$10.label = 1;
                    Object object3 = ((p)object2).invoke(ocafeError$Api0, errorHandlerList$invoke$10);
                    if(object3 == object1) {
                        return object1;
                    }
                    errorHandlerList$invoke$11 = errorHandlerList$invoke$10;
                    v3 = v1;
                    object0 = object3;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return O7.a.boxBoolean(false);
    }

    public final ErrorHandlerList then(p p0) {
        A.checkNotNullParameter(p0, "lastFunc");
        this.b.add(p0);
        return this;
    }
}

