package net.daum.android.cafe.activity.search.result.name;

import Sa.a;
import U7.p;
import java.io.IOException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.text.M;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.activity.search.result.SearchTargetInitParam;
import net.daum.android.cafe.activity.search.result.error.SearchResultErrorAcceptor.ErrorType;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.v5.data.model.SearchNameResultDTO;
import net.daum.android.cafe.v5.data.model.request.SearchRequestDTO.Names;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.SearchNameResultModel;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.OldCafeError;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u00016B\u001B\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001A\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000E\u0010)\u001A\u00020\"2\u0006\u0010*\u001A\u00020+J\u000E\u0010,\u001A\u00020-2\u0006\u0010*\u001A\u00020+J\u000E\u0010.\u001A\u00020-2\u0006\u0010/\u001A\u000200J\u000E\u00101\u001A\u00020-2\u0006\u00102\u001A\u000203J\u0010\u00104\u001A\u0002052\u0006\u0010*\u001A\u00020+H\u0002R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0007\u001A\u00020\b¢\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0017\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00150\u0010¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u001AR\u001A\u0010\u001B\u001A\u00020\u001CX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001D\u0010\u001E\"\u0004\b\u001F\u0010 R\u0017\u0010!\u001A\b\u0012\u0004\u0012\u00020\"0\u0010¢\u0006\b\n\u0000\u001A\u0004\b#\u0010\u0013R\u0017\u0010$\u001A\b\u0012\u0004\u0012\u00020%0\u0018¢\u0006\b\n\u0000\u001A\u0004\b&\u0010\u001AR\u000E\u0010\'\u001A\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/name/SearchNameResultViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "searchNamesUseCase", "Lnet/daum/android/cafe/activity/search/result/name/SearchIntegratedNamesUseCase;", "searchTargetInitParam", "Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam;", "<init>", "(Lnet/daum/android/cafe/activity/search/result/name/SearchIntegratedNamesUseCase;Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam;)V", "getSearchNamesUseCase", "()Lnet/daum/android/cafe/activity/search/result/name/SearchIntegratedNamesUseCase;", "getSearchTargetInitParam", "()Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam;", "searchedResultEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/activity/search/result/name/SearchNameResult;", "getSearchedResultEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "apiErrorEvent", "Lnet/daum/android/cafe/activity/search/result/error/SearchResultErrorAcceptor$ErrorType;", "getApiErrorEvent", "isLoadingFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "requestRefreshEvent", "", "getRequestRefreshEvent", "filterFlow", "Lnet/daum/android/cafe/activity/search/result/name/IntegratedNameSearchFilter;", "getFilterFlow", "errorAcceptor", "Lnet/daum/android/cafe/activity/search/result/error/SearchResultErrorAcceptor;", "loadInit", "query", "", "loadNext", "Lkotlinx/coroutines/Job;", "setSearchSortOrder", "order", "Lnet/daum/android/cafe/activity/search/result/name/IntegratedNameSearchFilter$SortOrder;", "setSearchTarget", "target", "Lnet/daum/android/cafe/activity/search/result/name/IntegratedNameSearchFilter$SearchTarget;", "getRequestModel", "Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO$Names;", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchNameResultViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final l r;
    public final SearchTargetInitParam s;
    public final r t;
    public final r u;
    public final t v;
    public int w;
    public final r x;
    public final t y;
    public final a z;

    public SearchNameResultViewModel(l l0, SearchTargetInitParam searchTargetInitParam0) {
        A.checkNotNullParameter(l0, "searchNamesUseCase");
        A.checkNotNullParameter(searchTargetInitParam0, "searchTargetInitParam");
        super(null, 1, null);
        this.r = l0;
        this.s = searchTargetInitParam0;
        this.t = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.u = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.v = CafeFlow.Companion.stateFlow(Boolean.FALSE);
        this.x = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        IntegratedNameSearchFilter.SearchTarget integratedNameSearchFilter$SearchTarget0 = searchTargetInitParam0.getSearchTarget().toName();
        i i0 = i.Companion.create(integratedNameSearchFilter$SearchTarget0);
        this.y = CafeFlow.Companion.stateFlow(i0);
        this.z = new a();
    }

    public static final Names access$getRequestModel(SearchNameResultViewModel searchNameResultViewModel0, String s) {
        return new Names(s, searchNameResultViewModel0.w, ((i)searchNameResultViewModel0.invoke(searchNameResultViewModel0.y)).getSearchTarget().toRequest(), ((i)searchNameResultViewModel0.invoke(searchNameResultViewModel0.y)).getSortOrder().toRequest());
    }

    public final r getApiErrorEvent() {
        return this.u;
    }

    public final int getCurrentPage() {
        return this.w;
    }

    public final t getFilterFlow() {
        return this.y;
    }

    public final r getRequestRefreshEvent() {
        return this.x;
    }

    public final l getSearchNamesUseCase() {
        return this.r;
    }

    public final SearchTargetInitParam getSearchTargetInitParam() {
        return this.s;
    }

    public final r getSearchedResultEvent() {
        return this.t;
    }

    public final t isLoadingFlow() {
        return this.v;
    }

    public final void loadInit(String s) {
        A.checkNotNullParameter(s, "query");
        this.w = 0;
        this.loadNext(s);
    }

    public final N0 loadNext(String s) {
        A.checkNotNullParameter(s, "query");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $query;
            int label;

            {
                SearchNameResultViewModel.this = searchNameResultViewModel0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.loadNext.1(SearchNameResultViewModel.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.loadNext.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        if(SearchNameResultViewModel.this.emit(SearchNameResultViewModel.this.isLoadingFlow(), O7.a.boxBoolean(true), this) == object1) {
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
                SearchNameResultViewModel.this.setCurrentPage(SearchNameResultViewModel.this.getCurrentPage() + 1);
                h h0 = SearchNameResultViewModel.this.getSearchNamesUseCase().invoke(SearchNameResultViewModel.access$getRequestModel(SearchNameResultViewModel.this, this.$query));
                net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.loadNext.1.1 searchNameResultViewModel$loadNext$1$10 = new p(null) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        SearchNameResultViewModel.this = searchNameResultViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.loadNext.1.1(SearchNameResultViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Api)object0), ((d)object1));
                    }

                    public final Object invoke(Api ocafeError$Api0, d d0) {
                        return ((net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.loadNext.1.1)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        int v;
                        Api ocafeError$Api0 = (Api)this.L$0;
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                if(ocafeError$Api0.getErrorCode() instanceof OldCafeError) {
                                    Throwable throwable1 = ocafeError$Api0.getCause();
                                    if(throwable1 instanceof NestedCafeException) {
                                        String s = ((NestedCafeException)throwable1).getInternalResultCode();
                                        A.checkNotNullExpressionValue(s, "getInternalResultCode(...)");
                                        Integer integer0 = M.toIntOrNull(s);
                                        SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0 = SearchNameResultViewModel.this.z.findAcceptErrorType((integer0 == null ? 0 : ((int)integer0)));
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.I$0 = 0;
                                        this.label = 1;
                                        if(SearchNameResultViewModel.this.emit(SearchNameResultViewModel.this.getApiErrorEvent(), searchResultErrorAcceptor$ErrorType0, this) == object1) {
                                            return object1;
                                        }
                                        v = 1;
                                    }
                                    else if(throwable1 instanceof IOException) {
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.I$0 = 0;
                                        this.label = 2;
                                        if(SearchNameResultViewModel.this.emit(SearchNameResultViewModel.this.getApiErrorEvent(), SearchResultErrorAcceptor.ErrorType.NetworkError, this) == object1) {
                                            return object1;
                                        }
                                        v = 1;
                                    }
                                    else {
                                        v = 0;
                                    }
                                }
                                else {
                                    v = 0;
                                }
                            label_41:
                                if(v == 0) {
                                    this.L$0 = null;
                                    this.L$1 = null;
                                    this.I$0 = 0;
                                    this.label = 3;
                                    if(SearchNameResultViewModel.this.emit(SearchNameResultViewModel.this.getApiErrorEvent(), SearchResultErrorAcceptor.ErrorType.Unknown, this) == object1) {
                                        return object1;
                                    }
                                }
                                break;
                            }
                            case 1: 
                            case 2: {
                                Throwable throwable0 = (Throwable)this.L$1;
                                kotlin.r.throwOnFailure(object0);
                                v = 1;
                                goto label_41;
                            }
                            case 3: {
                                v = this.I$0;
                                kotlin.r.throwOnFailure(object0);
                                break;
                            }
                            case 4: {
                                kotlin.r.throwOnFailure(object0);
                                return O7.a.boxBoolean(true);
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.I$0 = v;
                        this.label = 4;
                        return SearchNameResultViewModel.this.emit(SearchNameResultViewModel.this.isLoadingFlow(), O7.a.boxBoolean(false), this) == object1 ? object1 : O7.a.boxBoolean(true);
                    }
                };
                h h1 = SearchNameResultViewModel.this.onError(h0, searchNameResultViewModel$loadNext$1$10);
                net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.loadNext.1.2 searchNameResultViewModel$loadNext$1$20 = new p(null) {
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        SearchNameResultViewModel.this = searchNameResultViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.loadNext.1.2(SearchNameResultViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((SearchNameResultDTO)object0), ((d)object1));
                    }

                    public final Object invoke(SearchNameResultDTO searchNameResultDTO0, d d0) {
                        return ((net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.loadNext.1.2)this.create(searchNameResultDTO0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        n n1;
                        SearchNameResultDTO searchNameResultDTO0 = (SearchNameResultDTO)this.L$0;
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                SearchNameResultModel searchNameResultModel0 = searchNameResultDTO0.toModel();
                                n1 = n.Companion.from(searchNameResultModel0);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.label = 1;
                                if(SearchNameResultViewModel.this.emit(SearchNameResultViewModel.this.getSearchedResultEvent(), n1, this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                n1 = (n)this.L$1;
                                kotlin.r.throwOnFailure(object0);
                                break;
                            }
                            case 2: {
                                n n0 = (n)this.L$1;
                                kotlin.r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        return SearchNameResultViewModel.this.emit(SearchNameResultViewModel.this.isLoadingFlow(), O7.a.boxBoolean(false), this) == object1 ? object1 : L.INSTANCE;
                    }
                };
                h h2 = SearchNameResultViewModel.this.onSuccess(h1, searchNameResultViewModel$loadNext$1$20);
                this.label = 2;
                return CafeAsyncStateFlow.collectWithState$default(SearchNameResultViewModel.this, h2, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }

    public final void setCurrentPage(int v) {
        this.w = v;
    }

    public final N0 setSearchSortOrder(IntegratedNameSearchFilter.SortOrder integratedNameSearchFilter$SortOrder0) {
        A.checkNotNullParameter(integratedNameSearchFilter$SortOrder0, "order");
        return CafeStateViewModel.launch$default(this, null, new p(integratedNameSearchFilter$SortOrder0, null) {
            final IntegratedNameSearchFilter.SortOrder $order;
            int label;

            {
                SearchNameResultViewModel.this = searchNameResultViewModel0;
                this.$order = integratedNameSearchFilter$SortOrder0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.setSearchSortOrder.1(SearchNameResultViewModel.this, this.$order, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.setSearchSortOrder.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.setSearchSortOrder.1.1 searchNameResultViewModel$setSearchSortOrder$1$10 = new p(null) {
                            final IntegratedNameSearchFilter.SortOrder $order;
                            private Object L$0;
                            int label;

                            {
                                this.$order = integratedNameSearchFilter$SortOrder0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.setSearchSortOrder.1.1(this.$order, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((i)object0), ((d)object1));
                            }

                            public final Object invoke(i i0, d d0) {
                                return ((net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.setSearchSortOrder.1.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                i i0 = (i)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                i0.setSortOrder(this.$order);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if(SearchNameResultViewModel.this.update(SearchNameResultViewModel.this.getFilterFlow(), searchNameResultViewModel$setSearchSortOrder$1$10, this) == object1) {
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
                this.label = 2;
                return SearchNameResultViewModel.this.emit(SearchNameResultViewModel.this.getRequestRefreshEvent(), L.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 setSearchTarget(IntegratedNameSearchFilter.SearchTarget integratedNameSearchFilter$SearchTarget0) {
        A.checkNotNullParameter(integratedNameSearchFilter$SearchTarget0, "target");
        return CafeStateViewModel.launch$default(this, null, new p(integratedNameSearchFilter$SearchTarget0, null) {
            final IntegratedNameSearchFilter.SearchTarget $target;
            int label;

            {
                SearchNameResultViewModel.this = searchNameResultViewModel0;
                this.$target = integratedNameSearchFilter$SearchTarget0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.setSearchTarget.1(SearchNameResultViewModel.this, this.$target, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.setSearchTarget.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.setSearchTarget.1.1 searchNameResultViewModel$setSearchTarget$1$10 = new p(null) {
                            final IntegratedNameSearchFilter.SearchTarget $target;
                            private Object L$0;
                            int label;

                            {
                                this.$target = integratedNameSearchFilter$SearchTarget0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.setSearchTarget.1.1(this.$target, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((i)object0), ((d)object1));
                            }

                            public final Object invoke(i i0, d d0) {
                                return ((net.daum.android.cafe.activity.search.result.name.SearchNameResultViewModel.setSearchTarget.1.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                i i0 = (i)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                i0.setSearchTarget(this.$target);
                                if(!this.$target.getUsedSortOrders().contains(i0.getSortOrder())) {
                                    i0.setSortOrder(((IntegratedNameSearchFilter.SortOrder)s0.first(this.$target.getUsedSortOrders())));
                                }
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if(SearchNameResultViewModel.this.update(SearchNameResultViewModel.this.getFilterFlow(), searchNameResultViewModel$setSearchTarget$1$10, this) == object1) {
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
                this.label = 2;
                return SearchNameResultViewModel.this.emit(SearchNameResultViewModel.this.getRequestRefreshEvent(), L.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }
}

