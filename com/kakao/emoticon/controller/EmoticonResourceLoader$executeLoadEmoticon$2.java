package com.kakao.emoticon.controller;

import O7.d;
import S6.h;
import T6.b;
import U7.p;
import android.graphics.Bitmap;
import com.kakao.digitalitem.image.lib.AnimatedItemImage.Type;
import com.kakao.emoticon.image.AnimatedItemImageLoader;
import java.io.File;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.r;

@d(c = "com.kakao.emoticon.controller.EmoticonResourceLoader$executeLoadEmoticon$2", f = "EmoticonResourceLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0014\u0010\u0003\u001A\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\u008A@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlin/Pair;", "", "Ljava/io/File;", "it", "Lkotlin/L;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class EmoticonResourceLoader.executeLoadEmoticon.2 extends SuspendLambda implements p {
    final h $listener;
    final b $loadParam;
    final com.kakao.digitalitem.image.lib.b $view;
    int label;
    private Pair p$0;

    public EmoticonResourceLoader.executeLoadEmoticon.2(com.kakao.digitalitem.image.lib.b b0, b b1, h h0, kotlin.coroutines.d d0) {
        this.$view = b0;
        this.$loadParam = b1;
        this.$listener = h0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        A.checkNotNullParameter(d0, "completion");
        kotlin.coroutines.d d1 = new EmoticonResourceLoader.executeLoadEmoticon.2(this.$view, this.$loadParam, this.$listener, d0);
        d1.p$0 = (Pair)object0;
        return d1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        return ((EmoticonResourceLoader.executeLoadEmoticon.2)this.create(object0, ((kotlin.coroutines.d)object1))).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        Pair pair0 = this.p$0;
        e e0 = e.INSTANCE;
        String s = this.$loadParam.getKey();
        if(e.access$isSameKeySet(e0, this.$view, s)) {
            e.access$setupSoundView(e0, ((File)pair0.getSecond()), this.$view);
            this.$view.setBackgroundResource(0);
            switch(com.kakao.emoticon.controller.d.$EnumSwitchMapping$0[this.$loadParam.getEmoticonType().ordinal()]) {
                case 1: 
                case 2: {
                    AnimatedItemImageLoader.INSTANCE.loadImage(this.$view, ((String)pair0.getFirst()), AnimatedItemImage.Type.GIF, false);
                    break;
                }
                case 3: 
                case 4: {
                    AnimatedItemImageLoader.INSTANCE.loadImage(this.$view, ((String)pair0.getFirst()), AnimatedItemImage.Type.WEBP, false);
                    break;
                }
                case 5: {
                    Bitmap bitmap0 = com.kakao.emoticon.util.h.decodeFile(((String)pair0.getFirst()));
                    this.$view.setAnimatedImage(null);
                    this.$view.setImageBitmap(bitmap0);
                }
            }
        }
        h h0 = this.$listener;
        if(h0 != null) {
            h0.onLoadComplete();
        }
        return L.INSTANCE;
    }
}

