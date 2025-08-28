package com.kakao.tv.player.view.cover;

import U7.l;
import androidx.lifecycle.Y;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
final class KakaoTVPreviewDecorView.sam.androidx_lifecycle_Observer.0 implements Y {
    private final l function;

    public KakaoTVPreviewDecorView.sam.androidx_lifecycle_Observer.0(l l0) {
        super();
        this.function = l0;
    }

    @Override  // androidx.lifecycle.Y
    public final void onChanged(Object object0) {
        A.checkNotNullExpressionValue(this.function.invoke(object0), "invoke(...)");
    }
}

