package net.daum.android.cafe;

import Hb.C;
import Hb.v;
import Hc.b;
import Hc.f;
import Hc.g;
import Hc.h;
import Hc.j;
import Hc.k;
import Hc.l;
import dagger.internal.e;
import net.daum.android.cafe.activity.articleview.article.common.CafeArticleViewModel;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.articlelist.ArticleListViewModel;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeViewModel;
import net.daum.android.cafe.activity.cafe.search.SearchContentsViewModel;
import net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl;
import net.daum.android.cafe.activity.comment.CommentsViewModel;
import net.daum.android.cafe.activity.homemain.HomeMainActivityViewModel;
import net.daum.android.cafe.activity.homemain.apphome.AppHomeMigrationRepository;
import net.daum.android.cafe.activity.init.InitViewModel;
import net.daum.android.cafe.activity.init.repository.InitRepository;
import net.daum.android.cafe.activity.myfeed.MyFeedViewModel;
import net.daum.android.cafe.activity.myfeed.bookmark.BookmarkViewModel;
import net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel;
import net.daum.android.cafe.activity.notice.MyNoticeEventFeature;
import net.daum.android.cafe.activity.notice.MyNoticeViewModel;
import net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionViewModel;
import net.daum.android.cafe.activity.notice.chat.NoticeChatViewModel;
import net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionViewModel;
import net.daum.android.cafe.activity.popular.read.d;
import net.daum.android.cafe.activity.popular.table.PopularTableListViewModel;
import net.daum.android.cafe.activity.popular.usecase.GetPopularListUseCase;
import net.daum.android.cafe.activity.popular.usecase.LoadPopularAdUseCase;
import net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel;
import net.daum.android.cafe.activity.popular.view.popularpageselect.PopularPageSelectViewModel;
import net.daum.android.cafe.activity.profile.ProfileActivityViewModel;
import net.daum.android.cafe.activity.search.main.SearchMainViewModel;
import net.daum.android.cafe.activity.search.result.comment.SearchCommentResultViewModel;
import net.daum.android.cafe.activity.setting.SettingViewModel;
import net.daum.android.cafe.activity.write.article.f0;
import net.daum.android.cafe.db.CafeDatabase;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.feature.login.di.LoginComponentManager;
import net.daum.android.cafe.feature.login.domain.repository.a;
import net.daum.android.cafe.v5.data.local.CafeDataStore;
import net.daum.android.cafe.v5.data.repository.HomeRepositoryImpl;
import net.daum.android.cafe.v5.data.repository.OcafeDevNoneRepositoryImpl;
import net.daum.android.cafe.v5.data.repository.OcafeRepositoryImpl;
import net.daum.android.cafe.v5.data.repository.OcafeSearchShotRepositoryImpl;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.data.repository.V;
import net.daum.android.cafe.v5.data.repository.r;
import net.daum.android.cafe.v5.data.repository.w;
import net.daum.android.cafe.v5.di.R0;
import net.daum.android.cafe.v5.di.T0;
import net.daum.android.cafe.v5.di.U0;
import net.daum.android.cafe.v5.di.W;
import net.daum.android.cafe.v5.di.Y0;
import net.daum.android.cafe.v5.di.Z0;
import net.daum.android.cafe.v5.di.x;
import net.daum.android.cafe.v5.domain.feature.CheckCreateTableFeature;
import net.daum.android.cafe.v5.domain.feature.OtableProfileSuspendFeature;
import net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature;
import net.daum.android.cafe.v5.domain.feature.TooltipFeature;
import net.daum.android.cafe.v5.domain.feature.o;
import net.daum.android.cafe.v5.domain.usecase.block.DefaultCheckBlockedProfileUseCase;
import net.daum.android.cafe.v5.domain.usecase.home.GetHomeCategoryArticlesUseCase;
import net.daum.android.cafe.v5.domain.usecase.home.GetShouldShowProfileGuideUseCase;
import net.daum.android.cafe.v5.domain.usecase.home.JoinTableUseCase;
import net.daum.android.cafe.v5.domain.usecase.home.m;
import net.daum.android.cafe.v5.domain.usecase.home.p;
import net.daum.android.cafe.v5.domain.usecase.search.GetSearchRecommendCafesUseCase;
import net.daum.android.cafe.v5.domain.usecase.shot.GetSuggestShotQueriesUseCase;
import net.daum.android.cafe.v5.domain.usecase.shot.SearchShotUseCase;
import net.daum.android.cafe.v5.domain.usecase.upload.tenth.OtableTenthUploadUseCase;
import net.daum.android.cafe.v5.domain.usecase.user.GetOcafeSideMenuFoldStateUseCase;
import net.daum.android.cafe.v5.domain.usecase.user.n;
import net.daum.android.cafe.v5.domain.usecase.user.q;
import net.daum.android.cafe.v5.domain.usecase.user.t;
import net.daum.android.cafe.v5.domain.usecase.user.u;
import net.daum.android.cafe.v5.presentation.screen.composable.ad.CafeAdLoaderCompat;
import net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel;
import net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel;
import net.daum.android.cafe.v5.presentation.screen.home.create.CreateGuideViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.certified.c;
import net.daum.android.cafe.v5.presentation.screen.ocafe.certified.i;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableEditNameViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.OcafeTableExploreViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents.s;
import net.daum.android.cafe.v5.presentation.screen.ocafe.latest.OcafeLatestPostListViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.OcafeProfileViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.OcafeProfileBlockedViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.certified.OcafeProfileCertifiedViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.OcafeProfileCommentsViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.OcafeProfileCreatedTablesViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.joined.OcafeProfileJoinedTablesViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.OcafeProfileListViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.OcafeCertifiedProfileSelectViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result.OcafeSearchShotResultViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchResultViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.OtableGrammarCheckViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.write.opengraph.OtableOpenGraphLoadViewModel;

