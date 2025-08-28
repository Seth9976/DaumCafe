package kotlinx.coroutines.selects;

import U7.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public abstract class WhileSelectKt {
    public static final Object whileSelect(l l0, d d0) {
        kotlinx.coroutines.selects.WhileSelectKt.whileSelect.1 whileSelectKt$whileSelect$10;
        if(d0 instanceof kotlinx.coroutines.selects.WhileSelectKt.whileSelect.1) {
            whileSelectKt$whileSelect$10 = (kotlinx.coroutines.selects.WhileSelectKt.whileSelect.1)d0;
            int v = whileSelectKt$whileSelect$10.label;
            if((v & 0x80000000) == 0) {
                whileSelectKt$whileSelect$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return WhileSelectKt.whileSelect(null, this);
                    }
                };
            }
            else {
                whileSelectKt$whileSelect$10.label = v ^ 0x80000000;
            }
        }
        else {
            whileSelectKt$whileSelect$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return WhileSelectKt.whileSelect(null, this);
                }
            };
        }
        Object object0 = whileSelectKt$whileSelect$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(whileSelectKt$whileSelect$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                goto label_19;
            }
            case 1: {
                l0 = (l)whileSelectKt$whileSelect$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        do {
            if(!((Boolean)object0).booleanValue()) {
                return L.INSTANCE;
            }
        label_19:
            m m0 = new m(whileSelectKt$whileSelect$10.getContext());
            l0.invoke(m0);
            whileSelectKt$whileSelect$10.L$0 = l0;
            whileSelectKt$whileSelect$10.label = 1;
            object0 = m0.doSelect(whileSelectKt$whileSelect$10);
        }
        while(object0 != object1);
        return object1;
    }
}

