package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import Rc.b;
import U7.l;
import android.content.Context;
import androidx.fragment.app.O;
import androidx.navigation.fragment.g;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.J;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.extension.K;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.presentation.model.CommentShort;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.M;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeViewModel;

public final class r implements l {
    public final int b;
    public final OtableLatestPostFragment c;

    public r(OtableLatestPostFragment otableLatestPostFragment0, int v) {
        this.b = v;
        this.c = otableLatestPostFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        OtableLatestPostFragment otableLatestPostFragment0 = this.c;
        switch(this.b) {
            case 0: {
                return OtableLatestPostFragment.observeViewModel.1.invokeSuspend$lambda$0(otableLatestPostFragment0, ((G)object0));
            }
            case 1: {
                A.checkNotNullParameter(((n)object0), "action");
                OtableLatestPostFragment otableLatestPostFragment1 = this.c;
                if(((n)object0) instanceof j) {
                    otableLatestPostFragment1.p(((j)(((n)object0))).getPost().getPostId());
                    CafeBaseFragment.clickCode$default(otableLatestPostFragment1, Layer.recent_feed, null, null, null, 14, null);
                    return L.INSTANCE;
                }
                if(((n)object0) instanceof f) {
                    CommentShort commentShort0 = ((f)(((n)object0))).getComment();
                    otableLatestPostFragment1.getClass();
                    K.navigateSafely$default(g.findNavController(otableLatestPostFragment1), T0.action_otableHomeFragment_to_otableCommentsFragment, M.bundle$default(OtableCommentsFragment.Companion, commentShort0.getPostId(), commentShort0.getCommentId(), null, null, 12, null), null, 4, null);
                    CafeBaseFragment.clickCode$default(otableLatestPostFragment1, Layer.best_comment, null, null, null, 14, null);
                    return L.INSTANCE;
                }
                if(((n)object0) instanceof net.daum.android.cafe.v5.presentation.screen.otable.home.latest.g) {
                    if(((net.daum.android.cafe.v5.presentation.screen.otable.home.latest.g)(((n)object0))).getPost().getCommentCount() == 0) {
                        otableLatestPostFragment1.p(((net.daum.android.cafe.v5.presentation.screen.otable.home.latest.g)(((n)object0))).getPost().getPostId());
                        CafeBaseFragment.clickCode$default(otableLatestPostFragment1, Layer.recent_feed, null, null, null, 14, null);
                        return L.INSTANCE;
                    }
                    String s = ((net.daum.android.cafe.v5.presentation.screen.otable.home.latest.g)(((n)object0))).getPost().getPostId();
                    otableLatestPostFragment1.getClass();
                    K.navigateSafely$default(g.findNavController(otableLatestPostFragment1), T0.action_otableHomeFragment_to_otableCommentsFragment, M.bundle$default(OtableCommentsFragment.Companion, s, null, null, null, 14, null), null, 4, null);
                    CafeBaseFragment.clickCode$default(otableLatestPostFragment1, Layer.comment_view_btn, null, null, null, 14, null);
                    return L.INSTANCE;
                }
                if(((n)object0) instanceof k) {
                    T.checkPublicProfile$default(((OtableViewModel)otableLatestPostFragment1.v.getValue()), null, new q(1, otableLatestPostFragment1, ((n)object0)), 1, null);
                    CafeBaseFragment.clickCode$default(otableLatestPostFragment1, Layer.recommend_btn, null, null, null, 14, null);
                    return L.INSTANCE;
                }
                if(A.areEqual(((n)object0), m.INSTANCE)) {
                    ((OtableHomeViewModel)otableLatestPostFragment1.x.getValue()).requestWrite();
                    return L.INSTANCE;
                }
                if(((n)object0) instanceof i) {
                    LatestPost latestPost0 = ((i)(((n)object0))).getPost();
                    otableLatestPostFragment1.getClass();
                    otableLatestPostFragment1.p(latestPost0.getPostId());
                    CafeBaseFragment.clickCode$default(otableLatestPostFragment1, Layer.hidden_view_btn, null, null, null, 14, null);
                    return L.INSTANCE;
                }
                if(((n)object0) instanceof net.daum.android.cafe.v5.presentation.screen.otable.home.latest.l) {
                    String s1 = ((net.daum.android.cafe.v5.presentation.screen.otable.home.latest.l)(((n)object0))).getId();
                    Context context0 = otableLatestPostFragment1.requireContext();
                    A.checkNotNullExpressionValue(context0, "requireContext(...)");
                    H h0 = new H(3, otableLatestPostFragment1, s1);
                    b.INSTANCE.showUnblock(context0, h0);
                    CafeBaseFragment.clickCode$default(otableLatestPostFragment1, Layer.unblock_btn, null, null, null, 14, null);
                    return L.INSTANCE;
                }
                if(((n)object0) instanceof e) {
                    String s2 = ((e)(((n)object0))).getOpenUrl();
                    otableLatestPostFragment1.getClass();
                    O o0 = otableLatestPostFragment1.requireActivity();
                    A.checkNotNullExpressionValue(o0, "requireActivity(...)");
                    WebBrowserActivity.Companion.intent(o0).type(WebBrowserType.Default).url(s2).start();
                    return L.INSTANCE;
                }
                if(!(((n)object0) instanceof h)) {
                    throw new NoWhenBranchMatchedException();
                }
                otableLatestPostFragment1.p(((h)(((n)object0))).getNoticePostId());
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((I)object0), "factory");
                return ((J)(((I)object0))).create(otableLatestPostFragment0.requireTableId());
            }
        }
    }
}

