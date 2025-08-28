package net.daum.android.cafe;

import Xa.b;
import Xa.d;
import Xa.f;
import Xa.p;
import g9.C;
import g9.D;
import g9.h;
import g9.t;
import k7.c;
import net.daum.android.cafe.activity.articleview.article.ArticleViewFragment;
import net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewFragment;
import net.daum.android.cafe.activity.articleview.article.common.n;
import net.daum.android.cafe.activity.articleview.article.w;
import net.daum.android.cafe.activity.cafe.admin.ManagementArticleFragment;
import net.daum.android.cafe.activity.cafe.apply.ApplyDetailFragment;
import net.daum.android.cafe.activity.cafe.apply.ApplyListFragment;
import net.daum.android.cafe.activity.cafe.articlelist.ArticleListFragment;
import net.daum.android.cafe.activity.cafe.articlelist.v;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeFragment;
import net.daum.android.cafe.activity.cafe.home.base.j;
import net.daum.android.cafe.activity.cafe.home.tabs.best.BestArticleFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.best.g;
import net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.ImageGridArticleFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.RecentArticleFragment;
import net.daum.android.cafe.activity.cafe.search.SearchContentsFragment;
import net.daum.android.cafe.activity.cafe.search.m;
import net.daum.android.cafe.activity.comment.CommentsFragment;
import net.daum.android.cafe.activity.comment.F;
import net.daum.android.cafe.activity.myfeed.MyFeedFragment;
import net.daum.android.cafe.activity.myfeed.bookmark.BookmarkFragment;
import net.daum.android.cafe.activity.myfeed.subscribe.x;
import net.daum.android.cafe.activity.myfeed.u;
import net.daum.android.cafe.activity.myhome.H;
import net.daum.android.cafe.activity.myhome.MyHomeFragment;
import net.daum.android.cafe.activity.notice.MyNoticeFragment;
import net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionFragment;
import net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubTabFragment;
import net.daum.android.cafe.activity.notice.cafeaction.k;
import net.daum.android.cafe.activity.notice.chat.NoticeChatFragment;
import net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabFragment;
import net.daum.android.cafe.activity.notice.chat.q;
import net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionFragment;
import net.daum.android.cafe.activity.notice.z;
import net.daum.android.cafe.activity.popular.table.PopularTableListLayerFragment;
import net.daum.android.cafe.activity.popular.table.r;
import net.daum.android.cafe.activity.popular.view.PopularFragment;
import net.daum.android.cafe.activity.popular.view.PopularListFragment;
import net.daum.android.cafe.activity.popular.view.PopularMainFragment;
import net.daum.android.cafe.activity.popular.view.l;
import net.daum.android.cafe.activity.popular.view.popularpageselect.PopularPageSelectFragment;
import net.daum.android.cafe.activity.popular.view.popularpageselect.e;
import net.daum.android.cafe.activity.search.main.SearchMainFragment;
import net.daum.android.cafe.activity.search.result.SearchResultFragment;
import net.daum.android.cafe.activity.search.result.comment.SearchCommentResultFragment;
import net.daum.android.cafe.activity.search.result.name.SearchNameResultFragment;
import net.daum.android.cafe.activity.search.result.post.SearchPostResultFragment;
import net.daum.android.cafe.activity.setting.A;
import net.daum.android.cafe.activity.setting.J0;
import net.daum.android.cafe.activity.setting.SettingFragment;
import net.daum.android.cafe.activity.write.memo.WriteFragment;
import net.daum.android.cafe.v5.presentation.base.o;
import net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerFragment;
import net.daum.android.cafe.v5.presentation.screen.drawer.s;
import net.daum.android.cafe.v5.presentation.screen.home.HomeFragment;
import net.daum.android.cafe.v5.presentation.screen.home.create.CreateGuideFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeMainFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.certified.CertifiedTableCertifyFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.certified.CertifiedTableEnterFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.K;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditDescriptionFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableEditNameFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep1SelectTypeFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.OcafeCreateOtableStep2InputInfoFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileInfoFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.OcafeProfileListFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.i;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.OcafeCertifiedProfileSelectFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.OtableCommentsFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.Y;
import net.daum.android.cafe.v5.presentation.screen.otable.details.OtableDetailsFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.details.OtableSuspendProfileListFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.details.modify.OtableModifyFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.home.OtableHomeFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.home.latest.OtableLatestPostFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.post.OtablePostFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.post.b0;
import net.daum.android.cafe.v5.presentation.screen.otable.restricted.OtableRestrictedHomeFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.search.E;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchResultFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.shot.OtableAddShotFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.y;
import r7.a;

