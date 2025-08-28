package net.daum.android.cafe.v5.presentation.screen.composable.ocafe;

import U7.a;
import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.J;

public final class v implements p {
    public final int b;
    public final w c;
    public final String d;
    public final String e;
    public final a f;
    public final int g;
    public final int h;

    public v(w w0, String s, String s1, a a0, int v, int v1, int v2) {
        this.b = v2;
        this.c = w0;
        this.d = s;
        this.e = s1;
        this.f = a0;
        this.g = v;
        this.h = v1;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.composable.ocafe.w.OcafeFilterButton(this.c, this.d, this.e, this.f, ((o)object0), (this.g | 1) & -920350135 | ((0x24924924 & (this.g | 1)) >> 1 | 306783378 & (this.g | 1)) | (306783378 & (this.g | 1)) << 1 & (0x24924924 & (this.g | 1)), this.h);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                A.OcafeTableCommentBlindItem(this.c, this.d, this.e, this.f, ((o)object0), (this.g | 1) & -920350135 | ((0x24924924 & (this.g | 1)) >> 1 | 306783378 & (this.g | 1)) | (306783378 & (this.g | 1)) << 1 & (0x24924924 & (this.g | 1)), this.h);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                J.RecommendTableGroupTitle(this.c, this.d, this.e, this.f, ((o)object0), (this.g | 1) & -920350135 | ((0x24924924 & (this.g | 1)) >> 1 | 306783378 & (this.g | 1)) | (306783378 & (this.g | 1)) << 1 & (0x24924924 & (this.g | 1)), this.h);
                return L.INSTANCE;
            }
        }
    }
}

