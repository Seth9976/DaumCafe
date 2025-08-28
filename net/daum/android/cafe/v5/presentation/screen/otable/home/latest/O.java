package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import U7.p;
import kotlin.L;
import net.daum.android.cafe.v5.domain.feature.d;
import net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OcafePostFavoriteGuidePopupComposeView;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.h;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.q;
import net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.y;
import net.daum.android.cafe.v5.presentation.screen.view.CafeComposeView;
import net.daum.android.cafe.v5.presentation.screen.view.CafePagerIndicatorComposeView;
import net.daum.android.cafe.v5.presentation.screen.view.CafeSwitchComposeView;
import net.daum.android.cafe.v5.presentation.screen.view.CafeTab2DepthLayoutComposeView;
import net.daum.android.cafe.v5.presentation.screen.view.OcafeInputTextLayoutComposeView;
import net.daum.android.cafe.widget.cafelayout.tabbar.CafeBottomTabBarComposeView;
import rd.a;

public final class o implements p {
    public final int b;
    public final int c;
    public final Object d;

    public o(Object object0, int v, int v1) {
        this.b = v1;
        this.d = object0;
        this.c = v;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        Object object2 = this.d;
        int v = this.c;
        ((Integer)object1).intValue();
        switch(this.b) {
            case 0: {
                ((OtableLatestPostFragment)object2).ComposeView(((androidx.compose.runtime.o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
                return L.INSTANCE;
            }
            case 1: {
                ((OtablePopularPostFragment)object2).ComposeView(((androidx.compose.runtime.o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
                return L.INSTANCE;
            }
            case 2: {
                ((OcafePostFavoriteGuidePopupComposeView)object2).Content(((androidx.compose.runtime.o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
                return L.INSTANCE;
            }
            case 3: {
                ((OtableSearchCommentsResultFragment)object2).ComposeView(((androidx.compose.runtime.o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
                return L.INSTANCE;
            }
            case 4: {
                ((OtableSearchPostsResultFragment)object2).ComposeView(((androidx.compose.runtime.o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
                return L.INSTANCE;
            }
            case 5: {
                q.ErrorDesc(((h)object2), ((androidx.compose.runtime.o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
                return L.INSTANCE;
            }
            case 6: {
                y.a(((String)object2), ((androidx.compose.runtime.o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
                return L.INSTANCE;
            }
            case 7: {
                ((CafeComposeView)object2).Content(((androidx.compose.runtime.o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
                return L.INSTANCE;
            }
            case 8: {
                ((CafePagerIndicatorComposeView)object2).Content(((androidx.compose.runtime.o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
                return L.INSTANCE;
            }
            case 9: {
                ((CafeSwitchComposeView)object2).Content(((androidx.compose.runtime.o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
                return L.INSTANCE;
            }
            case 10: {
                ((CafeTab2DepthLayoutComposeView)object2).Content(((androidx.compose.runtime.o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
                return L.INSTANCE;
            }
            case 11: {
                ((OcafeInputTextLayoutComposeView)object2).Content(((androidx.compose.runtime.o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
                return L.INSTANCE;
            }
            case 12: {
                a.OtableRestrictedHomeBottomTabBar(((d)object2), ((androidx.compose.runtime.o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
                return L.INSTANCE;
            }
            default: {
                ((CafeBottomTabBarComposeView)object2).Content(((androidx.compose.runtime.o)object0), (v | 1) & -920350135 | ((0x24924924 & (v | 1)) >> 1 | 306783378 & (v | 1)) | (306783378 & (v | 1)) << 1 & (0x24924924 & (v | 1)));
                return L.INSTANCE;
            }
        }
    }
}

