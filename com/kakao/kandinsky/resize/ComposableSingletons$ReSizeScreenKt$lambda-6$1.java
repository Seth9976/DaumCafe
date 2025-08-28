package com.kakao.kandinsky.resize;

import U7.p;
import Z.g;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.Z;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.b0;
import com.kakao.kandinsky.core.designsystem.R.drawable;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.ReSizeScreenKt.lambda-6.1 extends Lambda implements p {
    public static final ComposableSingletons.ReSizeScreenKt.lambda-6.1 INSTANCE;

    static {
        ComposableSingletons.ReSizeScreenKt.lambda-6.1.INSTANCE = new ComposableSingletons.ReSizeScreenKt.lambda-6.1();
    }

    public ComposableSingletons.ReSizeScreenKt.lambda-6.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((o)object0), ((Number)object1).intValue());
        return L.INSTANCE;
    }

    public final void invoke(o o0, int v) {
        if((v & 11) == 2 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        IconKt.Icon-ww6aTOc(g.painterResource(drawable.icon_action_confirm, o0, 0), null, null, ((b0)((s)o0).consume(Z.getLocalContentColor())).unbox-impl(), ((s)o0), 56, 4);
    }
}

