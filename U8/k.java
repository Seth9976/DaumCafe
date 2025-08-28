package U8;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;
import net.daum.android.cafe.widget.cafelayout.navigationbar.i;

public final class k {
    public static final int $stable = 8;
    public final CafeLayout a;
    public String b;
    public boolean c;

    public k(CafeLayout cafeLayout0) {
        A.checkNotNullParameter(cafeLayout0, "cafeLayout");
        super();
        this.a = cafeLayout0;
        this.b = "";
    }

    public final void enableBookmarkBtn(boolean z) {
        i i0 = this.a.getNavigationBar();
        View view0 = null;
        View view1 = i0 == null ? null : i0.findButtonByType(NavigationButtonType.BOOKMARK);
        if(view1 != null) {
            view0 = view1;
        }
        if(view0 != null) {
            view0.setEnabled(z);
        }
    }

    public final void hideNavigationBar() {
        this.a.hideNavigationBar();
    }

    public final void hideNavigationBarWhenEmptyTitle() {
        this.a.hideNavigationBarWhenEmptyTitle();
    }

    public final boolean isBookmarked() {
        return this.c;
    }

    public final void saveTempalteData(Article article0) {
        A.checkNotNullParameter(article0, "article");
        this.b = article0.isMemo() ? article0.getBoardName() : article0.getViewTitle();
    }

    public final void setBookmarkArticleStatus(boolean z) {
        i i0 = this.a.getNavigationBar();
        View view0 = null;
        View view1 = i0 == null ? null : i0.findButtonByType(NavigationButtonType.BOOKMARK);
        if(view1 != null) {
            view0 = view1;
        }
        if(view0 != null) {
            this.c = z;
            view0.setSelected(z);
        }
    }

    public final void setNavigationBarTitle(String s) {
        A.checkNotNullParameter(s, "navigationBarTitle");
        this.a.setNavigationBarTitle(s);
    }

    public final void setNavigationBarWithSaveState(Article article0) {
        A.checkNotNullParameter(article0, "article");
        String s = article0.isMemo() ? article0.getBoardName() : article0.getViewTitle();
        CafeLayout cafeLayout0 = this.a;
        switch(s) {
            case "이미지": {
                s = cafeLayout0.getContext().getResources().getString(Z0.gallery);
                A.checkNotNullExpressionValue(s, "getString(...)");
                break;
            }
            case "인기글": {
                s = cafeLayout0.getContext().getResources().getString(Z0.popular_posts);
                A.checkNotNullExpressionValue(s, "getString(...)");
                break;
            }
            case "최신글": {
                s = cafeLayout0.getContext().getResources().getString(Z0.NavigationBar_string_title_recent_article);
                A.checkNotNullExpressionValue(s, "getString(...)");
            }
        }
        this.b = s;
        this.setNavigationBarTitle(s);
        i i0 = cafeLayout0.getNavigationBar();
        View view0 = null;
        View view1 = i0 == null ? null : i0.findButtonByType(NavigationButtonType.BOOKMARK);
        if(view1 != null) {
            view0 = view1;
        }
        if(view0 != null) {
            view0.setVisibility((article0.isMemo() ? 4 : 0));
        }
    }

    public final void setOnClickNavigationBarButtonListener(e e0) {
        A.checkNotNullParameter(e0, "onClickListener");
        this.a.setOnClickNavigationBarMenuListener(e0);
    }

    public final void showNavigationBar() {
        this.a.showNavigationBar();
        this.a.setNavigationBarTitle(this.b);
    }
}

