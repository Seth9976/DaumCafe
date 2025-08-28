package com.kakao.emoticon.ui.widget;

import O7.d;
import U7.l;
import com.kakao.emoticon.net.e;
import com.kakao.emoticon.net.f;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "com.kakao.emoticon.ui.widget.EmoticonInfoDialogFragment$requestItemDetailInfo$1$1", f = "EmoticonInfoDialogFragment.kt", i = {}, l = {80}, m = "invokeSuspend", n = {}, s = {})
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Lcom/kakao/emoticon/net/response/EmoticonInfo;", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 0})
final class EmoticonInfoDialogFragment.requestItemDetailInfo.1.1 extends SuspendLambda implements l {
    final String $emoticonId;
    int label;

    public EmoticonInfoDialogFragment.requestItemDetailInfo.1.1(String s, kotlin.coroutines.d d0) {
        this.$emoticonId = s;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        return new EmoticonInfoDialogFragment.requestItemDetailInfo.1.1(this.$emoticonId, d0);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        return ((EmoticonInfoDialogFragment.requestItemDetailInfo.1.1)this.create(((kotlin.coroutines.d)object0))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                e e0 = f.INSTANCE.getApiClass();
                this.label = 1;
                object0 = e0.getEmoticonInfo(this.$emoticonId, this);
                return object0 == object1 ? object1 : object0;
            }
            case 1: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

