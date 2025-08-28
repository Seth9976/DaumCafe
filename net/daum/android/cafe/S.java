package net.daum.android.cafe;

import Mc.j;
import Z9.b;
import android.os.Handler;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import dagger.internal.a;
import dagger.internal.e;
import dagger.internal.h;
import g9.C;
import g9.E;
import g9.i;
import n7.g;
import net.daum.android.cafe.activity.articleview.article.ArticleViewFragment;
import net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment;
import net.daum.android.cafe.activity.articleview.article.common.o;
import net.daum.android.cafe.activity.articleview.article.x;
import net.daum.android.cafe.activity.cafe.admin.ManagementArticleFragment;
import net.daum.android.cafe.activity.cafe.apply.ApplyDetailFragment;
import net.daum.android.cafe.activity.cafe.apply.ApplyListFragment;
import net.daum.android.cafe.activity.cafe.articlelist.ArticleListFragment;
import net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager;
import net.daum.android.cafe.activity.cafe.articlelist.w;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.best.BestArticleFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.ImageGridArticleFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.RecentArticleFragment;
import net.daum.android.cafe.activity.cafe.search.SearchContentsFragment;
import net.daum.android.cafe.activity.comment.CommentsFragment;
import net.daum.android.cafe.activity.comment.G;
import net.daum.android.cafe.activity.homemain.HomeMainTooltip;
import net.daum.android.cafe.activity.myfeed.MyFeedFragment;
import net.daum.android.cafe.activity.myfeed.bookmark.BookmarkFragment;
import net.daum.android.cafe.activity.myfeed.bookmark.d;
import net.daum.android.cafe.activity.myfeed.v;
import net.daum.android.cafe.activity.myhome.I;
import net.daum.android.cafe.activity.myhome.MyHomeFragment;
import net.daum.android.cafe.activity.notice.A;
import net.daum.android.cafe.activity.notice.MyNoticeFragment;
import net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionFragment;
import net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubTabFragment;
import net.daum.android.cafe.activity.notice.chat.NoticeChatFragment;
import net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabFragment;
import net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionFragment;
import net.daum.android.cafe.activity.photo.t;
import net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment;
import net.daum.android.cafe.activity.popular.view.PopularFragment;
import net.daum.android.cafe.activity.popular.view.PopularListFragment;
import net.daum.android.cafe.activity.popular.view.PopularMainFragment;
import net.daum.android.cafe.activity.popular.view.m;
import net.daum.android.cafe.activity.popular.view.popularpageselect.PopularPageSelectFragment;
import net.daum.android.cafe.activity.search.main.SearchMainFragment;
import net.daum.android.cafe.activity.search.result.SearchResultFragment;
import net.daum.android.cafe.activity.search.result.comment.SearchCommentResultFragment;
import net.daum.android.cafe.activity.search.result.name.SearchNameResultFragment;
import net.daum.android.cafe.activity.search.result.post.SearchPostResultFragment;
import net.daum.android.cafe.activity.setting.B;
import net.daum.android.cafe.activity.setting.SettingFragment;
import net.daum.android.cafe.activity.setting.z;
import net.daum.android.cafe.activity.write.memo.WriteFragment;
import net.daum.android.cafe.feature.login.di.LoginComponentManager;
import net.daum.android.cafe.util.U;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.di.I0;
import net.daum.android.cafe.v5.di.J0;
import net.daum.android.cafe.v5.di.L0;
import net.daum.android.cafe.v5.di.U0;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerFragment;
import net.daum.android.cafe.v5.presentation.screen.home.HomeFragment;
import net.daum.android.cafe.v5.presentation.screen.home.create.CreateGuideFragment;
import net.daum.android.cafe.v5.presentation.screen.home.create.f;
import net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeMainFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.certified.CertifiedTableCertifyFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.certified.CertifiedTableEnterFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.L;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditDescriptionFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep1SelectTypeFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.l;
import net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.latest.q;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileInfoFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.OcafeProfileListFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.p;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.OcafeCertifiedProfileSelectFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.y;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.Z;
import net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.details.u;
import net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.post.c0;
import net.daum.android.cafe.v5.presentation.screen.otable.restricted.OtableRestrictedHomeFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchResultFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotFragment;
import o7.c;

public final class s extends y0 {
    public final J a;
    public final F b;
    public final n c;
    public final k d;
    public final s e;
    public final e f;
    public final e g;

