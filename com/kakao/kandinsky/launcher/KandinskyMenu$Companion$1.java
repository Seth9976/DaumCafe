package com.kakao.kandinsky.launcher;

import U7.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.b;
import kotlinx.serialization.internal.C;

@Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
final class KandinskyMenu.Companion.1 extends Lambda implements a {
    public static final KandinskyMenu.Companion.1 INSTANCE;

    static {
        KandinskyMenu.Companion.1.INSTANCE = new KandinskyMenu.Companion.1();
    }

    public KandinskyMenu.Companion.1() {
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final b invoke() {
        return C.createSimpleEnumSerializer("com.kakao.kandinsky.launcher.KandinskyMenu", KandinskyMenu.values());
    }
}

