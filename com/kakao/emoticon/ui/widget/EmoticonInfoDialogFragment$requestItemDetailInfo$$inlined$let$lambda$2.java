package com.kakao.emoticon.ui.widget;

import U7.p;
import com.kakao.emoticon.model.EmoticonViewParam;
import com.kakao.emoticon.net.b;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/kakao/emoticon/net/b;", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "com/kakao/emoticon/ui/widget/EmoticonInfoDialogFragment$requestItemDetailInfo$1$3", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class EmoticonInfoDialogFragment.requestItemDetailInfo..inlined.let.lambda.2 extends SuspendLambda implements p {
    int label;
    private b p$0;

    public EmoticonInfoDialogFragment.requestItemDetailInfo..inlined.let.lambda.2(d d0, j j0) {
        j.this = j0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object object0, d d0) {
        A.checkNotNullParameter(d0, "completion");
        d d1 = new EmoticonInfoDialogFragment.requestItemDetailInfo..inlined.let.lambda.2(d0, j.this);
        d1.p$0 = (b)object0;
        return d1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((EmoticonInfoDialogFragment.requestItemDetailInfo..inlined.let.lambda.2)this.create(object0, ((d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        O6.d d0 = j.access$getBinding$p(j.this);
        EmoticonViewParam emoticonViewParam0 = j.access$getEmoticonViewParam$p(j.this);
        d0.emoticonView.loadThumbnail(emoticonViewParam0, null);
        O6.d d1 = j.access$getBinding$p(j.this);
        A.checkNotNullExpressionValue(d1.tvEmoticonEmpty, "binding.tvEmoticonEmpty");
        d1.tvEmoticonEmpty.setVisibility(0);
        return L.INSTANCE;
    }
}

