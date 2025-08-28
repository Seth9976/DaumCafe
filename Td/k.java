package td;

import android.app.Activity;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.t;
import kotlin.text.T;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.dao.base.b;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostViewType;
import net.daum.android.cafe.v5.presentation.screen.otable.post.U0;

public final class k extends qb.k {
    public static final int $stable = 8;
    public final Activity c;
    public final OcafeImage d;
    public final boolean e;
    public final OtablePostViewType f;
    public final U0 g;
    public final Map h;
    public final String i;
    public final String j;
    public final String k;
    public final Section l;
    public final Page m;
    public final int n;

    public k(Activity activity0, OcafeImage ocafeImage0, boolean z, OtablePostViewType otablePostViewType0, U0 u00) {
        A.checkNotNullParameter(activity0, "hostActivity");
        A.checkNotNullParameter(ocafeImage0, "tableImage");
        A.checkNotNullParameter(otablePostViewType0, "viewType");
        A.checkNotNullParameter(u00, "post");
        super(activity0);
        this.c = activity0;
        this.d = ocafeImage0;
        this.e = z;
        this.f = otablePostViewType0;
        this.g = u00;
        this.h = G0.mapOf(new Pair[]{t.to("action", otablePostViewType0.getHost()), t.to("tableid", String.valueOf(u00.getTableId())), t.to("postid", u00.getPostId())});
        this.i = b.INSTANCE.getTableServer().getMobileWebUrl() + "p/" + u00.getTableId() + "/" + u00.getPostId();
        String s = activity0.getString(Z0.OtableHomeFragment_share_table_post_message, new Object[]{u00.getTableName(), u00.getPostTitle()});
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.j = s;
        this.k = u00.getPostTitle();
        this.l = otablePostViewType0.getSection();
        this.m = otablePostViewType0.getPage();
        this.n = Z0.OcafeActivity_go_to_table;
    }

    @Override  // qb.k
    public int getButtonRes() {
        return this.n;
    }

    public final boolean getDefaultImage() {
        return this.e;
    }

    public final Activity getHostActivity() {
        return this.c;
    }

    @Override  // qb.k
    public String getImgUrl() {
        String s = this.g.getRepresentationImage().getLargeForFeed();
        return T.isBlank(s) ? "https://t1.daumcdn.net/cafe_image/table/table_open.png" : s;
    }

    @Override  // qb.k
    public Page getPage() {
        return this.m;
    }

    public final U0 getPost() {
        return this.g;
    }

    @Override  // qb.k
    public Map getSchemeParams() {
        return this.h;
    }

    @Override  // qb.k
    public Section getSection() {
        return this.l;
    }

    @Override  // qb.k
    public String getShareDesc() {
        return this.k;
    }

    @Override  // qb.k
    public String getShareLinkUrl() {
        return this.i;
    }

    @Override  // qb.k
    public String getShareTitle() {
        return this.j;
    }

    public final OcafeImage getTableImage() {
        return this.d;
    }

    public final OtablePostViewType getViewType() {
        return this.f;
    }

    @Override  // qb.k
    public void sendKakaoTalk() {
        Activity activity0 = this.c;
        long v = (long)activity0.getResources().getInteger(net.daum.android.cafe.U0.otable_post_share_template_id);
        net.daum.android.cafe.external.b b0 = net.daum.android.cafe.external.b.INSTANCE;
        U0 u00 = this.g;
        Pair pair0 = t.to("POST_TITLE", u00.getPostTitle());
        Pair pair1 = t.to("POST_DESC", (u00.getContentSummary() == null ? "" : u00.getContentSummary()));
        Pair pair2 = t.to("POST_IMAGE", this.getImgUrl());
        String s = this.d.getSmall();
        if(this.e || T.isBlank(s)) {
            s = null;
        }
        if(s == null) {
            s = "https://t1.daumcdn.net/cafe_image/table/table_open.png";
        }
        Map map0 = G0.mapOf(new Pair[]{pair0, pair1, pair2, t.to("TABLE_IMAGE", s), t.to("TABLE_NAME", u00.getTableName()), t.to("RECOMMEND_COUNT", String.valueOf(u00.getRecommendCount())), t.to("COMMENT_COUNT", String.valueOf(u00.getCommentCount())), t.to("SCHEME_HOST", this.f.getHost()), t.to("TABLE_ID", String.valueOf(u00.getTableId())), t.to("POST_ID", u00.getPostId()), t.to("BUTTON_NAME", activity0.getString(Z0.OcafeActivity_go_to_table))});
        net.daum.android.cafe.external.b.shareCustom$default(b0, this.c, null, v, map0, 2, null);
    }
}

