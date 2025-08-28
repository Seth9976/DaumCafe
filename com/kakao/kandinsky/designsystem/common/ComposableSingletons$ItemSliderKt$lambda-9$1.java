package com.kakao.kandinsky.designsystem.common;

import U7.q;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\u000B¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lkotlin/L;", "invoke", "(ILandroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.ItemSliderKt.lambda-9.1 extends Lambda implements q {
    public static final ComposableSingletons.ItemSliderKt.lambda-9.1 INSTANCE;

    static {
        ComposableSingletons.ItemSliderKt.lambda-9.1.INSTANCE = new ComposableSingletons.ItemSliderKt.lambda-9.1();
    }

    public ComposableSingletons.ItemSliderKt.lambda-9.1() {
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((Number)object0).intValue(), ((o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(int v, o o0, int v1) {
        if((v1 & 81) == 16 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
        }
    }
}

