package com.kakao.kandinsky.preview;

import U7.l;
import androidx.compose.animation.core.k;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u00032\u0018\u0010\u0002\u001A\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Triple;", "", "it", "Landroidx/compose/animation/core/k;", "invoke", "(Lkotlin/Triple;)Landroidx/compose/animation/core/k;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class PreviewAnimator.Companion.FloatArrayToVector3D.1 extends Lambda implements l {
    public static final PreviewAnimator.Companion.FloatArrayToVector3D.1 INSTANCE;

    static {
        PreviewAnimator.Companion.FloatArrayToVector3D.1.INSTANCE = new PreviewAnimator.Companion.FloatArrayToVector3D.1();
    }

    public PreviewAnimator.Companion.FloatArrayToVector3D.1() {
        super(1);
    }

    public final k invoke(Triple triple0) {
        A.checkNotNullParameter(triple0, "it");
        return new k(((Number)triple0.getFirst()).floatValue(), ((Number)triple0.getSecond()).floatValue(), ((Number)triple0.getThird()).floatValue());
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((Triple)object0));
    }
}

