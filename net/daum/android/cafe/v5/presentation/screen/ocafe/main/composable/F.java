package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.OcafeGuidance;

public final class f implements p {
    public final w b;
    public final boolean c;
    public final boolean d;
    public final OcafeGuidance e;
    public final int f;
    public final int g;

    public f(w w0, boolean z, boolean z1, OcafeGuidance ocafeGuidance0, int v, int v1) {
        super();
        this.b = w0;
        this.c = z;
        this.d = z1;
        this.e = ocafeGuidance0;
        this.f = v;
        this.g = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        g.OcafeMainGuidanceItem(this.b, this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
        return L.INSTANCE;
    }
}

