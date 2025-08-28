package net.daum.android.cafe.activity.popular.view;

import Ga.c;
import Ga.e;
import U7.p;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate;
import net.daum.android.cafe.activity.popular.table.TableRequestType;
import net.daum.android.cafe.activity.popular.usecase.GetPopularListUseCase;
import net.daum.android.cafe.activity.popular.usecase.LoadPopularAdUseCase;
import net.daum.android.cafe.activity.popular.usecase.a;
import net.daum.android.cafe.activity.popular.usecase.b;
import net.daum.android.cafe.activity.popular.usecase.d;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;
import net.daum.android.cafe.model.popular.PopularCard;
import net.daum.android.cafe.model.popular.PopularCategory;
import net.daum.android.cafe.model.popular.PopularCategoryType;
import net.daum.android.cafe.model.popular.PopularPage;
import net.daum.android.cafe.model.popular.PopularPages;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;

@Metadata(d1 = {"\u0000\u00E6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u00042\u00020\u00052\b\u0012\u0004\u0012\u00020\u00070\u0006BI\b\u0007\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\u000B\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\u000F\u0012\u0006\u0010\u0010\u001A\u00020\u0011\u0012\u0006\u0010\u0012\u001A\u00020\u0013\u0012\u0006\u0010\u0014\u001A\u00020\u0015\u0012\u0006\u0010\u0016\u001A\u00020\u0017\u00A2\u0006\u0004\b\u0018\u0010\u0019J\u0018\u00107\u001A\u0002082\u0006\u00109\u001A\u00020:2\u0006\u0010;\u001A\u000208H\u0002J\u0016\u0010<\u001A\u00020=2\f\u0010>\u001A\b\u0012\u0004\u0012\u00020!0\u001CH\u0002J\u0006\u0010?\u001A\u00020@J\u000E\u0010#\u001A\u00020A2\u0006\u0010B\u001A\u00020%J\u0014\u0010C\u001A\b\u0012\u0004\u0012\u00020!0\u001C2\u0006\u0010D\u001A\u00020EJ\u0016\u0010F\u001A\u00020=2\f\u0010G\u001A\b\u0012\u0004\u0012\u00020!0\u001CH\u0002J0\u0010H\u001A\u00020=2\u0006\u0010;\u001A\u0002082\u0006\u0010I\u001A\u0002082\u0006\u0010B\u001A\u00020%2\u0006\u0010J\u001A\u00020K2\b\b\u0002\u0010L\u001A\u00020@J\u0016\u0010M\u001A\u00020=2\u0006\u0010N\u001A\u00020@2\u0006\u0010J\u001A\u00020KJ\u0014\u0010O\u001A\u00020=2\f\u0010G\u001A\b\u0012\u0004\u0012\u00020!0\u001CJ\u0018\u0010P\u001A\u00020=2\u0006\u0010>\u001A\u00020Q2\u0006\u0010N\u001A\u00020@H\u0002J\u0016\u0010R\u001A\u00020@2\f\u0010>\u001A\b\u0012\u0004\u0012\u00020\u001D0\u001CH\u0002J\u0006\u0010S\u001A\u00020=J\u001E\u0010T\u001A\u00020=2\u0006\u0010J\u001A\u00020K2\f\u0010>\u001A\b\u0012\u0004\u0012\u00020\u001D0\u001CH\u0002J\u000E\u0010U\u001A\u00020=2\u0006\u0010J\u001A\u00020KJ\u000E\u0010V\u001A\u00020A2\u0006\u0010J\u001A\u00020KJ\n\u0010W\u001A\u0004\u0018\u00010!H\u0002J\u0016\u0010X\u001A\u00020A2\u0006\u0010Y\u001A\u00020%2\u0006\u0010Z\u001A\u00020%J\u000E\u0010[\u001A\u00020*H\u0082@\u00A2\u0006\u0002\u0010\\J\u000E\u0010-\u001A\u00020A2\u0006\u0010-\u001A\u00020/J\u0017\u0010]\u001A\b\u0012\u0004\u0012\u00020@0.2\u0006\u0010^\u001A\u00020\u0007H\u0096\u0001J\u0016\u0010_\u001A\u00020`2\u0006\u0010^\u001A\u00020\u0007H\u0096A\u00A2\u0006\u0002\u0010aJ\u0019\u0010b\u001A\n\u0012\u0006\u0012\u0004\u0018\u0001080.2\u0006\u0010^\u001A\u00020\u0007H\u0096\u0001J\u0016\u0010c\u001A\u00020d2\u0006\u0010^\u001A\u00020\u0007H\u0096A\u00A2\u0006\u0002\u0010aJ \u0010e\u001A\u00020=2\u0006\u0010^\u001A\u00020\u00072\b\u0010f\u001A\u0004\u0018\u000108H\u0096A\u00A2\u0006\u0002\u0010gR\u000E\u0010\b\u001A\u00020\tX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u000FX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0013X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0014\u001A\u00020\u0015X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\u0017X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001D\u0010\u001A\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001D0\u001C0\u001B\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001E\u0010\u001FR\u001D\u0010 \u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u001C0\u001B\u00A2\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u001FR\u0017\u0010#\u001A\b\u0012\u0004\u0012\u00020%0$\u00A2\u0006\b\n\u0000\u001A\u0004\b&\u0010\'R\u0017\u0010(\u001A\b\u0012\u0004\u0012\u00020*0)\u00A2\u0006\b\n\u0000\u001A\u0004\b+\u0010,R\u0017\u0010-\u001A\b\u0012\u0004\u0012\u00020/0.\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u00101R\u0019\u00102\u001A\n\u0012\u0006\u0012\u0004\u0018\u000104038F\u00A2\u0006\u0006\u001A\u0004\b5\u00106\u00A8\u0006h"}, d2 = {"Lnet/daum/android/cafe/activity/popular/view/PopularFragmentViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeFlow;", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegate;", "Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "getPopularListUseCase", "Lnet/daum/android/cafe/activity/popular/usecase/GetPopularListUseCase;", "getPopularListAllUseCase", "Lnet/daum/android/cafe/activity/popular/usecase/GetPopularListAllUseCase;", "getTableListUseCase", "Lnet/daum/android/cafe/activity/popular/usecase/GetTableListUseCase;", "getDailyCategoriesUseCase", "Lnet/daum/android/cafe/activity/popular/usecase/GetDailyCategoriesUseCase;", "loadPopularAdUseCase", "Lnet/daum/android/cafe/activity/popular/usecase/LoadPopularAdUseCase;", "popularReadDelegate", "Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;", "eventFeature", "Lnet/daum/android/cafe/activity/popular/event/PopularEventFeature;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lnet/daum/android/cafe/activity/popular/usecase/GetPopularListUseCase;Lnet/daum/android/cafe/activity/popular/usecase/GetPopularListAllUseCase;Lnet/daum/android/cafe/activity/popular/usecase/GetTableListUseCase;Lnet/daum/android/cafe/activity/popular/usecase/GetDailyCategoriesUseCase;Lnet/daum/android/cafe/activity/popular/usecase/LoadPopularAdUseCase;Lnet/daum/android/cafe/activity/popular/read/ReadUnreadDelegateImpl;Lnet/daum/android/cafe/activity/popular/event/PopularEventFeature;)V", "popularPageList", "Landroidx/lifecycle/MutableLiveData;", "", "Lnet/daum/android/cafe/model/popular/PopularPage;", "getPopularPageList", "()Landroidx/lifecycle/MutableLiveData;", "popularCategoryList", "Lnet/daum/android/cafe/model/popular/PopularCategory;", "getPopularCategoryList", "scrollToTop", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "", "getScrollToTop", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "loadState", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/activity/popular/view/PopularUiState;", "getLoadState", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "event", "Lkotlinx/coroutines/flow/Flow;", "Lnet/daum/android/cafe/activity/popular/event/PopularEvent;", "getEvent", "()Lkotlinx/coroutines/flow/Flow;", "args", "Lkotlin/Function0;", "Lnet/daum/android/cafe/model/article/ArticleMeta;", "getArgs", "()Lkotlin/jvm/functions/Function0;", "getParam", "", "uri", "Landroid/net/Uri;", "categoryType", "setPreLoadPopularPageListCategory", "", "pages", "emptyPopularData", "", "Lkotlinx/coroutines/Job;", "page", "categoryListByType", "clickedCategoryType", "Lnet/daum/android/cafe/model/popular/PopularCategoryType;", "updateDailyCategories", "dailyCategories", "loadList", "categoryId", "adLoader", "Lnet/daum/android/cafe/activity/popular/usecase/PopularAdLoader;", "ignoreError", "loadListAll", "isInit", "showDailyCategoriesDialog", "onPreLoadPages", "Lnet/daum/android/cafe/model/popular/PopularPages;", "onLoadPages", "initUiState", "loadAd", "reloadAd", "refreshDailyList", "getLatestDailyCategoryOrNull", "refreshTableList", "cardPosition", "popularCategoryPage", "waitStateIdle", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contains", "content", "getPostLastCommentId", "Lnet/daum/android/cafe/activity/comment/LastReadCommentId;", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPostLastCommentIdAsFlow", "insertReadPost", "", "insertReadPostAndComment", "latestReadCommentId", "(Lnet/daum/android/cafe/model/history/ReadUnreadCheckable;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularFragmentViewModel extends CafeStateViewModel implements ReadUnreadDelegate {
    public static final int $stable = 8;
    public final X A;
    public final r B;
    public final t C;
    public final h D;
    public final r0 r;
    public final GetPopularListUseCase s;
    public final b t;
    public final d u;
    public final a v;
    public final LoadPopularAdUseCase w;
    public final net.daum.android.cafe.activity.popular.read.d x;
    public final e y;
    public final X z;

    public PopularFragmentViewModel(r0 r00, GetPopularListUseCase getPopularListUseCase0, b b0, d d0, a a0, LoadPopularAdUseCase loadPopularAdUseCase0, net.daum.android.cafe.activity.popular.read.d d1, e e0) {
        A.checkNotNullParameter(r00, "handle");
        A.checkNotNullParameter(getPopularListUseCase0, "getPopularListUseCase");
        A.checkNotNullParameter(b0, "getPopularListAllUseCase");
        A.checkNotNullParameter(d0, "getTableListUseCase");
        A.checkNotNullParameter(a0, "getDailyCategoriesUseCase");
        A.checkNotNullParameter(loadPopularAdUseCase0, "loadPopularAdUseCase");
        A.checkNotNullParameter(d1, "popularReadDelegate");
        A.checkNotNullParameter(e0, "eventFeature");
        super(null, 1, null);
        this.r = r00;
        this.s = getPopularListUseCase0;
        this.t = b0;
        this.u = d0;
        this.v = a0;
        this.w = loadPopularAdUseCase0;
        this.x = d1;
        this.y = e0;
        this.z = new X();
        this.A = new X();
        this.B = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.C = CafeFlow.Companion.stateFlow(I.INSTANCE);
        this.D = new h(e0.getEventBus().getEvents());
    }

    public static final PopularCategory access$getLatestDailyCategoryOrNull(PopularFragmentViewModel popularFragmentViewModel0) {
        List list0 = (List)popularFragmentViewModel0.z.getValue();
        if(list0 != null) {
            Object object0 = null;
            for(Object object1: list0) {
                if(((PopularPage)object1).getCategory().getCategoryType() == PopularCategoryType.CATEGORY_DAILY) {
                    object0 = object1;
                    break;
                }
            }
            if(((PopularPage)object0) != null) {
                PopularCategory popularCategory0 = ((PopularPage)object0).getCategory();
                if(popularCategory0 != null) {
                    List list1 = (List)popularFragmentViewModel0.A.getValue();
                    PopularCategory popularCategory1 = list1 == null ? null : ((PopularCategory)s0.firstOrNull(list1));
                    return popularCategory1 == null || !A.areEqual(popularCategory1.getId(), popularCategory0.getId()) ? null : popularCategory1;
                }
            }
        }
        return null;
    }

    public static final void access$loadAd(PopularFragmentViewModel popularFragmentViewModel0, net.daum.android.cafe.activity.popular.usecase.e e0, List list0) {
        CafeStateViewModel.launchInScopeWithState$default(popularFragmentViewModel0, popularFragmentViewModel0.onError(popularFragmentViewModel0.onSuccess(popularFragmentViewModel0.w.invoke(e0, list0), new PopularFragmentViewModel.loadAd.1(popularFragmentViewModel0, null)), new PopularFragmentViewModel.loadAd.2(popularFragmentViewModel0, list0, null)), null, 1, null);
    }

    public static final boolean access$onLoadPages(PopularFragmentViewModel popularFragmentViewModel0, List list0) {
        popularFragmentViewModel0.z.setValue(list0);
        return popularFragmentViewModel0.tryEmit(popularFragmentViewModel0.C, K.INSTANCE);
    }

    public static final void access$onPreLoadPages(PopularFragmentViewModel popularFragmentViewModel0, PopularPages popularPages0, boolean z) {
        popularFragmentViewModel0.getClass();
        List list0 = popularPages0.getCategorys();
        if(list0 != null) {
            popularFragmentViewModel0.A.setValue(list0);
        }
        if(z) {
            popularFragmentViewModel0.scrollToTop(0);
        }
    }

    public static final void access$updateDailyCategories(PopularFragmentViewModel popularFragmentViewModel0, List list0) {
        X x0 = popularFragmentViewModel0.A;
        List list1 = (List)x0.getValue();
        if(list1 == null) {
            list1 = h0.emptyList();
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list1) {
            if(((PopularCategory)object0).getCategoryType() != PopularCategoryType.CATEGORY_DAILY) {
                arrayList0.add(object0);
            }
        }
        x0.setValue(s0.plus(list0, arrayList0));
    }

    public static final Object access$waitStateIdle(PopularFragmentViewModel popularFragmentViewModel0, kotlin.coroutines.d d0) {
        popularFragmentViewModel0.getClass();
        PopularFragmentViewModel.waitStateIdle.2 popularFragmentViewModel$waitStateIdle$20 = new PopularFragmentViewModel.waitStateIdle.2(null);
        return j.first(popularFragmentViewModel0.C, popularFragmentViewModel$waitStateIdle$20, d0);
    }

    public final List categoryListByType(PopularCategoryType popularCategoryType0) {
        A.checkNotNullParameter(popularCategoryType0, "clickedCategoryType");
        List list0 = (List)this.A.getValue();
        if(list0 != null) {
            List list1 = new ArrayList();
            for(Object object0: list0) {
                if(((PopularCategory)object0).getCategoryType() == popularCategoryType0) {
                    list1.add(object0);
                }
            }
            return list1;
        }
        return h0.emptyList();
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public kotlinx.coroutines.flow.h contains(Object object0) {
        return this.contains(((ReadUnreadCheckable)object0));
    }

    public kotlinx.coroutines.flow.h contains(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.x.contains(readUnreadCheckable0);
    }

    public final boolean emptyPopularData() {
        Collection collection0 = (Collection)this.z.getValue();
        if(collection0 != null && !collection0.isEmpty()) {
            Collection collection1 = (Collection)this.A.getValue();
            return collection1 == null || collection1.isEmpty();
        }
        return true;
    }

    public final N0 event(Ga.d d0) {
        A.checkNotNullParameter(d0, "event");
        return CafeStateViewModel.launch$default(this, null, new p(d0, null) {
            final Ga.d $event;
            int label;

            {
                PopularFragmentViewModel.this = popularFragmentViewModel0;
                this.$event = d0;
                super(2, d1);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.event.1(PopularFragmentViewModel.this, this.$event, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.event.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return PopularFragmentViewModel.this.y.produceEvent(this.$event, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final U7.a getArgs() {
        return new net.daum.android.cafe.activity.popular.view.d(this, 1);
    }

    public final kotlinx.coroutines.flow.h getEvent() {
        return this.D;
    }

    public final t getLoadState() {
        return this.C;
    }

    public final X getPopularCategoryList() {
        return this.A;
    }

    public final X getPopularPageList() {
        return this.z;
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object getPostLastCommentId(Object object0, kotlin.coroutines.d d0) {
        return this.getPostLastCommentId(((ReadUnreadCheckable)object0), d0);
    }

    public Object getPostLastCommentId(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.x.getPostLastCommentId(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public kotlinx.coroutines.flow.h getPostLastCommentIdAsFlow(Object object0) {
        return this.getPostLastCommentIdAsFlow(((ReadUnreadCheckable)object0));
    }

    public kotlinx.coroutines.flow.h getPostLastCommentIdAsFlow(ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "content");
        return this.x.getPostLastCommentIdAsFlow(readUnreadCheckable0);
    }

    public final r getScrollToTop() {
        return this.B;
    }

    public final void initUiState() {
        this.tryEmit(this.C, I.INSTANCE);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPost(Object object0, kotlin.coroutines.d d0) {
        return this.insertReadPost(((ReadUnreadCheckable)object0), d0);
    }

    public Object insertReadPost(ReadUnreadCheckable readUnreadCheckable0, kotlin.coroutines.d d0) {
        return this.x.insertReadPost(readUnreadCheckable0, d0);
    }

    @Override  // net.daum.android.cafe.activity.popular.read.ReadUnreadDelegate
    public Object insertReadPostAndComment(Object object0, String s, kotlin.coroutines.d d0) {
        return this.insertReadPostAndComment(((ReadUnreadCheckable)object0), s, d0);
    }

    public Object insertReadPostAndComment(ReadUnreadCheckable readUnreadCheckable0, String s, kotlin.coroutines.d d0) {
        return this.x.insertReadPostAndComment(readUnreadCheckable0, s, d0);
    }

    public final void loadList(String s, String s1, int v, net.daum.android.cafe.activity.popular.usecase.e e0, boolean z) {
        A.checkNotNullParameter(s, "categoryType");
        A.checkNotNullParameter(s1, "categoryId");
        A.checkNotNullParameter(e0, "adLoader");
        PopularCategoryType popularCategoryType0 = PopularCategoryType.Companion.byType(s);
        CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(this.s.invoke(s, s1, v), new p(this, popularCategoryType0, e0, null) {
            final net.daum.android.cafe.activity.popular.usecase.e $adLoader;
            final PopularCategoryType $category;
            final int $page;
            Object L$0;
            int label;

            {
                this.$page = v;
                PopularFragmentViewModel.this = popularFragmentViewModel0;
                this.$category = popularCategoryType0;
                this.$adLoader = e0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.loadList.1(this.$page, PopularFragmentViewModel.this, this.$category, this.$adLoader, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((PopularPage)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(PopularPage popularPage0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.loadList.1)this.create(popularPage0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                List list0;
                PopularPage popularPage0 = (PopularPage)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(this.$page == 1) {
                    list0 = (List)PopularFragmentViewModel.this.getPopularPageList().getValue();
                    if(list0 != null && list0.size() > this.$category.getIndex()) {
                        ((PopularPage)list0.get(this.$category.getIndex())).setPopularPage(popularPage0);
                    }
                }
                else {
                    list0 = (List)PopularFragmentViewModel.this.getPopularPageList().getValue();
                    if(list0 != null && list0.size() > this.$category.getIndex()) {
                        ((PopularPage)list0.get(this.$category.getIndex())).addPageCards(popularPage0.getCards(), this.$page);
                    }
                }
                A.checkNotNull(list0);
                PopularFragmentViewModel.access$loadAd(PopularFragmentViewModel.this, this.$adLoader, list0);
                if(this.$page == 1) {
                    PopularFragmentViewModel.this.scrollToTop(0);
                }
                return L.INSTANCE;
            }
        }), new p(this, s, s1, v, e0, null) {
            final net.daum.android.cafe.activity.popular.usecase.e $adLoader;
            final String $categoryId;
            final String $categoryType;
            final boolean $ignoreError;
            final int $page;
            Object L$0;
            int label;

            {
                this.$ignoreError = z;
                PopularFragmentViewModel.this = popularFragmentViewModel0;
                this.$categoryType = s;
                this.$categoryId = s1;
                this.$page = v;
                this.$adLoader = e0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.loadList.2(this.$ignoreError, PopularFragmentViewModel.this, this.$categoryType, this.$categoryId, this.$page, this.$adLoader, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.loadList.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Api ocafeError$Api0 = (Api)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(!this.$ignoreError) {
                    PopularFragmentViewModel popularFragmentViewModel0 = PopularFragmentViewModel.this;
                    t t0 = popularFragmentViewModel0.getLoadState();
                    Throwable throwable0 = ocafeError$Api0.getCause();
                    if(throwable0 == null) {
                        throwable0 = new Exception();
                    }
                    return O7.a.boxBoolean(popularFragmentViewModel0.tryEmit(t0, new H(throwable0, new f(PopularFragmentViewModel.this, this.$categoryType, this.$categoryId, this.$page, this.$adLoader))));
                }
                return O7.a.boxBoolean(true);
            }

            private static final L invokeSuspend$lambda$0(PopularFragmentViewModel popularFragmentViewModel0, String s, String s1, int v, net.daum.android.cafe.activity.popular.usecase.e e0) {
                PopularFragmentViewModel.loadList$default(popularFragmentViewModel0, s, s1, v, e0, false, 16, null);
                return L.INSTANCE;
            }
        }), null, 1, null);
    }

    public static void loadList$default(PopularFragmentViewModel popularFragmentViewModel0, String s, String s1, int v, net.daum.android.cafe.activity.popular.usecase.e e0, boolean z, int v1, Object object0) {
        if((v1 & 16) != 0) {
            z = false;
        }
        popularFragmentViewModel0.loadList(s, s1, v, e0, z);
    }

    public final void loadListAll(boolean z, net.daum.android.cafe.activity.popular.usecase.e e0) {
        A.checkNotNullParameter(e0, "adLoader");
        t t0 = this.C;
        if(A.areEqual(((i)t0).getValue(), I.INSTANCE)) {
            this.tryEmit(t0, J.INSTANCE);
            CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(this.t.invoke(), new p(z, e0, null) {
                final net.daum.android.cafe.activity.popular.usecase.e $adLoader;
                final boolean $isInit;
                Object L$0;
                int label;

                {
                    PopularFragmentViewModel.this = popularFragmentViewModel0;
                    this.$isInit = z;
                    this.$adLoader = e0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                    kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.loadListAll.1(PopularFragmentViewModel.this, this.$isInit, this.$adLoader, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((PopularPages)object0), ((kotlin.coroutines.d)object1));
                }

                public final Object invoke(PopularPages popularPages0, kotlin.coroutines.d d0) {
                    return ((net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.loadListAll.1)this.create(popularPages0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    PopularPages popularPages0 = (PopularPages)this.L$0;
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    kotlin.r.throwOnFailure(object0);
                    PopularFragmentViewModel.access$onPreLoadPages(PopularFragmentViewModel.this, popularPages0, this.$isInit);
                    List list0 = popularPages0.getPages();
                    PopularFragmentViewModel.access$loadAd(PopularFragmentViewModel.this, this.$adLoader, list0);
                    return L.INSTANCE;
                }
            }), new p(z, e0, null) {
                final net.daum.android.cafe.activity.popular.usecase.e $adLoader;
                final boolean $isInit;
                Object L$0;
                int label;

                {
                    PopularFragmentViewModel.this = popularFragmentViewModel0;
                    this.$isInit = z;
                    this.$adLoader = e0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                    kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.loadListAll.2(PopularFragmentViewModel.this, this.$isInit, this.$adLoader, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
                }

                public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                    return ((net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.loadListAll.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Api ocafeError$Api0 = (Api)this.L$0;
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    kotlin.r.throwOnFailure(object0);
                    PopularFragmentViewModel popularFragmentViewModel0 = PopularFragmentViewModel.this;
                    t t0 = popularFragmentViewModel0.getLoadState();
                    Throwable throwable0 = ocafeError$Api0.getCause();
                    if(throwable0 == null) {
                        throwable0 = new Exception();
                    }
                    return O7.a.boxBoolean(popularFragmentViewModel0.tryEmit(t0, new H(throwable0, new g(PopularFragmentViewModel.this, this.$isInit, this.$adLoader))));
                }

                private static final L invokeSuspend$lambda$0(PopularFragmentViewModel popularFragmentViewModel0, boolean z, net.daum.android.cafe.activity.popular.usecase.e e0) {
                    popularFragmentViewModel0.loadListAll(z, e0);
                    return L.INSTANCE;
                }
            }), null, 1, null);
        }
    }

    public final N0 refreshDailyList(net.daum.android.cafe.activity.popular.usecase.e e0) {
        A.checkNotNullParameter(e0, "adLoader");
        return CafeStateViewModel.launch$default(this, null, new p(e0, null) {
            final net.daum.android.cafe.activity.popular.usecase.e $adLoader;
            int label;

            {
                PopularFragmentViewModel.this = popularFragmentViewModel0;
                this.$adLoader = e0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.refreshDailyList.1(PopularFragmentViewModel.this, this.$adLoader, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.refreshDailyList.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = PopularFragmentViewModel.access$waitStateIdle(PopularFragmentViewModel.this, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(A.areEqual(object0, I.INSTANCE)) {
                    PopularCategory popularCategory0 = PopularFragmentViewModel.access$getLatestDailyCategoryOrNull(PopularFragmentViewModel.this);
                    if(popularCategory0 != null && popularCategory0.isDiffDayHour()) {
                        String s = popularCategory0.currentDateFormatted();
                        PopularFragmentViewModel.this.loadList(popularCategory0.getType(), s, 1, this.$adLoader, true);
                    }
                }
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 refreshTableList(int v, int v1) {
        return CafeStateViewModel.launch$default(this, null, new p(v1, v, null) {
            final int $cardPosition;
            final int $popularCategoryPage;
            int label;

            {
                PopularFragmentViewModel.this = popularFragmentViewModel0;
                this.$popularCategoryPage = v;
                this.$cardPosition = v1;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.refreshTableList.1(PopularFragmentViewModel.this, this.$popularCategoryPage, this.$cardPosition, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.refreshTableList.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = PopularFragmentViewModel.access$waitStateIdle(PopularFragmentViewModel.this, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(A.areEqual(object0, I.INSTANCE)) {
                    kotlinx.coroutines.flow.h h0 = PopularFragmentViewModel.this.u.invoke(TableRequestType.TABLE_REFRESH.getType(), TableRequestType.TABLE_REFRESH.getSize());
                    net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.refreshTableList.1.1 popularFragmentViewModel$refreshTableList$1$10 = new p(this.$popularCategoryPage, this.$cardPosition, null) {
                        final int $cardPosition;
                        final int $popularCategoryPage;
                        Object L$0;
                        int label;

                        {
                            PopularFragmentViewModel.this = popularFragmentViewModel0;
                            this.$popularCategoryPage = v;
                            this.$cardPosition = v1;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.refreshTableList.1.1(PopularFragmentViewModel.this, this.$popularCategoryPage, this.$cardPosition, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((PopularPage)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(PopularPage popularPage0, kotlin.coroutines.d d0) {
                            return ((net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.refreshTableList.1.1)this.create(popularPage0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            PopularPage popularPage0 = (PopularPage)this.L$0;
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            kotlin.r.throwOnFailure(object0);
                            Object object1 = PopularFragmentViewModel.this.getPopularPageList().getValue();
                            A.checkNotNull(object1);
                            ArrayList arrayList0 = popularPage0.getCards();
                            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
                            for(Object object2: arrayList0) {
                                arrayList1.add(((PopularCard)object2).getContent());
                            }
                            ((PopularCard)((PopularPage)((List)object1).get(this.$popularCategoryPage)).getCards().get(this.$cardPosition)).getContent().setList(arrayList1);
                            PopularFragmentViewModel.access$onLoadPages(PopularFragmentViewModel.this, ((List)object1));
                            return L.INSTANCE;
                        }
                    };
                    kotlinx.coroutines.flow.h h1 = PopularFragmentViewModel.this.onSuccess(h0, popularFragmentViewModel$refreshTableList$1$10);
                    kotlinx.coroutines.flow.h h2 = PopularFragmentViewModel.this.ignoreCommonError(h1);
                    this.label = 2;
                    if(CafeAsyncStateFlow.collectWithState$default(PopularFragmentViewModel.this, h2, null, this, 1, null) == object1) {
                        return object1;
                    }
                }
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void reloadAd(net.daum.android.cafe.activity.popular.usecase.e e0) {
        A.checkNotNullParameter(e0, "adLoader");
        if(A.areEqual(((i)this.C).getValue(), I.INSTANCE)) {
            Object object0 = this.z.getValue();
            A.checkNotNull(object0);
            CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(this.w.invoke(e0, ((List)object0)), new p(null) {
                Object L$0;
                int label;

                {
                    PopularFragmentViewModel.this = popularFragmentViewModel0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                    kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.reloadAd.1(PopularFragmentViewModel.this, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((List)object0), ((kotlin.coroutines.d)object1));
                }

                public final Object invoke(List list0, kotlin.coroutines.d d0) {
                    return ((net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.reloadAd.1)this.create(list0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    List list0 = (List)this.L$0;
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    kotlin.r.throwOnFailure(object0);
                    PopularFragmentViewModel.access$onLoadPages(PopularFragmentViewModel.this, list0);
                    return L.INSTANCE;
                }
            }), new p(null) {
                int label;

                {
                    PopularFragmentViewModel.this = popularFragmentViewModel0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                    return new net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.reloadAd.2(PopularFragmentViewModel.this, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
                }

                public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                    return ((net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.reloadAd.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    kotlin.r.throwOnFailure(object0);
                    return O7.a.boxBoolean(PopularFragmentViewModel.this.tryEmit(PopularFragmentViewModel.this.getLoadState(), I.INSTANCE));
                }
            }), null, 1, null);
        }
    }

    public final N0 scrollToTop(int v) {
        return CafeStateViewModel.launch$default(this, null, new p(v, null) {
            final int $page;
            int label;

            {
                PopularFragmentViewModel.this = popularFragmentViewModel0;
                this.$page = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.scrollToTop.1(PopularFragmentViewModel.this, this.$page, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.scrollToTop.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return PopularFragmentViewModel.this.emit(PopularFragmentViewModel.this.getScrollToTop(), O7.a.boxInt(this.$page), this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 1, null);
    }

    public final void showDailyCategoriesDialog(List list0) {
        A.checkNotNullParameter(list0, "dailyCategories");
        CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(this.v.invoke(), new p(this, null) {
            final List $dailyCategories;
            Object L$0;
            int label;

            {
                this.$dailyCategories = list0;
                PopularFragmentViewModel.this = popularFragmentViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.showDailyCategoriesDialog.1(this.$dailyCategories, PopularFragmentViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((PopularPages)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(PopularPages popularPages0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.showDailyCategoriesDialog.1)this.create(popularPages0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                PopularPages popularPages0 = (PopularPages)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                List list0 = popularPages0.getCategorys();
                if(list0 == null) {
                    list0 = this.$dailyCategories;
                }
                PopularFragmentViewModel.access$updateDailyCategories(PopularFragmentViewModel.this, list0);
                c c0 = new c(list0);
                PopularFragmentViewModel.this.event(c0);
                return L.INSTANCE;
            }
        }), new p(list0, null) {
            final List $dailyCategories;
            int label;

            {
                PopularFragmentViewModel.this = popularFragmentViewModel0;
                this.$dailyCategories = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.showDailyCategoriesDialog.2(PopularFragmentViewModel.this, this.$dailyCategories, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.activity.popular.view.PopularFragmentViewModel.showDailyCategoriesDialog.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                c c0 = new c(this.$dailyCategories);
                PopularFragmentViewModel.this.event(c0);
                return O7.a.boxBoolean(true);
            }
        }), null, 1, null);
    }
}

