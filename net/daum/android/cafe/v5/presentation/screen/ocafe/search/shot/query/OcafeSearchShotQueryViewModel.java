package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query;

import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.domain.feature.SuggestShotQueriesFeature;
import net.daum.android.cafe.v5.domain.usecase.shot.b;
import net.daum.android.cafe.v5.domain.usecase.shot.d;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\b\u0007\u0018\u00002\u000E\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\b\u0007\u0012\u0006\u0010\u0004\u001A\u00020\u0005\u0012\u0006\u0010\u0006\u001A\u00020\u0007\u0012\u0006\u0010\b\u001A\u00020\t¢\u0006\u0004\b\n\u0010\u000BJ\b\u0010\f\u001A\u00020\rH\u0002J\b\u0010\u000E\u001A\u00020\rH\u0002J\u000E\u0010\u000F\u001A\u00020\r2\u0006\u0010\u0010\u001A\u00020\u0011J\u000E\u0010\u0012\u001A\u00020\r2\u0006\u0010\u0010\u001A\u00020\u0011R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/search/shot/query/OcafeSearchShotQueryViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/search/shot/query/OcafeSearchShotQueryUiState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "getRecentShotQueriesUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/shot/GetRecentShotQueriesUseCase;", "suggestShotQueriesFeature", "Lnet/daum/android/cafe/v5/domain/feature/SuggestShotQueriesFeature;", "deleteRecentShotQueryUseCase", "Lnet/daum/android/cafe/v5/domain/usecase/shot/DeleteRecentShotQueryUseCase;", "<init>", "(Lnet/daum/android/cafe/v5/domain/usecase/shot/GetRecentShotQueriesUseCase;Lnet/daum/android/cafe/v5/domain/feature/SuggestShotQueriesFeature;Lnet/daum/android/cafe/v5/domain/usecase/shot/DeleteRecentShotQueryUseCase;)V", "observeRecentShotQueries", "Lkotlinx/coroutines/Job;", "observeSuggestShotQueries", "setSuggestShotQuery", "query", "", "deleteRecentShotQuery", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeSearchShotQueryViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final d r;
    public final SuggestShotQueriesFeature s;
    public final b t;

    public OcafeSearchShotQueryViewModel(d d0, SuggestShotQueriesFeature suggestShotQueriesFeature0, b b0) {
        A.checkNotNullParameter(d0, "getRecentShotQueriesUseCase");
        A.checkNotNullParameter(suggestShotQueriesFeature0, "suggestShotQueriesFeature");
        A.checkNotNullParameter(b0, "deleteRecentShotQueryUseCase");
        super(new a(null, null, 3, null));
        this.r = d0;
        this.s = suggestShotQueriesFeature0;
        this.t = b0;
        CafeStateViewModel.launch$default(this, null, new OcafeSearchShotQueryViewModel.observeRecentShotQueries.1(this, null), 1, null);
        CafeStateViewModel.launch$default(this, null, new OcafeSearchShotQueryViewModel.observeSuggestShotQueries.1(this, null), 1, null);
    }

    public static final d access$getGetRecentShotQueriesUseCase$p(OcafeSearchShotQueryViewModel ocafeSearchShotQueryViewModel0) {
        return ocafeSearchShotQueryViewModel0.r;
    }

    public final N0 deleteRecentShotQuery(String s) {
        A.checkNotNullParameter(s, "query");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $query;
            int label;

            {
                OcafeSearchShotQueryViewModel.this = ocafeSearchShotQueryViewModel0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryViewModel.deleteRecentShotQuery.1(OcafeSearchShotQueryViewModel.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryViewModel.deleteRecentShotQuery.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return OcafeSearchShotQueryViewModel.this.t.invoke(this.$query, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 setSuggestShotQuery(String s) {
        A.checkNotNullParameter(s, "query");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $query;
            int label;

            {
                OcafeSearchShotQueryViewModel.this = ocafeSearchShotQueryViewModel0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryViewModel.setSuggestShotQuery.1(OcafeSearchShotQueryViewModel.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(V v0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.query.OcafeSearchShotQueryViewModel.setSuggestShotQuery.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return OcafeSearchShotQueryViewModel.this.s.setQuery(this.$query, this) == object1 ? object1 : L.INSTANCE;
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
}