public abstract class y0 implements b, d, f, p, Z8.b, D, h, t, c, n, w, v, j, g, net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.j, net.daum.android.cafe.activity.cafe.home.tabs.recent.g, m, F, net.daum.android.cafe.activity.myfeed.bookmark.w, x, u, H, net.daum.android.cafe.activity.notice.cafeaction.f, k, net.daum.android.cafe.activity.notice.chat.h, q, net.daum.android.cafe.activity.notice.ocafe.d, z, r, net.daum.android.cafe.activity.popular.view.F, l, e, net.daum.android.cafe.activity.popular.view.w, net.daum.android.cafe.activity.search.main.d, net.daum.android.cafe.activity.search.result.comment.j, net.daum.android.cafe.activity.search.result.e, net.daum.android.cafe.activity.search.result.name.u, net.daum.android.cafe.activity.search.result.post.q, A, J0, net.daum.android.cafe.activity.setting.interest.g, net.daum.android.cafe.activity.write.memo.k, o, s, net.daum.android.cafe.v5.presentation.screen.home.create.e, net.daum.android.cafe.v5.presentation.screen.home.h, net.daum.android.cafe.v5.presentation.screen.ocafe.certified.b, net.daum.android.cafe.v5.presentation.screen.ocafe.certified.h, net.daum.android.cafe.v5.presentation.screen.ocafe.create.A, K, net.daum.android.cafe.v5.presentation.screen.ocafe.create.q, net.daum.android.cafe.v5.presentation.screen.ocafe.create.x, net.daum.android.cafe.v5.presentation.screen.ocafe.explore.p, net.daum.android.cafe.v5.presentation.screen.ocafe.k, net.daum.android.cafe.v5.presentation.screen.ocafe.latest.p, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.j, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.c, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.n, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.c, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.e, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.l, i, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.o, net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.e, net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.n, Y, net.daum.android.cafe.v5.presentation.screen.otable.details.l, net.daum.android.cafe.v5.presentation.screen.otable.details.modify.j, net.daum.android.cafe.v5.presentation.screen.otable.details.t, net.daum.android.cafe.v5.presentation.screen.otable.home.latest.u, net.daum.android.cafe.v5.presentation.screen.otable.home.o, net.daum.android.cafe.v5.presentation.screen.otable.home.popular.h, b0, net.daum.android.cafe.v5.presentation.screen.otable.restricted.i, E, net.daum.android.cafe.v5.presentation.screen.otable.search.K, net.daum.android.cafe.v5.presentation.screen.otable.search.Y, net.daum.android.cafe.v5.presentation.screen.otable.search.m, net.daum.android.cafe.v5.presentation.screen.otable.shot.n, net.daum.android.cafe.v5.presentation.screen.otable.z, o7.b, p7.u, a {
    public y0() {
        super();
    }

    @Override  // o7.b
    public abstract o7.c getHiltInternalFactoryFactory();

    @Override  // g9.h
    public abstract void injectApplyDetailFragment(ApplyDetailFragment arg1);

    @Override  // g9.t
    public abstract void injectApplyListFragment(ApplyListFragment arg1);

    @Override  // g9.D
    public abstract void injectApplyWriteFragment(C arg1);

    @Override  // net.daum.android.cafe.activity.cafe.articlelist.v
    public abstract void injectArticleListFragment(ArticleListFragment arg1);

    @Override  // net.daum.android.cafe.activity.articleview.article.w
    public abstract void injectArticleViewFragment(ArticleViewFragment arg1);

    @Override  // net.daum.android.cafe.activity.cafe.home.tabs.best.g
    public abstract void injectBestArticleFragment(BestArticleFragment arg1);

    @Override  // Xa.b
    public abstract void injectBoardWithHotplysSearchableSelectFragment(Xa.a arg1);

    @Override  // net.daum.android.cafe.activity.myfeed.bookmark.w
    public abstract void injectBookmarkFragment(BookmarkFragment arg1);

    @Override  // net.daum.android.cafe.activity.articleview.article.common.n
    public abstract void injectCafeArticleViewFragment(CafeArticleViewFragment arg1);

