package net.daum.android.cafe.activity.cafe.articlelist;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;

public final class h implements DialogInterface.OnClickListener {
    public final int b;
    public final ArticleListFragment c;

    public h(ArticleListFragment articleListFragment0, int v) {
        this.b = v;
        this.c = articleListFragment0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        ArticleListFragment articleListFragment0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(dialogInterface0, "innerDialog");
            articleListFragment0.m().onClickJoin();
            dialogInterface0.dismiss();
            return;
        }
        A.checkNotNullParameter(dialogInterface0, "dialog");
        if(v == 0) {
            articleListFragment0.n().tiaraClick(Page.article_list, Layer.keyword);
            articleListFragment0.m().onClickAddKeyword(articleListFragment0.n().getBoardLiveDataValue());
        }
        else {
            articleListFragment0.n().tiaraClick(Page.article_list, Layer.hotplace);
            articleListFragment0.m().onClickAddHotple(articleListFragment0.n().getBoardLiveDataValue());
        }
        dialogInterface0.dismiss();
    }
}

