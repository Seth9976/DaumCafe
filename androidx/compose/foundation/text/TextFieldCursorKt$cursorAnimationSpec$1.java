package androidx.compose.foundation.text;

import U7.l;
import androidx.compose.animation.core.U;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/animation/core/U;", "", "Lkotlin/L;", "invoke", "(Landroidx/compose/animation/core/U;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class TextFieldCursorKt.cursorAnimationSpec.1 extends Lambda implements l {
    public static final TextFieldCursorKt.cursorAnimationSpec.1 INSTANCE;

    static {
        TextFieldCursorKt.cursorAnimationSpec.1.INSTANCE = new TextFieldCursorKt.cursorAnimationSpec.1();
    }

    public TextFieldCursorKt.cursorAnimationSpec.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((U)object0));
        return L.INSTANCE;
    }

    public final void invoke(U u0) {
        u0.setDurationMillis(1000);
        u0.at(1.0f, 0);
        u0.at(1.0f, 0x1F3);
        u0.at(0.0f, 500);
        u0.at(0.0f, 999);
    }
}