    @Override  // net.daum.android.cafe.activity.cafe.home.base.j
    public abstract void injectCafeHomeFragment(CafeHomeFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.base.o
    public abstract void injectCafeNewBaseComposeFragment(net.daum.android.cafe.v5.presentation.base.n arg1);

    @Override  // Xa.d
    public abstract void injectCafesAndTableSearchableSelectFragment(Xa.c arg1);

    @Override  // Xa.f
    public abstract void injectCafesSearchableSelectFragment(Xa.e arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.certified.b
    public abstract void injectCertifiedTableCertifyFragment(CertifiedTableCertifyFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.certified.h
    public abstract void injectCertifiedTableEnterFragment(CertifiedTableEnterFragment arg1);

    @Override  // net.daum.android.cafe.activity.comment.F
    public abstract void injectCommentsFragment(CommentsFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.home.create.e
    public abstract void injectCreateGuideFragment(CreateGuideFragment arg1);

    @Override  // Xa.p
    public abstract void injectFavoriteFoldersSearchableSelectFragment(Xa.o arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.home.h
    public abstract void injectHomeFragment(HomeFragment arg1);

    @Override  // net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.j
    public abstract void injectImageGridArticleFragment(ImageGridArticleFragment arg1);

    @Override  // net.daum.android.cafe.activity.setting.interest.g
    public abstract void injectInterestArticleSettingFragment(net.daum.android.cafe.activity.setting.interest.f arg1);

    @Override  // net.daum.android.cafe.activity.setting.A
    public abstract void injectLabSettingFragment(net.daum.android.cafe.activity.setting.z arg1);

    @Override  // Z8.b
    public abstract void injectManagementArticleFragment(ManagementArticleFragment arg1);

    @Override  // net.daum.android.cafe.activity.myfeed.u
    public abstract void injectMyFeedFragment(MyFeedFragment arg1);

    @Override  // net.daum.android.cafe.activity.myhome.H
    public abstract void injectMyHomeFragment(MyHomeFragment arg1);

    @Override  // net.daum.android.cafe.activity.notice.z
    public abstract void injectMyNoticeFragment(MyNoticeFragment arg1);

    @Override  // net.daum.android.cafe.activity.notice.cafeaction.f
    public abstract void injectNoticeCafeActionFragment(NoticeCafeActionFragment arg1);

    @Override  // net.daum.android.cafe.activity.notice.cafeaction.k
    public abstract void injectNoticeCafeActionSubTabFragment(NoticeCafeActionSubTabFragment arg1);

    @Override  // net.daum.android.cafe.activity.notice.chat.h
    public abstract void injectNoticeChatFragment(NoticeChatFragment arg1);

    @Override  // net.daum.android.cafe.activity.notice.chat.q
    public abstract void injectNoticeChatSubTabFragment(NoticeChatSubTabFragment arg1);

    @Override  // net.daum.android.cafe.activity.notice.ocafe.d
    public abstract void injectNoticeOcafeActionFragment(NoticeOcafeActionFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.e
    public abstract void injectOcafeCertifiedProfileSelectFragment(OcafeCertifiedProfileSelectFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.create.q
    public abstract void injectOcafeCreateOtableEditDescriptionFragment(OcafeCreateOtableEditDescriptionFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.create.x
    public abstract void injectOcafeCreateOtableEditNameFragment(OcafeCreateOtableEditNameFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.create.A
    public abstract void injectOcafeCreateOtableStep1SelectTypeFragment(OcafeCreateOtableStep1SelectTypeFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.create.K
    public abstract void injectOcafeCreateOtableStep2InputInfoFragment(OcafeCreateOtableStep2InputInfoFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.drawer.s
    public abstract void injectOcafeDrawerFragment(OcafeDrawerFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.latest.p
    public abstract void injectOcafeLatestPostFragment(OcafeLatestPostFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.k
    public abstract void injectOcafeMainFragment(OcafeMainFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.c
    public abstract void injectOcafeProfileBlockedFragment(OcafeProfileBlockedFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.n
    public abstract void injectOcafeProfileCommentsFragment(OcafeProfileCommentsFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.o
    public abstract void injectOcafeProfileCreateOrEditFragment(OcafeProfileCreateOrEditFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.c
    public abstract void injectOcafeProfileCreatedTablesFragment(OcafeProfileCreatedTablesFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.l
    public abstract void injectOcafeProfileInfoFragment(OcafeProfileInfoFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.e
    public abstract void injectOcafeProfileJoinedTablesFragment(OcafeProfileJoinedTablesFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.i
    public abstract void injectOcafeProfileListFragment(OcafeProfileListFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.j
    public abstract void injectOcafeProfilePostsFragment(OcafeProfilePostsFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.n
    public abstract void injectOcafeSearchShotFragment(OcafeSearchShotFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.ocafe.explore.p
    public abstract void injectOcafeTableExploreFragment(OcafeTableExploreFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.shot.n
    public abstract void injectOtableAddShotFragment(OtableAddShotFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.z
    public abstract void injectOtableBaseComposeFragment(y arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.Y
    public abstract void injectOtableCommentsFragment(OtableCommentsFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.details.l
    public abstract void injectOtableDetailsFragment(OtableDetailsFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.home.o
    public abstract void injectOtableHomeFragment(OtableHomeFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.home.latest.u
    public abstract void injectOtableLatestPostFragment(OtableLatestPostFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.details.modify.j
    public abstract void injectOtableModifyFragment(OtableModifyFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.home.popular.h
    public abstract void injectOtablePopularPostFragment(OtablePopularPostFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.post.b0
    public abstract void injectOtablePostFragment(OtablePostFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.restricted.i
    public abstract void injectOtableRestrictedHomeFragment(OtableRestrictedHomeFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.search.m
    public abstract void injectOtableSearchCommentsResultFragment(OtableSearchCommentsResultFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.search.E
    public abstract void injectOtableSearchFragment(OtableSearchFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.search.K
    public abstract void injectOtableSearchPostsResultFragment(OtableSearchPostsResultFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.search.Y
    public abstract void injectOtableSearchResultFragment(OtableSearchResultFragment arg1);

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.details.t
    public abstract void injectOtableSuspendProfileListFragment(OtableSuspendProfileListFragment arg1);

    @Override  // net.daum.android.cafe.activity.popular.view.l
    public abstract void injectPopularFragment(PopularFragment arg1);

    @Override  // net.daum.android.cafe.activity.popular.view.w
    public abstract void injectPopularListFragment(PopularListFragment arg1);

    @Override  // net.daum.android.cafe.activity.popular.view.F
    public abstract void injectPopularMainFragment(PopularMainFragment arg1);

    @Override  // net.daum.android.cafe.activity.popular.view.popularpageselect.e
    public abstract void injectPopularPageSelectFragment(PopularPageSelectFragment arg1);

    @Override  // net.daum.android.cafe.activity.popular.table.r
    public abstract void injectPopularTableListLayerFragment(PopularTableListLayerFragment arg1);

    @Override  // net.daum.android.cafe.activity.cafe.home.tabs.recent.g
    public abstract void injectRecentArticleFragment(RecentArticleFragment arg1);

    @Override  // net.daum.android.cafe.activity.search.result.comment.j
    public abstract void injectSearchCommentResultFragment(SearchCommentResultFragment arg1);

    @Override  // net.daum.android.cafe.activity.cafe.search.m
    public abstract void injectSearchContentsFragment(SearchContentsFragment arg1);

    @Override  // net.daum.android.cafe.activity.search.main.d
    public abstract void injectSearchMainFragment(SearchMainFragment arg1);

    @Override  // net.daum.android.cafe.activity.search.result.name.u
    public abstract void injectSearchNameResultFragment(SearchNameResultFragment arg1);

    @Override  // net.daum.android.cafe.activity.search.result.post.q
    public abstract void injectSearchPostResultFragment(SearchPostResultFragment arg1);

    @Override  // net.daum.android.cafe.activity.search.result.e
    public abstract void injectSearchResultFragment(SearchResultFragment arg1);

    @Override  // net.daum.android.cafe.activity.setting.J0
    public abstract void injectSettingFragment(SettingFragment arg1);

    @Override  // net.daum.android.cafe.activity.myfeed.subscribe.x
    public abstract void injectSubscribeFragment(net.daum.android.cafe.activity.myfeed.subscribe.w arg1);

    @Override  // net.daum.android.cafe.activity.write.memo.k
    public abstract void injectWriteFragment(WriteFragment arg1);

    @Override  // p7.u
    public abstract n7.g viewWithFragmentComponentBuilder();
}

