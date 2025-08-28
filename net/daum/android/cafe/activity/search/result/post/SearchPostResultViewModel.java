package net.daum.android.cafe.activity.search.result.post;

import Sa.a;
import U7.p;
import java.net.UnknownHostException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.text.M;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.activity.search.result.SearchTargetInitParam.Post;
import net.daum.android.cafe.activity.search.result.error.SearchResultErrorAcceptor.ErrorType;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.v5.data.model.SearchPostResultDTO;
import net.daum.android.cafe.v5.data.model.request.SearchRequestDTO.Posts;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.SearchPostResultModel;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.OldCafeError;
import net.daum.android.cafe.v5.presentation.screen.otable.search.OcafePostSearchFilter.SearchRange;

@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u00019B\u001B\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001A\u00020\b\u00A2\u0006\u0004\b\t\u0010\nJ\u000E\u0010-\u001A\u00020&2\u0006\u0010.\u001A\u00020\u001CJ\u000E\u0010/\u001A\u0002002\u0006\u0010.\u001A\u00020\u001CJ\u000E\u00101\u001A\u0002002\u0006\u00102\u001A\u000203J\u000E\u00104\u001A\u0002002\u0006\u00105\u001A\u000206J\u0010\u00107\u001A\u0002082\u0006\u0010.\u001A\u00020\u001CH\u0002R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\r\u0010\u000ER\u0017\u0010\u000F\u001A\b\u0012\u0004\u0012\u00020\u00110\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00160\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u001A0\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u0013R\u0011\u0010\u001B\u001A\u00020\u001C8F\u00A2\u0006\u0006\u001A\u0004\b\u001D\u0010\u001ER\u001A\u0010\u001F\u001A\u00020 X\u0086\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010%\u001A\b\u0012\u0004\u0012\u00020&0\u0015\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010\u0018R\u0017\u0010(\u001A\b\u0012\u0004\u0012\u00020)0\u0010\u00A2\u0006\b\n\u0000\u001A\u0004\b*\u0010\u0013R\u000E\u0010+\u001A\u00020,X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006:"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/post/SearchPostResultViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "searchPostsUseCase", "Lnet/daum/android/cafe/activity/search/result/post/SearchIntegratedPostsUseCase;", "searchTargetInitParam", "Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam$Post;", "<init>", "(Lnet/daum/android/cafe/activity/search/result/post/SearchIntegratedPostsUseCase;Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam$Post;)V", "getSearchPostsUseCase", "()Lnet/daum/android/cafe/activity/search/result/post/SearchIntegratedPostsUseCase;", "getSearchTargetInitParam", "()Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam$Post;", "searchedResultFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/activity/search/result/post/SearchPostResult;", "getSearchedResultFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "apiErrorEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/activity/search/result/error/SearchResultErrorAcceptor$ErrorType;", "getApiErrorEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "isLoadingFlow", "", "searchCtx", "", "getSearchCtx", "()Ljava/lang/String;", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "requestRefreshEvent", "", "getRequestRefreshEvent", "filterFlow", "Lnet/daum/android/cafe/activity/search/result/post/IntegratedPostSearchFilter;", "getFilterFlow", "errorAcceptor", "Lnet/daum/android/cafe/activity/search/result/error/SearchResultErrorAcceptor;", "loadInit", "query", "loadNext", "Lkotlinx/coroutines/Job;", "setSearchTarget", "target", "Lnet/daum/android/cafe/activity/search/result/post/IntegratedPostSearchFilter$SearchTarget;", "setSearchSortOrder", "order", "Lnet/daum/android/cafe/activity/search/result/post/IntegratedPostSearchFilter$SortOrder;", "getRequestModel", "Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO$Posts;", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchPostResultViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final g r;
    public final Post s;
    public final t t;
    public final r u;
    public final t v;
    public int w;
    public final r x;
    public final t y;
    public final a z;

    public SearchPostResultViewModel(g g0, Post searchTargetInitParam$Post0) {
        A.checkNotNullParameter(g0, "searchPostsUseCase");
        A.checkNotNullParameter(searchTargetInitParam$Post0, "searchTargetInitParam");
        super(null, 1, null);
        this.r = g0;
        this.s = searchTargetInitParam$Post0;
        k k0 = k.Companion.empty();
        this.t = CafeFlow.Companion.stateFlow(k0);
        this.u = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.v = CafeFlow.Companion.stateFlow(Boolean.FALSE);
        this.x = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        IntegratedPostSearchFilter.SearchTarget integratedPostSearchFilter$SearchTarget0 = searchTargetInitParam$Post0.getSearchTarget().toPost();
        f f0 = f.Companion.create(integratedPostSearchFilter$SearchTarget0, searchTargetInitParam$Post0.getSortType());
        this.y = CafeFlow.Companion.stateFlow(f0);
        this.z = new a();
    }

    public static final Posts access$getRequestModel(SearchPostResultViewModel searchPostResultViewModel0, String s) {
        return new Posts(s, searchPostResultViewModel0.w, ((f)((i)searchPostResultViewModel0.y).getValue()).getSearchTarget().toRequest(), ((f)((i)searchPostResultViewModel0.y).getValue()).getSortOrder().toRequest(), OcafePostSearchFilter.SearchRange.TitleAndContent.toRequest());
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

    public final String getSearchCtx() {
        return ((k)this.invoke(this.t)).getSearchCtx();
    }

    public final g getSearchPostsUseCase() {
        return this.r;
    }

    public final Post getSearchTargetInitParam() {
        return this.s;
    }

    public final t getSearchedResultFlow() {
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
                SearchPostResultViewModel.this = searchPostResultViewModel0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.loadNext.1(SearchPostResultViewModel.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.loadNext.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        if(SearchPostResultViewModel.this.emit(SearchPostResultViewModel.this.isLoadingFlow(), O7.a.boxBoolean(true), this) == object1) {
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
                SearchPostResultViewModel.this.setCurrentPage(SearchPostResultViewModel.this.getCurrentPage() + 1);
                h h0 = SearchPostResultViewModel.this.getSearchPostsUseCase().invoke(SearchPostResultViewModel.access$getRequestModel(SearchPostResultViewModel.this, this.$query));
                net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.loadNext.1.1 searchPostResultViewModel$loadNext$1$10 = new p(null) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        SearchPostResultViewModel.this = searchPostResultViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.loadNext.1.1(SearchPostResultViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Api)object0), ((d)object1));
                    }

                    public final Object invoke(Api ocafeError$Api0, d d0) {
                        return ((net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.loadNext.1.1)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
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
                                        SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0 = SearchPostResultViewModel.this.z.findAcceptErrorType((integer0 == null ? 0 : ((int)integer0)));
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.I$0 = 0;
                                        this.label = 1;
                                        if(SearchPostResultViewModel.this.emit(SearchPostResultViewModel.this.getApiErrorEvent(), searchResultErrorAcceptor$ErrorType0, this) == object1) {
                                            return object1;
                                        }
                                        v = 1;
                                    }
                                    else if(throwable1 instanceof UnknownHostException) {
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.I$0 = 0;
                                        this.label = 2;
                                        if(SearchPostResultViewModel.this.emit(SearchPostResultViewModel.this.getApiErrorEvent(), SearchResultErrorAcceptor.ErrorType.NetworkError, this) == object1) {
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
                                    if(SearchPostResultViewModel.this.emit(SearchPostResultViewModel.this.getApiErrorEvent(), SearchResultErrorAcceptor.ErrorType.Unknown, this) == object1) {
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
                        return SearchPostResultViewModel.this.emit(SearchPostResultViewModel.this.isLoadingFlow(), O7.a.boxBoolean(false), this) == object1 ? object1 : O7.a.boxBoolean(true);
                    }
                };
                h h1 = SearchPostResultViewModel.this.onError(h0, searchPostResultViewModel$loadNext$1$10);
                net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.loadNext.1.2 searchPostResultViewModel$loadNext$1$20 = new p(null) {
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        SearchPostResultViewModel.this = searchPostResultViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.loadNext.1.2(SearchPostResultViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((SearchPostResultDTO)object0), ((d)object1));
                    }

                    public final Object invoke(SearchPostResultDTO searchPostResultDTO0, d d0) {
                        return ((net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.loadNext.1.2)this.create(searchPostResultDTO0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        k k1;
                        SearchPostResultDTO searchPostResultDTO0 = (SearchPostResultDTO)this.L$0;
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                SearchPostResultModel searchPostResultModel0 = searchPostResultDTO0.toModel();
                                k1 = k.Companion.from(searchPostResultModel0);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.label = 1;
                                if(SearchPostResultViewModel.this.emit(SearchPostResultViewModel.this.getSearchedResultFlow(), k1, this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                k1 = (k)this.L$1;
                                kotlin.r.throwOnFailure(object0);
                                break;
                            }
                            case 2: {
                                k k0 = (k)this.L$1;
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
                        return SearchPostResultViewModel.this.emit(SearchPostResultViewModel.this.isLoadingFlow(), O7.a.boxBoolean(false), this) == object1 ? object1 : L.INSTANCE;
                    }
                };
                h h2 = SearchPostResultViewModel.this.onSuccess(h1, searchPostResultViewModel$loadNext$1$20);
                this.label = 2;
                return CafeAsyncStateFlow.collectWithState$default(SearchPostResultViewModel.this, h2, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }

    public final void setCurrentPage(int v) {
        this.w = v;
    }

    public final N0 setSearchSortOrder(IntegratedPostSearchFilter.SortOrder integratedPostSearchFilter$SortOrder0) {
        A.checkNotNullParameter(integratedPostSearchFilter$SortOrder0, "order");
        return CafeStateViewModel.launch$default(this, null, new p(integratedPostSearchFilter$SortOrder0, null) {
            final IntegratedPostSearchFilter.SortOrder $order;
            int label;

            {
                SearchPostResultViewModel.this = searchPostResultViewModel0;
                this.$order = integratedPostSearchFilter$SortOrder0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.setSearchSortOrder.1(SearchPostResultViewModel.this, this.$order, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.setSearchSortOrder.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.setSearchSortOrder.1.1 searchPostResultViewModel$setSearchSortOrder$1$10 = new p(null) {
                            final IntegratedPostSearchFilter.SortOrder $order;
                            private Object L$0;
                            int label;

                            {
                                this.$order = integratedPostSearchFilter$SortOrder0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.setSearchSortOrder.1.1(this.$order, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((f)object0), ((d)object1));
                            }

                            public final Object invoke(f f0, d d0) {
                                return ((net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.setSearchSortOrder.1.1)this.create(f0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                f f0 = (f)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                f0.setSortOrder(this.$order);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if(SearchPostResultViewModel.this.update(SearchPostResultViewModel.this.getFilterFlow(), searchPostResultViewModel$setSearchSortOrder$1$10, this) == object1) {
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
                return SearchPostResultViewModel.this.emit(SearchPostResultViewModel.this.getRequestRefreshEvent(), L.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 setSearchTarget(IntegratedPostSearchFilter.SearchTarget integratedPostSearchFilter$SearchTarget0) {
        A.checkNotNullParameter(integratedPostSearchFilter$SearchTarget0, "target");
        return CafeStateViewModel.launch$default(this, null, new p(integratedPostSearchFilter$SearchTarget0, null) {
            final IntegratedPostSearchFilter.SearchTarget $target;
            int label;

            {
                SearchPostResultViewModel.this = searchPostResultViewModel0;
                this.$target = integratedPostSearchFilter$SearchTarget0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.setSearchTarget.1(SearchPostResultViewModel.this, this.$target, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.setSearchTarget.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.setSearchTarget.1.1 searchPostResultViewModel$setSearchTarget$1$10 = new p(null) {
                            final IntegratedPostSearchFilter.SearchTarget $target;
                            private Object L$0;
                            int label;

                            {
                                this.$target = integratedPostSearchFilter$SearchTarget0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.setSearchTarget.1.1(this.$target, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((f)object0), ((d)object1));
                            }

                            public final Object invoke(f f0, d d0) {
                                return ((net.daum.android.cafe.activity.search.result.post.SearchPostResultViewModel.setSearchTarget.1.1)this.create(f0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                f f0 = (f)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                f0.setSearchTarget(this.$target);
                                if(!this.$target.getUsedSortOrders().contains(f0.getSortOrder())) {
                                    f0.setSortOrder(((IntegratedPostSearchFilter.SortOrder)s0.first(this.$target.getUsedSortOrders())));
                                }
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if(SearchPostResultViewModel.this.update(SearchPostResultViewModel.this.getFilterFlow(), searchPostResultViewModel$setSearchTarget$1$10, this) == object1) {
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
                return SearchPostResultViewModel.this.emit(SearchPostResultViewModel.this.getRequestRefreshEvent(), L.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }
}

