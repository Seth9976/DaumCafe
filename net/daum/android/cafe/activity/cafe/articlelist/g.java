package net.daum.android.cafe.activity.cafe.articlelist;

import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;

public final class g implements e {
    public final ArticleListFragment a;

    public g(ArticleListFragment articleListFragment0) {
        super();
        this.a = articleListFragment0;
    }

    @Override  // net.daum.android.cafe.widget.cafelayout.navigationbar.e
    public final void onClickButton(NavigationButtonType navigationButtonType0, View view0) {
        A.checkNotNullParameter(navigationButtonType0, "type");
        A.checkNotNullParameter(view0, "<unused var>");
        ArticleListFragment articleListFragment0 = this.a;
        switch(m.$EnumSwitchMapping$0[navigationButtonType0.ordinal()]) {
            case 1: {
                articleListFragment0.E.onBackPressed();
                return;
            }
            case 2: {
                articleListFragment0.m().onClickMenu();
                return;
            }
            case 3: {
                articleListFragment0.n().onClickBellButton();
            }
        }
    }
}

