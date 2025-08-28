package com.kakao.kandinsky.core.kdphoto;

import U7.a;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.d;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.b;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class Signature.Companion.1 extends Lambda implements a {
    public static final Signature.Companion.1 INSTANCE;

    static {
        Signature.Companion.1.INSTANCE = new Signature.Companion.1();
    }

    public Signature.Companion.1() {
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final b invoke() {
        return new SealedClassSerializer("com.kakao.kandinsky.core.kdphoto.Signature", G.getOrCreateKotlinClass(Signature.class), new d[]{G.getOrCreateKotlinClass(Image.class), G.getOrCreateKotlinClass(Text.class)}, new b[]{.serializer.INSTANCE, com.kakao.kandinsky.core.kdphoto.Signature.Text..serializer.INSTANCE}, new Annotation[0]);
    }
}

