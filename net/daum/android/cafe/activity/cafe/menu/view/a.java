package net.daum.android.cafe.activity.cafe.menu.view;

import Id.e;
import android.content.Context;
import android.os.Bundle;
import androidx.activity.OnBackPressedDispatcher;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.k;
import androidx.compose.foundation.lazy.o;
import androidx.compose.foundation.lazy.p;
import androidx.compose.runtime.D1;
import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.s0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.cafe.search.suggest.f;
import net.daum.android.cafe.activity.cafe.search.suggest.i;
import net.daum.android.cafe.activity.cafe.view.d;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.activity.myfeed.MyFeedActivity;
import net.daum.android.cafe.activity.photo.F;
import net.daum.android.cafe.activity.photo.PickPhotoActivity;
import net.daum.android.cafe.activity.photo.t;
import net.daum.android.cafe.activity.profile.ProfileActivityViewModel;
import net.daum.android.cafe.activity.profile.ProfileArticleFragment;
import net.daum.android.cafe.activity.profile.ProfileCommentArticleFragment;
import net.daum.android.cafe.activity.profile.ProfileFollowerViewModel;
import net.daum.android.cafe.activity.profile.ProfileFollowingViewModel;
import net.daum.android.cafe.activity.profile.view.A;
import net.daum.android.cafe.activity.profile.view.D;
import net.daum.android.cafe.activity.profile.view.G;
import net.daum.android.cafe.activity.profile.view.I;
import net.daum.android.cafe.activity.search.SearchActivity;
import net.daum.android.cafe.activity.search.SearchActivityViewModel;
import net.daum.android.cafe.activity.search.main.SearchTrendListComposeView;
import net.daum.android.cafe.activity.search.result.SearchResultFragment;
import net.daum.android.cafe.activity.search.result.SearchTargetInitParam;
import net.daum.android.cafe.activity.search.result.comment.OcafeCommentSearchFilter.SortOrder;
import net.daum.android.cafe.activity.search.result.comment.SearchCommentResultFragment;
import net.daum.android.cafe.activity.search.result.comment.c;
import net.daum.android.cafe.activity.setting.keyword.h;
import net.daum.android.cafe.extension.B;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.TiaraSectionKt;
import net.daum.android.cafe.g;
import net.daum.android.cafe.model.push.PushGroup;
import net.daum.android.cafe.push.NotificationDatabase_Impl;
import net.daum.android.cafe.push.PushMessageHandler;
import net.daum.android.cafe.push.gcm.CafeFirebaseMessagingService;
import net.daum.android.cafe.push.l;
import net.daum.android.cafe.v5.domain.model.RecommendTableItemModel;
import net.daum.android.cafe.v5.presentation.model.home.HomeBannersItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeHotPlaceItem;
import net.daum.android.cafe.v5.presentation.model.home.HomeRecommendFanCafeItem;
import net.daum.android.cafe.v5.presentation.screen.ocafe.certified.CertifiedTableCertifyFragment;
import net.daum.android.cafe.v5.presentation.screen.ocafe.certified.CertifiedTableEnterFragment;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;
import u5.s;
import xd.m;

public final class a implements U7.a {
    public final int b;
    public final Object c;

