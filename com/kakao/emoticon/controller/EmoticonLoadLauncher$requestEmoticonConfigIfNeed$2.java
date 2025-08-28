package com.kakao.emoticon.controller;

import O7.d;
import U7.p;
import com.kakao.emoticon.net.e;
import com.kakao.emoticon.net.f;
import com.kakao.emoticon.net.response.EmoticonConfig;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "com.kakao.emoticon.controller.EmoticonLoadLauncher$requestEmoticonConfigIfNeed$2", f = "EmoticonLoadLauncher.kt", i = {0}, l = {22}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class EmoticonLoadLauncher.requestEmoticonConfigIfNeed.2 extends SuspendLambda implements p {
    Object L$0;
    Object L$1;
    int label;
    private V p$;

    public EmoticonLoadLauncher.requestEmoticonConfigIfNeed.2(kotlin.coroutines.d d0) {
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        kotlin.coroutines.d d1 = new EmoticonLoadLauncher.requestEmoticonConfigIfNeed.2(d0);
        d1.p$ = (V)object0;
        return d1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((EmoticonLoadLauncher.requestEmoticonConfigIfNeed.2)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                V v0 = this.p$;
                EmoticonManager emoticonManager0 = EmoticonManager.INSTANCE;
                if(!emoticonManager0.isValidEmoticonConfig()) {
                    e e0 = f.INSTANCE.getApiClass();
                    this.L$0 = v0;
                    this.L$1 = emoticonManager0;
                    this.label = 1;
                    object0 = e0.getConfig(this);
                    if(object0 == object1) {
                        return object1;
                    }
                    emoticonManager0.setEmoticonConfig(((EmoticonConfig)object0));
                    return L.INSTANCE;
                }
                break;
            }
            case 1: {
                EmoticonManager emoticonManager1 = (EmoticonManager)this.L$1;
                V v1 = (V)this.L$0;
                r.throwOnFailure(object0);
                emoticonManager1.setEmoticonConfig(((EmoticonConfig)object0));
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return L.INSTANCE;
    }
}

