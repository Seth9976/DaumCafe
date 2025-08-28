package com.kakao.emoticon.controller;

import O7.d;
import T6.b;
import U7.l;
import java.io.File;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

@d(c = "com.kakao.emoticon.controller.EmoticonResourceLoader$executeLoadEmoticon$1", f = "EmoticonResourceLoader.kt", i = {1}, l = {0x7B, 0x7C}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Ljava/io/File;", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 0})
final class EmoticonResourceLoader.executeLoadEmoticon.1 extends SuspendLambda implements l {
    final b $loadParam;
    Object L$0;
    int label;

    public EmoticonResourceLoader.executeLoadEmoticon.1(b b0, kotlin.coroutines.d d0) {
        this.$loadParam = b0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        return new EmoticonResourceLoader.executeLoadEmoticon.1(this.$loadParam, d0);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        return ((EmoticonResourceLoader.executeLoadEmoticon.1)this.create(((kotlin.coroutines.d)object0))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        Object object2 = null;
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
                goto label_13;
            }
            case 1: {
                r.throwOnFailure(object0);
            label_13:
                if(((File)object0) != null) {
                    String s1 = ((File)object0).getAbsolutePath();
                    if(s1 != null) {
                        if(this.$loadParam.isSoundCon()) {
                            b b0 = this.$loadParam;
                            this.L$0 = s1;
                            this.label = 2;
                            e.INSTANCE.getClass();
                            if(!b0.isSoundCon()) {
                                throw new EmoticonResourceLoader.EmoticonLoadException("this type does not support sound.");
                            }
                            L6.a a1 = new L6.a(b0.getSoundUrl(), b0.getVersion());
                            String s2 = b0.getSoundUrl();
                            A.checkNotNull(s2);
                            Object object3 = j.withContext(j0.getIO(), new EmoticonResourceLoader.downloadFile.2(b0.getEmoticonId(), a1, s2, null), this);
                            if(object3 == object1) {
                                return object1;
                            }
                            object2 = (File)object3;
                        }
                        object2 = new Pair(s1, object2);
                    }
                }
                break;
            }
            case 2: {
                String s3 = (String)this.L$0;
                r.throwOnFailure(object0);
                object2 = new Pair(s3, ((File)object0));
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        A.checkNotNull(object2);
        return object2;
    }
}

