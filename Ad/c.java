package ad;

import Fa.u;
import Z.g;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.CategoryTypeModel;
import net.daum.android.cafe.v5.presentation.screen.composable.common.w0;

public abstract class c {
    public static final void TableExploreTab(w w0, String s, CategoryTypeModel categoryTypeModel0, boolean z, o o0, int v, int v1) {
        w w1;
        CategoryTypeModel categoryTypeModel1;
        int v2;
        A.checkNotNullParameter(s, "text");
        o o1 = ((s)o0).startRestartGroup(-601535197);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changed((categoryTypeModel0 == null ? -1 : categoryTypeModel0.ordinal())) ? 0x100 : 0x80);
        }
        if((v & 0xC00) == 0) {
            v2 |= (((s)o1).changed(z) ? 0x800 : 0x400);
        }
        if((v2 & 0x493) != 1170 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            CategoryTypeModel categoryTypeModel2 = (v1 & 4) == 0 ? categoryTypeModel0 : null;
            w1 = w2;
            w0.CafeSelectableChip-xBv1rpU(SizeKt.widthIn-VpY3zN4(w2, 90.0f, 187.0f), z, ud.c.INSTANCE.getColors(o1, 6).getBtnWhite(o1, 0), ud.c.INSTANCE.getColors(o1, 6).getBtnRed(o1, 0), ud.c.INSTANCE.getColors(o1, 6).getType1(o1, 0), ud.c.INSTANCE.getColors(o1, 6).getTypeOnlyWhite(o1, 0), null, b.rememberComposableLambda(0x66F5DE48, true, new a(categoryTypeModel2, z, s, 0), o1, 54), o1, v2 >> 6 & 0x70 | 0xC00000, 0x40);
            categoryTypeModel1 = categoryTypeModel2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            categoryTypeModel1 = categoryTypeModel0;
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new u(w1, s, categoryTypeModel1, z, v, v1));
        }
    }

    public static final void a(int v, o o0, int v1) {
        o o1 = ((s)o0).startRestartGroup(-1805658052);
        int v2 = (v1 & 6) == 0 ? (((s)o1).changed(v) ? 4 : 2) | v1 : v1;
        if((v2 & 3) != 2 || !((s)o1).getSkipping()) {
            w w0 = SizeKt.height-3ABfNKs(w.Companion, 18.0f);
            ImageKt.Image(g.painterResource(v, o1, v2 & 14), null, w0, null, null, 0.0f, null, o1, 0x1B0, 120);
            i1.Spacer(SizeKt.width-3ABfNKs(w.Companion, 4.0f), o1, 6);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Wc.s(v, v1, 1));
        }
    }
}

