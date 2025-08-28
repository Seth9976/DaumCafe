package S9;

import F9.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.comment.y;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.ArticleInfo;
import net.daum.android.cafe.model.SearchedComment;
import net.daum.android.cafe.util.z;
import y7.c;

public final class f implements a {
    public static final int $stable = 8;
    public final b a;
    public final g b;
    public final R9.a c;
    public ArticleInfo d;
    public String e;
    public boolean f;
    public int g;
    public boolean h;
    public List i;
    public int j;
    public int k;

    public f(b b0, g g0) {
        A.checkNotNullParameter(b0, "view");
        A.checkNotNullParameter(g0, "presenterListener");
        super();
        this.a = b0;
        this.b = g0;
        this.c = v.getCommentsApi();
        this.e = "";
        this.g = -1;
        this.i = new ArrayList();
    }

    public final void a(boolean z) {
        SearchedComment searchedComment0 = (SearchedComment)this.i.get(this.j);
        int v = ((y)this.b).findCommentFromLocalData(searchedComment0, this.g, z);
        if(v != -1) {
            this.g = v;
            return;
        }
        ArticleInfo articleInfo0 = this.d;
        if(articleInfo0 != null) {
            int v1 = searchedComment0.getCmtdataid();
            this.c.getTargetExactComments(articleInfo0.getGrpcode(), articleInfo0.getFldid(), articleInfo0.getDataid(), v1).observeOn(c.mainThread()).map(new e(new d(10), 1)).doOnSubscribe(new C9.g(new S9.d(this, 5), 11)).doOnSuccess(new C9.g(new S9.d(this, 6), 12)).doOnError(new C9.g(new S9.d(this, 7), 13)).subscribe(new C9.g(new S9.c(this, z, 0), 4), new C9.g(new S9.d(this, 3), 10));
        }
    }

    public final void b(Throwable throwable0, boolean z) {
        b b0 = this.a;
        if(throwable0 instanceof Exception) {
            ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)throwable0));
            if(ExceptionCode.MCAFE_INTERNAL_NETWORK_ERROR == exceptionCode0) {
                if(z) {
                    this.resetSearchViews();
                }
                b0.showToast(Z0.error_toast_bad_network);
                return;
            }
        }
        if(throwable0 instanceof NestedCafeException) {
            String s = ((NestedCafeException)throwable0).getInternalResultMessage();
            A.checkNotNullExpressionValue(s, "getInternalResultMessage(...)");
            b0.showToast(s);
            return;
        }
        b0.showToast(Z0.MCAFE_INTERNAL_ERROR_TMP);
    }

    @Override  // S9.a
    public void findNext() {
        int v = this.k;
        if(v <= 1) {
            return;
        }
        int v1 = this.j + 1;
        this.j = v1;
        if(v1 >= v) {
            this.j = 0;
            this.g = -1;
        }
        this.a.updateIndexView(v - this.j, v);
        this.a(false);
    }

    @Override  // S9.a
    public void findPrev() {
        int v = this.k;
        if(v <= 1) {
            return;
        }
        int v1 = this.j - 1;
        this.j = v1;
        if(v1 < 0) {
            this.j = v - 1;
            this.g = -1;
        }
        this.a.updateIndexView(v - this.j, v);
        this.a(true);
    }

    @Override  // S9.a
    public void requestFocusToEditBoxWhenNoSearchResult() {
        if(this.g == -1) {
            this.a.requestFocusToEditBox();
        }
    }

    @Override  // S9.a
    public void requestSearch(String s, boolean z, Runnable runnable0) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(runnable0, "successCallback");
        ArticleInfo articleInfo0 = this.d;
        if(articleInfo0 == null) {
            return;
        }
        this.j = 0;
        this.e = "";
        this.g = -1;
        this.i.clear();
        this.k = 0;
        if(this.h) {
            return;
        }
        this.e = s;
        this.f = z;
        if(z.isEmpty(s) && !this.f) {
            this.a.showToast(Z0.CommentFind_empty_query);
            this.resetSearchViews();
            return;
        }
        this.c.getSearchComments(articleInfo0.getGrpcode(), articleInfo0.getFldid(), articleInfo0.getDataid(), this.e, this.f).observeOn(c.mainThread()).map(new e(new d(11), 0)).doOnSubscribe(new C9.g(new S9.d(this, 1), 6)).doOnSuccess(new C9.g(new S9.d(this, 2), 7)).doOnError(new C9.g(new S9.d(this, 4), 8)).subscribe(new C9.g(new Bc.c(7, this, runnable0), 9), new C9.g(new S9.d(this, 0), 5));
    }

    @Override  // S9.a
    public void resetSearchViews() {
        this.a.displayMoveBar(false);
        ((y)this.b).highlight("", false);
        this.j = 0;
        this.e = "";
        this.g = -1;
        this.i.clear();
        this.k = 0;
    }

    @Override  // S9.a
    public void searchPositionShift(int v) {
        int v1 = this.g;
        if(v1 != -1) {
            this.g = v1 + v;
        }
    }

    @Override  // S9.a
    public void sendTiaraPageView(Section section0) {
        A.checkNotNullParameter(section0, "tiaraSection");
        ArticleInfo articleInfo0 = this.d;
        if(articleInfo0 == null) {
            return;
        }
        Map map0 = new net.daum.android.cafe.external.tiara.a().grpCode(articleInfo0.getGrpcode()).fldId(articleInfo0.getFldid()).dataId(articleInfo0.getDataid()).build();
        t.pageViewWithQuery$default(section0, Page.comment_search, map0, null, 8, null);
    }

    @Override  // S9.a
    public void setArticleInfo(ArticleInfo articleInfo0) {
        A.checkNotNullParameter(articleInfo0, "article");
        this.d = articleInfo0;
    }

    @Override  // S9.a
    public void setHighlightForPreviousSearchQuery() {
        if(z.isNotEmpty(this.e)) {
            ((y)this.b).highlight(this.e, this.f);
        }
        if(this.k > 0) {
            this.a.displayMoveBar(true);
        }
    }

    @Override  // S9.a
    public void setLastCommentPosition(int v) {
        this.g = v;
    }
}

