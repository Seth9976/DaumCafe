package androidx.compose.material3.internal;

import androidx.compose.animation.core.e;
import androidx.compose.foundation.interaction.b;
import androidx.compose.foundation.interaction.f;
import androidx.compose.foundation.interaction.i;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.r;

public final class x {
    public static final x INSTANCE;

    static {
        x.INSTANCE = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final e incomingAnimationSpecForInteraction(l l0) {
        if(l0 instanceof r) {
            return y.access$getDefaultIncomingSpec$p();
        }
        if(l0 instanceof b) {
            return y.access$getDefaultIncomingSpec$p();
        }
        if(l0 instanceof i) {
            return y.access$getDefaultIncomingSpec$p();
        }
        return l0 instanceof f ? y.access$getDefaultIncomingSpec$p() : null;
    }

    public final e outgoingAnimationSpecForInteraction(l l0) {
        if(l0 instanceof r) {
            return y.access$getDefaultOutgoingSpec$p();
        }
        if(l0 instanceof b) {
            return y.access$getDefaultOutgoingSpec$p();
        }
        if(l0 instanceof i) {
            return y.access$getHoveredOutgoingSpec$p();
        }
        return l0 instanceof f ? y.access$getDefaultOutgoingSpec$p() : null;
    }
}

