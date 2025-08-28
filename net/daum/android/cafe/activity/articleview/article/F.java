package net.daum.android.cafe.activity.articleview.article;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class f implements e {
    public final ArticleViewFragment a;

    public f(ArticleViewFragment articleViewFragment0) {
        super();
        this.a = articleViewFragment0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "<unused var>");
        ArticleViewFragment articleViewFragment0 = this.a;
        switch(k.$EnumSwitchMapping$0[navigationButtonType0.ordinal()]) {
            case 1: {
                articleViewFragment0.j();
                return;
            }
            case 2: {
                articleViewFragment0.n().toggleBookmark();
                return;
            }
            case 3: {
                articleViewFragment0.k();
            }
        }
    }
}

