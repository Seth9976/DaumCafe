package net.daum.android.cafe.activity.myfeed.subscribe;

import U7.p;
import ac.d;
import android.os.Parcelable;
import androidx.lifecycle.V;
import androidx.lifecycle.X;
import com.kakao.adfit.ads.media.NativeAdLoader;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.l;
import net.daum.android.cafe.activity.myfeed.o;
import net.daum.android.cafe.activity.myfeed.state.LoadingStatus;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.FilterType;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.favorite.x;
import net.daum.android.cafe.feature.login.domain.repository.LoginRepositoryKt;
import net.daum.android.cafe.feature.login.domain.repository.a;
import net.daum.android.cafe.model.KeywordWordList;
import net.daum.android.cafe.repository.b;
import net.daum.android.cafe.repository.e;
import net.daum.android.cafe.v5.domain.feature.g;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import qa.m;
import ra.c;

@Metadata(d1 = {"\u0000\u008E\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B!\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\t\u001A\u00020\n\u00A2\u0006\u0004\b\u000B\u0010\fJ\u001A\u0010R\u001A\u00020S2\b\b\u0002\u0010T\u001A\u00020\u00192\b\b\u0002\u0010U\u001A\u00020\u001DJ&\u0010V\u001A\u00020S2\f\u0010W\u001A\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010X\u001A\u00020A2\u0006\u0010T\u001A\u00020\u0019H\u0002J\u001E\u0010Y\u001A\u00020S2\f\u0010W\u001A\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010X\u001A\u00020AH\u0002J\u001E\u0010Z\u001A\u00020S2\f\u0010W\u001A\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010T\u001A\u00020\u0019H\u0002J\u0010\u0010[\u001A\u00020S2\u0006\u0010\\\u001A\u00020]H\u0002J\b\u0010[\u001A\u00020SH\u0002J\b\u0010^\u001A\u00020SH\u0002J\b\u0010_\u001A\u00020SH\u0002J\u0010\u0010`\u001A\u00020S2\u0006\u0010a\u001A\u00020bH\u0002J\u0006\u0010c\u001A\u00020SJ\u001E\u0010d\u001A\u00020S2\f\u0010W\u001A\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010X\u001A\u00020AH\u0002J\b\u0010e\u001A\u00020SH\u0002J\u0016\u0010f\u001A\u00020S2\f\u0010W\u001A\b\u0012\u0004\u0012\u00020%0$H\u0002J\u0006\u0010g\u001A\u00020SJ\u0016\u0010h\u001A\u00020S2\u0006\u0010i\u001A\u00020j2\u0006\u0010k\u001A\u00020%J\u0016\u0010l\u001A\u00020S2\f\u0010W\u001A\b\u0012\u0004\u0012\u00020%0$H\u0002J\u0014\u0010m\u001A\u00020S2\f\u0010W\u001A\b\u0012\u0004\u0012\u0002010$J\u0018\u0010n\u001A\u00020S2\u0006\u0010o\u001A\u00020%2\u0006\u0010p\u001A\u00020%H\u0002J\u0010\u0010q\u001A\u00020S2\u0006\u0010k\u001A\u00020%H\u0002J\u000E\u0010r\u001A\u00020S2\u0006\u0010s\u001A\u00020tJ\b\u0010u\u001A\u00020SH\u0002J\u001E\u0010v\u001A\u00020S2\u0006\u0010w\u001A\u00020\u001D2\u0006\u0010x\u001A\u00020\u001D2\u0006\u0010U\u001A\u00020\u001DJ\u0016\u0010y\u001A\u00020S2\u0006\u0010w\u001A\u00020\u001D2\u0006\u0010z\u001A\u00020\u001DJ\u0016\u0010{\u001A\u00020S2\u0006\u0010|\u001A\u00020\u001D2\u0006\u0010z\u001A\u00020\u001DJ\u0016\u0010}\u001A\u00020S2\u0006\u0010|\u001A\u00020\u001D2\u0006\u0010~\u001A\u00020\u001DJ\b\u0010\u007F\u001A\u00020SH\u0002J\t\u0010\u0080\u0001\u001A\u00020SH\u0002J\u0011\u0010\u0081\u0001\u001A\u00020S2\u0006\u0010\\\u001A\u00020]H\u0002J\u0006\u00106\u001A\u00020AJ\u0006\u00108\u001A\u00020AJ\b\u0010\u0082\u0001\u001A\u00030\u0083\u0001J\b\u0010\u0084\u0001\u001A\u00030\u0083\u0001J\u0013\u0010\u0085\u0001\u001A\u00030\u0083\u00012\u0007\u0010\u0086\u0001\u001A\u00020AH\u0002J\u0007\u0010\u0087\u0001\u001A\u00020SJ\u0010\u0010\u0088\u0001\u001A\u00020S2\u0007\u0010\u0089\u0001\u001A\u00020LJ\u0013\u0010\u008A\u0001\u001A\u00030\u0083\u00012\u0007\u0010\u008B\u0001\u001A\u00020AH\u0002R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u000EX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0010X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0012X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0014X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\u0016X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00190\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0017\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u001D0\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001BR\u001D\u0010\u001F\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001D0 0\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b!\u0010\u001BR\u0016\u0010\"\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u001D0\u0018X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001A\u0010#\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0\u0018X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001A\u0010&\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0\u0018X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001D\u0010\'\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0(\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010*R\u001D\u0010+\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0$0,\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010/R\u001D\u00100\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u0002010$0,\u00A2\u0006\b\n\u0000\u001A\u0004\b2\u0010/R\u0017\u00103\u001A\b\u0012\u0004\u0012\u0002040\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b5\u0010\u001BR\u000E\u00106\u001A\u000207X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u00108\u001A\u000207X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u00109\u001A\b\u0012\u0004\u0012\u00020:0,\u00A2\u0006\b\n\u0000\u001A\u0004\b;\u0010/R\u0019\u0010<\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010=0\u0018\u00A2\u0006\b\n\u0000\u001A\u0004\b>\u0010\u001BR\u0014\u0010?\u001A\b\u0012\u0004\u0012\u00020A0@X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010B\u001A\b\u0012\u0004\u0012\u00020A0C\u00A2\u0006\b\n\u0000\u001A\u0004\bB\u0010DR\u0017\u0010E\u001A\b\u0012\u0004\u0012\u00020F0,\u00A2\u0006\b\n\u0000\u001A\u0004\bG\u0010/R\u0017\u0010H\u001A\b\u0012\u0004\u0012\u00020I0,\u00A2\u0006\b\n\u0000\u001A\u0004\bJ\u0010/R\u0019\u0010K\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010L0C\u00A2\u0006\b\n\u0000\u001A\u0004\bM\u0010DR\u0017\u0010N\u001A\b\u0012\u0004\u0012\u00020O0@\u00A2\u0006\b\n\u0000\u001A\u0004\bP\u0010Q\u00A8\u0006\u008C\u0001"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/subscribe/SubscribeViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "loginRepository", "Lnet/daum/android/cafe/feature/login/domain/repository/LoginRepository;", "mainTabFeature", "Lnet/daum/android/cafe/v5/domain/feature/MainTabFeature;", "eventFeature", "Lnet/daum/android/cafe/activity/myfeed/MyFeedEventFeature;", "<init>", "(Lnet/daum/android/cafe/feature/login/domain/repository/LoginRepository;Lnet/daum/android/cafe/v5/domain/feature/MainTabFeature;Lnet/daum/android/cafe/activity/myfeed/MyFeedEventFeature;)V", "subscribeRepository", "Lnet/daum/android/cafe/activity/myfeed/subscribe/repository/SubscribeRepository;", "hotArticleRepository", "Lnet/daum/android/cafe/repository/HotArticleRepository;", "keywordAlimRepository", "Lnet/daum/android/cafe/repository/KeywordAlimRepository;", "favoriteRepository", "Lnet/daum/android/cafe/favorite/FavoriteRepository;", "friendRepository", "Lnet/daum/android/cafe/repository/FriendRepository;", "filterTypeLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lnet/daum/android/cafe/activity/myfeed/subscribe/entity/FilterType;", "getFilterTypeLiveData", "()Landroidx/lifecycle/MutableLiveData;", "keywordLiveData", "", "getKeywordLiveData", "keywordArrayLiveData", "", "getKeywordArrayLiveData", "lastFeedIdLiveData", "initItemListLiveData", "", "Lnet/daum/android/cafe/activity/myfeed/subscribe/entity/SubscribeItem;", "moreItemListLiveData", "itemListLiveData", "Landroidx/lifecycle/MediatorLiveData;", "getItemListLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "loadAdEvent", "Lnet/daum/android/cafe/livedata/SingleLiveEvent;", "Lnet/daum/android/cafe/activity/myfeed/subscribe/entity/SubscribeItem$AdItem$PlaceHolder;", "getLoadAdEvent", "()Lnet/daum/android/cafe/livedata/SingleLiveEvent;", "loadPopularEvent", "Lnet/daum/android/cafe/activity/myfeed/subscribe/entity/SubscribeItem$PopularItem$PlaceHolder;", "getLoadPopularEvent", "pagingSizeLiveData", "", "getPagingSizeLiveData", "isShowItemListAnimation", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasMoreFeed", "loadingEvent", "Lnet/daum/android/cafe/activity/myfeed/state/LoadingStatus;", "getLoadingEvent", "errorLiveData", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "getErrorLiveData", "hasNewFeedFlow", "Lkotlinx/coroutines/flow/Flow;", "", "isNewArticleButtonVisibleFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "scrollTopEvent", "Ljava/lang/Void;", "getScrollTopEvent", "showToastEvent", "Lnet/daum/android/cafe/activity/myfeed/subscribe/entity/ToastType;", "getShowToastEvent", "scrollState", "Landroid/os/Parcelable;", "getScrollState", "event", "Lnet/daum/android/cafe/activity/myfeed/MyFeedEvent;", "getEvent", "()Lkotlinx/coroutines/flow/Flow;", "loadInit", "", "type", "keyword", "handleInitItemList", "itemList", "hasMore", "handleLoadSuccess", "handleLoadInitSuccess", "handleLoadInitError", "throwable", "", "handleLoadInitEmptyError", "getKeywordList", "handleKeywordList", "keywordWordList", "Lnet/daum/android/cafe/model/KeywordWordList;", "loadMore", "handleMoreItemList", "handleLoadMoreError", "setLoadAdEventBy", "setReloadAdEventByOriginList", "loadAd", "nativeAdLoader", "Lcom/kakao/adfit/ads/media/NativeAdLoader;", "item", "setLoadPopularEventBy", "loadPopular", "replace", "originItem", "newItem", "remove", "delete", "feedItem", "Lnet/daum/android/cafe/activity/myfeed/subscribe/entity/SubscribeItem$FeedItem;", "handleDeleteError", "unsubscribeKeyword", "grpId", "keywordFldId", "unsubscribeHotple", "fldId", "unsubscribeBoard", "grpCode", "unsubscribeFriend", "userId", "handleUnsubscribeSuccess", "handleUnsubscribeError", "handleUnsubscribeFriendError", "checkHasNewFeedOrShowNewArticleButtonIfHasNewFeed", "Lkotlinx/coroutines/Job;", "showNewArticleButtonIfHasNewFeed", "setHasNewFeed", "hasNewFeed", "scrollTop", "saveScrollState", "state", "setMyFeedTabBadgeOn", "isBadgeOn", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SubscribeViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final X A;
    public final X B;
    public final X C;
    public final X D;
    public final V E;
    public final d F;
    public final d G;
    public final X H;
    public final AtomicBoolean I;
    public final AtomicBoolean J;
    public final d K;
    public final X L;
    public final h M;
    public final t N;
    public final d O;
    public final d P;
    public final t Q;
    public final H R;
    public final a r;
    public final g s;
    public final c t;
    public final net.daum.android.cafe.repository.c u;
    public final e v;
    public final x w;
    public final b x;
    public final X y;
    public final X z;

    public SubscribeViewModel(a a0, g g0, o o0) {
        A.checkNotNullParameter(a0, "loginRepository");
        A.checkNotNullParameter(g0, "mainTabFeature");
        A.checkNotNullParameter(o0, "eventFeature");
        super(null, 1, null);
        this.r = a0;
        this.s = g0;
        this.t = new c();
        this.u = new net.daum.android.cafe.repository.c();
        this.v = new e();
        this.w = new x();
        this.x = new b();
        this.y = new X();
        this.z = new X();
        this.A = new X();
        this.B = new X();
        X x0 = new X();
        this.C = x0;
        X x1 = new X();
        this.D = x1;
        V v0 = new V();
        v0.addSource(x0, new G(new B(v0, this, 0)));
        v0.addSource(x1, new G(new B(v0, this, 1)));
        this.E = v0;
        this.F = new d();
        this.G = new d();
        this.H = new X();
        this.I = new AtomicBoolean();
        this.J = new AtomicBoolean();
        this.K = new d();
        this.L = new X();
        this.M = g0.isBadgeOnFlow(MainTab.MY_FEED);
        this.N = CafeFlow.Companion.stateFlow(Boolean.FALSE);
        this.O = new d();
        this.P = new d();
        this.Q = CafeFlow.Companion.stateFlow();
        this.R = new H(o0.getEventBus().getEvents());
        l.launch$default(this.getScope(), null, null, new p(null) {
            int label;

            {
                SubscribeViewModel.this = subscribeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.1(SubscribeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.activity.myfeed.subscribe.b b0 = new net.daum.android.cafe.activity.myfeed.subscribe.b(SubscribeViewModel.this, 4);
                        this.label = 1;
                        return LoginRepositoryKt.observeState(SubscribeViewModel.access$getLoginRepository$p(SubscribeViewModel.this), b0, this) == object1 ? object1 : L.INSTANCE;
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

            private static final L invokeSuspend$lambda$0(SubscribeViewModel subscribeViewModel0) {
                SubscribeViewModel.loadInit$default(subscribeViewModel0, null, null, 3, null);
                return L.INSTANCE;
            }
        }, 3, null);
        l.launch$default(this.getScope(), null, null, new p(null) {
            int label;

            {
                SubscribeViewModel.this = subscribeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.2(SubscribeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.2.1 subscribeViewModel$2$10 = new p(null) {
                            boolean Z$0;
                            int label;

                            {
                                SubscribeViewModel.this = subscribeViewModel0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.2.1(SubscribeViewModel.this, d0);
                                d1.Z$0 = ((Boolean)object0).booleanValue();
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((Boolean)object0).booleanValue(), ((kotlin.coroutines.d)object1));
                            }

                            public final Object invoke(boolean z, kotlin.coroutines.d d0) {
                                return ((net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.2.1)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                boolean z = this.Z$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                SubscribeViewModel.access$setHasNewFeed(SubscribeViewModel.this, z);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return j.collectLatest(SubscribeViewModel.access$getHasNewFeedFlow$p(SubscribeViewModel.this), subscribeViewModel$2$10, this) == object1 ? object1 : L.INSTANCE;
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
        }, 3, null);
    }

    public static final a access$getLoginRepository$p(SubscribeViewModel subscribeViewModel0) {
        return subscribeViewModel0.r;
    }

    public static final g access$getMainTabFeature$p(SubscribeViewModel subscribeViewModel0) {
        return subscribeViewModel0.s;
    }

    public static final void access$handleKeywordList(SubscribeViewModel subscribeViewModel0, KeywordWordList keywordWordList0) {
        subscribeViewModel0.getClass();
        List list0 = h0.mutableListOf(new String[]{""});
        X x0 = subscribeViewModel0.A;
        for(Object object0: keywordWordList0.getKeywords()) {
            list0.add(((String)object0));
        }
        x0.setValue(list0.toArray(new String[0]));
    }

    public static final void access$handleLoadInitError(SubscribeViewModel subscribeViewModel0, Throwable throwable0) {
        subscribeViewModel0.b();
        ErrorLayoutType errorLayoutType0 = ExceptionCode.getErrorLayoutType(throwable0);
        subscribeViewModel0.L.setValue(errorLayoutType0);
    }

    public static final void access$handleMoreItemList(SubscribeViewModel subscribeViewModel0, List list0, boolean z) {
        subscribeViewModel0.c(list0, z);
        subscribeViewModel0.I.set(false);
        subscribeViewModel0.D.setValue(list0);
        subscribeViewModel0.f(list0);
        subscribeViewModel0.g(list0);
    }

    public static final N0 access$setHasNewFeed(SubscribeViewModel subscribeViewModel0, boolean z) {
        subscribeViewModel0.getClass();
        return CafeStateViewModel.launch$default(subscribeViewModel0, null, new SubscribeViewModel.setHasNewFeed.1(subscribeViewModel0, z, null), 1, null);
    }

    public static final N0 access$setMyFeedTabBadgeOn(SubscribeViewModel subscribeViewModel0, boolean z) {
        subscribeViewModel0.getClass();
        return CafeStateViewModel.launch$default(subscribeViewModel0, null, new SubscribeViewModel.setMyFeedTabBadgeOn.1(subscribeViewModel0, z, null), 1, null);
    }

    public final void b() {
        this.K.setValue(LoadingStatus.LoadInitError);
        this.B.setValue(null);
        this.J.set(false);
        this.I.set(false);
        this.C.setValue(h0.emptyList());
    }

    public final void c(List list0, boolean z) {
        String s;
        Object object0 = null;
        this.K.setValue(LoadingStatus.Idle);
        X x0 = this.B;
        ListIterator listIterator0 = list0.listIterator(list0.size());
        while(true) {
            s = null;
            if(!listIterator0.hasPrevious()) {
                break;
            }
            Object object1 = listIterator0.previous();
            if(((m)object1) instanceof qa.g) {
                object0 = object1;
                break;
            }
        }
        if(((m)object0) != null) {
            s = ((m)object0).getId();
        }
        x0.setValue(s);
        this.H.setValue(((int)(list0.size() / 2)));
        this.J.set(z);
    }

    public final N0 checkHasNewFeedOrShowNewArticleButtonIfHasNewFeed() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                SubscribeViewModel.this = subscribeViewModel0;
                super(2, d0);
            }

            public static L a(SubscribeViewModel subscribeViewModel0, boolean z) {
                return net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.checkHasNewFeedOrShowNewArticleButtonIfHasNewFeed.1.invokeSuspend$lambda$0(subscribeViewModel0, z);
            }

            public static L b(Throwable throwable0) {
                return net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.checkHasNewFeedOrShowNewArticleButtonIfHasNewFeed.1.invokeSuspend$lambda$1(throwable0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.checkHasNewFeedOrShowNewArticleButtonIfHasNewFeed.1(SubscribeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.checkHasNewFeedOrShowNewArticleButtonIfHasNewFeed.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = j.first(SubscribeViewModel.this.M, this);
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
                boolean z = ((Boolean)object0).booleanValue();
                FilterType filterType0 = (FilterType)SubscribeViewModel.this.getFilterTypeLiveData().getValue();
                if(filterType0 == null) {
                    filterType0 = FilterType.DEFAULT;
                }
                if(!z && filterType0.isDefault()) {
                    SubscribeViewModel.this.t.checkHasNewFeed(SubscribeViewModel.this.t.getFirstFeedId(), new E(SubscribeViewModel.this, 0), new F(0));
                    return L.INSTANCE;
                }
                SubscribeViewModel.access$setHasNewFeed(SubscribeViewModel.this, z);
                return L.INSTANCE;
            }

            private static final L invokeSuspend$lambda$0(SubscribeViewModel subscribeViewModel0, boolean z) {
                SubscribeViewModel.access$setMyFeedTabBadgeOn(subscribeViewModel0, z);
                return L.INSTANCE;
            }

            private static final L invokeSuspend$lambda$1(Throwable throwable0) {
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void d(m m0) {
        V v0 = this.E;
        List list0 = (List)v0.getValue();
        if(list0 != null) {
            List list1 = s0.toMutableList(list0);
            if(list1 != null) {
                this.I.set(true);
                list1.remove(m0);
                v0.setValue(list1);
            }
        }
    }

    public final void delete(qa.g g0) {
        A.checkNotNullParameter(g0, "feedItem");
        String s = g0.getId();
        i i0 = new i(1, this, g0);
        E e0 = new E(this, 2);
        this.t.delete(s, i0, e0);
    }

    public final void e(m m0, m m1) {
        V v0 = this.E;
        List list0 = (List)v0.getValue();
        if(list0 != null) {
            List list1 = s0.toMutableList(list0);
            if(list1 != null) {
                Integer integer0 = net.daum.android.cafe.extension.B.indexOfOrNull(list1, m0);
                if(integer0 != null) {
                    list1.set(((int)integer0), m1);
                    v0.setValue(list1);
                }
            }
        }
    }

    public final void f(List list0) {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(object0 instanceof qa.e) {
                arrayList0.add(object0);
            }
        }
        this.F.setValue(arrayList0);
    }

    public final void g(List list0) {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(object0 instanceof qa.h) {
                arrayList0.add(object0);
            }
        }
        this.G.setValue(arrayList0);
    }

    public final X getErrorLiveData() {
        return this.L;
    }

    public final h getEvent() {
        return this.R;
    }

    public final X getFilterTypeLiveData() {
        return this.y;
    }

    public final V getItemListLiveData() {
        return this.E;
    }

    public final X getKeywordArrayLiveData() {
        return this.A;
    }

    public final X getKeywordLiveData() {
        return this.z;
    }

    public final d getLoadAdEvent() {
        return this.F;
    }

    public final d getLoadPopularEvent() {
        return this.G;
    }

    public final d getLoadingEvent() {
        return this.K;
    }

    public final X getPagingSizeLiveData() {
        return this.H;
    }

    public final t getScrollState() {
        return this.Q;
    }

    public final d getScrollTopEvent() {
        return this.O;
    }

    public final d getShowToastEvent() {
        return this.P;
    }

    public final boolean hasMoreFeed() {
        return this.J.get();
    }

    public final t isNewArticleButtonVisibleFlow() {
        return this.N;
    }

    public final boolean isShowItemListAnimation() {
        return this.I.get();
    }

    public final void loadAd(NativeAdLoader nativeAdLoader0, m m0) {
        A.checkNotNullParameter(nativeAdLoader0, "nativeAdLoader");
        A.checkNotNullParameter(m0, "item");
        D d0 = new D(this, m0, 0);
        D d1 = new D(this, m0, 1);
        this.t.loadAd(nativeAdLoader0, d0, d1);
    }

    public final void loadInit(FilterType filterType0, String s) {
        A.checkNotNullParameter(filterType0, "type");
        A.checkNotNullParameter(s, "keyword");
        this.K.setValue(LoadingStatus.LoadInit);
        this.y.setValue(filterType0);
        this.z.setValue(s);
        this.B.setValue(null);
        this.L.setValue(null);
        this.O.call();
        C c0 = new C(this, filterType0);
        net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.loadInit.2 subscribeViewModel$loadInit$20 = new U7.l() {
            {
                super(1, object0, SubscribeViewModel.class, "handleLoadInitError", "handleLoadInitError(Ljava/lang/Throwable;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "p0");
                SubscribeViewModel.access$handleLoadInitError(((SubscribeViewModel)this.receiver), throwable0);
            }
        };
        c.loadMyFeedList$default(this.t, filterType0, s, c0, subscribeViewModel$loadInit$20, null, 16, null);
        if(filterType0.isKeyword()) {
            SubscribeViewModel.getKeywordList.1 subscribeViewModel$getKeywordList$10 = new SubscribeViewModel.getKeywordList.1(this);
            F f0 = new F(1);
            this.v.getWordList(subscribeViewModel$getKeywordList$10, f0);
        }
    }

    public static void loadInit$default(SubscribeViewModel subscribeViewModel0, FilterType filterType0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            filterType0 = (FilterType)subscribeViewModel0.y.getValue();
            if(filterType0 == null) {
                filterType0 = FilterType.DEFAULT;
            }
        }
        if((v & 2) != 0) {
            s = (String)subscribeViewModel0.z.getValue();
            if(s == null) {
                s = "";
            }
        }
        subscribeViewModel0.loadInit(filterType0, s);
    }

    public final void loadMore() {
        if(this.hasMoreFeed() && this.t.isLoadMyFeedListRequestIdle()) {
            d d0 = this.K;
            d0.setValue(LoadingStatus.LoadMore);
            FilterType filterType0 = (FilterType)this.y.getValue();
            if(filterType0 == null) {
                filterType0 = FilterType.DEFAULT;
            }
            String s = (String)this.z.getValue();
            if(s == null) {
                s = "";
            }
            Object object0 = this.B.getValue();
            if(((String)object0) != null) {
                net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.loadMore.1 subscribeViewModel$loadMore$10 = new p() {
                    {
                        super(2, object0, SubscribeViewModel.class, "handleMoreItemList", "handleMoreItemList(Ljava/util/List;Z)V", 0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((List)object0), ((Boolean)object1).booleanValue());
                        return L.INSTANCE;
                    }

                    public final void invoke(List list0, boolean z) {
                        A.checkNotNullParameter(list0, "p0");
                        SubscribeViewModel.access$handleMoreItemList(((SubscribeViewModel)this.receiver), list0, z);
                    }
                };
                E e0 = new E(this, 1);
                this.t.loadMyFeedList(filterType0, s, subscribeViewModel$loadMore$10, e0, ((String)object0));
                return;
            }
            d0.setValue(LoadingStatus.LoadMoreError);
        }
    }

    public final void loadPopular(List list0) {
        A.checkNotNullParameter(list0, "itemList");
        for(Object object0: list0) {
            z z0 = new z(this, ((qa.h)object0), 0);
            z z1 = new z(this, ((qa.h)object0), 1);
            this.t.loadPopularCategoryArticleList(z0, z1);
        }
    }

    public final void saveScrollState(Parcelable parcelable0) {
        A.checkNotNullParameter(parcelable0, "state");
        this.tryEmit(this.Q, parcelable0);
    }

    public final void scrollTop() {
        this.O.call();
    }

    public final void setReloadAdEventByOriginList() {
        V v0 = this.E;
        List list0 = (List)v0.getValue();
        if(list0 != null) {
            List list1 = s0.toMutableList(list0);
            if(list1 != null) {
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: list1) {
                    if(object0 instanceof qa.d) {
                        arrayList0.add(object0);
                    }
                }
                for(Object object1: arrayList0) {
                    Integer integer0 = net.daum.android.cafe.extension.B.indexOfOrNull(list1, ((qa.d)object1));
                    if(integer0 != null) {
                        list1.set(((int)integer0), sa.b.INSTANCE.createAdPlaceHolder());
                    }
                }
                v0.setValue(list1);
                this.f(list1);
            }
        }
    }

    public final N0 showNewArticleButtonIfHasNewFeed() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                SubscribeViewModel.this = subscribeViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.showNewArticleButtonIfHasNewFeed.1(SubscribeViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(kotlinx.coroutines.V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.myfeed.subscribe.SubscribeViewModel.showNewArticleButtonIfHasNewFeed.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = j.first(SubscribeViewModel.this.M, this);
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
                SubscribeViewModel.access$setHasNewFeed(SubscribeViewModel.this, ((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void unsubscribeBoard(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        E e0 = new E(this, 3);
        E e1 = new E(this, 4);
        this.w.modifyFavoriteBoard(s, s1, false, e0, e1);
    }

    public final void unsubscribeFriend(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "userId");
        net.daum.android.cafe.activity.myfeed.subscribe.A a0 = new net.daum.android.cafe.activity.myfeed.subscribe.A(this, 2);
        net.daum.android.cafe.activity.myfeed.subscribe.A a1 = new net.daum.android.cafe.activity.myfeed.subscribe.A(this, 3);
        this.x.modifyFriend(s, s1, false, a0, a1);
    }

    public final void unsubscribeHotple(String s, String s1) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "fldId");
        net.daum.android.cafe.activity.myfeed.subscribe.A a0 = new net.daum.android.cafe.activity.myfeed.subscribe.A(this, 0);
        net.daum.android.cafe.activity.myfeed.subscribe.A a1 = new net.daum.android.cafe.activity.myfeed.subscribe.A(this, 1);
        this.u.delete(s, s1, a0, a1);
    }

    public final void unsubscribeKeyword(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "keywordFldId");
        A.checkNotNullParameter(s2, "keyword");
        E e0 = new E(this, 5);
        E e1 = new E(this, 6);
        this.v.delete(s, s1, s2, e0, e1);
    }
}

