package La;

import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.profile.entity.ProfileTab;

public final class l {
    public l(s s0) {
        super();
    }

    public final ProfileTab get(int v) {
        return ProfileTab.values()[v];
    }

    public final boolean isArticleOrCommentArticle(int v) {
        return v == ProfileTab.ARTICLE.ordinal() || v == ProfileTab.COMMENT_ARTICLE.ordinal();
    }
}

