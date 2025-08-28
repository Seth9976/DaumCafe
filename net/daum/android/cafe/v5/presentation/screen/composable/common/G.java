package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.q;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.C;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.X0;
import androidx.compose.foundation.layout.i1;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class g implements q {
    public final int b;
    public final Painter c;
    public final String d;

    public g(Painter painter0, String s, int v) {
        this.b = v;
        this.c = painter0;
        this.d = s;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((C)object0), "$this$CafeBadgedBox");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                IconKt.Icon-ww6aTOc(this.c, this.d, null, 0L, ((o)object1), 0, 12);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((X0)object0), "$this$CafeBottomTabBarButton");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                IconKt.Icon-ww6aTOc(this.c, "", null, 0L, ((o)object1), 0x30, 12);
                i1.Spacer(SizeKt.width-3ABfNKs(w.Companion, 2.0f), ((o)object1), 6);
                w w0 = PaddingKt.padding-qDBjuR0$default(w.Companion, 0.0f, 1.0f, 0.0f, 0.0f, 13, null);
                TextKt.Text--4IGK_g(this.d, w0, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, ((o)object1), 0x30, 0xC00, 0x1DFFC);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((C)object0), "$this$CafeNavigationButton");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                ImageKt.Image(this.c, this.d, null, null, null, 0.0f, null, ((o)object1), 0, 0x7C);
                return L.INSTANCE;
            }
        }
    }
}

