package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import Tc.n;
import androidx.compose.animation.j0;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.search.result.error.SearchResultErrorAcceptor.ErrorType;
import net.daum.android.cafe.v5.domain.model.OcafeSearchShotResultOrder;
import net.daum.android.cafe.v5.domain.model.ShotSearchRequestModel;
import net.daum.android.cafe.v5.presentation.base.s;

public final class v implements s {
    public static final int $stable = 8;
    public final String a;
    public final OcafeSearchShotResultOrder b;
    public final int c;
    public final n d;
    public final int e;
    public final List f;
    public final SearchResultErrorAcceptor.ErrorType g;

    public v(String s, OcafeSearchShotResultOrder ocafeSearchShotResultOrder0, int v, n n0, int v1, List list0, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0) {
        A.checkNotNullParameter(s, "searchQuery");
        A.checkNotNullParameter(ocafeSearchShotResultOrder0, "searchSortOrder");
        A.checkNotNullParameter(n0, "searchedItems");
        A.checkNotNullParameter(list0, "searchedRelateShots");
        super();
        this.a = s;
        this.b = ocafeSearchShotResultOrder0;
        this.c = v;
        this.d = n0;
        this.e = v1;
        this.f = list0;
        this.g = searchResultErrorAcceptor$ErrorType0;
    }

    public v(String s, OcafeSearchShotResultOrder ocafeSearchShotResultOrder0, int v, n n0, int v1, List list0, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0, int v2, kotlin.jvm.internal.s s1) {
        this(s, ocafeSearchShotResultOrder0, ((v2 & 4) == 0 ? v : 1), ((v2 & 8) == 0 ? n0 : new n(null, null, 3, null)), ((v2 & 16) == 0 ? v1 : 0), ((v2 & 0x20) == 0 ? list0 : h0.emptyList()), ((v2 & 0x40) == 0 ? searchResultErrorAcceptor$ErrorType0 : null));
    }

    public final String component1() {
        return this.a;
    }

    public final OcafeSearchShotResultOrder component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final n component4() {
        return this.d;
    }

    public final int component5() {
        return this.e;
    }

    public final List component6() {
        return this.f;
    }

    public final SearchResultErrorAcceptor.ErrorType component7() {
        return this.g;
    }

    public final v copy(String s, OcafeSearchShotResultOrder ocafeSearchShotResultOrder0, int v, n n0, int v1, List list0, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0) {
        A.checkNotNullParameter(s, "searchQuery");
        A.checkNotNullParameter(ocafeSearchShotResultOrder0, "searchSortOrder");
        A.checkNotNullParameter(n0, "searchedItems");
        A.checkNotNullParameter(list0, "searchedRelateShots");
        return new v(s, ocafeSearchShotResultOrder0, v, n0, v1, list0, searchResultErrorAcceptor$ErrorType0);
    }

    public static v copy$default(v v0, String s, OcafeSearchShotResultOrder ocafeSearchShotResultOrder0, int v1, n n0, int v2, List list0, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0, int v3, Object object0) {
        if((v3 & 1) != 0) {
            s = v0.a;
        }
        if((v3 & 2) != 0) {
            ocafeSearchShotResultOrder0 = v0.b;
        }
        if((v3 & 4) != 0) {
            v1 = v0.c;
        }
        if((v3 & 8) != 0) {
            n0 = v0.d;
        }
        if((v3 & 16) != 0) {
            v2 = v0.e;
        }
        if((v3 & 0x20) != 0) {
            list0 = v0.f;
        }
        if((v3 & 0x40) != 0) {
            searchResultErrorAcceptor$ErrorType0 = v0.g;
        }
        return v0.copy(s, ocafeSearchShotResultOrder0, v1, n0, v2, list0, searchResultErrorAcceptor$ErrorType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof v)) {
            return false;
        }
        if(!A.areEqual(this.a, ((v)object0).a)) {
            return false;
        }
        if(this.b != ((v)object0).b) {
            return false;
        }
        if(this.c != ((v)object0).c) {
            return false;
        }
        if(!A.areEqual(this.d, ((v)object0).d)) {
            return false;
        }
        if(this.e != ((v)object0).e) {
            return false;
        }
        return A.areEqual(this.f, ((v)object0).f) ? this.g == ((v)object0).g : false;
    }

    public final int getSearchPage() {
        return this.c;
    }

    public final String getSearchQuery() {
        return this.a;
    }

    public final OcafeSearchShotResultOrder getSearchSortOrder() {
        return this.b;
    }

    public final int getSearchedCount() {
        return this.e;
    }

    public final SearchResultErrorAcceptor.ErrorType getSearchedError() {
        return this.g;
    }

    public final n getSearchedItems() {
        return this.d;
    }

    public final List getSearchedRelateShots() {
        return this.f;
    }

    @Override
    public int hashCode() {
        int v = j0.i(this.f, j0.c(this.e, (this.d.hashCode() + j0.c(this.c, (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F, 0x1F)) * 0x1F, 0x1F), 0x1F);
        return this.g == null ? v : v + this.g.hashCode();
    }

    public final ShotSearchRequestModel toRequestModel(String s, int v, OcafeSearchShotResultOrder ocafeSearchShotResultOrder0) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(ocafeSearchShotResultOrder0, "sortOrder");
        return new ShotSearchRequestModel(s, v, ocafeSearchShotResultOrder0);
    }

    public static ShotSearchRequestModel toRequestModel$default(v v0, String s, int v1, OcafeSearchShotResultOrder ocafeSearchShotResultOrder0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            s = v0.a;
        }
        if((v2 & 2) != 0) {
            v1 = v0.c;
        }
        if((v2 & 4) != 0) {
            ocafeSearchShotResultOrder0 = v0.b;
        }
        return v0.toRequestModel(s, v1, ocafeSearchShotResultOrder0);
    }

    @Override
    public String toString() {
        return "SearchShotResultUiState(searchQuery=" + this.a + ", searchSortOrder=" + this.b + ", searchPage=" + this.c + ", searchedItems=" + this.d + ", searchedCount=" + this.e + ", searchedRelateShots=" + this.f + ", searchedError=" + this.g + ")";
    }
}

