package net.daum.android.cafe.activity.search.main;

import O7.a;
import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.SearchMainModel;
import net.daum.android.cafe.v5.domain.usecase.search.GetSearchRecommendCafesUseCase;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0013\u001A\u00020\u0014R\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\t\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u000B0\n¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u0019\u0010\u000E\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000F¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/activity/search/main/SearchMainViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "getSearchRecommendCafesUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/search/GetSearchRecommendCafesUseCase;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/search/GetSearchRecommendCafesUseCase;)V", "recommendResultFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/v5/domain/model/SearchMainModel;", "getRecommendResultFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "showErrorLayoutEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "", "getShowErrorLayoutEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "loadData", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchMainViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final GetSearchRecommendCafesUseCase r;
    public final t s;
    public final r t;

    public SearchMainViewModel(GetSearchRecommendCafesUseCase getSearchRecommendCafesUseCase0) {
        A.checkNotNullParameter(getSearchRecommendCafesUseCase0, "getSearchRecommendCafesUseCase");
        super(null, 1, null);
        this.r = getSearchRecommendCafesUseCase0;
        this.s = CafeFlow.Companion.stateFlow();
        this.t = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public final t getRecommendResultFlow() {
        return this.s;
    }

    public final r getShowErrorLayoutEvent() {
        return this.t;
    }

    public final void loadData() {
        CafeStateViewModel.launchInScopeWithState$default(this, this.onError(this.onSuccess(this.r.invoke(), new p(null) {
            Object L$0;
            int label;

            {
                SearchMainViewModel.this = searchMainViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.activity.search.main.SearchMainViewModel.loadData.1(SearchMainViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((SearchMainModel)object0), ((d)object1));
            }

            public final Object invoke(SearchMainModel searchMainModel0, d d0) {
                return ((net.daum.android.cafe.activity.search.main.SearchMainViewModel.loadData.1)this.create(searchMainModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                SearchMainModel searchMainModel0 = (SearchMainModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                t t0 = SearchMainViewModel.this.getRecommendResultFlow();
                SearchMainViewModel.this.tryEmit(t0, searchMainModel0);
                return L.INSTANCE;
            }
        }), new p(null) {
            Object L$0;
            int label;

            {
                SearchMainViewModel.this = searchMainViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.activity.search.main.SearchMainViewModel.loadData.2(SearchMainViewModel.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Api)object0), ((d)object1));
            }

            public final Object invoke(Api ocafeError$Api0, d d0) {
                return ((net.daum.android.cafe.activity.search.main.SearchMainViewModel.loadData.2)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Api ocafeError$Api0 = (Api)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                r r0 = SearchMainViewModel.this.getShowErrorLayoutEvent();
                return a.boxBoolean(SearchMainViewModel.this.tryEmit(r0, ocafeError$Api0.getCause()));
            }
        }), null, 1, null);
    }
}

