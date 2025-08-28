package com.kakao.emoticon.controller;

import O7.d;
import U7.p;
import com.kakao.digitalitem.image.lib.b;
import com.kakao.emoticon.ui.widget.EmoticonView;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "com.kakao.emoticon.controller.EmoticonResourceLoader$drawError$2", f = "EmoticonResourceLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class EmoticonResourceLoader.drawError.2 extends SuspendLambda implements p {
    final b $container;
    int label;
    private V p$;

    public EmoticonResourceLoader.drawError.2(b b0, kotlin.coroutines.d d0) {
        this.$container = b0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        kotlin.coroutines.d d1 = new EmoticonResourceLoader.drawError.2(this.$container, d0);
        d1.p$ = (V)object0;
        return d1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((EmoticonResourceLoader.drawError.2)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        if(this.$container instanceof EmoticonView && ((EmoticonView)this.$container).getTag() != null && A.areEqual("EmoticonPreview", ((EmoticonView)this.$container).getTag())) {
            this.$container.setBackgroundResource(B6.d.emoticon_not_found);
            return L.INSTANCE;
        }
        this.$container.setBackgroundResource(B6.d.emoticon_not_found_padding);
        return L.INSTANCE;
    }
}

