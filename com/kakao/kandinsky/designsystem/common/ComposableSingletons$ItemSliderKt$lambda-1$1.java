package com.kakao.kandinsky.designsystem.common;

import U7.r;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\u000B¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "isSelected", "", "index", "Lkotlin/L;", "invoke", "(ZILandroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.ItemSliderKt.lambda-1.1 extends Lambda implements r {
    public static final ComposableSingletons.ItemSliderKt.lambda-1.1 INSTANCE;

    static {
        ComposableSingletons.ItemSliderKt.lambda-1.1.INSTANCE = new ComposableSingletons.ItemSliderKt.lambda-1.1();
    }

    public ComposableSingletons.ItemSliderKt.lambda-1.1() {
        super(4);
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
        return L.INSTANCE;
    }

    public final void invoke(boolean z, int v, o o0, int v1) {
        if((((v1 & 0x70) == 0 ? v1 | (((s)o0).changed(v) ? 0x20 : 16) : v1) & 721) == 0x90 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        TextKt.Text--4IGK_g(String.valueOf(v), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, o0, 0, 0, 0x1FFFE);
    }
}