public final class g0 implements e {
    public final F a;
    public final h0 b;
    public final int c;

    public g0(F f0, h0 h00, int v) {
        super();
        this.a = f0;
        this.b = h00;
        this.c = v;
    }

    @Override  // dagger.internal.e
    public Object get() {
        F f0 = this.a;
        h0 h00 = this.b;
        int v = this.c;
        switch(v) {
            case 0: {
                V v1 = (V)f0.j.get();
                return new ArticleListViewModel(h00.a, v1);
            }
            case 1: {
                return new BookmarkViewModel(((a)f0.i.get()), h00.e());
            }
            case 2: {
                o o0 = new o(((CafeDataStore)h00.b.k.get()));
                return new O(h00.a, o0);
            }
            case 3: {
                d d0 = h00.g();
                V v2 = (V)f0.j.get();
                return new CafeArticleViewModel(h00.a, d0, v2);
            }
            case 4: {
                return new r(x.provideCafeReadUnreadHistoryDao(((CafeDatabase)f0.h.get())), W.provideOtableReadUnreadHistoryDao(((CafeDatabase)f0.h.get())));
            }
            case 5: {
                return new CafeHomeViewModel(((V)f0.j.get()));
            }
            case 6: {
                return new c(h00.a);
            }
            case 7: {
                return new i(h00.a);
            }
            case 8: {
                Z9.c c0 = new Z9.c();
                Hc.a a0 = new Hc.a(((Dc.a)h00.k.get()));
                l l0 = new l(((Dc.a)h00.k.get()));
                Hc.d d1 = new Hc.d(((Dc.a)h00.k.get()));
                k k0 = new k(((Dc.a)h00.k.get()));
                j j0 = new j(((Dc.a)h00.k.get()));
                Hc.i i0 = new Hc.i(((Dc.a)h00.k.get()));
                b b0 = new b(((Dc.a)h00.k.get()));
                Hc.e e0 = new Hc.e(((Dc.a)h00.k.get()));
                h h0 = new h(((Dc.a)h00.k.get()));
                g g0 = new g(((Dc.a)h00.k.get()));
                f f1 = new f(((Dc.a)h00.k.get()));
                Hc.c c1 = new Hc.c(((Dc.a)h00.k.get()));
                net.daum.android.cafe.v5.domain.usecase.readunread.d d2 = new net.daum.android.cafe.v5.domain.usecase.readunread.d(((Dc.c)h00.f.get()));
                net.daum.android.cafe.v5.domain.usecase.readunread.f f2 = new net.daum.android.cafe.v5.domain.usecase.readunread.f(((Dc.c)h00.f.get()));
                return new CommentsViewModel(h00.a, c0, a0, l0, d1, k0, j0, i0, b0, e0, h0, g0, f1, c1, d2, f2);
            }
            case 9: {
                return new net.daum.android.cafe.v5.data.repository.i(h00.a(), ((R9.a)f0.R.get()));
            }
            case 10: {
                return new CreateGuideViewModel(((CheckCreateTableFeature)h00.n.get()), ((T)f0.T.get()));
            }
            case 11: {
                h00.getClass();
                return new CheckCreateTableFeature(new Kc.b(((Dc.h)h00.m.get())), ((T)f0.T.get()));
            }
            case 12: {
                return new OcafeRepositoryImpl(((Cc.b)f0.v.get()), ((net.daum.android.cafe.v5.data.local.d)f0.S.get()));
            }
            case 13: {
                Ga.e e1 = new Ga.e(((net.daum.android.cafe.activity.d)h00.b.P.get()));
                net.daum.android.cafe.activity.myfeed.o o1 = h00.e();
                return new HomeMainActivityViewModel(h00.a, e1, o1);
            }
            case 14: {
                f0.getClass();
                cc.c c2 = new cc.c(((a)f0.i.get()));
                h00.getClass();
                return new HomeViewModel(c2, new net.daum.android.cafe.v5.domain.usecase.home.f(((Dc.f)h00.q.get())), new net.daum.android.cafe.v5.domain.usecase.home.g(((Dc.f)h00.q.get())), new GetHomeCategoryArticlesUseCase(((Dc.f)h00.q.get())), new net.daum.android.cafe.v5.domain.usecase.home.h(((Dc.f)h00.q.get())), new net.daum.android.cafe.v5.domain.usecase.home.e(((Dc.f)h00.q.get())), new Gc.a(((Dc.f)h00.q.get())), new TooltipFeature(((CafeDataStore)h00.b.k.get())), new AppHomeMigrationRepository(Z0.provideHomeApi(Y0.provideCafeHomeClient())), ((CafeDataStore)f0.k.get()));
            }
            case 15: {
                return new HomeRepositoryImpl(((CafeDataStore)f0.k.get()), Z0.provideHomeApi(Y0.provideCafeHomeClient()));
            }
            case 16: {
                return new InitViewModel(((InitRepository)f0.X.get()));
            }
            case 17: {
                net.daum.android.cafe.activity.myfeed.o o2 = h00.e();
                return new MyFeedViewModel(h00.a, o2);
            }
            case 18: {
                net.daum.android.cafe.v5.domain.feature.g g1 = f0.getMainTabFeature();
                return new MyNoticeViewModel(h00.a, g1);
            }
            case 19: {
                return new NoticeCafeActionViewModel(((CafeDataStore)f0.k.get()));
            }
            case 20: {
                h00.getClass();
                return new NoticeChatViewModel(new net.daum.android.cafe.activity.notice.chat.usecase.c(((net.daum.android.cafe.repository.f)h00.w.get())), ((CafeDataStore)f0.k.get()));
            }
            case 21: {
                return new net.daum.android.cafe.repository.f(((v)f0.Y.get()));
            }
            case 22: {
                return new NoticeOcafeActionViewModel(((MyNoticeEventFeature)h00.y.get()));
            }
            case 23: {
                return new MyNoticeEventFeature(((net.daum.android.cafe.activity.notice.r)f0.Z.get()));
            }
            case 24: {
                h00.getClass();
                return new OcafeCertifiedProfileSelectViewModel(new net.daum.android.cafe.v5.domain.usecase.user.k(((Dc.h)h00.m.get())));
            }
            case 25: {
                Kc.g g2 = new Kc.g(((Dc.h)h00.m.get()));
                return new OcafeCreateOtableEditNameViewModel(h00.a, g2);
            }
            case 26: {
                Kc.d d3 = new Kc.d(((Dc.h)h00.m.get()));
                net.daum.android.cafe.v5.domain.usecase.user.l l1 = new net.daum.android.cafe.v5.domain.usecase.user.l(((Dc.h)h00.m.get()));
                Lc.a a1 = new Lc.a(((Dc.k)h00.b.A.get()), new OtableTenthUploadUseCase(((Dc.k)h00.b.A.get())));
                Kc.h h1 = new Kc.h(((Dc.h)h00.m.get()));
                Object object0 = f0.w.get();
                return new OcafeCreateOtableViewModel(h00.a, d3, l1, a1, h1, ((OcafeUserStatusController)object0));
            }
            case 27: {
                return new OcafeDrawerViewModel(h00.c(), new GetOcafeSideMenuFoldStateUseCase(((Dc.h)h00.m.get())), new net.daum.android.cafe.v5.domain.usecase.user.v(((Dc.h)h00.m.get())));
            }
            case 28: {
                h00.getClass();
                Object object1 = net.daum.android.cafe.v5.presentation.screen.otable.h.newInstance(new Jc.a(((Dc.h)h00.m.get())), new Jc.c(((Dc.h)h00.m.get())), new Jc.b(((Dc.h)h00.m.get())), new Jc.d(((Dc.h)h00.m.get())), h00.c(), R0.provideOtablePostVisitFeature(((LoginComponentManager)f0.J.get())));
                net.daum.android.cafe.v5.presentation.screen.otable.l.injectFavoriteStateEventBus(((OcafeFavoriteViewModel)object1), ((Qc.d)h00.b.M.get()));
                return object1;
            }
            case 29: {
                h00.getClass();
                return new OcafeLatestPostListViewModel(new net.daum.android.cafe.v5.domain.usecase.home.j(((Dc.h)h00.m.get())), h00.h(), new Ec.a(new CafeAdLoaderCompat()), h00.g(), ((Qc.e)f0.L.get()), ((OcafeUserStatusController)f0.w.get()));
            }
            case 30: {
                h00.getClass();
                return new OcafeProfileBlockedViewModel(new net.daum.android.cafe.v5.domain.usecase.block.f(((Dc.h)h00.m.get())), h00.f());
            }
            case 0x1F: {
                h00.getClass();
                return new OcafeProfileCertifiedViewModel(new net.daum.android.cafe.v5.domain.usecase.user.l(((Dc.h)h00.m.get())));
            }
            case 0x20: {
                h00.getClass();
                return new OcafeProfileCommentsViewModel(new net.daum.android.cafe.v5.domain.usecase.d(((Dc.h)h00.m.get())), new net.daum.android.cafe.v5.domain.usecase.c(((Dc.h)h00.m.get())));
            }
            case 33: {
                n n0 = new n(((Dc.h)h00.m.get()));
                net.daum.android.cafe.v5.domain.usecase.user.d d4 = new net.daum.android.cafe.v5.domain.usecase.user.d(((Dc.h)h00.m.get()));
                net.daum.android.cafe.v5.domain.usecase.user.c c3 = new net.daum.android.cafe.v5.domain.usecase.user.c(((Dc.h)h00.m.get()));
                net.daum.android.cafe.v5.domain.usecase.user.r r0 = new net.daum.android.cafe.v5.domain.usecase.user.r(((Dc.h)h00.m.get()));
                Lc.b b1 = new Lc.b(((Dc.k)h00.b.A.get()), new OtableTenthUploadUseCase(((Dc.k)h00.b.A.get())));
                net.daum.android.cafe.v5.domain.usecase.user.a a2 = new net.daum.android.cafe.v5.domain.usecase.user.a(((Dc.h)h00.m.get()));
                net.daum.android.cafe.v5.domain.usecase.user.o o3 = new net.daum.android.cafe.v5.domain.usecase.user.o(((Dc.h)h00.m.get()));
                Object object2 = f0.T.get();
                return new OcafeProfileCreateOrEditViewModel(h00.a, n0, d4, c3, r0, b1, a2, o3, ((T)object2));
            }
            case 34: {
                h00.getClass();
                return new OcafeProfileCreatedTablesViewModel(new net.daum.android.cafe.v5.domain.usecase.user.i(((Dc.h)h00.m.get())));
            }
            case 35: {
                h00.getClass();
                return new OcafeProfileJoinedTablesViewModel(new net.daum.android.cafe.v5.domain.usecase.e(((Dc.h)h00.m.get())));
            }
            case 36: {
                h00.getClass();
                return new OcafeProfileListViewModel(new net.daum.android.cafe.v5.domain.usecase.user.k(((Dc.h)h00.m.get())));
            }
            case 37: {
                h00.getClass();
                return new OcafeProfilePostsViewModel(new net.daum.android.cafe.v5.domain.usecase.g(((Dc.h)h00.m.get())), new net.daum.android.cafe.v5.domain.usecase.f(((Dc.h)h00.m.get())));
            }
            case 38: {
                h00.getClass();
                return new OcafeProfileViewModel(new net.daum.android.cafe.v5.domain.usecase.user.j(((Dc.h)h00.m.get())), new net.daum.android.cafe.v5.domain.usecase.user.f(((Dc.h)h00.m.get())), new net.daum.android.cafe.v5.domain.usecase.user.e(((Dc.h)h00.m.get())), new q(((Dc.g)h00.O.get())), new t(((Dc.g)h00.O.get())), h00.a);
            }
            case 39: {
                return new OcafeDevNoneRepositoryImpl();
            }
            case 40: {
                h00.getClass();
                return new OcafeSearchShotQueryViewModel(new net.daum.android.cafe.v5.domain.usecase.shot.d(((Dc.j)h00.Q.get())), new SuggestShotQueriesFeature(new GetSuggestShotQueriesUseCase(((Dc.j)h00.Q.get()))), new net.daum.android.cafe.v5.domain.usecase.shot.b(((Dc.j)h00.Q.get())));
            }
            case 41: {
                return new OcafeSearchShotRepositoryImpl(T0.provideRecentShotQueryEntityDataStore(((LoginComponentManager)f0.J.get())), h00.a(), ((Cc.b)f0.v.get()), ((C)f0.a0.get()));
            }
            case 42: {
                SearchShotUseCase searchShotUseCase0 = new SearchShotUseCase(((Dc.j)h00.Q.get()));
                net.daum.android.cafe.v5.domain.usecase.shot.a a3 = new net.daum.android.cafe.v5.domain.usecase.shot.a(((Dc.j)h00.Q.get()));
                net.daum.android.cafe.v5.domain.usecase.post.i i1 = h00.h();
                Object object3 = f0.L.get();
                Object object4 = f0.w.get();
                return new OcafeSearchShotResultViewModel(h00.a, searchShotUseCase0, a3, i1, ((Qc.e)object3), ((OcafeUserStatusController)object4));
            }
            case 43: {
                net.daum.android.cafe.v5.domain.usecase.home.o o4 = new net.daum.android.cafe.v5.domain.usecase.home.o(((Dc.h)h00.m.get()));
                CheckCreateTableFeature checkCreateTableFeature0 = (CheckCreateTableFeature)h00.n.get();
                return new OcafeTableExploreViewModel(h00.a, o4, checkCreateTableFeature0);
            }
            case 44: {
                return new s(h00.b(), new m(((Dc.h)h00.m.get())), new net.daum.android.cafe.v5.domain.usecase.home.n(((Dc.h)h00.m.get())));
            }
            case 45: {
                return new OcafeViewModel(((a)f0.i.get()), ((CheckCreateTableFeature)h00.n.get()), new Kc.l(((Dc.h)h00.m.get())), new DefaultCheckBlockedProfileUseCase(((Dc.h)h00.m.get())), new net.daum.android.cafe.v5.domain.usecase.b(((Dc.h)h00.m.get())), new net.daum.android.cafe.v5.domain.usecase.home.k(((Dc.h)h00.m.get())), new Ec.a(new CafeAdLoaderCompat()), new GetShouldShowProfileGuideUseCase(((Dc.h)h00.m.get())), new p(((Dc.h)h00.m.get())), h00.h(), new net.daum.android.cafe.v5.domain.usecase.home.l(((Dc.h)h00.m.get())), new net.daum.android.cafe.v5.domain.usecase.home.i(((Dc.h)h00.m.get())), h00.g(), ((CafeDataStore)f0.k.get()), ((OcafeUserStatusController)f0.w.get()), new TooltipFeature(((CafeDataStore)h00.b.k.get())));
            }
            case 46: {
                h00.getClass();
                return new OtableGrammarCheckViewModel(new net.daum.android.cafe.v5.domain.usecase.h(((Dc.h)h00.m.get())));
            }
            case 0x2F: {
                h00.getClass();
                return new OtableOpenGraphLoadViewModel(new net.daum.android.cafe.v5.domain.usecase.i(((Dc.h)h00.m.get())));
            }
            case 0x30: {
                return new net.daum.android.cafe.v5.presentation.screen.otable.restricted.k(h00.a);
            }
            case 49: {
                return new OtableSearchResultViewModel(h00.a);
            }
            case 50: {
                return new OtableSearchViewModel(((net.daum.android.cafe.activity.cafe.search.suggest.a)h00.a0.get()));
            }
            case 51: {
                return new SearchContentsHistoryInteractorImpl(U0.provideSearchHistoryDataStore(((LoginComponentManager)f0.J.get())));
            }
            case 52: {
                Kc.f f3 = new Kc.f(((Dc.h)h00.m.get()));
                Kc.e e2 = new Kc.e(((Dc.h)h00.m.get()));
                net.daum.android.cafe.v5.domain.usecase.user.g g3 = new net.daum.android.cafe.v5.domain.usecase.user.g(((Dc.h)h00.m.get()));
                u u0 = new u(((Dc.h)h00.m.get()));
                Kc.a a4 = new Kc.a(((Dc.h)h00.m.get()));
                net.daum.android.cafe.v5.domain.usecase.user.h h2 = new net.daum.android.cafe.v5.domain.usecase.user.h(((Dc.h)h00.m.get()));
                JoinTableUseCase joinTableUseCase0 = new JoinTableUseCase(((Dc.h)h00.m.get()));
                o o5 = new o(((CafeDataStore)h00.b.k.get()));
                Object object5 = f0.w.get();
                return new OtableViewModel(h00.a, f3, e2, g3, u0, a4, h2, joinTableUseCase0, o5, ((OcafeUserStatusController)object5));
            }
            case 53: {
                return new net.daum.android.cafe.v5.presentation.screen.otable.write.setting.h(h00.a);
            }
            case 54: {
                GetPopularListUseCase getPopularListUseCase0 = new GetPopularListUseCase(h00.a(), ((Ia.a)h00.b.e.get()));
                net.daum.android.cafe.activity.popular.usecase.b b2 = new net.daum.android.cafe.activity.popular.usecase.b(h00.a(), ((Ia.a)h00.b.e.get()));
                net.daum.android.cafe.activity.popular.usecase.d d5 = new net.daum.android.cafe.activity.popular.usecase.d(((Ia.a)h00.b.e.get()));
                net.daum.android.cafe.activity.popular.usecase.a a5 = new net.daum.android.cafe.activity.popular.usecase.a(h00.a(), ((Ia.a)h00.b.e.get()));
                LoadPopularAdUseCase loadPopularAdUseCase0 = new LoadPopularAdUseCase(new CafeAdLoaderCompat(), new net.daum.android.cafe.activity.popular.usecase.g(((Ha.b)h00.b.b0.get())));
                d d6 = h00.g();
                Ga.e e3 = new Ga.e(((net.daum.android.cafe.activity.d)h00.b.P.get()));
                return new PopularFragmentViewModel(h00.a, getPopularListUseCase0, b2, d5, a5, loadPopularAdUseCase0, d6, e3);
            }
            case 55: {
                return new PopularPageSelectViewModel(new Ga.e(((net.daum.android.cafe.activity.d)h00.b.P.get())), ((Ha.b)f0.b0.get()));
            }
            case 56: {
                return new PopularTableListViewModel(h00.g(), new net.daum.android.cafe.activity.popular.usecase.d(((Ia.a)h00.b.e.get())));
            }
            case 57: {
                Gc.g g4 = new Gc.g(h00.a(), ((Hb.e)h00.b.U.get()));
                return new ProfileActivityViewModel(h00.a, g4);
            }
            case 58: {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.imageviewer.d(h00.a);
            }
            case 59: {
                return new net.daum.android.cafe.activity.cafe.articlelist.read.e(h00.g());
            }
            case 60: {
                h00.getClass();
                return new SearchCommentResultViewModel(new net.daum.android.cafe.activity.search.result.comment.n(h00.a(), ((C)h00.b.a0.get())));
            }
            case 61: {
                G9.b b3 = new G9.b(h00.a(), ((E9.a)h00.b.c0.get()));
                G9.c c4 = new G9.c(h00.a(), ((E9.a)h00.b.c0.get()));
                return new SearchContentsViewModel(h00.a, b3, c4);
            }
            case 62: {
                h00.getClass();
                h00.b.getClass();
                return new SearchMainViewModel(new GetSearchRecommendCafesUseCase(Z0.provideHomeApi(Y0.provideCafeHomeClient())));
            }
            case 0x3F: {
                return new SettingViewModel(h00.b(), new cc.e(((a)h00.b.i.get())), new Gc.j(h00.a(), ((Hb.e)h00.b.U.get())));
            }
            case 0x40: {
                return new SubscribeViewModel(((a)f0.i.get()), f0.getMainTabFeature(), h00.e());
            }
            case 65: {
                h00.getClass();
                return new f0(new Jc.e(((Dc.h)h00.m.get())), new net.daum.android.cafe.v5.domain.usecase.compat.e(h00.a(), ((Hb.e)h00.b.U.get())));
            }
            case 66: {
                return new net.daum.android.cafe.activity.write.memo.n(((Dc.e)h00.q0.get()));
            }
            case 67: {
                return new w(((RetrofitManager)f0.Q.get()), ((ub.b)f0.d0.get()), ((ub.a)f0.e0.get()));
            }
            case 68: {
                return new U(this);
            }
            case 69: {
                return new Y(this);
            }
            case 70: {
                return new net.daum.android.cafe.v5.data.repository.v(h00.a(), ((ub.c)f0.h0.get()));
            }
            case 71: {
                return new Z(this);
            }
            case 72: {
                return new net.daum.android.cafe.activity.notice.cafeaction.c(((Hb.u)f0.i0.get()));
            }
            case 73: {
                return new a0(this);
            }
            case 74: {
                return new b0(this);
            }
            case 75: {
                return new c0(this);
            }
            case 76: {
                return new d0(this);
            }
            case 77: {
                h00.getClass();
                return new OtableProfileSuspendFeature(new net.daum.android.cafe.v5.domain.usecase.user.w(((Dc.h)h00.m.get())), new net.daum.android.cafe.v5.domain.usecase.user.x(((Dc.h)h00.m.get())), ((Mc.j)f0.O.get()));
            }
            case 78: {
                return new e0(this);
            }
            case 0x4F: {
                return new net.daum.android.cafe.f0(this);
            }
            case 80: {
                return new J(this);
            }
            case 81: {
                return new K(this);
            }
            case 82: {
                return new L(this);
            }
            case 83: {
                return new M(this);
            }
            case 84: {
                return new N(this);
            }
            case 85: {
                return new net.daum.android.cafe.v5.data.repository.K(((Cc.e)f0.j0.get()));
            }
            case 86: {
                return new net.daum.android.cafe.O(this);
            }
            case 87: {
                return new P(this);
            }
            case 88: {
                return new Q(this);
            }
            case 89: {
                return new S(this);
            }
            case 90: {
                return new net.daum.android.cafe.T(this);
            }
            case 91: {
                return new net.daum.android.cafe.V(this);
            }
            case 92: {
                return new net.daum.android.cafe.W(this);
            }
            case 93: {
                return new X(this);
            }
            default: {
                throw new AssertionError(v);
            }
        }
    }
}

