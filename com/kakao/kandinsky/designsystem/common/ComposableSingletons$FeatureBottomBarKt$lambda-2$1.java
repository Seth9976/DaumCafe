package com.kakao.kandinsky.designsystem.common;

import U7.p;
import Z.g;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import com.kakao.kandinsky.core.designsystem.R.drawable;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "(Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.FeatureBottomBarKt.lambda-2.1 extends Lambda implements p {
    public static final ComposableSingletons.FeatureBottomBarKt.lambda-2.1 INSTANCE;

    static {
        ComposableSingletons.FeatureBottomBarKt.lambda-2.1.INSTANCE = new ComposableSingletons.FeatureBottomBarKt.lambda-2.1();
    }

    public ComposableSingletons.FeatureBottomBarKt.lambda-2.1() {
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
        IconKt.Icon-ww6aTOc(g.painterResource(drawable.icon_action_multiple, o0, 0), null, null, 0L, o0, 56, 12);
    }
}

