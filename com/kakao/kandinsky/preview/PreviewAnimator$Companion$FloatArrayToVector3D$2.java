package com.kakao.kandinsky.preview;

import U7.l;
import androidx.compose.animation.core.k;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0006\u001A\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/k;", "it", "Lkotlin/Triple;", "", "invoke", "(Landroidx/compose/animation/core/k;)Lkotlin/Triple;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class PreviewAnimator.Companion.FloatArrayToVector3D.2 extends Lambda implements l {
    public static final PreviewAnimator.Companion.FloatArrayToVector3D.2 INSTANCE;

    static {
        PreviewAnimator.Companion.FloatArrayToVector3D.2.INSTANCE = new PreviewAnimator.Companion.FloatArrayToVector3D.2();
    }

    public PreviewAnimator.Companion.FloatArrayToVector3D.2() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((k)object0));
    }

    public final Triple invoke(k k0) {
        A.checkNotNullParameter(k0, "it");
        return new Triple(k0.getV1(), k0.getV2(), k0.getV3());
    }
}

