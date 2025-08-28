package yc;

import android.content.Context;
import android.net.Uri;
import net.daum.android.cafe.activity.articleview.article.ArticleViewActivity;
import net.daum.android.cafe.model.article.ArticleMeta;

public final class v extends f {
    @Override  // yc.f
    public void startActivityByScheme(Context context0) {
        Uri uri0 = this.a;
        String s = uri0.getQueryParameter("grpcode");
        String s1 = "";
        if(s == null) {
            s = "";
        }
        String s2 = uri0.getQueryParameter("fldid");
        if(s2 == null) {
            s2 = "";
        }
        String s3 = uri0.getQueryParameter("dataid");
        if(s3 == null) {
            s3 = "";
        }
        ArticleMeta articleMeta0 = new ArticleMeta(s, s2, s3);
        String s4 = uri0.getQueryParameter("searchCtx");
        if(s4 != null) {
            s1 = s4;
        }
        articleMeta0.setSearchCtx(0, s1);
        context0.startActivity(ArticleViewActivity.newIntentForSearch(context0, articleMeta0));
    }
}

