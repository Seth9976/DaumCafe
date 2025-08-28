package net.daum.android.cafe.v5.presentation.screen.otable.search;

import Tc.n;
import androidx.compose.animation.j0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.search.result.error.SearchResultErrorAcceptor.ErrorType;
import net.daum.android.cafe.v5.presentation.base.s;

public final class j implements s {
    public static final int $stable;
    public final String a;
    public final int b;
    public final f c;
    public final int d;
    public final n e;
    public final SearchResultErrorAcceptor.ErrorType f;

    public j(String s, int v, f f0, int v1, n n0, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0) {
        A.checkNotNullParameter(s, "keyword");
        A.checkNotNullParameter(f0, "filter");
        A.checkNotNullParameter(n0, "comments");
        super();
        this.a = s;
        this.b = v;
        this.c = f0;
        this.d = v1;
        this.e = n0;
        this.f = searchResultErrorAcceptor$ErrorType0;
    }

    public j(String s, int v, f f0, int v1, n n0, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0, int v2, kotlin.jvm.internal.s s1) {
        SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType1 = null;
        f f1 = (v2 & 4) == 0 ? f0 : new f(null, 1, null);
        n n1 = (v2 & 16) == 0 ? n0 : new n(null, null, 3, null);
        if((v2 & 0x20) == 0) {
            searchResultErrorAcceptor$ErrorType1 = searchResultErrorAcceptor$ErrorType0;
        }
        this(s, ((v2 & 2) == 0 ? v : 1), f1, ((v2 & 8) == 0 ? v1 : 0), n1, searchResultErrorAcceptor$ErrorType1);
    }

    public final String component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final f component3() {
        return this.c;
    }

    public final int component4() {
        return this.d;
    }

    public final n component5() {
        return this.e;
    }

    public final SearchResultErrorAcceptor.ErrorType component6() {
        return this.f;
    }

    public final j copy(String s, int v, f f0, int v1, n n0, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0) {
        A.checkNotNullParameter(s, "keyword");
        A.checkNotNullParameter(f0, "filter");
        A.checkNotNullParameter(n0, "comments");
        return new j(s, v, f0, v1, n0, searchResultErrorAcceptor$ErrorType0);
    }

    public static j copy$default(j j0, String s, int v, f f0, int v1, n n0, SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0, int v2, Object object0) {
        if((v2 & 1) != 0) {
            s = j0.a;
        }
        if((v2 & 2) != 0) {
            v = j0.b;
        }
        if((v2 & 4) != 0) {
            f0 = j0.c;
        }
        if((v2 & 8) != 0) {
            v1 = j0.d;
        }
        if((v2 & 16) != 0) {
            n0 = j0.e;
        }
        if((v2 & 0x20) != 0) {
            searchResultErrorAcceptor$ErrorType0 = j0.f;
        }
        return j0.copy(s, v, f0, v1, n0, searchResultErrorAcceptor$ErrorType0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof j)) {
            return false;
        }
        if(!A.areEqual(this.a, ((j)object0).a)) {
            return false;
        }
        if(this.b != ((j)object0).b) {
            return false;
        }
        if(!A.areEqual(this.c, ((j)object0).c)) {
            return false;
        }
        if(this.d != ((j)object0).d) {
            return false;
        }
        return A.areEqual(this.e, ((j)object0).e) ? this.f == ((j)object0).f : false;
    }

    public final n getComments() {
        return this.e;
    }

    public final SearchResultErrorAcceptor.ErrorType getErrorType() {
        return this.f;
    }

    public final f getFilter() {
        return this.c;
    }

    public final String getKeyword() {
        return this.a;
    }

    public final boolean getNeedFirstLoad() {
        return this.e.isInitial();
    }

    public final int getPage() {
        return this.b;
    }

    public final int getTotalCount() {
        return this.d;
    }

    @Override
    public int hashCode() {
        int v = j0.c(this.d, (this.c.hashCode() + j0.c(this.b, this.a.hashCode() * 0x1F, 0x1F)) * 0x1F, 0x1F);
        int v1 = this.e.hashCode();
        return this.f == null ? (v1 + v) * 0x1F : (v1 + v) * 0x1F + this.f.hashCode();
    }

    @Override
    public String toString() {
        return "OtableSearchCommentUiState(keyword=" + this.a + ", page=" + this.b + ", filter=" + this.c + ", totalCount=" + this.d + ", comments=" + this.e + ", errorType=" + this.f + ")";
    }
}

