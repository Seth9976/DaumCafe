package Wc;

import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.composable.common.D;

public final class a implements p {
    public final int b;
    public final int c;
    public final U7.a d;
    public final int e;

    public a(int v, int v1, U7.a a0, int v2) {
        this.b = v2;
        this.c = v;
        this.d = a0;
        this.e = v1;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        if(this.b != 0) {
            D.CafeCommentCountButton(this.c, this.d, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
            return L.INSTANCE;
        }
        e.HomeArticleCommentButton(this.c, this.d, ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)));
        return L.INSTANCE;
    }
}

