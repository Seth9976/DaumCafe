package com.kakao.kandinsky.designsystem.common;

import U7.r;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\u000B¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "isSelected", "", "index", "Lkotlin/L;", "invoke", "(ZILandroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.ItemSliderKt.lambda-4.1 extends Lambda implements r {
    public static final ComposableSingletons.ItemSliderKt.lambda-4.1 INSTANCE;

    static {
        ComposableSingletons.ItemSliderKt.lambda-4.1.INSTANCE = new ComposableSingletons.ItemSliderKt.lambda-4.1();
    }

    public ComposableSingletons.ItemSliderKt.lambda-4.1() {
        super(4);
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
        return L.INSTANCE;
    }

    public final void invoke(boolean z, int v, o o0, int v1) {
        if((v1 & 641) == 0x80 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), b0.Companion.getBlue-0d7_KjU(), null, 2, null), o0, 6);
    }
}

