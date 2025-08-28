package net.daum.android.cafe.v5.presentation.screen.otable.search;

import U7.p;
import androidx.lifecycle.r0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.event.ViewPagerEvent;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u001B\u001A\u00020\u001CJ\u0006\u0010\u001D\u001A\u00020\u001CJ\u0006\u0010\u001E\u001A\u00020\u001CJ\u0006\u0010\u001F\u001A\u00020\u001CJ\u0006\u0010 \u001A\u00020!R\u0011\u0010\t\u001A\u00020\n¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\fR\u0017\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u000F0\u000E¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001A\b\u0012\u0004\u0012\u00020\u00130\u000E¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0011R\u0017\u0010\u0015\u001A\b\u0012\u0004\u0012\u00020\u00130\u000E¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0011R\u0017\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00130\u000E¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0011R\u0017\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\u00130\u000E¢\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u0011¨\u0006\""}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchResultViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "handle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "keyword", "", "getKeyword", "()Ljava/lang/String;", "viewPagerEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/v5/presentation/event/ViewPagerEvent;", "getViewPagerEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "requestCommentSearchEvent", "", "getRequestCommentSearchEvent", "requestPostSearchEvent", "getRequestPostSearchEvent", "requestVerificationEvent", "getRequestVerificationEvent", "requestLoginEvent", "getRequestLoginEvent", "requestCommentSearch", "", "requestPostSearch", "requestVerification", "requestLogin", "onTabReselected", "Lkotlinx/coroutines/Job;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableSearchResultViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final String r;
    public final r s;
    public final r t;
    public final r u;
    public final r v;
    public final r w;

    public OtableSearchResultViewModel(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super(null, 1, null);
        Object object0 = r00.get("EXTRA_SEARCH_KEYWORD");
        A.checkNotNull(object0);
        this.r = (String)object0;
        this.s = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.t = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.u = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.v = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.w = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public final String getKeyword() {
        return this.r;
    }

    public final r getRequestCommentSearchEvent() {
        return this.t;
    }

    public final r getRequestLoginEvent() {
        return this.w;
    }

    public final r getRequestPostSearchEvent() {
        return this.u;
    }

    public final r getRequestVerificationEvent() {
        return this.v;
    }

    public final r getViewPagerEvent() {
        return this.s;
    }

    public final N0 onTabReselected() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableSearchResultViewModel.this = otableSearchResultViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchResultViewModel.onTabReselected.1(OtableSearchResultViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchResultViewModel.onTabReselected.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return OtableSearchResultViewModel.this.emit(OtableSearchResultViewModel.this.getViewPagerEvent(), ViewPagerEvent.TabReselected, this) == object1 ? object1 : L.INSTANCE;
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

    public final boolean requestCommentSearch() {
        return this.tryEmit(this.t, L.INSTANCE);
    }

    public final boolean requestLogin() {
        return this.tryEmit(this.w, L.INSTANCE);
    }

    public final boolean requestPostSearch() {
        return this.tryEmit(this.u, L.INSTANCE);
    }

    public final boolean requestVerification() {
        return this.tryEmit(this.v, L.INSTANCE);
    }
}

