package net.daum.android.cafe.activity.myfeed.subscribe;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.FeedItemType;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.i;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.util.z;
import pa.p;
import qa.g;

public final class s implements p {
    public final w a;

    public s(w w0) {
        super();
        this.a = w0;
    }

    @Override  // pa.p
    public void onBoardNameClick(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        w.access$openArticleList(this.a, s, s1);
        t.click$default(Section.top, Page.my_feed, Layer.board_title, null, null, null, 56, null);
    }

    @Override  // pa.p
    public void onCafeInfoClick(String s) {
        A.checkNotNullParameter(s, "grpCode");
        w.access$openCafeHome(this.a, s);
        t.click$default(Section.top, Page.my_feed, Layer.cafe_profile, null, null, null, 56, null);
    }

    @Override  // pa.p
    public void onClick(boolean z, String s, String s1, String s2, String s3, FeedItemType feedItemType0, String s4) {
        Layer layer0;
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "dataId");
        A.checkNotNullParameter(s3, "fldName");
        A.checkNotNullParameter(feedItemType0, "type");
        A.checkNotNullParameter(s4, "title");
        w.access$openArticle(this.a, z, s, s1, s2, s3);
        switch(r.$EnumSwitchMapping$0[feedItemType0.ordinal()]) {
            case 1: {
                layer0 = Layer.feed_keyword;
                break;
            }
            case 2: {
                layer0 = Layer.feed_following;
                break;
            }
            case 3: {
                layer0 = Layer.feed_hot_issue;
                break;
            }
            case 4: {
                layer0 = Layer.feed_board;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        String s5 = z.makePcUrl(s, s1, s2);
        A.checkNotNullExpressionValue(s5, "makePcUrl(...)");
        i i0 = new i(s5, s4);
        t.click(Section.top, Page.my_feed, layer0, i0);
    }

    @Override  // pa.p
    public void onDeleteFromMyFeedClicked(g g0) {
        A.checkNotNullParameter(g0, "feedItem");
        w.access$getViewModel(this.a).delete(g0);
        t.click$default(Section.top, Page.my_feed, Layer.hide_btn, null, null, null, 56, null);
    }

    @Override  // pa.p
    public void onUnsubscribeBoardClicked(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        net.daum.android.cafe.activity.myfeed.subscribe.p p0 = new net.daum.android.cafe.activity.myfeed.subscribe.p(this.a, s, s1, 1);
        w.access$showUnsubscribeConfirmDialog(this.a, p0);
    }

    @Override  // pa.p
    public void onUnsubscribeFriendClicked(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "userId");
        net.daum.android.cafe.activity.myfeed.subscribe.p p0 = new net.daum.android.cafe.activity.myfeed.subscribe.p(this.a, s, s1, 2);
        w.access$showUnsubscribeConfirmDialog(this.a, p0);
    }

    @Override  // pa.p
    public void onUnsubscribeHotpleClicked(String s, String s1) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "fldId");
        net.daum.android.cafe.activity.myfeed.subscribe.p p0 = new net.daum.android.cafe.activity.myfeed.subscribe.p(this.a, s, s1, 0);
        w.access$showUnsubscribeConfirmDialog(this.a, p0);
    }

    @Override  // pa.p
    public void onUnsubscribeKeywordClicked(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "keywordFldId");
        A.checkNotNullParameter(s2, "keyword");
        q q0 = new q(0, this.a, s, s1, s2);
        w.access$showUnsubscribeConfirmDialog(this.a, q0);
    }

    @Override  // pa.p
    public void onUserInfoClick(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "userId");
        w.access$openProfile(this.a, s, s1);
        t.click$default(Section.top, Page.my_feed, Layer.member_profile, null, null, null, 56, null);
    }
}

