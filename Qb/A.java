package qb;

import android.app.Activity;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;
import kotlin.text.Y;
import net.daum.android.cafe.U0;
import net.daum.android.cafe.activity.articleview.article.ArticleViewType;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.external.b;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.d;

public final class a extends k {
    public static final int $stable = 8;
    public final Activity c;
    public final Article d;
    public final Map e;
    public final String f;
    public final String g;
    public final String h;
    public final Section i;
    public final Page j;

    public a(Activity activity0, Article article0, ArticleViewType articleViewType0, String s, String s1) {
        A.checkNotNullParameter(activity0, "hostActivity");
        A.checkNotNullParameter(article0, "article");
        A.checkNotNullParameter(articleViewType0, "viewType");
        h h0 = h.Companion.create(article0, articleViewType0, s, s1);
        super(activity0);
        this.c = activity0;
        this.d = article0;
        this.e = h0.schemeParams();
        this.f = h0.createPermalink();
        this.g = androidx.compose.ui.contentcapture.a.D("[다음카페] ", article0.getPlainTextOfName());
        this.h = article0.getSubcontent();
        Board board0 = article0.getBoard();
        A.checkNotNullExpressionValue(board0, "getBoard(...)");
        this.i = articleViewType0.section(board0);
        this.j = articleViewType0.getPageForTab();
    }

    public a(Activity activity0, Article article0, ArticleViewType articleViewType0, String s, String s1, int v, s s2) {
        this(activity0, article0, articleViewType0, ((v & 8) == 0 ? s : null), ((v & 16) == 0 ? s1 : null));
    }

    @Override  // qb.k
    public String getImgUrl() {
        return U.ifNullOrBlank(c.convertImageSize(this.d.getImgurl(), net.daum.android.cafe.image.h.INSTANCE), new d(this, 11));
    }

    @Override  // qb.k
    public Page getPage() {
        return this.j;
    }

    @Override  // qb.k
    public Map getSchemeParams() {
        return this.e;
    }

    @Override  // qb.k
    public Section getSection() {
        return this.i;
    }

    @Override  // qb.k
    public String getShareDesc() {
        return this.h;
    }

    @Override  // qb.k
    public String getShareLinkUrl() {
        return this.f;
    }

    @Override  // qb.k
    public String getShareTitle() {
        return this.g;
    }

    @Override  // qb.k
    public void sendKakaoTalk() {
        long v = (long)this.c.getResources().getInteger(U0.cafe_article_share_template_id);
        Pair pair0 = t.to("article_title", this.d.getPlainTextOfName());
        Pair pair1 = t.to("article_desc", Y.take(this.d.getSubcontent(), 200));
        Pair pair2 = t.to("article_image", this.getImgUrl());
        Pair pair3 = t.to("cafe_name", this.d.getCafeInfo().getName());
        Pair pair4 = t.to("comment_count", String.valueOf(this.d.getCommentCount()));
        int v1 = this.getButtonRes();
        Map map0 = G0.plus(this.getSchemeParams(), G0.mapOf(new Pair[]{pair0, pair1, pair2, pair3, pair4, t.to("button_name", this.c.getString(v1))}));
        b.shareCustom$default(b.INSTANCE, this.c, null, v, map0, 2, null);
    }
}

