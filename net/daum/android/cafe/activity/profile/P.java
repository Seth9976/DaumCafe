package net.daum.android.cafe.activity.profile;

import G1.o;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.model.ArticleInfo;

public final class p implements o, c {
    public final ProfileArticleFragment b;

    public p(ProfileArticleFragment profileArticleFragment0) {
        this.b = profileArticleFragment0;
        super();
    }

    @Override  // androidx.activity.result.c
    public void onActivityResult(Object object0) {
        A.checkNotNullParameter(((ActivityResult)object0), "it");
        Intent intent0 = ((ActivityResult)object0).getData();
        ArticleInfo articleInfo0 = intent0 == null ? null : ((ArticleInfo)y.getSerializableExtraCompat(intent0, "return_article_info", ArticleInfo.class));
        if(articleInfo0 != null) {
            String s = this.b.l().getSearchCtx();
            int v = this.b.l().getRowNum();
            this.b.m(articleInfo0.getGrpcode(), v, articleInfo0.getFldid(), articleInfo0.getDataid(), s);
        }
    }

    @Override  // G1.o
    public void onRefresh() {
        this.b.l().loadInit();
    }
}

