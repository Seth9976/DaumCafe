package hd;

import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.o;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.h;
import net.daum.android.cafe.activity.search.result.error.SearchResultErrorAcceptor.ErrorType;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.presentation.screen.composable.common.lazy.CafeLazyColumnKt;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.D;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.C;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreScreenKt;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.composable.e;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.j;
import net.daum.android.cafe.v5.presentation.screen.otable.details.v;
import net.daum.android.cafe.v5.presentation.screen.otable.search.composable.A;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class a implements p {
    public final int b;
    public final Object c;
    public final int d;
    public final int e;
    public final Object f;
    public final Object g;
    public final h h;
    public final h i;
    public final h j;

    public a(w w0, C c0, U7.a a0, U7.a a1, p p0, q q0, int v, int v1) {
        this.b = 3;
        super();
        this.c = w0;
        this.f = c0;
        this.h = a0;
        this.i = a1;
        this.g = p0;
        this.j = q0;
        this.d = v;
        this.e = v1;
    }

    public a(Object object0, Object object1, Object object2, h h0, h h1, h h2, int v, int v1, int v2) {
        this.b = v2;
        this.c = object0;
        this.f = object1;
        this.g = object2;
        this.h = h0;
        this.i = h1;
        this.j = h2;
        this.d = v;
        this.e = v1;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                c.CafeSearchErrorLayout(((w)this.c), ((String)this.f), ((SearchResultErrorAcceptor.ErrorType)this.g), ((U7.a)this.h), ((U7.a)this.i), ((U7.a)this.j), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                CafeLazyColumnKt.CafeLazyColumn(((w)this.c), ((LazyListState)this.f), ((CafeAsyncState)this.g), ((l)this.h), ((q)this.i), ((p)this.j), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
                return L.INSTANCE;
            }
            case 2: {
                ((Integer)object1).intValue();
                D.OcafeTableListItem(((w)this.c), ((O0)this.f), ((q)this.g), ((p)this.h), ((p)this.i), ((p)this.j), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
                return L.INSTANCE;
            }
            case 3: {
                ((Integer)object1).intValue();
                OcafeTableExploreScreenKt.OcafeTableExploreScreen(((w)this.c), ((C)this.f), ((U7.a)this.h), ((U7.a)this.i), ((p)this.g), ((q)this.j), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
                return L.INSTANCE;
            }
            case 4: {
                ((Integer)object1).intValue();
                e.OcafeProfileCommentListScreen(((w)this.c), ((j)this.f), ((LazyListState)this.g), ((U7.a)this.h), ((U7.a)this.i), ((l)this.j), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
                return L.INSTANCE;
            }
            case 5: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.otable.details.composable.c.OtableSuspendProfileListScreen(((w)this.c), ((v)this.f), ((LazyListState)this.g), ((U7.a)this.h), ((l)this.i), ((l)this.j), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
                return L.INSTANCE;
            }
            case 6: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.otable.details.composable.c.OtableSuspendProfileListContent(((w)this.c), ((Tc.l)this.f), ((LazyListState)this.g), ((U7.a)this.h), ((l)this.i), ((l)this.j), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
                return L.INSTANCE;
            }
            case 7: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.otable.home.popular.o.OtablePopularPostScreen(((w)this.c), ((net.daum.android.cafe.v5.presentation.screen.otable.home.popular.p)this.f), ((CafeScrollableState)this.g), ((U7.a)this.h), ((U7.a)this.i), ((l)this.j), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                A.OtableSearchErrorContent(((ErrorLayoutType)this.c), ((String)this.f), ((SearchResultErrorAcceptor.ErrorType)this.g), ((U7.a)this.h), ((U7.a)this.i), ((U7.a)this.j), ((o)object0), (this.d | 1) & -920350135 | ((0x24924924 & (this.d | 1)) >> 1 | 306783378 & (this.d | 1)) | (306783378 & (this.d | 1)) << 1 & (0x24924924 & (this.d | 1)), this.e);
                return L.INSTANCE;
            }
        }
    }
}

