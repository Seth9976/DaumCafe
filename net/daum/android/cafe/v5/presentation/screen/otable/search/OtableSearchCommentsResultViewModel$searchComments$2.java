package net.daum.android.cafe.v5.presentation.screen.otable.search;

import O7.d;
import Sa.b;
import Tc.n;
import U7.l;
import U7.p;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import net.daum.android.cafe.v5.domain.model.SearchCommentResultModel;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Companion;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel$searchComments$2", f = "OtableSearchCommentsResultViewModel.kt", i = {0, 0}, l = {65}, m = "invokeSuspend", n = {"curState", "isRefresh"}, s = {"L$0", "I$0"})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001A\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "curState", "Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchCommentUiState;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableSearchCommentsResultViewModel.searchComments.2 extends SuspendLambda implements q {
    final f $filter;
    final int $page;
    int I$0;
    Object L$0;
    int label;

    public OtableSearchCommentsResultViewModel.searchComments.2(int v, s s0, f f0, kotlin.coroutines.d d0) {
        this.$page = v;
        s.this = s0;
        this.$filter = f0;
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((V)object0), ((j)object1), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(V v0, j j0, kotlin.coroutines.d d0) {
        OtableSearchCommentsResultViewModel.searchComments.2 otableSearchCommentsResultViewModel$searchComments$20 = new OtableSearchCommentsResultViewModel.searchComments.2(this.$page, s.this, this.$filter, d0);
        otableSearchCommentsResultViewModel$searchComments$20.L$0 = j0;
        return otableSearchCommentsResultViewModel$searchComments$20.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        j j0 = (j)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                int v = this.$page == 1 ? 1 : 0;
                h h0 = s.this.mapIfLoading(s.this.mapIfError(s.this.mapIfSuccess(CafeStateStoreFlow.stateValueFlow$default(s.this, null, new net.daum.android.cafe.v5.presentation.screen.otable.search.r(s.this, j0, this.$page, this.$filter, v), 1, null), new q() {
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((j)object0), ((k0)object1), ((kotlin.coroutines.d)object2));
                    }

                    public final Object invoke(j j0, k0 k00, kotlin.coroutines.d d0) {
                        net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel.searchComments.2.2 otableSearchCommentsResultViewModel$searchComments$2$20 = new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel.searchComments.2.2(d0);
                        otableSearchCommentsResultViewModel$searchComments$2$20.L$0 = j0;
                        otableSearchCommentsResultViewModel$searchComments$2$20.L$1 = k00;
                        return otableSearchCommentsResultViewModel$searchComments$2$20.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        j j0 = (j)this.L$0;
                        k0 k00 = (k0)this.L$1;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return j.copy$default(j0, null, 0, null, k00.getTotalCount(), null, null, 23, null);
                    }
                }), new q() {
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((j)object0), ((OcafeError)object1), ((kotlin.coroutines.d)object2));
                    }

                    public final Object invoke(j j0, OcafeError ocafeError0, kotlin.coroutines.d d0) {
                        net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel.searchComments.2.3 otableSearchCommentsResultViewModel$searchComments$2$30 = new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel.searchComments.2.3(d0);
                        otableSearchCommentsResultViewModel$searchComments$2$30.L$0 = j0;
                        otableSearchCommentsResultViewModel$searchComments$2$30.L$1 = ocafeError0;
                        return otableSearchCommentsResultViewModel$searchComments$2$30.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        j j0 = (j)this.L$0;
                        OcafeError ocafeError0 = (OcafeError)this.L$1;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return j.copy$default(j0, null, 0, null, 0, null, b.toSearchResultCode(ocafeError0), 0x1F, null);
                    }
                }), new p(this.$filter, null) {
                    final f $filter;
                    final int $page;
                    Object L$0;
                    int label;

                    {
                        this.$page = v;
                        this.$filter = f0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel.searchComments.2.4(this.$page, this.$filter, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((j)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(j j0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel.searchComments.2.4)this.create(j0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        j j0 = (j)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return j.copy$default(j0, null, this.$page, this.$filter, 0, null, null, 57, null);
                    }
                });
                net.daum.android.cafe.v5.presentation.screen.otable.search.q q0 = new net.daum.android.cafe.v5.presentation.screen.otable.search.q(1);
                this.L$0 = null;
                this.I$0 = v;
                this.label = 1;
                return s.this.collectAndSetState(h0, (v == 0 ? PagingLoadType.PAGE : PagingLoadType.REFRESH), q0, this) == object1 ? object1 : L.INSTANCE;
            }
            case 1: {
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel.searchComments.2.1.2 extends AdaptedFunctionReference implements p {
            public net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel.searchComments.2.1.2(Object object0) {
                super(2, object0, j0.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/SearchCommentResultModel;)Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchedTableCommentList;", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((SearchCommentResultModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(SearchCommentResultModel searchCommentResultModel0, kotlin.coroutines.d d0) {
                return OtableSearchCommentsResultViewModel.searchComments.2.invokeSuspend$lambda$2$from(((j0)this.receiver), searchCommentResultModel0, d0);
            }
        }


        @d(c = "net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel$searchComments$2$1$4", f = "OtableSearchCommentsResultViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel.searchComments.2.1.4 extends SuspendLambda implements l {
            int label;

            public net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel.searchComments.2.1.4(kotlin.coroutines.d d0) {
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel.searchComments.2.1.4(d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel.searchComments.2.1.4)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return Companion.error$default(OcafeError.Companion, ErrorLayoutType.NO_RESULT_FILTERED, null, 2, null);
            }
        }

    }

    private static final h invokeSuspend$lambda$2(s s0, j j0, int v, f f0, boolean z) {
        h h0 = s0.getSearchOtableCommentsUseCase().invoke(s.access$toRequestModel(s0, j0.getKeyword(), s.access$getTableId$p(s0), v, f0));
        if(z) {
            h0 = s0.ignoreCommonError(h0);
        }
        return s0.mapToErrorIfSuccess(s0.mapData(h0, new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel.searchComments.2.1.2(k0.Companion)), new net.daum.android.cafe.v5.presentation.screen.otable.search.q(0), new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchCommentsResultViewModel.searchComments.2.1.4(null));
    }

    private static final Object invokeSuspend$lambda$2$from(j0 j00, SearchCommentResultModel searchCommentResultModel0, kotlin.coroutines.d d0) {
        return j00.from(searchCommentResultModel0);
    }

    private static final boolean invokeSuspend$lambda$2$lambda$1(k0 k00) {
        return k00.isEmpty();
    }

    private static final n invokeSuspend$lambda$3(j j0) {
        return j0.getComments();
    }
}

