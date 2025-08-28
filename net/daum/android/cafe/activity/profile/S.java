package net.daum.android.cafe.activity.profile;

import Ka.c;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.profile.Article;
import net.daum.android.cafe.util.x0;

public final class s implements c {
    public final ProfileArticleFragment a;

    public s(ProfileArticleFragment profileArticleFragment0) {
        super();
        this.a = profileArticleFragment0;
    }

    @Override  // Ka.c
    public void onClick(Article article0, int v) {
        A.checkNotNullParameter(article0, "article");
        ProfileArticleFragment profileArticleFragment0 = this.a;
        if(Long.compare(article0.getRegDateTime(), 0L) != 0) {
            String s = ProfileArticleFragment.access$getActivityViewModel(profileArticleFragment0).getGrpCode();
            ProfileArticleFragment.access$startCafeActivity(this.a, s, article0.getFldid(), String.valueOf(article0.getDataid()), article0.getSearchCtx(), v % 20);
            return;
        }
        x0.showToast(profileArticleFragment0.getContext(), Z0.MCAFE_BBS_BULLETIN_READ_DELALREADY);
    }

    @Override  // Ka.c
    public void onClickComment(Article article0, int v) {
        A.checkNotNullParameter(article0, "article");
        ProfileArticleFragment.access$startCommentsActivity(this.a, article0, v);
    }
}

