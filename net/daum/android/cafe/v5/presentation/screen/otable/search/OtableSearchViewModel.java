package net.daum.android.cafe.v5.presentation.screen.otable.search;

import U7.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl;
import net.daum.android.cafe.activity.cafe.search.suggest.a;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u001C\u001A\u00020\u001DJ\u000E\u0010\u001E\u001A\u00020\u00182\u0006\u0010\u001F\u001A\u00020\u000BJ\u0006\u0010 \u001A\u00020\u0018J\u000E\u0010!\u001A\u00020\u001D2\u0006\u0010\"\u001A\u00020\u0015J\u000E\u0010#\u001A\u00020\u001D2\u0006\u0010\"\u001A\u00020\u0015J\u0006\u0010$\u001A\u00020\u001DR\u000E\u0010\u0005\u001A\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001A\b\u0012\u0004\u0012\u00020\u000B0\n¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u001D\u0010\u000E\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000F¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001A\b\u0012\u0004\u0012\u00020\u00150\n¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\rR\u0017\u0010\u0017\u001A\b\u0012\u0004\u0012\u00020\u00180\n¢\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\rR\u0017\u0010\u001A\u001A\b\u0012\u0004\u0012\u00020\u00150\n¢\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\r¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "historyContract", "Lnet/daum/android/cafe/activity/cafe/search/suggest/SearchContentsHistoryContract$Interactor;", "<init>", "(Lnet/daum/android/cafe/activity/cafe/search/suggest/SearchContentsHistoryContract$Interactor;)V", "initHistoryViewEvent", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "", "getInitHistoryViewEvent", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "searchHistoriesDataFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "", "Lnet/daum/android/cafe/model/SearchHistory;", "getSearchHistoriesDataFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "removedHistoryItemEvent", "", "getRemovedHistoryItemEvent", "showSearchHistoryOffEvent", "", "getShowSearchHistoryOffEvent", "goToSearchResultEvent", "getGoToSearchResultEvent", "fetchHistories", "Lkotlinx/coroutines/Job;", "setUseSearchHistory", "useHistory", "getSearchHistory", "requestSearch", "query", "removeSearchHistory", "removeAllSearchHistories", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableSearchViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final a r;
    public final r s;
    public final t t;
    public final r u;
    public final r v;
    public final r w;

    public OtableSearchViewModel(a a0) {
        A.checkNotNullParameter(a0, "historyContract");
        super(null, 1, null);
        this.r = a0;
        this.s = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.t = CafeFlow.Companion.stateFlow(h0.emptyList());
        this.u = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.v = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.w = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
    }

    public final N0 fetchHistories() {
        return this.launch(j0.getMain(), new p(null) {
            boolean Z$0;
            int label;

            {
                OtableSearchViewModel.this = otableSearchViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchViewModel.fetchHistories.1(OtableSearchViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchViewModel.fetchHistories.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                boolean z;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        z = SettingManager.isUsingSearchHistory();
                        this.Z$0 = z;
                        this.label = 1;
                        if(OtableSearchViewModel.this.emit(OtableSearchViewModel.this.getInitHistoryViewEvent(), O7.a.boxBoolean(z), this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        z = this.Z$0;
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
                if(z) {
                    OtableSearchViewModel.this.getSearchHistory();
                    return L.INSTANCE;
                }
                this.Z$0 = false;
                this.label = 2;
                return OtableSearchViewModel.this.emit(OtableSearchViewModel.this.getShowSearchHistoryOffEvent(), L.INSTANCE, this) == object1 ? object1 : L.INSTANCE;
            }
        });
    }

    public final r getGoToSearchResultEvent() {
        return this.w;
    }

    public final r getInitHistoryViewEvent() {
        return this.s;
    }

    public final r getRemovedHistoryItemEvent() {
        return this.u;
    }

    public final t getSearchHistoriesDataFlow() {
        return this.t;
    }

    public final void getSearchHistory() {
        e0 e00 = new e0(this, 1);
        ((SearchContentsHistoryInteractorImpl)this.r).getRecentSearchHistory(e00);
    }

    public final r getShowSearchHistoryOffEvent() {
        return this.v;
    }

    public final N0 removeAllSearchHistories() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                OtableSearchViewModel.this = otableSearchViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchViewModel.removeAllSearchHistories.1(OtableSearchViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchViewModel.removeAllSearchHistories.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                ((SearchContentsHistoryInteractorImpl)OtableSearchViewModel.this.r).removeAllSearchHistory(new c0(OtableSearchViewModel.this, 0));
                return L.INSTANCE;
            }

            private static final L invokeSuspend$lambda$0(OtableSearchViewModel otableSearchViewModel0) {
                otableSearchViewModel0.fetchHistories();
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 removeSearchHistory(String s) {
        A.checkNotNullParameter(s, "query");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $query;
            int label;

            {
                OtableSearchViewModel.this = otableSearchViewModel0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchViewModel.removeSearchHistory.1(OtableSearchViewModel.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchViewModel.removeSearchHistory.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                d0 d00 = new d0(OtableSearchViewModel.this, this.$query);
                ((SearchContentsHistoryInteractorImpl)OtableSearchViewModel.this.r).removeSearchHistory(this.$query, d00);
                return L.INSTANCE;
            }

            private static final L invokeSuspend$lambda$0(OtableSearchViewModel otableSearchViewModel0, String s) {
                otableSearchViewModel0.tryEmit(otableSearchViewModel0.getRemovedHistoryItemEvent(), s);
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final N0 requestSearch(String s) {
        A.checkNotNullParameter(s, "query");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $query;
            int label;

            {
                OtableSearchViewModel.this = otableSearchViewModel0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchViewModel.requestSearch.1(OtableSearchViewModel.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchViewModel.requestSearch.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(SettingManager.isUsingSearchHistory()) {
                    e0 e00 = new e0(OtableSearchViewModel.this, 0);
                    ((SearchContentsHistoryInteractorImpl)OtableSearchViewModel.this.r).addRecentSearchHistory(this.$query, e00);
                }
                OtableSearchViewModel.this.tryEmit(OtableSearchViewModel.this.getGoToSearchResultEvent(), this.$query);
                return L.INSTANCE;
            }

            private static final L invokeSuspend$lambda$0(OtableSearchViewModel otableSearchViewModel0, boolean z) {
                otableSearchViewModel0.getSearchHistory();
                return L.INSTANCE;
            }
        }, 1, null);
    }

    public final void setUseSearchHistory(boolean z) {
        SettingManager.setUsingSearchHistory(z);
    }
}

