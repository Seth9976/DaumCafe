package net.daum.android.cafe.v5.presentation.screen.home;

import Bc.d;
import U7.l;
import Vc.B;
import Vc.C;
import Vc.D;
import Vc.E;
import Vc.F;
import Vc.G;
import Vc.H;
import Vc.I;
import Vc.J;
import Vc.K;
import Vc.M;
import Vc.N;
import Vc.n;
import Vc.o;
import Vc.p;
import Vc.q;
import Vc.r;
import Vc.s;
import Vc.t;
import Vc.u;
import Vc.v;
import Vc.w;
import Vc.x;
import Vc.y;
import Vc.z;
import android.content.Context;
import android.content.Intent;
import androidx.activity.result.f;
import androidx.fragment.app.O;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.articleview.article.ArticleViewActivity;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeTab;
import net.daum.android.cafe.activity.comment.CommentsActivity;
import net.daum.android.cafe.activity.comment.b;
import net.daum.android.cafe.activity.homemain.HomeMainActivityViewModel;
import net.daum.android.cafe.activity.myhome.EditMyBoardActivity;
import net.daum.android.cafe.activity.myhome.EditMyCafeActivity;
import net.daum.android.cafe.activity.search.SearchActivity;
import net.daum.android.cafe.activity.search.result.SearchTargetInitParam.Post;
import net.daum.android.cafe.activity.search.result.post.IntegratedPostSearchFilter.SortOrder;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconType;
import net.daum.android.cafe.v5.presentation.screen.composable.util.CafeScrollableState;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

public final class e implements l {
    public final HomeFragment b;
    public final Context c;
    public final CafeScrollableState d;

