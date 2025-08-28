package net.daum.android.cafe.activity.search.result.comment;

import Sa.a;
import U7.p;
import java.net.UnknownHostException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.text.M;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.activity.search.result.error.SearchResultErrorAcceptor.ErrorType;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.v5.data.model.SearchedCommentResultDTO;
import net.daum.android.cafe.v5.data.model.request.SearchRequestDTO.Comments;
import net.daum.android.cafe.v5.domain.model.CafeAsyncStateFlow;
import net.daum.android.cafe.v5.domain.model.SearchCommentResultModel;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Api;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode.OldCafeError;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000E\u0010%\u001A\u00020\u001E2\u0006\u0010&\u001A\u00020\'J\u000E\u0010(\u001A\u00020)2\u0006\u0010&\u001A\u00020\'J\u000E\u0010*\u001A\u00020)2\u0006\u0010+\u001A\u00020,J\u0010\u0010-\u001A\u00020.2\u0006\u0010&\u001A\u00020\'H\u0002R\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0017\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0017\u0010\u0010\u001A\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00160\f¢\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u000FR\u001A\u0010\u0017\u001A\u00020\u0018X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR\u0017\u0010\u001D\u001A\b\u0012\u0004\u0012\u00020\u001E0\u0011¢\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010\u0014R\u0017\u0010 \u001A\b\u0012\u0004\u0012\u00020!0\f¢\u0006\b\n\u0000\u001A\u0004\b\"\u0010\u000FR\u000E\u0010#\u001A\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lnet/daum/android/cafe/activity/search/result/comment/SearchCommentResultViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "searchCommentsUseCase", "Lnet/daum/android/cafe/activity/search/result/comment/SearchIntegratedCommentsUseCase;", "<init>", "(Lnet/daum/android/cafe/activity/search/result/comment/SearchIntegratedCommentsUseCase;)V", "getSearchCommentsUseCase", "()Lnet/daum/android/cafe/activity/search/result/comment/SearchIntegratedCommentsUseCase;", "searchedResultEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "Lnet/daum/android/cafe/activity/search/result/comment/SearchCommentResult;", "getSearchedResultEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "apiErrorEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/activity/search/result/error/SearchResultErrorAcceptor$ErrorType;", "getApiErrorEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "isLoadingFlow", "", "currentPage", "", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "requestRefreshEvent", "", "getRequestRefreshEvent", "filterFlow", "Lnet/daum/android/cafe/activity/search/result/comment/OcafeCommentSearchFilter;", "getFilterFlow", "errorAcceptor", "Lnet/daum/android/cafe/activity/search/result/error/SearchResultErrorAcceptor;", "loadInit", "query", "", "loadNext", "Lkotlinx/coroutines/Job;", "setSearchSortOrder", "order", "Lnet/daum/android/cafe/activity/search/result/comment/OcafeCommentSearchFilter$SortOrder;", "getRequestModel", "Lnet/daum/android/cafe/v5/data/model/request/SearchRequestDTO$Comments;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchCommentResultViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final n r;
    public final t s;
    public final r t;
    public final t u;
    public int v;
    public final r w;
    public final t x;
    public final a y;

    public SearchCommentResultViewModel(n n0) {
        A.checkNotNullParameter(n0, "searchCommentsUseCase");
        super(null, 1, null);
        this.r = n0;
        e e0 = e.Companion.empty();
        this.s = CafeFlow.Companion.stateFlow(e0);
        this.t = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.u = CafeFlow.Companion.stateFlow(Boolean.FALSE);
        this.w = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        c c0 = new c(OcafeCommentSearchFilter.SortOrder.Accuracy);
        this.x = CafeFlow.Companion.stateFlow(c0);
        this.y = new a();
    }

    public static final Comments access$getRequestModel(SearchCommentResultViewModel searchCommentResultViewModel0, String s) {
        return new Comments(s, searchCommentResultViewModel0.v, ((c)searchCommentResultViewModel0.invoke(searchCommentResultViewModel0.x)).getSortOrder().toRequest());
    }

    public final r getApiErrorEvent() {
        return this.t;
    }

    public final int getCurrentPage() {
        return this.v;
    }

    public final t getFilterFlow() {
        return this.x;
    }

    public final r getRequestRefreshEvent() {
        return this.w;
    }

    public final n getSearchCommentsUseCase() {
        return this.r;
    }

    public final t getSearchedResultEvent() {
        return this.s;
    }

    public final t isLoadingFlow() {
        return this.u;
    }

    public final void loadInit(String s) {
        A.checkNotNullParameter(s, "query");
        this.v = 0;
        this.loadNext(s);
    }

    public final N0 loadNext(String s) {
        A.checkNotNullParameter(s, "query");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $query;
            int label;

            {
                SearchCommentResultViewModel.this = searchCommentResultViewModel0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.result.comment.SearchCommentResultViewModel.loadNext.1(SearchCommentResultViewModel.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.result.comment.SearchCommentResultViewModel.loadNext.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        if(SearchCommentResultViewModel.this.emit(SearchCommentResultViewModel.this.isLoadingFlow(), O7.a.boxBoolean(true), this) == object1) {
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
                SearchCommentResultViewModel.this.setCurrentPage(SearchCommentResultViewModel.this.getCurrentPage() + 1);
                h h0 = SearchCommentResultViewModel.this.getSearchCommentsUseCase().invoke(SearchCommentResultViewModel.access$getRequestModel(SearchCommentResultViewModel.this, this.$query));
                net.daum.android.cafe.activity.search.result.comment.SearchCommentResultViewModel.loadNext.1.1 searchCommentResultViewModel$loadNext$1$10 = new p(null) {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        SearchCommentResultViewModel.this = searchCommentResultViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.activity.search.result.comment.SearchCommentResultViewModel.loadNext.1.1(SearchCommentResultViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((Api)object0), ((d)object1));
                    }

                    public final Object invoke(Api ocafeError$Api0, d d0) {
                        return ((net.daum.android.cafe.activity.search.result.comment.SearchCommentResultViewModel.loadNext.1.1)this.create(ocafeError$Api0, d0)).invokeSuspend(L.INSTANCE);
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
                                        SearchResultErrorAcceptor.ErrorType searchResultErrorAcceptor$ErrorType0 = SearchCommentResultViewModel.this.y.findAcceptErrorType((integer0 == null ? 0 : ((int)integer0)));
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.I$0 = 0;
                                        this.label = 1;
                                        if(SearchCommentResultViewModel.this.emit(SearchCommentResultViewModel.this.getApiErrorEvent(), searchResultErrorAcceptor$ErrorType0, this) == object1) {
                                            return object1;
                                        }
                                        v = 1;
                                    }
                                    else if(throwable1 instanceof UnknownHostException) {
                                        this.L$0 = null;
                                        this.L$1 = null;
                                        this.I$0 = 0;
                                        this.label = 2;
                                        if(SearchCommentResultViewModel.this.emit(SearchCommentResultViewModel.this.getApiErrorEvent(), SearchResultErrorAcceptor.ErrorType.NetworkError, this) == object1) {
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
                                    if(SearchCommentResultViewModel.this.emit(SearchCommentResultViewModel.this.getApiErrorEvent(), SearchResultErrorAcceptor.ErrorType.Unknown, this) == object1) {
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
                        return SearchCommentResultViewModel.this.emit(SearchCommentResultViewModel.this.isLoadingFlow(), O7.a.boxBoolean(false), this) == object1 ? object1 : O7.a.boxBoolean(true);
                    }
                };
                h h1 = SearchCommentResultViewModel.this.onError(h0, searchCommentResultViewModel$loadNext$1$10);
                net.daum.android.cafe.activity.search.result.comment.SearchCommentResultViewModel.loadNext.1.2 searchCommentResultViewModel$loadNext$1$20 = new p(null) {
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        SearchCommentResultViewModel.this = searchCommentResultViewModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new net.daum.android.cafe.activity.search.result.comment.SearchCommentResultViewModel.loadNext.1.2(SearchCommentResultViewModel.this, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((SearchedCommentResultDTO)object0), ((d)object1));
                    }

                    public final Object invoke(SearchedCommentResultDTO searchedCommentResultDTO0, d d0) {
                        return ((net.daum.android.cafe.activity.search.result.comment.SearchCommentResultViewModel.loadNext.1.2)this.create(searchedCommentResultDTO0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        e e1;
                        SearchedCommentResultDTO searchedCommentResultDTO0 = (SearchedCommentResultDTO)this.L$0;
                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                kotlin.r.throwOnFailure(object0);
                                SearchCommentResultModel searchCommentResultModel0 = searchedCommentResultDTO0.toModel();
                                e1 = e.Companion.from(searchCommentResultModel0);
                                this.L$0 = null;
                                this.L$1 = null;
                                this.label = 1;
                                if(SearchCommentResultViewModel.this.emit(SearchCommentResultViewModel.this.getSearchedResultEvent(), e1, this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                e1 = (e)this.L$1;
                                kotlin.r.throwOnFailure(object0);
                                break;
                            }
                            case 2: {
                                e e0 = (e)this.L$1;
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
                        return SearchCommentResultViewModel.this.emit(SearchCommentResultViewModel.this.isLoadingFlow(), O7.a.boxBoolean(false), this) == object1 ? object1 : L.INSTANCE;
                    }
                };
                h h2 = SearchCommentResultViewModel.this.onSuccess(h1, searchCommentResultViewModel$loadNext$1$20);
                this.label = 2;
                return CafeAsyncStateFlow.collectWithState$default(SearchCommentResultViewModel.this, h2, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }

    public final void setCurrentPage(int v) {
        this.v = v;
    }

    public final N0 setSearchSortOrder(OcafeCommentSearchFilter.SortOrder ocafeCommentSearchFilter$SortOrder0) {
        A.checkNotNullParameter(ocafeCommentSearchFilter$SortOrder0, "order");
        return CafeStateViewModel.launch$default(this, null, new p(ocafeCommentSearchFilter$SortOrder0, null) {
            final OcafeCommentSearchFilter.SortOrder $order;
            int label;

            {
                SearchCommentResultViewModel.this = searchCommentResultViewModel0;
                this.$order = ocafeCommentSearchFilter$SortOrder0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.result.comment.SearchCommentResultViewModel.setSearchSortOrder.1(SearchCommentResultViewModel.this, this.$order, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.result.comment.SearchCommentResultViewModel.setSearchSortOrder.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        net.daum.android.cafe.activity.search.result.comment.SearchCommentResultViewModel.setSearchSortOrder.1.1 searchCommentResultViewModel$setSearchSortOrder$1$10 = new p(null) {
                            final OcafeCommentSearchFilter.SortOrder $order;
                            private Object L$0;
                            int label;

                            {
                                this.$order = ocafeCommentSearchFilter$SortOrder0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new net.daum.android.cafe.activity.search.result.comment.SearchCommentResultViewModel.setSearchSortOrder.1.1(this.$order, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((c)object0), ((d)object1));
                            }

                            public final Object invoke(c c0, d d0) {
                                return ((net.daum.android.cafe.activity.search.result.comment.SearchCommentResultViewModel.setSearchSortOrder.1.1)this.create(c0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                c c0 = (c)this.L$0;
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                kotlin.r.throwOnFailure(object0);
                                c0.setSortOrder(this.$order);
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        if(SearchCommentResultViewModel.this.update(SearchCommentResultViewModel.this.getFilterFlow(), searchCommentResultViewModel$setSearchSortOrder$1$10, this) == object1) {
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
                SearchCommentResultViewModel.this.tryEmit(SearchCommentResultViewModel.this.getRequestRefreshEvent(), L.INSTANCE);
                return L.INSTANCE;
            }
        }, 1, null);
    }
}

