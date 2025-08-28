package Wc;

import Tc.n;
import Tc.v;
import U7.a;
import U7.l;
import U7.p;
import U7.q;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.r;
import androidx.compose.material3.I0;
import androidx.compose.runtime.o;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.w;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.h;
import ld.g;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.RankingPopularTable;
import net.daum.android.cafe.v5.presentation.model.UserSideMenu;
import net.daum.android.cafe.v5.presentation.screen.composable.common.D;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.OcafeTableExploreContentsKt;
import net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable.G;

public final class c implements p {
    public final int b;
    public final w c;
    public final boolean d;
    public final Object e;
    public final int f;
    public final int g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;

    public c(w w0, n n0, boolean z, l l0, a a0, a a1, p p0, int v, int v1) {
        this.b = 7;
        super();
        this.c = w0;
        this.i = n0;
        this.d = z;
        this.j = l0;
        this.e = a0;
        this.k = a1;
        this.h = p0;
        this.f = v;
        this.g = v1;
    }

    public c(w w0, p p0, p p1, p p2, p p3, boolean z, a a0, int v, int v1) {
        this.b = 0;
        super();
        this.c = w0;
        this.h = p0;
        this.i = p1;
        this.j = p2;
        this.k = p3;
        this.d = z;
        this.e = a0;
        this.f = v;
        this.g = v1;
    }

    public c(w w0, Object object0, Object object1, boolean z, Object object2, Object object3, Object object4, int v, int v1, int v2) {
        this.b = v2;
        this.c = w0;
        this.h = object0;
        this.i = object1;
        this.d = z;
        this.j = object2;
        this.k = object3;
        this.e = object4;
        this.f = v;
        this.g = v1;
        super();
    }

    public c(w w0, Object object0, boolean z, Object object1, Object object2, Object object3, h h0, int v, int v1, int v2) {
        this.b = v2;
        this.c = w0;
        this.h = object0;
        this.d = z;
        this.i = object1;
        this.j = object2;
        this.k = object3;
        this.e = h0;
        this.f = v;
        this.g = v1;
        super();
    }

    public c(w w0, String s, String s1, String s2, boolean z, a a0, q q0, int v, int v1) {
        this.b = 1;
        super();
        this.c = w0;
        this.h = s;
        this.i = s1;
        this.j = s2;
        this.d = z;
        this.e = a0;
        this.k = q0;
        this.f = v;
        this.g = v1;
    }

    public c(w w0, List list0, String s, boolean z, a a0, a a1, p p0, int v, int v1) {
        this.b = 2;
        super();
        this.c = w0;
        this.i = list0;
        this.j = s;
        this.d = z;
        this.e = a0;
        this.k = a1;
        this.h = p0;
        this.f = v;
        this.g = v1;
    }

    public c(w w0, boolean z, RankingPopularTable rankingPopularTable0, l l0, l l1, p p0, p p1, int v, int v1) {
        this.b = 8;
        super();
        this.c = w0;
        this.d = z;
        this.j = rankingPopularTable0;
        this.k = l0;
        this.e = l1;
        this.h = p0;
        this.i = p1;
        this.f = v;
        this.g = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                e.HomeArticleListItem(this.c, ((p)this.h), ((p)this.i), ((p)this.j), ((p)this.k), this.d, ((a)this.e), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                Xc.c.CertifiedTableContent(this.c, ((String)this.h), ((String)this.i), ((String)this.j), this.d, ((a)this.e), ((q)this.k), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 2: {
                ((Integer)object1).intValue();
                kd.a.OtableFilteredPostItem(this.c, ((List)this.i), ((String)this.j), this.d, ((a)this.e), ((a)this.k), ((p)this.h), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 3: {
                ((Integer)object1).intValue();
                g.OtableLatestPostListItem(this.c, ((LatestPost)this.h), this.d, ((l)this.i), ((l)this.j), ((l)this.k), ((l)this.e), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 4: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.composable.common.e.CafeCircleAsyncImage(this.c, this.h, ((Integer)this.i), this.d, ((String)this.j), ((B)this.k), ((r)this.e), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 5: {
                ((Integer)object1).intValue();
                D.CafeImageButton(this.c, ((Painter)this.h), this.d, ((String)this.i), ((I0)this.j), ((d0)this.k), ((a)this.e), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 6: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.drawer.composable.n.SideMenuItemList(this.c, ((UserSideMenu)this.h), ((v)this.i), this.d, ((Map)this.j), ((LazyListState)this.k), ((l)this.e), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            case 7: {
                ((Integer)object1).intValue();
                OcafeTableExploreContentsKt.OcafeTableExploreContents(this.c, ((n)this.i), this.d, ((l)this.j), ((a)this.e), ((a)this.k), ((p)this.h), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                G.OcafeRankingPopularTableItem(this.c, this.d, ((RankingPopularTable)this.j), ((l)this.k), ((l)this.e), ((p)this.h), ((p)this.i), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)), this.g);
                return L.INSTANCE;
            }
        }
    }
}

