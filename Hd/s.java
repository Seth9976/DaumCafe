package hd;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.a1;
import androidx.compose.runtime.o;
import androidx.compose.ui.text.i;
import androidx.compose.ui.w;
import kotlin.L;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.v5.domain.feature.r;
import net.daum.android.cafe.v5.domain.model.OcafeSearchShotResultOrder;
import net.daum.android.cafe.v5.presentation.model.Shot;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableInfo;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;
import net.daum.android.cafe.v5.presentation.screen.composable.cafe.CafeFavoriteKt;
import net.daum.android.cafe.v5.presentation.screen.composable.cafe.d;
import net.daum.android.cafe.v5.presentation.screen.composable.common.O;
import net.daum.android.cafe.v5.presentation.screen.composable.common.d0;
import net.daum.android.cafe.v5.presentation.screen.composable.common.p0;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.z;
import net.daum.android.cafe.v5.presentation.screen.drawer.composable.v;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.b0;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryScreenKt;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.q;
import net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.y;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class s implements p {
    public final int b;
    public final Object c;
    public final Object d;
    public final int e;
    public final int f;
    public final Object g;

    public s(int v, Object object0, int v1, Object object1, int v2, Object object2) {
        this.b = v2;
        this.c = object0;
        this.g = object1;
        this.d = object2;
        this.e = v;
        this.f = v1;
        super();
    }

    public s(w w0, int v, OcafeSearchShotResultOrder ocafeSearchShotResultOrder0, l l0, int v1) {
        this.b = 11;
        super();
        this.c = w0;
        this.e = v;
        this.g = ocafeSearchShotResultOrder0;
        this.d = l0;
        this.f = v1;
    }

    public s(w w0, String s, int v, a a0, int v1) {
        this.b = 9;
        super();
        this.c = w0;
        this.g = s;
        this.e = v;
        this.d = a0;
        this.f = v1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        switch(this.b) {
            case 0: {
                ((Integer)object1).intValue();
                t.SuggestShotQueriesContent(((w)this.c), ((r)this.g), ((l)this.d), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 1: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.activity.search.main.l.SearchTrendList(((w)this.c), ((HomeTrendKeywordItem)this.g), ((l)this.d), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 2: {
                ((Integer)object1).intValue();
                d.CafeErrorLayout(((w)this.c), ((ErrorLayoutType)this.g), ((l)this.d), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 3: {
                ((Integer)object1).intValue();
                CafeFavoriteKt.CafeFavoriteButton(((w)this.c), ((FavoriteState)this.g), ((a)this.d), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 4: {
                ((Integer)object1).intValue();
                O.CafeDropdownMenuItem(((a1)this.c), ((p)this.g), ((a)this.d), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 5: {
                ((Integer)object1).intValue();
                d0.CafeMainTabBar(((w)this.c), ((net.daum.android.cafe.v5.domain.feature.d)this.g), ((p)this.d), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 6: {
                ((Integer)object1).intValue();
                p0.CafeNumberPicker(((w)this.c), ((String)this.g), ((l)this.d), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 7: {
                ((Integer)object1).intValue();
                z.OcafeSortingItem(((w)this.c), ((O0)this.g), ((i)this.d), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 8: {
                ((Integer)object1).intValue();
                v.SideMenuTopBar(((w)this.c), ((a)this.g), ((a)this.d), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 9: {
                ((Integer)object1).getClass();
                b0.a(((w)this.c), ((String)this.g), this.e, ((a)this.d), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
                return L.INSTANCE;
            }
            case 10: {
                ((Integer)object1).intValue();
                OcafeSearchShotQueryScreenKt.OcafeSearchShotQueryRoute(((OcafeSearchShotQueryViewModel)this.c), ((String)this.g), ((l)this.d), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 11: {
                ((Integer)object1).getClass();
                net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.l.b(((w)this.c), this.e, ((OcafeSearchShotResultOrder)this.g), ((l)this.d), ((o)object0), (this.f | 1) & -920350135 | ((0x24924924 & (this.f | 1)) >> 1 | 306783378 & (this.f | 1)) | (306783378 & (this.f | 1)) << 1 & (0x24924924 & (this.f | 1)));
                return L.INSTANCE;
            }
            case 12: {
                ((Integer)object1).intValue();
                q.ShotItem(((w)this.c), ((Shot)this.g), ((l)this.d), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            case 13: {
                ((Integer)object1).intValue();
                net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.v.WriteSelectTableItem(((w)this.c), ((WriteSelectTableInfo)this.g), ((l)this.d), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
            default: {
                ((Integer)object1).intValue();
                y.WriteSelectTableList(((WriteSelectTableItem)this.c), ((LazyListState)this.g), ((p)this.d), ((o)object0), (this.e | 1) & -920350135 | ((0x24924924 & (this.e | 1)) >> 1 | 306783378 & (this.e | 1)) | (306783378 & (this.e | 1)) << 1 & (0x24924924 & (this.e | 1)), this.f);
                return L.INSTANCE;
            }
        }
    }
}