    public a(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        int v;
        boolean z = true;
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                b b0 = ((CafeMenuLayout)object0).g;
                if(b0 != null) {
                    ((d)b0).onClickCloseDrawer();
                }
                return L.INSTANCE;
            }
            case 1: {
                return CafeMenuTitleBar.c(((CafeMenuTitleBar)object0));
            }
            case 2: {
                ((i)((f)object0).a).resetHistory();
                return L.INSTANCE;
            }
            case 3: {
                ((HomeMainActivity)object0).l(MainTab.HOME, null);
                return L.INSTANCE;
            }
            case 4: {
                return ((MyFeedActivity)object0).getViewModelStoreOwner();
            }
            case 5: {
                t t0 = ((PickPhotoActivity)object0).getPickPhotoProcessorFactory();
                Bundle bundle0 = ((PickPhotoActivity)object0).getIntent().getExtras();
                if(bundle0 == null) {
                    bundle0 = new Bundle();
                }
                return ((g)t0).create(new F(bundle0));
            }
            case 6: {
                ((ProfileActivityViewModel)object0).y.setValue(La.d.INSTANCE);
                ((ProfileActivityViewModel)object0).setShowProgressLayout(false);
                return L.INSTANCE;
            }
            case 7: {
                ((ProfileArticleFragment)object0).l().loadMore();
                return L.INSTANCE;
            }
            case 8: {
                ((ProfileCommentArticleFragment)object0).l().loadMore();
                return L.INSTANCE;
            }
            case 9: {
                ((ProfileFollowerViewModel)object0).loadMore();
                return L.INSTANCE;
            }
            case 10: {
                ((ProfileFollowingViewModel)object0).loadMore();
                return L.INSTANCE;
            }
            case 11: {
                A a0 = new A(((D)object0));
                return new s(((D)object0).b.tabLayout, ((D)object0).b.viewPager, a0);
            }
            case 12: {
                ((I)object0).c.launchGiftScheme();
                return L.INSTANCE;
            }
            case 13: {
                ((SearchActivity)object0).getClass();
                new m(((SearchActivity)object0), 0, 2, null).setTitle(Z0.Search_clear_warning).setPositiveButton(Z0.delete, new Ab.b(((SearchActivity)object0), 22)).setNegativeButton(Z0.cancel, new G(2)).setCancelable(true).show();
                return L.INSTANCE;
            }
            case 14: {
                TiaraSectionKt.clickCode$default(((SearchTrendListComposeView)object0).j, Layer.ad_banner, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 15: {
                Bundle bundle1 = ((SearchResultFragment)object0).getArguments();
                if(bundle1 != null) {
                    Object object1 = (SearchTargetInitParam)y.getParcelableCompat(bundle1, "SEARCH_TARGET", SearchTargetInitParam.class);
                    if(object1 != null) {
                        return object1;
                    }
                }
                return ((SearchActivityViewModel)((SearchResultFragment)object0).m.getValue()).getSearchTargetInitParam();
            }
            case 16: {
                ((SearchCommentResultFragment)object0).getClass();
                OcafeCommentSearchFilter.SortOrder[] arr_ocafeCommentSearchFilter$SortOrder = OcafeCommentSearchFilter.SortOrder.values();
                ArrayList arrayList0 = new ArrayList(arr_ocafeCommentSearchFilter$SortOrder.length);
                for(int v1 = 0; v1 < arr_ocafeCommentSearchFilter$SortOrder.length; ++v1) {
                    arrayList0.add(((SearchCommentResultFragment)object0).getString(arr_ocafeCommentSearchFilter$SortOrder[v1].getDescRes()));
                }
                String[] arr_s = (String[])arrayList0.toArray(new String[0]);
                int v2 = ((c)((net.daum.android.cafe.v5.presentation.base.i)((SearchCommentResultFragment)object0).n().getFilterFlow()).getValue()).getSortOrder().ordinal();
                Context context0 = ((SearchCommentResultFragment)object0).requireContext();
                kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
                m m0 = new m(context0, 0, 2, null).setTitle(Z0.Search_option);
                Context context1 = ((SearchCommentResultFragment)object0).requireContext();
                kotlin.jvm.internal.A.checkNotNullExpressionValue(context1, "requireContext(...)");
                m0.setAdapter(db.m.Companion.create(context1, arr_s, v2), new Ab.b(((SearchCommentResultFragment)object0), 23)).show();
                CafeBaseFragment.clickCode$default(((SearchCommentResultFragment)object0), Layer.comment_sorting_option, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 17: {
                ((net.daum.android.cafe.activity.search.result.comment.adapter.c)object0).b.loadNextPage();
                return L.INSTANCE;
            }
            case 18: {
                ((h)object0).n(Z0.AlertDialog_toast_not_login);
                ((h)object0).j();
                return L.INSTANCE;
            }
            case 19: {
                ((OnBackPressedDispatcher)object0).onBackPressed();
                return L.INSTANCE;
            }
            case 20: {
                return kotlin.jvm.internal.A.areEqual(((String)object0), "ARTICLE") ? PushGroup.CAFE : PushGroup.UNDEFINED;
            }
            case 21: {
                return new l(((NotificationDatabase_Impl)object0));
            }
            case 22: {
                Context context2 = ((CafeFirebaseMessagingService)object0).getApplicationContext();
                kotlin.jvm.internal.A.checkNotNullExpressionValue(context2, "getApplicationContext(...)");
                return PushMessageHandler.Companion.resolve(context2);
            }
            case 23: {
                return RecommendTableItemModel.a(((RecommendTableItemModel)object0));
            }
            case 24: {
                return ((HomeBannersItem)object0).getBanners().size();
            }
            case 25: {
                return ((HomeHotPlaceItem)object0).getHotPlaces().size();
            }
            case 26: {
                return D1.mutableIntStateOf(B.randomIndex(((HomeRecommendFanCafeItem)object0).getRecommendFanCafes()));
            }
            case 27: {
                ((CertifiedTableCertifyFragment)object0).h.invoke(((CertifiedTableCertifyFragment)object0));
                e.clickCode$default(((CertifiedTableCertifyFragment)object0), Layer.verify_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 28: {
                ((CertifiedTableEnterFragment)object0).h.invoke(((CertifiedTableEnterFragment)object0));
                e.clickCode$default(((CertifiedTableEnterFragment)object0), Layer.enter_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            default: {
                o o0 = (o)((LazyListState)object0).getLayoutInfo();
                k k0 = (k)s0.firstOrNull(o0.getVisibleItemsInfo());
                if(k0 == null) {
                    v = -1;
                }
                else {
                    v = ((p)k0).getOffset() >= o0.getViewportStartOffset() ? ((p)k0).getIndex() : ((p)k0).getIndex() + 1;
                }
                if(v <= 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }
    }
}

