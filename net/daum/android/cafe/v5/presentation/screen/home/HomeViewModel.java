package net.daum.android.cafe.v5.presentation.screen.home;

import Gc.a;
import U7.l;
import U7.p;
import cc.c;
import java.util.List;
import java.util.UUID;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.homemain.apphome.AppHomeMigrationRepository;
import net.daum.android.cafe.extension.m;
import net.daum.android.cafe.extension.n;
import net.daum.android.cafe.extension.w;
import net.daum.android.cafe.v5.data.local.CafeDataStore;
import net.daum.android.cafe.v5.domain.feature.TooltipFeature;
import net.daum.android.cafe.v5.domain.feature.s;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.domain.model.home.HomeCategoryPopularArticleModel;
import net.daum.android.cafe.v5.domain.model.home.HomeHotPlaceItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeItemsModel;
import net.daum.android.cafe.v5.domain.model.home.HomeQuickIconsItemModel;
import net.daum.android.cafe.v5.domain.model.home.HomeTrendKeywordItemModel;
import net.daum.android.cafe.v5.domain.usecase.home.GetHomeCategoryArticlesUseCase;
import net.daum.android.cafe.v5.domain.usecase.home.e;
import net.daum.android.cafe.v5.domain.usecase.home.f;
import net.daum.android.cafe.v5.domain.usecase.home.g;
import net.daum.android.cafe.v5.domain.usecase.home.h;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.E;
import net.daum.android.cafe.v5.presentation.base.F;
import net.daum.android.cafe.v5.presentation.base.I;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.Category;
import net.daum.android.cafe.v5.presentation.model.home.HomeCategoryPopularArticleItem.CategoryAndArticles.Companion;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeItems.Page;
import net.daum.android.cafe.v5.presentation.model.home.HomeItems.Refresh;
import net.daum.android.cafe.v5.presentation.model.home.HomeItems;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconType;
import net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem.StarArticle;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem.Unknown;
import net.daum.android.cafe.v5.presentation.model.home.HomeTopItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 :2\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001:BY\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u0012\u0006\u0010\u0016\u001A\u00020\u0017\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0006\u0010\u001E\u001A\u00020\u001FJ\b\u0010 \u001A\u00020!H\u0002J\b\u0010\"\u001A\u00020!H\u0002J\u0006\u0010#\u001A\u00020\u001FJ\u0006\u0010$\u001A\u00020!J\u0018\u0010%\u001A\b\u0012\u0004\u0012\u00020\'0&*\b\u0012\u0004\u0012\u00020\'0&H\u0002J\u0006\u0010(\u001A\u00020!J\u0016\u0010)\u001A\u00020!2\u0006\u0010*\u001A\u00020+2\u0006\u0010,\u001A\u00020-J\u0006\u0010.\u001A\u00020!J\u0006\u0010/\u001A\u00020\u001FJ\u0006\u00100\u001A\u00020\u001FJ\u0006\u00101\u001A\u00020!J\u0006\u00102\u001A\u00020!J\u0006\u00103\u001A\u00020!J\u000E\u00104\u001A\u00020!2\u0006\u00105\u001A\u000206J\u000E\u00107\u001A\u00020\u001F2\u0006\u00108\u001A\u000209R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u000FX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0013X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0014\u001A\u00020\u0015X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\u0017X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u001A\u001A\u0004\u0018\u00010\u001BX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u001C\u001A\u0004\u0018\u00010\u001DX\u0082\u000E\u00A2\u0006\u0002\n\u0000\u00A8\u0006;"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/home/HomeViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/home/HomeUiState;", "Lnet/daum/android/cafe/v5/presentation/screen/home/HomeUiEvent;", "getLoginStateChangedUseCase", "Lnet/daum/android/cafe/login/domain/usecase/GetLoginStateChangedUseCase;", "getHomeItemsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetHomeItemsUseCase;", "getHomeQuickIconsUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetHomeQuickIconsUseCase;", "getHomeCategoryArticlesUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetHomeCategoryArticlesUseCase;", "getHomeTrendUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetHomeTrendUseCase;", "getHomeHotPlacesUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/home/GetHomeHotPlacesUseCase;", "checkCafeMemberExistUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/cafe/CheckCafeMemberExistUseCase;", "tooltipFeature", "Lnet/daum/android/cafe/v5/domain/feature/TooltipFeature;", "appHomeMigrationRepository", "Lnet/daum/android/cafe/activity/homemain/apphome/AppHomeMigrationRepository;", "dataStore", "Lnet/daum/android/cafe/v5/data/local/CafeDataStore;", "<init>", "(Lnet/daum/android/cafe/login/domain/usecase/GetLoginStateChangedUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/GetHomeItemsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/GetHomeQuickIconsUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/GetHomeCategoryArticlesUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/GetHomeTrendUseCase;Lnet/daum/android/cafe/v5/domain/usecase/home/GetHomeHotPlacesUseCase;Lnet/daum/android/cafe/v5/domain/usecase/cafe/CheckCafeMemberExistUseCase;Lnet/daum/android/cafe/v5/domain/feature/TooltipFeature;Lnet/daum/android/cafe/activity/homemain/apphome/AppHomeMigrationRepository;Lnet/daum/android/cafe/v5/data/local/CafeDataStore;)V", "latestTrendDayHour", "Lnet/daum/android/cafe/extension/DayHour;", "latestHotPlaceHourMin", "Lnet/daum/android/cafe/extension/HourMin;", "setup", "", "observeLoginState", "Lkotlinx/coroutines/Job;", "observeIsSettingBadge", "fetch", "fetchMore", "saveLatestTime", "", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItem;", "refreshQuickIcons", "refreshCategoryArticle", "date", "", "category", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$Category;", "deleteAppHomeMigration", "updateTrend", "updateHotPlaces", "updateShowSearchTooltip", "updateSettingBadgeOff", "updateSearchTooltipClickedTimeUseCase", "updateSelectedQuickIcon", "type", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconType;", "checkFanCafeMemberExist", "article", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeRecommendFanCafeItem$StarArticle;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeViewModel extends CafeStateViewModel {
    public static final int $stable;
    public final CafeDataStore A;
    public n B;
    public w C;
    public static final x Companion;
    public static final s D;
    public final c r;
    public final f s;
    public final g t;
    public final GetHomeCategoryArticlesUseCase u;
    public final h v;
    public final e w;
    public final a x;
    public final TooltipFeature y;
    public final AppHomeMigrationRepository z;

    static {
        HomeViewModel.Companion = new x(null);
        HomeViewModel.$stable = 8;
        HomeViewModel.D = new s("FIRST_SEARCH_TOOLTIP_CLICKED_TIME", "LAST_SEARCH_TOOLTIP_SEEN_TIME_PER_DAY");
    }

    public HomeViewModel(c c0, f f0, g g0, GetHomeCategoryArticlesUseCase getHomeCategoryArticlesUseCase0, h h0, e e0, a a0, TooltipFeature tooltipFeature0, AppHomeMigrationRepository appHomeMigrationRepository0, CafeDataStore cafeDataStore0) {
        A.checkNotNullParameter(c0, "getLoginStateChangedUseCase");
        A.checkNotNullParameter(f0, "getHomeItemsUseCase");
        A.checkNotNullParameter(g0, "getHomeQuickIconsUseCase");
        A.checkNotNullParameter(getHomeCategoryArticlesUseCase0, "getHomeCategoryArticlesUseCase");
        A.checkNotNullParameter(h0, "getHomeTrendUseCase");
        A.checkNotNullParameter(e0, "getHomeHotPlacesUseCase");
        A.checkNotNullParameter(a0, "checkCafeMemberExistUseCase");
        A.checkNotNullParameter(tooltipFeature0, "tooltipFeature");
        A.checkNotNullParameter(appHomeMigrationRepository0, "appHomeMigrationRepository");
        A.checkNotNullParameter(cafeDataStore0, "dataStore");
        super(new net.daum.android.cafe.v5.presentation.screen.home.s(null, false, false, null, null, null, null, 0x7F, null));
        this.r = c0;
        this.s = f0;
        this.t = g0;
        this.u = getHomeCategoryArticlesUseCase0;
        this.v = h0;
        this.w = e0;
        this.x = a0;
        this.y = tooltipFeature0;
        this.z = appHomeMigrationRepository0;
        this.A = cafeDataStore0;
    }

    public static final c access$getGetLoginStateChangedUseCase$p(HomeViewModel homeViewModel0) {
        return homeViewModel0.r;
    }

    public static final Object access$refreshCategoryArticle$lambda$3$from$2(Companion homeCategoryPopularArticleItem$CategoryAndArticles$Companion0, HomeCategoryPopularArticleModel homeCategoryPopularArticleModel0, d d0) {
        return homeCategoryPopularArticleItem$CategoryAndArticles$Companion0.from(homeCategoryPopularArticleModel0);
    }

    public static final Object access$refreshQuickIcons$lambda$1$from(net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.Companion homeQuickIconsItem$Companion0, HomeQuickIconsItemModel homeQuickIconsItemModel0, d d0) {
        return homeQuickIconsItem$Companion0.from(homeQuickIconsItemModel0);
    }

    public static final List access$saveLatestTime(HomeViewModel homeViewModel0, List list0) {
        homeViewModel0.getClass();
        for(Object object0: list0) {
            HomeItem homeItem0 = (HomeItem)object0;
            if(homeItem0 instanceof HomeTrendKeywordItem) {
                homeViewModel0.B = ((HomeTrendKeywordItem)homeItem0).getDayAndHour();
            }
            else if(homeItem0 instanceof HomeHotPlaceItem) {
                homeViewModel0.C = ((HomeHotPlaceItem)homeItem0).getHourMin();
            }
        }
        return list0;
    }

    public static final Object access$updateHotPlaces$lambda$11$lambda$10$from$9(net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.Companion homeHotPlaceItem$Companion0, HomeHotPlaceItemModel homeHotPlaceItemModel0, d d0) {
        return homeHotPlaceItem$Companion0.from(homeHotPlaceItemModel0);
    }

    public static final Object access$updateTrend$lambda$5$from$4(net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Companion homeTrendKeywordItem$Companion0, HomeTrendKeywordItemModel homeTrendKeywordItemModel0, d d0) {
        return homeTrendKeywordItem$Companion0.from(homeTrendKeywordItemModel0);
    }

    public final void checkFanCafeMemberExist(StarArticle homeRecommendFanCafeItem$StarArticle0) {
        A.checkNotNullParameter(homeRecommendFanCafeItem$StarArticle0, "article");
        CafeStateViewModel.launchInScopeWithState$default(this, this.onSuccess(this.x.invoke(homeRecommendFanCafeItem$StarArticle0.getGrpId()), new p(homeRecommendFanCafeItem$StarArticle0, null) {
            final StarArticle $article;
            boolean Z$0;
            int label;

            {
                HomeViewModel.this = homeViewModel0;
                this.$article = homeRecommendFanCafeItem$StarArticle0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.checkFanCafeMemberExist.1(HomeViewModel.this, this.$article, d0);
                d1.Z$0 = ((Boolean)object0).booleanValue();
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Boolean)object0).booleanValue(), ((d)object1));
            }

            public final Object invoke(boolean z, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.checkFanCafeMemberExist.1)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                boolean z = this.Z$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(z) {
                            net.daum.android.cafe.v5.presentation.screen.home.p p0 = new net.daum.android.cafe.v5.presentation.screen.home.p(this.$article);
                            HomeViewModel.this.setEvent(p0);
                            return L.INSTANCE;
                        }
                        E e0 = new E(OcafeError.Companion.message(Z0.ocafe_error_message_for_check_fan_cafe_member_exists, new Object[]{this.$article.getKeyword()}), new F(new u(1, HomeViewModel.this, this.$article)), I.INSTANCE, true, Z0.cafe_join_member, 0, 0x20, null);
                        this.Z$0 = false;
                        this.label = 1;
                        return HomeViewModel.this.emit(HomeViewModel.this.getShowAlertMessageEvent(), e0, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }

            private static final L invokeSuspend$lambda$0(HomeViewModel homeViewModel0, StarArticle homeRecommendFanCafeItem$StarArticle0) {
                homeViewModel0.setEvent(new q(homeRecommendFanCafeItem$StarArticle0));
                return L.INSTANCE;
            }
        }), null, 1, null);
    }

    public final N0 deleteAppHomeMigration() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                HomeViewModel.this = homeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.deleteAppHomeMigration.1(HomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.deleteAppHomeMigration.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return HomeViewModel.this.z.resetMigrationForDev(this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final void fetch() {
        CafeStateViewModel.launchWithState$default(this, null, new U7.q(null) {
            Object L$0;
            int label;

            {
                HomeViewModel.this = homeViewModel0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((net.daum.android.cafe.v5.presentation.screen.home.s)object1), ((d)object2));
            }

            public final Object invoke(V v0, net.daum.android.cafe.v5.presentation.screen.home.s s0, d d0) {
                net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1 homeViewModel$fetch$10 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1(HomeViewModel.this, d0);
                homeViewModel$fetch$10.L$0 = s0;
                return homeViewModel$fetch$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                net.daum.android.cafe.v5.presentation.screen.home.s s0 = (net.daum.android.cafe.v5.presentation.screen.home.s)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                u u0 = new u(2, HomeViewModel.this, s0);
                kotlinx.coroutines.flow.h h0 = CafeStateStoreFlow.stateValueFlow$default(HomeViewModel.this, null, u0, 1, null);
                net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.2 homeViewModel$fetch$1$20 = new U7.q() {
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((net.daum.android.cafe.v5.presentation.screen.home.s)object0), ((Refresh)object1), ((d)object2));
                    }

                    public final Object invoke(net.daum.android.cafe.v5.presentation.screen.home.s s0, Refresh homeItems$Refresh0, d d0) {
                        net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.2 homeViewModel$fetch$1$20 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.2(d0);
                        homeViewModel$fetch$1$20.L$0 = s0;
                        homeViewModel$fetch$1$20.L$1 = homeItems$Refresh0;
                        return homeViewModel$fetch$1$20.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        net.daum.android.cafe.v5.presentation.screen.home.s s0 = (net.daum.android.cafe.v5.presentation.screen.home.s)this.L$0;
                        Refresh homeItems$Refresh0 = (Refresh)this.L$1;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        HomeTopItem homeTopItem0 = homeItems$Refresh0.getTopItem();
                        String s1 = UUID.randomUUID().toString();
                        A.checkNotNullExpressionValue(s1, "toString(...)");
                        return net.daum.android.cafe.v5.presentation.screen.home.s.copy$default(s0, null, false, false, null, homeTopItem0, null, s1, 0x2F, null);
                    }
                };
                kotlinx.coroutines.flow.h h1 = HomeViewModel.this.mapIfSuccess(h0, homeViewModel$fetch$1$20);
                net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.3 homeViewModel$fetch$1$30 = new U7.q() {
                    Object L$0;
                    int label;

                    {
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((net.daum.android.cafe.v5.presentation.screen.home.s)object0), ((OcafeError)object1), ((d)object2));
                    }

                    public final Object invoke(net.daum.android.cafe.v5.presentation.screen.home.s s0, OcafeError ocafeError0, d d0) {
                        net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.3 homeViewModel$fetch$1$30 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.3(d0);
                        homeViewModel$fetch$1$30.L$0 = s0;
                        return homeViewModel$fetch$1$30.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        net.daum.android.cafe.v5.presentation.screen.home.s s0 = (net.daum.android.cafe.v5.presentation.screen.home.s)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return net.daum.android.cafe.v5.presentation.screen.home.s.copy$default(s0, null, false, false, null, Unknown.INSTANCE, null, null, 0x6F, null);
                    }
                };
                kotlinx.coroutines.flow.h h2 = HomeViewModel.this.mapIfError(h1, homeViewModel$fetch$1$30);
                y y0 = new y(1);
                HomeViewModel.this.launchInScopeWithState(h2, PagingLoadType.REFRESH, y0);
                return L.INSTANCE;

                @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel$fetch$1$1$1", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItems$Refresh;", "it", "Lnet/daum/android/cafe/v5/domain/model/home/HomeItemsModel;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.1 extends SuspendLambda implements p {
                    final net.daum.android.cafe.v5.presentation.screen.home.s $curState;
                    Object L$0;
                    int label;

                    public net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.1(net.daum.android.cafe.v5.presentation.screen.home.s s0, d d0) {
                        this.$curState = s0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.1(this.$curState, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((HomeItemsModel)object0), ((d)object1));
                    }

                    public final Object invoke(HomeItemsModel homeItemsModel0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.1)this.create(homeItemsModel0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        HomeItemsModel homeItemsModel0 = (HomeItemsModel)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        boolean z = this.$curState.isLoggedIn();
                        return HomeItems.Companion.from(homeItemsModel0, z);
                    }
                }


                @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel$fetch$1$1$2", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItems$Refresh;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.2 extends SuspendLambda implements p {
                    Object L$0;
                    int label;

                    public net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.2(HomeViewModel homeViewModel0, d d0) {
                        HomeViewModel.this = homeViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.2(HomeViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Refresh)object0), ((d)object1));
                    }

                    public final Object invoke(Refresh homeItems$Refresh0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.2)this.create(homeItems$Refresh0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Refresh homeItems$Refresh0 = (Refresh)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        HomeViewModel.access$saveLatestTime(HomeViewModel.this, homeItems$Refresh0.getItems());
                        return L.INSTANCE;
                    }
                }


                @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel$fetch$1$1$4", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.4 extends SuspendLambda implements l {
                    int label;

                    public net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.4(d d0) {
                        super(1, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(d d0) {
                        return new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.4(d0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((d)object0));
                    }

                    public final Object invoke(d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.4)this.create(d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return net.daum.android.cafe.v5.presentation.model.OcafeError.Companion.error$default(OcafeError.Companion, ErrorLayoutType.INTERNAL, null, 2, null);
                    }
                }

            }

            private static final kotlinx.coroutines.flow.h invokeSuspend$lambda$1(HomeViewModel homeViewModel0, net.daum.android.cafe.v5.presentation.screen.home.s s0) {
                return homeViewModel0.mapToErrorIfSuccess(homeViewModel0.onSuccess(homeViewModel0.mapData(homeViewModel0.ignoreCommonError(homeViewModel0.s.invoke(1)), new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.1(s0, null)), new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.2(homeViewModel0, null)), new y(0), new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetch.1.1.4(null));
            }

            private static final boolean invokeSuspend$lambda$1$lambda$0(Refresh homeItems$Refresh0) {
                return homeItems$Refresh0.getItems().isEmpty();
            }

            private static final Tc.n invokeSuspend$lambda$2(net.daum.android.cafe.v5.presentation.screen.home.s s0) {
                return s0.getHomeItems();
            }
        }, 1, null);
    }

    public final N0 fetchMore() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                HomeViewModel.this = homeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetchMore.1(HomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetchMore.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                net.daum.android.cafe.v5.presentation.screen.home.w w0 = new net.daum.android.cafe.v5.presentation.screen.home.w(HomeViewModel.this, 1);
                kotlinx.coroutines.flow.h h0 = CafeStateStoreFlow.stateValueFlow$default(HomeViewModel.this, null, w0, 1, null);
                y y0 = new y(2);
                HomeViewModel.this.launchInScopeWithState(h0, PagingLoadType.PAGE, y0);
                return L.INSTANCE;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetchMore.1.1.1 extends AdaptedFunctionReference implements p {
                    public net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetchMore.1.1.1(Object object0) {
                        super(2, object0, net.daum.android.cafe.v5.presentation.model.home.HomeItems.Companion.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/home/HomeItemsModel;)Lnet/daum/android/cafe/v5/presentation/model/home/HomeItems$Page;", 4);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((HomeItemsModel)object0), ((d)object1));
                    }

                    public final Object invoke(HomeItemsModel homeItemsModel0, d d0) {
                        return net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetchMore.1.invokeSuspend$lambda$0$from(((net.daum.android.cafe.v5.presentation.model.home.HomeItems.Companion)this.receiver), homeItemsModel0, d0);
                    }
                }


                @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel$fetchMore$1$1$2", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeItems$Page;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
                final class net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetchMore.1.1.2 extends SuspendLambda implements p {
                    Object L$0;
                    int label;

                    public net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetchMore.1.1.2(HomeViewModel homeViewModel0, d d0) {
                        HomeViewModel.this = homeViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetchMore.1.1.2(HomeViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Page)object0), ((d)object1));
                    }

                    public final Object invoke(Page homeItems$Page0, d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetchMore.1.1.2)this.create(homeItems$Page0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Page homeItems$Page0 = (Page)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        List list0 = homeItems$Page0.getItems();
                        HomeViewModel.access$saveLatestTime(HomeViewModel.this, list0);
                        return L.INSTANCE;
                    }
                }

            }

            private static final kotlinx.coroutines.flow.h invokeSuspend$lambda$0(HomeViewModel homeViewModel0) {
                return homeViewModel0.onSuccess(homeViewModel0.mapData(homeViewModel0.ignoreCommonError(homeViewModel0.s.invoke(2)), new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetchMore.1.1.1(HomeItems.Companion)), new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.fetchMore.1.1.2(homeViewModel0, null));
            }

            private static final Object invokeSuspend$lambda$0$from(net.daum.android.cafe.v5.presentation.model.home.HomeItems.Companion homeItems$Companion0, HomeItemsModel homeItemsModel0, d d0) {
                return homeItems$Companion0.from(homeItemsModel0);
            }

            private static final Tc.n invokeSuspend$lambda$1(net.daum.android.cafe.v5.presentation.screen.home.s s0) {
                return s0.getHomeItems();
            }
        }, 1, null);
    }

    public final N0 refreshCategoryArticle(String s, Category homeCategoryPopularArticleItem$Category0) {
        A.checkNotNullParameter(s, "date");
        A.checkNotNullParameter(homeCategoryPopularArticleItem$Category0, "category");
        return this.launchInScopeWithState(this.mapOnEach(CafeStateStoreFlow.stateValueFlow$default(this, null, new t(this, s, homeCategoryPopularArticleItem$Category0, 0), 1, null), new U7.q(null) {
            final Category $category;
            Object L$0;
            Object L$1;
            int label;

            {
                this.$category = homeCategoryPopularArticleItem$Category0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((net.daum.android.cafe.v5.presentation.screen.home.s)object0), ((CafeAsyncState)object1), ((d)object2));
            }

            public final Object invoke(net.daum.android.cafe.v5.presentation.screen.home.s s0, CafeAsyncState cafeAsyncState0, d d0) {
                net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.refreshCategoryArticle.2 homeViewModel$refreshCategoryArticle$20 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.refreshCategoryArticle.2(this.$category, d0);
                homeViewModel$refreshCategoryArticle$20.L$0 = s0;
                homeViewModel$refreshCategoryArticle$20.L$1 = cafeAsyncState0;
                return homeViewModel$refreshCategoryArticle$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                net.daum.android.cafe.v5.presentation.screen.home.s s0 = (net.daum.android.cafe.v5.presentation.screen.home.s)this.L$0;
                CafeAsyncState cafeAsyncState0 = (CafeAsyncState)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Tc.n n0 = s0.getHomeItems();
                return net.daum.android.cafe.v5.presentation.screen.home.s.copy$default(s0, null, false, false, null, null, ((Tc.n)n0.update(new B(n0, this.$category, cafeAsyncState0))), null, 0x5F, null);
            }
        }));

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.refreshCategoryArticle.1.1 extends AdaptedFunctionReference implements p {
            public net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.refreshCategoryArticle.1.1(Object object0) {
                super(2, object0, Companion.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/home/HomeCategoryPopularArticleModel;)Lnet/daum/android/cafe/v5/presentation/model/home/HomeCategoryPopularArticleItem$CategoryAndArticles;", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((HomeCategoryPopularArticleModel)object0), ((d)object1));
            }

            public final Object invoke(HomeCategoryPopularArticleModel homeCategoryPopularArticleModel0, d d0) {
                return HomeViewModel.access$refreshCategoryArticle$lambda$3$from$2(((Companion)this.receiver), homeCategoryPopularArticleModel0, d0);
            }
        }

    }

    public final N0 refreshQuickIcons() {
        return this.launchInScopeWithState(this.mapIfSuccess(CafeStateStoreFlow.stateValueFlow$default(this, null, new net.daum.android.cafe.v5.presentation.screen.home.w(this, 0), 1, null), new U7.q() {
            Object L$0;
            Object L$1;
            int label;

            {
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((net.daum.android.cafe.v5.presentation.screen.home.s)object0), ((HomeQuickIconsItem)object1), ((d)object2));
            }

            public final Object invoke(net.daum.android.cafe.v5.presentation.screen.home.s s0, HomeQuickIconsItem homeQuickIconsItem0, d d0) {
                net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.refreshQuickIcons.2 homeViewModel$refreshQuickIcons$20 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.refreshQuickIcons.2(d0);
                homeViewModel$refreshQuickIcons$20.L$0 = s0;
                homeViewModel$refreshQuickIcons$20.L$1 = homeQuickIconsItem0;
                return homeViewModel$refreshQuickIcons$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                net.daum.android.cafe.v5.presentation.screen.home.s s0 = (net.daum.android.cafe.v5.presentation.screen.home.s)this.L$0;
                HomeQuickIconsItem homeQuickIconsItem0 = (HomeQuickIconsItem)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Tc.n n0 = s0.getHomeItems();
                return net.daum.android.cafe.v5.presentation.screen.home.s.copy$default(s0, null, false, false, null, null, ((Tc.n)n0.update(new C(n0, homeQuickIconsItem0))), null, 0x5F, null);
            }
        }));

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.refreshQuickIcons.1.1 extends AdaptedFunctionReference implements p {
            public net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.refreshQuickIcons.1.1(Object object0) {
                super(2, object0, net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.Companion.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/home/HomeQuickIconsItemModel;)Lnet/daum/android/cafe/v5/presentation/model/home/HomeQuickIconsItem;", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((HomeQuickIconsItemModel)object0), ((d)object1));
            }

            public final Object invoke(HomeQuickIconsItemModel homeQuickIconsItemModel0, d d0) {
                return HomeViewModel.access$refreshQuickIcons$lambda$1$from(((net.daum.android.cafe.v5.presentation.model.home.HomeQuickIconsItem.Companion)this.receiver), homeQuickIconsItemModel0, d0);
            }
        }

    }

    public final void setup() {
        CafeStateViewModel.launch$default(this, null, new HomeViewModel.observeLoginState.1(this, null), 1, null);
        CafeStateViewModel.launch$default(this, null, new HomeViewModel.observeIsSettingBadge.1(this, null), 1, null);
    }

    public final void updateHotPlaces() {
        this.withState(new v(this, 0));

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.1.1 extends AdaptedFunctionReference implements p {
            public net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.1.1(Object object0) {
                super(2, object0, net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.Companion.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/home/HomeHotPlaceItemModel;)Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem;", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((HomeHotPlaceItemModel)object0), ((d)object1));
            }

            public final Object invoke(HomeHotPlaceItemModel homeHotPlaceItemModel0, d d0) {
                return HomeViewModel.access$updateHotPlaces$lambda$11$lambda$10$from$9(((net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem.Companion)this.receiver), homeHotPlaceItemModel0, d0);
            }
        }


        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel$updateHotPlaces$1$1$2", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.1.2 extends SuspendLambda implements p {
            final w $currentHourMin;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.1.2(HomeViewModel homeViewModel0, w w0, d d0) {
                HomeViewModel.this = homeViewModel0;
                this.$currentHourMin = w0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.1.2(HomeViewModel.this, this.$currentHourMin, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((HomeHotPlaceItem)object0), ((d)object1));
            }

            public final Object invoke(HomeHotPlaceItem homeHotPlaceItem0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.1.2)this.create(homeHotPlaceItem0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                HomeViewModel.this.C = this.$currentHourMin;
                return L.INSTANCE;
            }
        }


        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel$updateHotPlaces$1$2", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0003\u001A\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/screen/home/HomeUiState;", "state", "data", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeHotPlaceItem;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.2 extends SuspendLambda implements U7.q {
            final boolean $isRefresh;
            Object L$0;
            Object L$1;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.2(boolean z, d d0) {
                this.$isRefresh = z;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((net.daum.android.cafe.v5.presentation.screen.home.s)object0), ((HomeHotPlaceItem)object1), ((d)object2));
            }

            public final Object invoke(net.daum.android.cafe.v5.presentation.screen.home.s s0, HomeHotPlaceItem homeHotPlaceItem0, d d0) {
                net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.2 homeViewModel$updateHotPlaces$1$20 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateHotPlaces.1.2(this.$isRefresh, d0);
                homeViewModel$updateHotPlaces$1$20.L$0 = s0;
                homeViewModel$updateHotPlaces$1$20.L$1 = homeHotPlaceItem0;
                return homeViewModel$updateHotPlaces$1$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                net.daum.android.cafe.v5.presentation.screen.home.s s0 = (net.daum.android.cafe.v5.presentation.screen.home.s)this.L$0;
                HomeHotPlaceItem homeHotPlaceItem0 = (HomeHotPlaceItem)this.L$1;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                if(this.$isRefresh) {
                    Tc.n n0 = s0.getHomeItems();
                    return net.daum.android.cafe.v5.presentation.screen.home.s.copy$default(s0, null, false, false, null, null, ((Tc.n)n0.update(new D(n0, homeHotPlaceItem0))), null, 0x5F, null);
                }
                Tc.n n1 = s0.getHomeItems();
                return net.daum.android.cafe.v5.presentation.screen.home.s.copy$default(s0, null, false, false, null, null, ((Tc.n)n1.update(new net.daum.android.cafe.v5.presentation.screen.home.E(n1, homeHotPlaceItem0))), null, 0x5F, null);
            }
        }

    }

    public final N0 updateSearchTooltipClickedTimeUseCase() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                HomeViewModel.this = homeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateSearchTooltipClickedTimeUseCase.1(HomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateSearchTooltipClickedTimeUseCase.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return HomeViewModel.this.y.setFirstTooltipShownToday(HomeViewModel.D, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 updateSelectedQuickIcon(HomeQuickIconType homeQuickIconType0) {
        A.checkNotNullParameter(homeQuickIconType0, "type");
        return CafeStateViewModel.launch$default(this, null, new p(homeQuickIconType0, null) {
            final HomeQuickIconType $type;
            int label;

            {
                HomeViewModel.this = homeViewModel0;
                this.$type = homeQuickIconType0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateSelectedQuickIcon.1(HomeViewModel.this, this.$type, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateSelectedQuickIcon.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return HomeViewModel.this.A.setHomeLastQuickIconType(this.$type.name(), this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final N0 updateSettingBadgeOff() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                HomeViewModel.this = homeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateSettingBadgeOff.1(HomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateSettingBadgeOff.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        if(HomeViewModel.this.A.setMainTabBadgeOn(MainTab.HOME, false, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.label = 2;
                return HomeViewModel.this.A.setSettingBadgeOn(false, this) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 updateShowSearchTooltip() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                HomeViewModel.this = homeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateShowSearchTooltip.1(HomeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateShowSearchTooltip.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = HomeViewModel.this.y.isShowTooltipFlow(HomeViewModel.D, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                z z0 = new z(((Boolean)object0).booleanValue(), 1);
                HomeViewModel.this.setState(z0);
                return L.INSTANCE;
            }

            private static final net.daum.android.cafe.v5.presentation.screen.home.s invokeSuspend$lambda$0(boolean z, net.daum.android.cafe.v5.presentation.screen.home.s s0) {
                return net.daum.android.cafe.v5.presentation.screen.home.s.copy$default(s0, null, false, z, null, null, null, null, 0x7B, null);
            }
        }, 1, null);
    }

    public final void updateTrend() {
        n n0 = m.getCurrentDayHour();
        if(this.B != null && !A.areEqual(n0, this.B)) {
            this.launchInScopeWithState(this.mapIfSuccess(CafeStateStoreFlow.stateValueFlow$default(this, null, new u(0, this, n0), 1, null), new U7.q() {
                Object L$0;
                Object L$1;
                int label;

                {
                    super(3, d0);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    return this.invoke(((net.daum.android.cafe.v5.presentation.screen.home.s)object0), ((HomeTrendKeywordItem)object1), ((d)object2));
                }

                public final Object invoke(net.daum.android.cafe.v5.presentation.screen.home.s s0, HomeTrendKeywordItem homeTrendKeywordItem0, d d0) {
                    net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateTrend.2 homeViewModel$updateTrend$20 = new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateTrend.2(d0);
                    homeViewModel$updateTrend$20.L$0 = s0;
                    homeViewModel$updateTrend$20.L$1 = homeTrendKeywordItem0;
                    return homeViewModel$updateTrend$20.invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    net.daum.android.cafe.v5.presentation.screen.home.s s0 = (net.daum.android.cafe.v5.presentation.screen.home.s)this.L$0;
                    HomeTrendKeywordItem homeTrendKeywordItem0 = (HomeTrendKeywordItem)this.L$1;
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    Tc.n n0 = s0.getHomeItems();
                    return net.daum.android.cafe.v5.presentation.screen.home.s.copy$default(s0, null, false, false, null, null, ((Tc.n)n0.update(new net.daum.android.cafe.v5.presentation.screen.home.F(n0, homeTrendKeywordItem0))), null, 0x5F, null);
                }
            }));
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateTrend.1.1 extends AdaptedFunctionReference implements p {
            public net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateTrend.1.1(Object object0) {
                super(2, object0, net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Companion.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/home/HomeTrendKeywordItemModel;)Lnet/daum/android/cafe/v5/presentation/model/home/HomeTrendKeywordItem;", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((HomeTrendKeywordItemModel)object0), ((d)object1));
            }

            public final Object invoke(HomeTrendKeywordItemModel homeTrendKeywordItemModel0, d d0) {
                return HomeViewModel.access$updateTrend$lambda$5$from$4(((net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem.Companion)this.receiver), homeTrendKeywordItemModel0, d0);
            }
        }


        @O7.d(c = "net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel$updateTrend$1$2", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTrendKeywordItem;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateTrend.1.2 extends SuspendLambda implements p {
            final n $currentDayHour;
            int label;

            public net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateTrend.1.2(HomeViewModel homeViewModel0, n n0, d d0) {
                HomeViewModel.this = homeViewModel0;
                this.$currentDayHour = n0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateTrend.1.2(HomeViewModel.this, this.$currentDayHour, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((HomeTrendKeywordItem)object0), ((d)object1));
            }

            public final Object invoke(HomeTrendKeywordItem homeTrendKeywordItem0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.home.HomeViewModel.updateTrend.1.2)this.create(homeTrendKeywordItem0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                HomeViewModel.this.B = this.$currentDayHour;
                return L.INSTANCE;
            }
        }

    }
}

