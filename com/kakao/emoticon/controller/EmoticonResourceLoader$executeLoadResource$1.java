package com.kakao.emoticon.controller;

import O7.d;
import T6.b;
import U7.l;
import U7.p;
import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

@d(c = "com.kakao.emoticon.controller.EmoticonResourceLoader$executeLoadResource$1", f = "EmoticonResourceLoader.kt", i = {}, l = {88, 89}, m = "invokeSuspend", n = {}, s = {})
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001H\u008A@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 0})
final class EmoticonResourceLoader.executeLoadResource.1 extends SuspendLambda implements l {
    final b $loadParam;
    final ImageView $view;
    int label;

    public EmoticonResourceLoader.executeLoadResource.1(ImageView imageView0, b b0, kotlin.coroutines.d d0) {
        this.$view = imageView0;
        this.$loadParam = b0;
        super(1, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        return new EmoticonResourceLoader.executeLoadResource.1(this.$view, this.$loadParam, d0);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        return ((EmoticonResourceLoader.executeLoadResource.1)this.create(((kotlin.coroutines.d)object0))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                int v = this.$loadParam.getDrawType().getPlaceHolder();
                this.label = 1;
                e.INSTANCE.getClass();
                if(e.a(this.$view, v, this) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                r.throwOnFailure(object0);
                return object0;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        com.kakao.emoticon.controller.EmoticonResourceLoader.executeLoadResource.1.1 emoticonResourceLoader$executeLoadResource$1$10 = new p(null) {
            Object L$0;
            Object L$1;
            int label;
            private V p$;

            {
                EmoticonResourceLoader.executeLoadResource.1.this = emoticonResourceLoader$executeLoadResource$10;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                A.checkNotNullParameter(d0, "completion");
                kotlin.coroutines.d d1 = new com.kakao.emoticon.controller.EmoticonResourceLoader.executeLoadResource.1.1(EmoticonResourceLoader.executeLoadResource.1.this, d0);
                d1.p$ = (V)object0;
                return d1;
            }

            @Override  // U7.p
            public final Object invoke(Object object0, Object object1) {
                return ((com.kakao.emoticon.controller.EmoticonResourceLoader.executeLoadResource.1.1)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                V v3;
                Object object3;
                V v1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = this.p$;
                        L6.a a0 = EmoticonResourceLoader.executeLoadResource.1.this.$loadParam.getSignature();
                        this.L$0 = v0;
                        this.label = 1;
                        e.INSTANCE.getClass();
                        Object object2 = e.c(a0, EmoticonResourceLoader.executeLoadResource.1.this.$loadParam.getEmoticonId(), this);
                        if(object2 == object1) {
                            return object1;
                        }
                        v1 = v0;
                        object0 = object2;
                        goto label_17;
                    }
                    case 1: {
                        v1 = (V)this.L$0;
                        r.throwOnFailure(object0);
                    label_17:
                        object3 = (Bitmap)object0;
                        if(object3 == null) {
                            int v2 = EmoticonResourceLoader.executeLoadResource.1.this.$loadParam.getDrawType().getPlaceHolder();
                            this.L$0 = v1;
                            this.L$1 = v1;
                            this.label = 2;
                            e.INSTANCE.getClass();
                            if(e.a(EmoticonResourceLoader.executeLoadResource.1.this.$view, v2, this) == object1) {
                                return object1;
                            }
                            v3 = v1;
                            goto label_31;
                        }
                        break;
                    }
                    case 2: {
                        v1 = (V)this.L$1;
                        v3 = (V)this.L$0;
                        r.throwOnFailure(object0);
                    label_31:
                        String s = EmoticonResourceLoader.executeLoadResource.1.this.$loadParam.getResourceUrl();
                        L6.a a1 = EmoticonResourceLoader.executeLoadResource.1.this.$loadParam.getSignature();
                        this.L$0 = v3;
                        this.L$1 = v1;
                        this.label = 3;
                        object0 = e.INSTANCE.e(s, a1, EmoticonResourceLoader.executeLoadResource.1.this.$loadParam.getEmoticonId(), this);
                        if(object0 == object1) {
                            return object1;
                        }
                        A.checkNotNull(((Bitmap)object0));
                        return (Bitmap)object0;
                    }
                    case 3: {
                        V v4 = (V)this.L$1;
                        V v5 = (V)this.L$0;
                        r.throwOnFailure(object0);
                        object3 = (Bitmap)object0;
                        A.checkNotNull(object3);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return object3;
            }
        };
        this.label = 2;
        object0 = j.withContext(j0.getIO(), emoticonResourceLoader$executeLoadResource$1$10, this);
        return object0 == object1 ? object1 : object0;
    }
}

