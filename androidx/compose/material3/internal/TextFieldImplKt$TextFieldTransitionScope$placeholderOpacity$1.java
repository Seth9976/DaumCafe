package androidx.compose.material3.internal;

import U7.q;
import androidx.compose.animation.core.G;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.u0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u000B¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/u0;", "Landroidx/compose/material3/internal/InputPhase;", "Landroidx/compose/animation/core/H;", "", "invoke", "(Landroidx/compose/animation/core/u0;Landroidx/compose/runtime/o;I)Landroidx/compose/animation/core/H;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class TextFieldImplKt.TextFieldTransitionScope.placeholderOpacity.1 extends Lambda implements q {
    public static final TextFieldImplKt.TextFieldTransitionScope.placeholderOpacity.1 INSTANCE;

    static {
        TextFieldImplKt.TextFieldTransitionScope.placeholderOpacity.1.INSTANCE = new TextFieldImplKt.TextFieldTransitionScope.placeholderOpacity.1();
    }

    public TextFieldImplKt.TextFieldTransitionScope.placeholderOpacity.1() {
        super(3);
    }

    public final H invoke(u0 u00, o o0, int v) {
        H h0;
        ((s)o0).startReplaceGroup(0xBB2D40BC);
        InputPhase inputPhase0 = InputPhase.Focused;
        InputPhase inputPhase1 = InputPhase.UnfocusedEmpty;
        if(u00.isTransitioningTo(inputPhase0, inputPhase1)) {
            h0 = f.tween$default(67, 0, G.getLinearEasing(), 2, null);
        }
        else if(u00.isTransitioningTo(inputPhase1, inputPhase0) || u00.isTransitioningTo(InputPhase.UnfocusedNotEmpty, inputPhase1)) {
            h0 = f.tween(83, 67, G.getLinearEasing());
        }
        else {
            h0 = f.spring$default(0.0f, 0.0f, null, 7, null);
        }
        ((s)o0).endReplaceGroup();
        return h0;
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((u0)object0), ((o)object1), ((Number)object2).intValue());
    }
}

