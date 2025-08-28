package net.daum.android.cafe.v5.presentation.screen.home.composable.item;

import U7.l;
import U7.p;
import androidx.compose.runtime.o;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem;

public final class x implements p {
    public final int b;
    public final HomeCategoryPopularArticleItem c;
    public final l d;
    public final l e;
    public final int f;

    public x(HomeCategoryPopularArticleItem homeCategoryPopularArticleItem0, l l0, l l1, int v, int v1) {
        this.b = v1;
        this.c = homeCategoryPopularArticleItem0;
        this.d = l0;
        this.e = l1;
        this.f = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        ((Integer)object1).intValue();
        if(this.b != 0) {
            A.c(this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
            return L.INSTANCE;
        }
        A.HomeCategoryPopularListItem(this.c, this.d, this.e, ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
        return L.INSTANCE;
    }
}

