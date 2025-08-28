package com.kakao.emoticon.controller;

import O7.d;
import T6.b;
import U7.l;
import java.io.File;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

@d(c = "com.kakao.emoticon.controller.EmoticonResourceLoader$executeDownloadEmoticon$1", f = "EmoticonResourceLoader.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 0})
final class EmoticonResourceLoader.executeDownloadEmoticon.1 extends SuspendLambda implements l {
    final b $loadParam;
    int label;

    public EmoticonResourceLoader.executeDownloadEmoticon.1(b b0, kotlin.coroutines.d d0) {
        this.$loadParam = b0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        return new EmoticonResourceLoader.executeDownloadEmoticon.1(this.$loadParam, d0);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        return ((EmoticonResourceLoader.executeDownloadEmoticon.1)this.create(((kotlin.coroutines.d)object0))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                String s = this.$loadParam.getResourceUrl();
                L6.a a0 = this.$loadParam.getSignature();
                this.label = 1;
                e.INSTANCE.getClass();
                object0 = j.withContext(j0.getIO(), new EmoticonResourceLoader.downloadFile.2(this.$loadParam.getEmoticonId(), a0, s, null), this);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((File)object0) != null) {
            Boolean boolean0 = O7.a.boxBoolean(true);
            return boolean0 == null ? O7.a.boxBoolean(false) : O7.a.boxBoolean(boolean0.booleanValue());
        }
        return O7.a.boxBoolean(false);
    }
}

