package me.saket.telephoto.zoomable;

import O.r;
import androidx.compose.ui.a;
import androidx.compose.ui.layout.B;
import kotlin.f;

public final class j {
    public static final j a;

    static {
        j.a = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final m scaledInsideAndCenterAligned-iaC8Vc4(r r0) {
        return r0 != null && r0.unbox-impl() != r.Companion.getUnspecified-NH-jbRc() ? new g(r0.unbox-impl(), B.Companion.getInside(), androidx.compose.ui.g.Companion.getCenter(), null) : l.INSTANCE;
    }

    public final m unscaledAndTopLeftAligned-iaC8Vc4(r r0) {
        return r0 != null && r0.unbox-impl() != r.Companion.getUnspecified-NH-jbRc() ? new g(r0.unbox-impl(), B.Companion.getNone(), a.INSTANCE.getTopLeft(), null) : l.INSTANCE;
    }

    @f
    public final m unscaledAndTopStartAligned-iaC8Vc4(r r0) {
        return this.unscaledAndTopLeftAligned-iaC8Vc4(r0);
    }
}

