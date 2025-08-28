package com.kakao.emoticon.controller;

import G6.c;
import O7.d;
import U7.p;
import com.kakao.emoticon.net.f;
import java.io.ByteArrayInputStream;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import okhttp3.H0;

@d(c = "com.kakao.emoticon.controller.EmoticonResourceLoader$downloadFile$2", f = "EmoticonResourceLoader.kt", i = {0, 0}, l = {0xB7}, m = "invokeSuspend", n = {"$this$withContext", "diskCache"}, s = {"L$0", "L$1"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u0004\u0018\u00010\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Ljava/io/File;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class EmoticonResourceLoader.downloadFile.2 extends SuspendLambda implements p {
    final String $dirKey;
    final c $key;
    final String $url;
    Object L$0;
    Object L$1;
    int label;
    private V p$;

    public EmoticonResourceLoader.downloadFile.2(String s, c c0, String s1, kotlin.coroutines.d d0) {
        this.$dirKey = s;
        this.$key = c0;
        this.$url = s1;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        kotlin.coroutines.d d1 = new EmoticonResourceLoader.downloadFile.2(this.$dirKey, this.$key, this.$url, d0);
        d1.p$ = (V)object0;
        return d1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((EmoticonResourceLoader.downloadFile.2)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        J6.c c1;
        J6.c c0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                V v0 = this.p$;
                c0 = e.access$getDiskCacheFactory$p(e.INSTANCE).build(this.$dirKey);
                if((c0 == null ? null : ((J6.e)c0).get(this.$key)) == null) {
                    com.kakao.emoticon.net.e e0 = f.INSTANCE.getApiClass();
                    this.L$0 = v0;
                    this.L$1 = c0;
                    this.label = 1;
                    object0 = com.kakao.emoticon.net.d.downloadEmoticonResource$default(e0, this.$url, null, this, 2, null);
                    if(object0 == object1) {
                        return object1;
                    }
                    c1 = c0;
                    goto label_19;
                }
                break;
            }
            case 1: {
                c1 = (J6.c)this.L$1;
                V v1 = (V)this.L$0;
                r.throwOnFailure(object0);
            label_19:
                byte[] arr_b = ((H0)object0).source().getBuffer().snapshot().toByteArray();
                if(c1 != null) {
                    G6.a a0 = new G6.a(new ByteArrayInputStream(arr_b));
                    ((J6.e)c1).put(this.$key, a0);
                }
                c0 = c1;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return c0 != null ? ((J6.e)c0).get(this.$key) : null;
    }
}