    public e(HomeFragment homeFragment0, Context context0, CafeScrollableState cafeScrollableState0) {
        super();
        this.b = homeFragment0;
        this.c = context0;
        this.d = cafeScrollableState0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        N n0 = (N)object0;
        A.checkNotNullParameter(n0, "it");
        HomeFragment homeFragment0 = this.b;
        homeFragment0.getClass();
        if(A.areEqual(n0, J.INSTANCE)) {
            homeFragment0.p().fetch();
            return L.INSTANCE;
        }
        if(A.areEqual(n0, H.INSTANCE)) {
            homeFragment0.p().fetchMore();
            return L.INSTANCE;
        }
        Context context0 = this.c;
        if(n0 instanceof x) {
            String s = ((x)n0).getNotice().getPermlink();
            A.checkNotNullExpressionValue(s, "getPermlink(...)");
            net.daum.android.cafe.v5.presentation.screen.home.A a0 = new net.daum.android.cafe.v5.presentation.screen.home.A(2, homeFragment0, n0);
            d.INSTANCE.openCafeSchemeOrElse(context0, s, a0);
            return L.INSTANCE;
        }
        if(n0 instanceof o) {
            String s1 = ((o)n0).getUrl();
            d.INSTANCE.openCafeSchemeOrWebBrowserActivity(context0, s1);
            return L.INSTANCE;
        }
        if(n0 instanceof p) {
            String s2 = ((p)n0).getGrpCode();
            String s3 = ((p)n0).getGrpName();
            Context context1 = homeFragment0.requireContext();
            A.checkNotNullExpressionValue(context1, "requireContext(...)");
            CafeActivity.Companion.intent(context1).grpCode(s2).navigationTitle(s3).start();
            return L.INSTANCE;
        }
        if(n0 instanceof z) {
            ArticleMeta articleMeta0 = new ArticleMeta(((z)n0).getGrpCode(), ((z)n0).getFldId(), ((z)n0).getDataId());
            homeFragment0.startActivity(ArticleViewActivity.Companion.newIntentForPopular(context0, articleMeta0));
            return L.INSTANCE;
        }
        if(n0 instanceof t) {
            CafeActivity.Companion.intent(context0).cafeHomeTab(CafeHomeTab.Popular).grpCode(((t)n0).getGrpCode()).navigationTitle(((t)n0).getGrpName()).start();
            return L.INSTANCE;
        }
        if(n0 instanceof q) {
            homeFragment0.q(((q)n0).getGrpCode(), ((q)n0).getFldId(), ((q)n0).getDataId());
            return L.INSTANCE;
        }
        if(n0 instanceof s) {
            String s4 = ((s)n0).getGrpCode();
            String s5 = ((s)n0).getFldId();
            String s6 = ((s)n0).getDataId();
            Intent intent0 = b.newIntent$default(CommentsActivity.Companion, context0, s4, s5, s6, null, null, 0, 0x70, null);
            homeFragment0.x.launch(intent0);
            return L.INSTANCE;
        }
        if(n0 instanceof r) {
            CafeActivity.Companion.intent(context0).startFragment(CafeFragmentType.BOARD).grpCode(((r)n0).getGrpCode()).fldId(((r)n0).getFldId()).start();
            return L.INSTANCE;
        }
        if(n0 instanceof u) {
            ArticleMeta articleMeta1 = new ArticleMeta(((u)n0).getGrpCode(), ((u)n0).getFldId(), ((u)n0).getDataId());
            homeFragment0.startActivity(ArticleViewActivity.Companion.newIntentForSearch(context0, articleMeta1));
            return L.INSTANCE;
        }
        if(n0 instanceof E) {
            long v = ((E)n0).getTableId();
            homeFragment0.startActivity(OtableActivity.Companion.newIntentForHome(context0, v));
            return L.INSTANCE;
        }
        if(n0 instanceof G) {
            long v1 = ((G)n0).getTableId();
            String s7 = ((G)n0).getPostId();
            homeFragment0.startActivity(net.daum.android.cafe.v5.presentation.screen.otable.p.newIntentForPost$default(OtableActivity.Companion, context0, v1, s7, null, null, 24, null));
            return L.INSTANCE;
        }
        if(A.areEqual(n0, F.INSTANCE)) {
            homeFragment0.startActivity(net.daum.android.cafe.v5.presentation.screen.ocafe.explore.e.newIntent$default(OcafeTableExploreActivity.Companion, context0, null, 2, null));
            return L.INSTANCE;
        }
        if(n0 instanceof B) {
            String s8 = ((B)n0).getScheme();
            d.INSTANCE.openCafeSchemeOrWebBrowserActivity(context0, s8);
            return L.INSTANCE;
        }
        kotlin.l l0 = homeFragment0.u;
        if(n0 instanceof Vc.A) {
            ((HomeMainActivityViewModel)l0.getValue()).event(new net.daum.android.cafe.activity.homemain.b(MainTab.POPULAR));
            return L.INSTANCE;
        }
        if(n0 instanceof K) {
            homeFragment0.p().refreshCategoryArticle(((K)n0).getDate(), ((K)n0).getCategory());
            return L.INSTANCE;
        }
        if(n0 instanceof C) {
            Post searchTargetInitParam$Post0 = new Post(null, IntegratedPostSearchFilter.SortOrder.Timely, 1, null);
            String s9 = ((C)n0).getKeyword();
            homeFragment0.startActivity(SearchActivity.Companion.newIntentForHome(context0, searchTargetInitParam$Post0, s9));
            return L.INSTANCE;
        }
        if(n0 instanceof D) {
            homeFragment0.startActivity(SearchActivity.Companion.newIntent(context0));
            return L.INSTANCE;
        }
        if(n0 instanceof w) {
            ((HomeMainActivityViewModel)l0.getValue()).event(new net.daum.android.cafe.activity.homemain.b(((w)n0).getTab()));
            return L.INSTANCE;
        }
        if(A.areEqual(n0, y.INSTANCE)) {
            net.daum.android.cafe.util.F.openMarket(context0, "net.daum.android.cafe");
            return L.INSTANCE;
        }
        if(n0 instanceof M) {
            homeFragment0.p().updateSelectedQuickIcon(((M)n0).getType());
            return L.INSTANCE;
        }
        if(n0 instanceof v) {
            homeFragment0.p().checkFanCafeMemberExist(((v)n0).getArticle());
            return L.INSTANCE;
        }
        if(n0 instanceof n) {
            f f0 = homeFragment0.y;
            if(((n)n0).getType() == HomeQuickIconType.CAFE) {
                f0.launch(EditMyCafeActivity.Companion.newIntent(context0));
                return L.INSTANCE;
            }
            if(((n)n0).getType() != HomeQuickIconType.CAFE_BOARD) {
                return L.INSTANCE;
            }
            f0.launch(EditMyBoardActivity.Companion.newIntent(context0));
            return L.INSTANCE;
        }
        if(A.areEqual(n0, Vc.L.INSTANCE)) {
            this.d.scrollTop();
            return L.INSTANCE;
        }
        if(!A.areEqual(n0, I.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        O o0 = homeFragment0.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        LoginFacade.startLoginWithShowDialogWhenError$default(LoginFacade.INSTANCE, o0, null, null, 6, null);
        return L.INSTANCE;
    }
}

