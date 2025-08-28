package com.airbnb.lottie.compose;

import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;

public abstract class LottieCompositionResultKt {
    public static final Object awaitOrNull(j j0, d d0) {
        com.airbnb.lottie.compose.LottieCompositionResultKt.awaitOrNull.1 lottieCompositionResultKt$awaitOrNull$10;
        if(d0 instanceof com.airbnb.lottie.compose.LottieCompositionResultKt.awaitOrNull.1) {
            lottieCompositionResultKt$awaitOrNull$10 = (com.airbnb.lottie.compose.LottieCompositionResultKt.awaitOrNull.1)d0;
            int v = lottieCompositionResultKt$awaitOrNull$10.label;
            if((v & 0x80000000) == 0) {
                lottieCompositionResultKt$awaitOrNull$10 = new ContinuationImpl(d0) {
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return LottieCompositionResultKt.awaitOrNull(null, this);
                    }
                };
            }
            else {
                lottieCompositionResultKt$awaitOrNull$10.label = v ^ 0x80000000;
            }
        }
        else {
            lottieCompositionResultKt$awaitOrNull$10 = new ContinuationImpl(d0) {
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return LottieCompositionResultKt.awaitOrNull(null, this);
                }
            };
        }
        Object object0 = lottieCompositionResultKt$awaitOrNull$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(lottieCompositionResultKt$awaitOrNull$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    lottieCompositionResultKt$awaitOrNull$10.label = 1;
                    object0 = ((LottieCompositionResultImpl)j0).await(lottieCompositionResultKt$awaitOrNull$10);
                    if(object0 == object1) {
                        return object1;
                    label_18:
                        r.throwOnFailure(object0);
                    }
                    return (com.airbnb.lottie.j)object0;
                }
                catch(Throwable unused_ex) {
                    break;
                }
            }
            case 1: {
                goto label_18;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return null;
    }
}

