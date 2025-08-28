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
import net.daum.android.cafe.v5.domain.model.SearchPostResultModel;
import net.daum.android.cafe.v5.presentation.base.CafeStateStoreFlow;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Companion;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@d(c = "net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel$searchPosts$2", f = "OtableSearchPostsResultViewModel.kt", i = {0, 0}, l = {62}, m = "invokeSuspend", n = {"curState", "isRefresh"}, s = {"L$0", "I$0"})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001A\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "curState", "Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchPostUiState;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class OtableSearchPostsResultViewModel.searchPosts.2 extends SuspendLambda implements q {
    final i $filter;
    final int $page;
    int I$0;
    Object L$0;
    int label;

    public OtableSearchPostsResultViewModel.searchPosts.2(int v, O o0, i i0, kotlin.coroutines.d d0) {
        this.$page = v;
        O.this = o0;
        this.$filter = i0;
        super(3, d0);
    }

    public static h a(O o0, G g0, int v, i i0) {
        return OtableSearchPostsResultViewModel.searchPosts.2.invokeSuspend$lambda$2(o0, g0, v, i0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((V)object0), ((G)object1), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(V v0, G g0, kotlin.coroutines.d d0) {
        OtableSearchPostsResultViewModel.searchPosts.2 otableSearchPostsResultViewModel$searchPosts$20 = new OtableSearchPostsResultViewModel.searchPosts.2(this.$page, O.this, this.$filter, d0);
        otableSearchPostsResultViewModel$searchPosts$20.L$0 = g0;
        return otableSearchPostsResultViewModel$searchPosts$20.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        G g0 = (G)this.L$0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                int v = this.$page == 1 ? 1 : 0;
                h h0 = O.this.mapIfSuccess(O.this.mapIfError(O.this.mapIfLoading(CafeStateStoreFlow.stateValueFlow$default(O.this, null, new N(O.this, g0, this.$page, this.$filter), 1, null), new p(this.$filter, null) {
                    final i $filter;
                    final int $page;
                    Object L$0;
                    int label;

                    {
                        this.$page = v;
                        this.$filter = i0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel.searchPosts.2.2(this.$page, this.$filter, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((G)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(G g0, kotlin.coroutines.d d0) {
                        return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel.searchPosts.2.2)this.create(g0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        G g0 = (G)this.L$0;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return G.copy$default(g0, null, this.$page, this.$filter, 0, null, null, 57, null);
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
                        return this.invoke(((G)object0), ((OcafeError)object1), ((kotlin.coroutines.d)object2));
                    }

                    public final Object invoke(G g0, OcafeError ocafeError0, kotlin.coroutines.d d0) {
                        net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel.searchPosts.2.3 otableSearchPostsResultViewModel$searchPosts$2$30 = new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel.searchPosts.2.3(d0);
                        otableSearchPostsResultViewModel$searchPosts$2$30.L$0 = g0;
                        otableSearchPostsResultViewModel$searchPosts$2$30.L$1 = ocafeError0;
                        return otableSearchPostsResultViewModel$searchPosts$2$30.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        G g0 = (G)this.L$0;
                        OcafeError ocafeError0 = (OcafeError)this.L$1;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return G.copy$default(g0, null, 0, null, 0, null, b.toSearchResultCode(ocafeError0), 0x1F, null);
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
                        return this.invoke(((G)object0), ((m0)object1), ((kotlin.coroutines.d)object2));
                    }

                    public final Object invoke(G g0, m0 m00, kotlin.coroutines.d d0) {
                        net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel.searchPosts.2.4 otableSearchPostsResultViewModel$searchPosts$2$40 = new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel.searchPosts.2.4(d0);
                        otableSearchPostsResultViewModel$searchPosts$2$40.L$0 = g0;
                        otableSearchPostsResultViewModel$searchPosts$2$40.L$1 = m00;
                        return otableSearchPostsResultViewModel$searchPosts$2$40.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        G g0 = (G)this.L$0;
                        m0 m00 = (m0)this.L$1;
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return G.copy$default(g0, null, 0, null, m00.getTotalCount(), null, null, 23, null);
                    }
                });
                net.daum.android.cafe.v5.presentation.screen.otable.search.q q0 = new net.daum.android.cafe.v5.presentation.screen.otable.search.q(3);
                this.L$0 = null;
                this.I$0 = v;
                this.label = 1;
                return O.this.collectAndSetState(h0, (v == 0 ? PagingLoadType.PAGE : PagingLoadType.REFRESH), q0, this) == object1 ? object1 : L.INSTANCE;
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
        final class net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel.searchPosts.2.1.2 extends AdaptedFunctionReference implements p {
            public net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel.searchPosts.2.1.2(Object object0) {
                super(2, object0, l0.class, "from", "from(Lnet/daum/android/cafe/v5/domain/model/SearchPostResultModel;)Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchedTablePostList;", 4);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((SearchPostResultModel)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(SearchPostResultModel searchPostResultModel0, kotlin.coroutines.d d0) {
                return OtableSearchPostsResultViewModel.searchPosts.2.invokeSuspend$lambda$2$from(((l0)this.receiver), searchPostResultModel0, d0);
            }
        }


        @d(c = "net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel$searchPosts$2$1$4", f = "OtableSearchPostsResultViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001A\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel.searchPosts.2.1.4 extends SuspendLambda implements l {
            int label;

            public net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel.searchPosts.2.1.4(kotlin.coroutines.d d0) {
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel.searchPosts.2.1.4(d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((kotlin.coroutines.d)object0));
            }

            public final Object invoke(kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel.searchPosts.2.1.4)this.create(d0)).invokeSuspend(L.INSTANCE);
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

    private static final h invokeSuspend$lambda$2(O o0, G g0, int v, i i0) {
        h h0 = o0.getGetPostSearchResultUseCase().invoke(O.access$toRequestModel(o0, g0.getKeyword(), o0.getTableId(), v, i0));
        if(v == 1) {
            h0 = o0.ignoreCommonError(h0);
        }
        return o0.mapToErrorIfSuccess(o0.mapData(h0, new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel.searchPosts.2.1.2(m0.Companion)), new net.daum.android.cafe.v5.presentation.screen.otable.search.q(2), new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchPostsResultViewModel.searchPosts.2.1.4(null));
    }

    private static final Object invokeSuspend$lambda$2$from(l0 l00, SearchPostResultModel searchPostResultModel0, kotlin.coroutines.d d0) {
        return l00.from(searchPostResultModel0);
    }

    private static final boolean invokeSuspend$lambda$2$lambda$1(m0 m00) {
        return m00.isEmpty();
    }

    private static final n invokeSuspend$lambda$3(G g0) {
        return g0.getPosts();
    }
}

