package com.kakao.emoticon.controller;

import G6.c;
import O7.d;
import U7.p;
import com.kakao.emoticon.cache.module.MemoryLruCache;
import com.kakao.emoticon.util.h;
import java.io.File;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.q;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;

@d(c = "com.kakao.emoticon.controller.EmoticonResourceLoader$getBitmapFromCache$3", f = "EmoticonResourceLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u0004\u0018\u00010\u0001*\u00020\u0000H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/V;", "Landroid/graphics/Bitmap;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class EmoticonResourceLoader.getBitmapFromCache.3 extends SuspendLambda implements p {
    final String $dirKey;
    final c $key;
    int label;
    private V p$;

    public EmoticonResourceLoader.getBitmapFromCache.3(String s, c c0, kotlin.coroutines.d d0) {
        this.$dirKey = s;
        this.$key = c0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        kotlin.coroutines.d d1 = new EmoticonResourceLoader.getBitmapFromCache.3(this.$dirKey, this.$key, d0);
        d1.p$ = (V)object0;
        return d1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((EmoticonResourceLoader.getBitmapFromCache.3)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        J6.c c0 = e.access$getDiskCacheFactory$p(e.INSTANCE).build(this.$dirKey);
        if(c0 != null) {
            File file0 = ((J6.e)c0).get(this.$key);
            if(file0 != null) {
                A.checkNotNullExpressionValue(file0, "it");
                byte[] arr_b = q.readBytes(file0);
                MemoryLruCache.INSTANCE.addToMemoryCache(this.$key, arr_b);
                return h.decodeByteArray(arr_b, arr_b.length);
            }
        }
        return null;
    }
}

