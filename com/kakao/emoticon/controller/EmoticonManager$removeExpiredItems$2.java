package com.kakao.emoticon.controller;

import O7.d;
import Q6.a;
import U7.p;
import com.kakao.emoticon.net.response.Emoticon;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "com.kakao.emoticon.controller.EmoticonManager$removeExpiredItems$2", f = "EmoticonManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class EmoticonManager.removeExpiredItems.2 extends SuspendLambda implements p {
    int label;
    private V p$;

    public EmoticonManager.removeExpiredItems.2(kotlin.coroutines.d d0) {
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        kotlin.coroutines.d d1 = new EmoticonManager.removeExpiredItems.2(d0);
        d1.p$ = (V)object0;
        return d1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((EmoticonManager.removeExpiredItems.2)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        a a0 = a.instance();
        A.checkNotNullExpressionValue(a0, "EmoticonDAO.instance()");
        List list0 = a0.getAll();
        A.checkNotNullExpressionValue(list0, "EmoticonDAO.instance().all");
        ArrayList arrayList0 = new ArrayList();
        for(Object object1: list0) {
            Emoticon emoticon0 = (Emoticon)object1;
            if(O7.a.boxBoolean(!emoticon0.isEventItem() && emoticon0.getExpiredAt() > 0L && emoticon0.getExpiredAt() * 1000L < System.currentTimeMillis()).booleanValue()) {
                arrayList0.add(object1);
            }
        }
        for(Object object2: arrayList0) {
            a.instance().remove(((Emoticon)object2).getId());
        }
        return L.INSTANCE;
    }
}

