package Wc;

import U7.p;
import U7.r;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.b0;

public final class d implements p {
    public final int b;
    public final int c;
    public final int d;
    public final Object e;

    public d(int v, int v1, int v2, Object object0) {
        this.b = v2;
        this.e = object0;
        this.c = v;
        this.d = v1;
        super();
    }

    public d(int v, r r0, int v1) {
        this.b = 2;
        super();
        this.c = v;
        this.e = r0;
        this.d = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                e.HomeArticleText(((String)this.e), this.c, ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
            case 1: {
                if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                    ((s)(((o)object0))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                ((ComposableLambdaImpl)(((a)this.e))).invoke(((float)this.c), ((float)this.d), ((o)object0), 0);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                b0.m(this.c, ((r)this.e), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)));
                return L.INSTANCE;
            }
        }
    }
}

