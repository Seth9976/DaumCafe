package com.kakao.kandinsky.textedit.ui;

import B.j;
import B.k;
import U7.r;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0001\u001A\u00020\u00002\u0006\u0010\u0003\u001A\u00020\u0002H\u000B¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "<anonymous parameter 0>", "", "index", "Lkotlin/L;", "invoke", "(ZILandroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.ColorPanelKt.lambda-1.1 extends Lambda implements r {
    public static final ComposableSingletons.ColorPanelKt.lambda-1.1 INSTANCE;

    static {
        ComposableSingletons.ColorPanelKt.lambda-1.1.INSTANCE = new ComposableSingletons.ColorPanelKt.lambda-1.1();
    }

    public ComposableSingletons.ColorPanelKt.lambda-1.1() {
        super(4);
    }

    @Override  // U7.r
    public Object invoke(Object object0, Object object1, Object object2, Object object3) {
        this.invoke(((Boolean)object0).booleanValue(), ((Number)object1).intValue(), ((o)object2), ((Number)object3).intValue());
        return L.INSTANCE;
    }

    public final void invoke(boolean z, int v, o o0, int v1) {
        if((v1 & 0x70) == 0) {
            v1 |= (((s)o0).changed(v) ? 0x20 : 16);
        }
        if((v1 & 721) == 0x90 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        PaletteColor paletteColor0 = (PaletteColor)ColorPanelKt.PALETTE_COLOR_LIST.get(v);
        j j0 = k.RoundedCornerShape-0680j_4(14.0f);
        w w0 = w.Companion;
        w w1 = SizeKt.fillMaxSize$default(w0, 0.0f, 1, null);
        androidx.compose.foundation.r r0 = paletteColor0.getBorder();
        if(r0 != null) {
            w w2 = p.border(w0, r0, j0);
            if(w2 != null) {
                w0 = w2;
            }
        }
        BoxKt.Box(BackgroundKt.background-bw27NRU(w1.then(w0), paletteColor0.getColorValue-0d7_KjU(), j0), o0, 0);
    }
}

