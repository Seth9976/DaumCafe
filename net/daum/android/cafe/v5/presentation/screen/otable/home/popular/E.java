package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import Rc.b;
import U7.l;
import android.content.Context;
import androidx.navigation.fragment.g;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.L;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.extension.K;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPost;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.M;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.post.E;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment;

public final class e implements l {
    public final int b;
    public final OtablePopularPostFragment c;

    public e(OtablePopularPostFragment otablePopularPostFragment0, int v) {
        this.b = v;
        this.c = otablePopularPostFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        OtablePopularPostFragment otablePopularPostFragment0 = this.c;
        switch(this.b) {
            case 0: {
                return OtablePopularPostFragment.observeViewModel.1.invokeSuspend$lambda$0(otablePopularPostFragment0, ((p)object0));
            }
            case 1: {
                A.checkNotNullParameter(((q)object0), "factory");
                return ((L)(((q)object0))).create(otablePopularPostFragment0.requireTableId());
            }
            case 2: {
                A.checkNotNullParameter(((F)object0), "action");
                OtablePopularPostFragment otablePopularPostFragment1 = this.c;
                if(((F)object0) instanceof C) {
                    String s = ((C)(((F)object0))).getPostId();
                    otablePopularPostFragment1.getClass();
                    K.navigateSafely$default(g.findNavController(otablePopularPostFragment1), T0.action_otableHomeFragment_to_otablePostFragment, E.bundle$default(OtablePostFragment.Companion, s, null, null, 6, null), null, 4, null);
                    CafeBaseFragment.clickCode$default(otablePopularPostFragment1, Layer.hot_post_title, null, null, null, 14, null);
                    return kotlin.L.INSTANCE;
                }
                if(((F)object0) instanceof net.daum.android.cafe.v5.presentation.screen.otable.home.popular.A) {
                    OtablePopularPost otablePopularPost0 = ((net.daum.android.cafe.v5.presentation.screen.otable.home.popular.A)(((F)object0))).getPost();
                    otablePopularPostFragment1.getClass();
                    K.navigateSafely$default(g.findNavController(otablePopularPostFragment1), T0.action_otableHomeFragment_to_otableCommentsFragment, M.bundle$default(OtableCommentsFragment.Companion, otablePopularPost0.getPostId(), null, null, null, 14, null), null, 4, null);
                    CafeBaseFragment.clickCode$default(otablePopularPostFragment1, Layer.comment_view_btn, null, null, null, 14, null);
                    return kotlin.L.INSTANCE;
                }
                if(((F)object0) instanceof D) {
                    OtablePopularPost otablePopularPost1 = ((D)(((F)object0))).getPost();
                    T.checkPublicProfile$default(((OtableViewModel)otablePopularPostFragment1.v.getValue()), null, new u(otablePopularPostFragment1, otablePopularPost1, 1), 1, null);
                    CafeBaseFragment.clickCode$default(otablePopularPostFragment1, Layer.recommend_btn, null, null, null, 14, null);
                    return kotlin.L.INSTANCE;
                }
                if(((F)object0) instanceof B) {
                    OtablePopularPost otablePopularPost2 = ((B)(((F)object0))).getPost();
                    otablePopularPostFragment1.getClass();
                    K.navigateSafely$default(g.findNavController(otablePopularPostFragment1), T0.action_otableHomeFragment_to_otablePostFragment, E.bundle$default(OtablePostFragment.Companion, otablePopularPost2.getPostId(), null, null, 6, null), null, 4, null);
                    CafeBaseFragment.clickCode$default(otablePopularPostFragment1, Layer.hidden_view_btn, null, null, null, 14, null);
                    return kotlin.L.INSTANCE;
                }
                if(!(((F)object0) instanceof net.daum.android.cafe.v5.presentation.screen.otable.home.popular.E)) {
                    throw new NoWhenBranchMatchedException();
                }
                String s1 = ((net.daum.android.cafe.v5.presentation.screen.otable.home.popular.E)(((F)object0))).getId();
                Context context0 = otablePopularPostFragment1.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                s s2 = new s(otablePopularPostFragment1, 1, s1);
                b.INSTANCE.showUnblock(context0, s2);
                CafeBaseFragment.clickCode$default(otablePopularPostFragment1, Layer.unblock_btn, null, null, null, 14, null);
                return kotlin.L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((p)object0), "it");
                if(((p)object0).getNeedFirstLoad()) {
                    otablePopularPostFragment0.refresh();
                }
                return kotlin.L.INSTANCE;
            }
        }
    }
}