    public s(F f0, n n0, k k0, J j0) {
        super();
        this.e = this;
        this.b = f0;
        this.c = n0;
        this.d = k0;
        this.a = j0;
        this.f = a.provider(new r(this, 0));
        this.g = h.provider(new r(this, 1));
    }

    public final HomeMainTooltip a() {
        return new HomeMainTooltip(((O)this.d.o.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public c getHiltInternalFactoryFactory() {
        return this.d.getHiltInternalFactoryFactory();
    }

    @Override  // net.daum.android.cafe.y0
    public void injectApplyDetailFragment(ApplyDetailFragment applyDetailFragment0) {
        i.injectApplyEventBus(applyDetailFragment0, ((net.daum.android.cafe.activity.cafe.apply.event.c)this.b.G.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectApplyListFragment(ApplyListFragment applyListFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectApplyWriteFragment(C c0) {
        E.injectApplyEventBus(c0, ((net.daum.android.cafe.activity.cafe.apply.event.c)this.b.G.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectArticleListFragment(ArticleListFragment articleListFragment0) {
        w.injectMainTabBarController(articleListFragment0, ((MainTabBarController)this.d.k.get()));
        w.injectReadStateManager(articleListFragment0, ((ReadStateManager)this.f.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectArticleViewFragment(ArticleViewFragment articleViewFragment0) {
        x.injectMainTabBarController(articleViewFragment0, ((MainTabBarController)this.d.k.get()));
        x.injectBookmarkEventBus(articleViewFragment0, ((d)this.b.E.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectBestArticleFragment(BestArticleFragment bestArticleFragment0) {
        net.daum.android.cafe.activity.cafe.home.tabs.best.h.injectReadStateManager(bestArticleFragment0, ((ReadStateManager)this.f.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectBoardWithHotplysSearchableSelectFragment(Xa.a a0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectBookmarkFragment(BookmarkFragment bookmarkFragment0) {
        net.daum.android.cafe.activity.myfeed.bookmark.x.injectViewModelStoreOwner(bookmarkFragment0, L0.provideHomeMainViewModelStoreOwner(((net.daum.android.cafe.v5.di.components.homemain.c)this.b.y.get())));
        net.daum.android.cafe.activity.myfeed.bookmark.x.injectBookmarkEventBus(bookmarkFragment0, ((d)this.b.E.get()));
        net.daum.android.cafe.activity.myfeed.bookmark.x.injectMainTabBarController(bookmarkFragment0, ((MainTabBarController)this.d.k.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectCafeArticleViewFragment(CafeArticleViewFragment cafeArticleViewFragment0) {
        o.injectMainTabBarController(cafeArticleViewFragment0, ((MainTabBarController)this.d.k.get()));
        o.injectBookmarkEventBus(cafeArticleViewFragment0, ((d)this.b.E.get()));
        o.injectInterestArticleEventBus(cafeArticleViewFragment0, ((net.daum.android.cafe.activity.setting.interest.d)this.b.F.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectCafeHomeFragment(CafeHomeFragment cafeHomeFragment0) {
        net.daum.android.cafe.activity.cafe.home.base.k.injectMainTabBarController(cafeHomeFragment0, ((MainTabBarController)this.d.k.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectCafeNewBaseComposeFragment(net.daum.android.cafe.v5.presentation.base.n n0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectCafesAndTableSearchableSelectFragment(Xa.c c0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectCafesSearchableSelectFragment(Xa.e e0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectCertifiedTableCertifyFragment(CertifiedTableCertifyFragment certifiedTableCertifyFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectCertifiedTableEnterFragment(CertifiedTableEnterFragment certifiedTableEnterFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectCommentsFragment(CommentsFragment commentsFragment0) {
        G.injectCommentsReadUpToHereButtonHelper(commentsFragment0, new b());
        G.injectCommentsDividerHelper(commentsFragment0, new Z9.a());
        G.injectMainTabBarController(commentsFragment0, ((MainTabBarController)this.d.k.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectCreateGuideFragment(CreateGuideFragment createGuideFragment0) {
        f.injectUserStatusEventCollector(createGuideFragment0, ((y)this.d.m.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectFavoriteFoldersSearchableSelectFragment(Xa.o o0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectHomeFragment(HomeFragment homeFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectImageGridArticleFragment(ImageGridArticleFragment imageGridArticleFragment0) {
        net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.k.injectReadStateManager(imageGridArticleFragment0, ((ReadStateManager)this.f.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectInterestArticleSettingFragment(net.daum.android.cafe.activity.setting.interest.f f0) {
        net.daum.android.cafe.activity.setting.interest.h.injectInterestArticleEventBus(f0, ((net.daum.android.cafe.activity.setting.interest.d)this.b.F.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectLabSettingFragment(z z0) {
        B.injectFileUtil(z0, ((U)this.b.K.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectManagementArticleFragment(ManagementArticleFragment managementArticleFragment0) {
        Z8.c.injectReadStateManager(managementArticleFragment0, ((ReadStateManager)this.f.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectMyFeedFragment(MyFeedFragment myFeedFragment0) {
        v.injectViewModelStoreOwner(myFeedFragment0, L0.provideHomeMainViewModelStoreOwner(((net.daum.android.cafe.v5.di.components.homemain.c)this.b.y.get())));
        v.injectTooltip(myFeedFragment0, this.a());
    }

    @Override  // net.daum.android.cafe.y0
    public void injectMyHomeFragment(MyHomeFragment myHomeFragment0) {
        I.injectTooltip(myHomeFragment0, this.a());
    }

    @Override  // net.daum.android.cafe.y0
    public void injectMyNoticeFragment(MyNoticeFragment myNoticeFragment0) {
        A.injectMainTabBarController(myNoticeFragment0, ((MainTabBarController)this.d.k.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectNoticeCafeActionFragment(NoticeCafeActionFragment noticeCafeActionFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectNoticeCafeActionSubTabFragment(NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectNoticeChatFragment(NoticeChatFragment noticeChatFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectNoticeChatSubTabFragment(NoticeChatSubTabFragment noticeChatSubTabFragment0) {
        net.daum.android.cafe.activity.notice.chat.r.injectChatEventBus(noticeChatSubTabFragment0, ((I9.e)this.b.u.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectNoticeOcafeActionFragment(NoticeOcafeActionFragment noticeOcafeActionFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeCertifiedProfileSelectFragment(OcafeCertifiedProfileSelectFragment ocafeCertifiedProfileSelectFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeCreateOtableEditDescriptionFragment(OcafeCreateOtableEditDescriptionFragment ocafeCreateOtableEditDescriptionFragment0) {
        net.daum.android.cafe.v5.presentation.screen.ocafe.create.r.injectInputManager(ocafeCreateOtableEditDescriptionFragment0, ((InputMethodManager)this.b.N.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeCreateOtableEditNameFragment(OcafeCreateOtableEditNameFragment ocafeCreateOtableEditNameFragment0) {
        net.daum.android.cafe.v5.presentation.screen.ocafe.create.y.injectInputManager(ocafeCreateOtableEditNameFragment0, ((InputMethodManager)this.b.N.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeCreateOtableStep1SelectTypeFragment(OcafeCreateOtableStep1SelectTypeFragment ocafeCreateOtableStep1SelectTypeFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeCreateOtableStep2InputInfoFragment(OcafeCreateOtableStep2InputInfoFragment ocafeCreateOtableStep2InputInfoFragment0) {
        L.injectNavigator(ocafeCreateOtableStep2InputInfoFragment0, I0.provideCafeNavigator());
        L.injectPickPhotoProcessorFactory(ocafeCreateOtableStep2InputInfoFragment0, ((t)this.d.t.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeDrawerFragment(OcafeDrawerFragment ocafeDrawerFragment0) {
        net.daum.android.cafe.v5.presentation.screen.drawer.t.injectOcafeUserStatusController(ocafeDrawerFragment0, ((OcafeUserStatusController)this.b.w.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeLatestPostFragment(OcafeLatestPostFragment ocafeLatestPostFragment0) {
        q.injectOtablePostUpdateEventBus(ocafeLatestPostFragment0, ((Qc.e)this.b.L.get()));
        q.injectUserStatusEventCollector(ocafeLatestPostFragment0, ((y)this.d.m.get()));
        q.injectOcafeUserStatusController(ocafeLatestPostFragment0, ((OcafeUserStatusController)this.b.w.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeMainFragment(OcafeMainFragment ocafeMainFragment0) {
        l.injectPostUpdateEventBus(ocafeMainFragment0, ((Qc.e)this.b.L.get()));
        l.injectFavoriteStateEventBus(ocafeMainFragment0, ((Qc.d)this.b.M.get()));
        l.injectOcafeUserStatusController(ocafeMainFragment0, ((OcafeUserStatusController)this.b.w.get()));
        l.injectTooltip(ocafeMainFragment0, this.a());
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeProfileBlockedFragment(OcafeProfileBlockedFragment ocafeProfileBlockedFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeProfileCommentsFragment(OcafeProfileCommentsFragment ocafeProfileCommentsFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeProfileCreateOrEditFragment(OcafeProfileCreateOrEditFragment ocafeProfileCreateOrEditFragment0) {
        p.injectPickPhotoProcessorFactory(ocafeProfileCreateOrEditFragment0, ((t)this.d.t.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeProfileCreatedTablesFragment(OcafeProfileCreatedTablesFragment ocafeProfileCreatedTablesFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeProfileInfoFragment(OcafeProfileInfoFragment ocafeProfileInfoFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeProfileJoinedTablesFragment(OcafeProfileJoinedTablesFragment ocafeProfileJoinedTablesFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeProfileListFragment(OcafeProfileListFragment ocafeProfileListFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeProfilePostsFragment(OcafeProfilePostsFragment ocafeProfilePostsFragment0) {
        net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.k.injectPostUpdateEventBus(ocafeProfilePostsFragment0, ((Qc.e)this.b.L.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeSearchShotFragment(OcafeSearchShotFragment ocafeSearchShotFragment0) {
        net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.o.injectNavigator(ocafeSearchShotFragment0, I0.provideCafeNavigator());
        net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.o.injectUserStatusEventCollector(ocafeSearchShotFragment0, ((y)this.d.m.get()));
        net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.o.injectOcafeUserStatusController(ocafeSearchShotFragment0, ((OcafeUserStatusController)this.b.w.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOcafeTableExploreFragment(OcafeTableExploreFragment ocafeTableExploreFragment0) {
        net.daum.android.cafe.v5.presentation.screen.ocafe.explore.q.injectNavigator(ocafeTableExploreFragment0, I0.provideCafeNavigator());
        net.daum.android.cafe.v5.presentation.screen.ocafe.explore.q.injectUserStatusEventCollector(ocafeTableExploreFragment0, ((y)this.d.m.get()));
        net.daum.android.cafe.v5.presentation.screen.ocafe.explore.q.injectOcafeUserStatusController(ocafeTableExploreFragment0, ((OcafeUserStatusController)this.b.w.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtableAddShotFragment(OtableAddShotFragment otableAddShotFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtableBaseComposeFragment(net.daum.android.cafe.v5.presentation.screen.otable.y y0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtableCommentsFragment(OtableCommentsFragment otableCommentsFragment0) {
        Z.injectCommentsDividerHelper(otableCommentsFragment0, new Z9.a());
        Z.injectFactory(otableCommentsFragment0, ((net.daum.android.cafe.v5.presentation.screen.otable.comment.A)this.g.get()));
        Z.injectHandler(otableCommentsFragment0, ((Handler)this.b.C.get()));
        Z.injectMainTabBarController(otableCommentsFragment0, ((MainTabBarController)this.d.k.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtableDetailsFragment(OtableDetailsFragment otableDetailsFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtableHomeFragment(OtableHomeFragment otableHomeFragment0) {
        net.daum.android.cafe.v5.presentation.screen.otable.home.p.injectMainTabBarController(otableHomeFragment0, ((MainTabBarController)this.d.k.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtableLatestPostFragment(OtableLatestPostFragment otableLatestPostFragment0) {
        net.daum.android.cafe.v5.presentation.screen.otable.home.latest.v.injectPostUpdateEventBus(otableLatestPostFragment0, ((Qc.e)this.b.L.get()));
        net.daum.android.cafe.v5.presentation.screen.otable.home.latest.v.injectOtableEventBus(otableLatestPostFragment0, ((Qc.c)this.b.D.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtableModifyFragment(OtableModifyFragment otableModifyFragment0) {
        net.daum.android.cafe.v5.presentation.screen.otable.details.modify.k.injectPickPhotoProcessorFactory(otableModifyFragment0, ((t)this.d.t.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtablePopularPostFragment(OtablePopularPostFragment otablePopularPostFragment0) {
        net.daum.android.cafe.v5.presentation.screen.otable.home.popular.i.injectPostUpdateEventBus(otablePopularPostFragment0, ((Qc.e)this.b.L.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtablePostFragment(OtablePostFragment otablePostFragment0) {
        c0.injectProfileUpdateEventBus(otablePostFragment0, ((j)this.b.O.get()));
        c0.injectFactory(otablePostFragment0, ((net.daum.android.cafe.v5.presentation.screen.otable.comment.A)this.g.get()));
        c0.injectMainTabBarController(otablePostFragment0, ((MainTabBarController)this.d.k.get()));
        c0.injectPostUpdateEventBus(otablePostFragment0, ((Qc.e)this.b.L.get()));
        c0.injectOtableEventBus(otablePostFragment0, ((Qc.c)this.b.D.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtableRestrictedHomeFragment(OtableRestrictedHomeFragment otableRestrictedHomeFragment0) {
        net.daum.android.cafe.v5.presentation.screen.otable.restricted.j.injectMainTabBarController(otableRestrictedHomeFragment0, ((MainTabBarController)this.d.k.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtableSearchCommentsResultFragment(OtableSearchCommentsResultFragment otableSearchCommentsResultFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtableSearchFragment(OtableSearchFragment otableSearchFragment0) {
        net.daum.android.cafe.v5.presentation.screen.otable.search.F.injectInputManager(otableSearchFragment0, ((InputMethodManager)this.b.N.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtableSearchPostsResultFragment(OtableSearchPostsResultFragment otableSearchPostsResultFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtableSearchResultFragment(OtableSearchResultFragment otableSearchResultFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectOtableSuspendProfileListFragment(OtableSuspendProfileListFragment otableSuspendProfileListFragment0) {
        u.injectProfileUpdateEventBus(otableSuspendProfileListFragment0, ((j)this.b.O.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectPopularFragment(PopularFragment popularFragment0) {
        m.injectMainTabBarController(popularFragment0, ((MainTabBarController)this.d.k.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectPopularListFragment(PopularListFragment popularListFragment0) {
        net.daum.android.cafe.activity.popular.view.x.injectAdLoaders(popularListFragment0, J0.providePopularAdLoaders(this.a));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectPopularMainFragment(PopularMainFragment popularMainFragment0) {
        net.daum.android.cafe.activity.popular.view.G.injectAdLoaders(popularMainFragment0, J0.providePopularAdLoaders(this.a));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectPopularPageSelectFragment(PopularPageSelectFragment popularPageSelectFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectPopularTableListLayerFragment(PopularTableListLayerFragment popularTableListLayerFragment0) {
        net.daum.android.cafe.activity.popular.table.s.injectNavigator(popularTableListLayerFragment0, I0.provideCafeNavigator());
    }

    @Override  // net.daum.android.cafe.y0
    public void injectRecentArticleFragment(RecentArticleFragment recentArticleFragment0) {
        net.daum.android.cafe.activity.cafe.home.tabs.recent.h.injectReadStateManager(recentArticleFragment0, ((ReadStateManager)this.f.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectSearchCommentResultFragment(SearchCommentResultFragment searchCommentResultFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectSearchContentsFragment(SearchContentsFragment searchContentsFragment0) {
        net.daum.android.cafe.activity.cafe.search.n.injectDataStore(searchContentsFragment0, U0.provideSearchHistoryDataStore(((LoginComponentManager)this.b.J.get())));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectSearchMainFragment(SearchMainFragment searchMainFragment0) {
        net.daum.android.cafe.activity.search.main.e.injectTooltip(searchMainFragment0, this.a());
    }

    @Override  // net.daum.android.cafe.y0
    public void injectSearchNameResultFragment(SearchNameResultFragment searchNameResultFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectSearchPostResultFragment(SearchPostResultFragment searchPostResultFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectSearchResultFragment(SearchResultFragment searchResultFragment0) {
        net.daum.android.cafe.activity.search.result.f.injectHandler(searchResultFragment0, ((Handler)this.b.C.get()));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectSettingFragment(SettingFragment settingFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public void injectSubscribeFragment(net.daum.android.cafe.activity.myfeed.subscribe.w w0) {
        net.daum.android.cafe.activity.myfeed.subscribe.y.injectViewModelStoreOwner(w0, L0.provideHomeMainViewModelStoreOwner(((net.daum.android.cafe.v5.di.components.homemain.c)this.b.y.get())));
    }

    @Override  // net.daum.android.cafe.y0
    public void injectWriteFragment(WriteFragment writeFragment0) {
    }

    @Override  // net.daum.android.cafe.y0
    public g viewWithFragmentComponentBuilder() {
        return new i0(this.b, this.c, this.d, this.e);
    }
}

