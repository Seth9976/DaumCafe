package com.kakao.emoticon.controller;

import G6.c;
import O7.d;
import U7.p;
import com.kakao.emoticon.cache.module.MemoryLruCache;
import com.kakao.emoticon.net.e;
import com.kakao.emoticon.net.f;
import com.kakao.emoticon.util.h;
import java.io.ByteArrayInputStream;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import okhttp3.H0;

@d(c = "com.kakao.emoticon.controller.EmoticonResourceLoader$getRemoteBitmap$3", f = "EmoticonResourceLoader.kt", i = {0}, l = {0xA9}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001A\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/V;", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class EmoticonResourceLoader.getRemoteBitmap.3 extends SuspendLambda implements p {
    final String $dirKey;
    final c $key;
    final String $url;
    Object L$0;
    int label;
    private V p$;

    public EmoticonResourceLoader.getRemoteBitmap.3(String s, String s1, c c0, kotlin.coroutines.d d0) {
        this.$url = s;
        this.$dirKey = s1;
        this.$key = c0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        kotlin.coroutines.d d1 = new EmoticonResourceLoader.getRemoteBitmap.3(this.$url, this.$dirKey, this.$key, d0);
        d1.p$ = (V)object0;
        return d1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((EmoticonResourceLoader.getRemoteBitmap.3)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                V v0 = this.p$;
                e e0 = f.INSTANCE.getApiClass();
                this.L$0 = v0;
                this.label = 1;
                object0 = com.kakao.emoticon.net.d.downloadEmoticonResource$default(e0, this.$url, null, this, 2, null);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                V v1 = (V)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        J6.c c0 = com.kakao.emoticon.controller.e.access$getDiskCacheFactory$p(com.kakao.emoticon.controller.e.INSTANCE).build(this.$dirKey);
        byte[] arr_b = ((H0)object0).source().getBuffer().snapshot().toByteArray();
        MemoryLruCache.INSTANCE.addToMemoryCache(this.$key, arr_b);
        if(c0 != null) {
            G6.a a0 = new G6.a(new ByteArrayInputStream(arr_b));
            ((J6.e)c0).put(this.$key, a0);
        }
        return h.decodeByteArray(arr_b, arr_b.length);
    }
}

