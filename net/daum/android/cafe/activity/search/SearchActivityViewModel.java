package net.daum.android.cafe.activity.search;

import U7.p;
import androidx.lifecycle.E0;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.S;
import androidx.lifecycle.X;
import java.time.OffsetDateTime;
import java.util.Collection;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.activity.search.result.SearchTargetInitParam;
import net.daum.android.cafe.model.RecentKeyword;
import net.daum.android.cafe.util.setting.DataStoreAdapterImpl;
import net.daum.android.cafe.util.setting.b;
import net.daum.android.cafe.v5.presentation.base.CafeFlow.Companion;
import net.daum.android.cafe.v5.presentation.base.CafeFlow;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.base.i;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.v5.presentation.base.t;
import net.daum.android.cafe.v5.presentation.event.ViewPagerEvent;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001j\u0002`\u0004:\u0001<B7\b\u0007\u0012\b\b\u0001\u0010\u0005\u001A\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001A\u00020\b\u0012\b\b\u0003\u0010\t\u001A\u00020\n\u0012\u000E\b\u0001\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\r0\f\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0006\u0010)\u001A\u00020\nJ\u0006\u0010-\u001A\u00020.J\u0006\u0010/\u001A\u00020\bJ\u000E\u00100\u001A\u00020.2\u0006\u00101\u001A\u00020\bJ\u0006\u00102\u001A\u00020\nJ\u000E\u00103\u001A\u0002042\u0006\u00105\u001A\u00020\nJ\u000E\u00106\u001A\u00020.2\u0006\u00107\u001A\u00020\"J\u0010\u00108\u001A\u00020.2\b\b\u0002\u00101\u001A\u00020\bJ\u000E\u00109\u001A\u00020.2\u0006\u00101\u001A\u00020\bJ\u000E\u0010:\u001A\u00020.2\u0006\u00101\u001A\u00020\bJ\u0006\u0010;\u001A\u00020.R\u0011\u0010\u0005\u001A\u00020\u0006\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001A\u00020\b\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001A\u00020\n\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000B\u001A\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\n0\u0017X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001A\b\u0012\u0004\u0012\u00020\b0\u0017X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001A\b\u0012\u0004\u0012\u00020\b0\u0017\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001A\u0010\u001BR\u0017\u0010\u001C\u001A\b\u0012\u0004\u0012\u00020\u001E0\u001D\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001F\u0010 R\u0017\u0010!\u001A\b\u0012\u0004\u0012\u00020\"0\u001D\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010 R\u001D\u0010$\u001A\u000E\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0&0%\u00A2\u0006\b\n\u0000\u001A\u0004\b\'\u0010(R\u0014\u0010*\u001A\b\u0012\u0004\u0012\u00020\n0+X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0017\u0010,\u001A\b\u0012\u0004\u0012\u00020\n0%8F\u00A2\u0006\u0006\u001A\u0004\b,\u0010(\u00A8\u0006="}, d2 = {"Lnet/daum/android/cafe/activity/search/SearchActivityViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateViewModel;", "Lnet/daum/android/cafe/v5/presentation/base/CafeState;", "Lnet/daum/android/cafe/v5/presentation/base/CafeEvent;", "Lnet/daum/android/cafe/v5/presentation/base/BaseViewModel;", "searchTargetInitParam", "Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam;", "searchQuery", "", "skipClickLog", "", "dataStore", "Lnet/daum/android/cafe/util/setting/DataStoreAdapter;", "Lnet/daum/android/cafe/model/RecentKeyword;", "<init>", "(Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam;Ljava/lang/String;ZLnet/daum/android/cafe/util/setting/DataStoreAdapter;)V", "getSearchTargetInitParam", "()Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam;", "getSearchQuery", "()Ljava/lang/String;", "getSkipClickLog", "()Z", "skipClickLogFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "currentQueryFlow", "searchQueryFlow", "getSearchQueryFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeStateFlow;", "viewPagerEventFlow", "Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "Lnet/daum/android/cafe/v5/presentation/event/ViewPagerEvent;", "getViewPagerEventFlow", "()Lnet/daum/android/cafe/v5/presentation/base/CafeSharedFlow;", "errorEventFlow", "Lnet/daum/android/cafe/activity/search/event/SearchErrorEvent;", "getErrorEventFlow", "searchHistoryList", "Landroidx/lifecycle/LiveData;", "", "getSearchHistoryList", "()Landroidx/lifecycle/LiveData;", "isSearchHistoryListNotEmpty", "_isRecentKeywordVisibleLiveData", "Landroidx/lifecycle/MutableLiveData;", "isRecentKeywordVisibleLiveData", "onTabReselected", "Lkotlinx/coroutines/Job;", "getCurrentQuery", "updateCurrentQuery", "query", "isSkipClickLogOnce", "setRecentKeywordVisible", "", "isRecentKeywordVisible", "setErrorEvent", "event", "invokeSearchEvent", "addRecentKeyword", "deleteRecentKeyword", "deleteAllRecentKeywords", "Factory", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchActivityViewModel extends CafeStateViewModel {
    public static final int $stable = 8;
    public final S A;
    public final X B;
    public final SearchTargetInitParam r;
    public final String s;
    public final boolean t;
    public final b u;
    public final t v;
    public final t w;
    public final t x;
    public final r y;
    public final r z;

    public SearchActivityViewModel(SearchTargetInitParam searchTargetInitParam0, String s, boolean z, b b0) {
        A.checkNotNullParameter(searchTargetInitParam0, "searchTargetInitParam");
        A.checkNotNullParameter(s, "searchQuery");
        A.checkNotNullParameter(b0, "dataStore");
        super(null, 1, null);
        this.r = searchTargetInitParam0;
        this.s = s;
        this.t = z;
        this.u = b0;
        this.v = CafeFlow.Companion.stateFlow(Boolean.valueOf(z));
        this.w = CafeFlow.Companion.stateFlow(s);
        this.x = CafeFlow.Companion.stateFlow(s);
        this.y = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.z = CafeFlow.Companion.sharedFlow$default(CafeFlow.Companion, 0, 0, null, 7, null);
        this.A = FlowLiveDataConversions.asLiveData$default(j.stateIn(new net.daum.android.cafe.activity.search.j(((DataStoreAdapterImpl)b0).getAll()), E0.getViewModelScope(this), c0.Companion.getLazily(), h0.emptyList()), null, 0L, 3, null);
        this.B = new X();
    }

    public SearchActivityViewModel(SearchTargetInitParam searchTargetInitParam0, String s, boolean z, b b0, int v, s s1) {
        if((v & 4) != 0) {
            z = false;
        }
        this(searchTargetInitParam0, s, z, b0);
    }

    public final N0 addRecentKeyword(String s) {
        A.checkNotNullParameter(s, "query");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $query;
            int label;

            {
                SearchActivityViewModel.this = searchActivityViewModel0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.SearchActivityViewModel.addRecentKeyword.1(SearchActivityViewModel.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.SearchActivityViewModel.addRecentKeyword.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        OffsetDateTime offsetDateTime0 = OffsetDateTime.now();
                        A.checkNotNullExpressionValue(offsetDateTime0, "now(...)");
                        RecentKeyword recentKeyword0 = new RecentKeyword(this.$query, offsetDateTime0);
                        this.label = 1;
                        return b.insertOrReplace$default(SearchActivityViewModel.this.u, recentKeyword0, null, this, 2, null) == object1 ? object1 : L.INSTANCE;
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

    public final N0 deleteAllRecentKeywords() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                SearchActivityViewModel.this = searchActivityViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.SearchActivityViewModel.deleteAllRecentKeywords.1(SearchActivityViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.SearchActivityViewModel.deleteAllRecentKeywords.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return b.removeAll$default(SearchActivityViewModel.this.u, null, this, 1, null) == object1 ? object1 : L.INSTANCE;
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

    public final N0 deleteRecentKeyword(String s) {
        A.checkNotNullParameter(s, "query");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $query;
            int label;

            {
                SearchActivityViewModel.this = searchActivityViewModel0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.SearchActivityViewModel.deleteRecentKeyword.1(SearchActivityViewModel.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.SearchActivityViewModel.deleteRecentKeyword.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return ((DataStoreAdapterImpl)SearchActivityViewModel.this.u).remove(this.$query, this) == object1 ? object1 : L.INSTANCE;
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

    public final String getCurrentQuery() {
        return (String)((i)this.w).getValue();
    }

    public final r getErrorEventFlow() {
        return this.z;
    }

    public final S getSearchHistoryList() {
        return this.A;
    }

    public final String getSearchQuery() {
        return this.s;
    }

    public final t getSearchQueryFlow() {
        return this.x;
    }

    public final SearchTargetInitParam getSearchTargetInitParam() {
        return this.r;
    }

    public final boolean getSkipClickLog() {
        return this.t;
    }

    public final r getViewPagerEventFlow() {
        return this.y;
    }

    public final N0 invokeSearchEvent(String s) {
        A.checkNotNullParameter(s, "query");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $query;
            int label;

            {
                SearchActivityViewModel.this = searchActivityViewModel0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.SearchActivityViewModel.invokeSearchEvent.1(SearchActivityViewModel.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.SearchActivityViewModel.invokeSearchEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        if(SearchActivityViewModel.this.emit(SearchActivityViewModel.this.w, this.$query, this) == object1) {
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
                return SearchActivityViewModel.this.emit(SearchActivityViewModel.this.getSearchQueryFlow(), this.$query, this) == object1 ? object1 : L.INSTANCE;
            }
        }, 1, null);
    }

    public static N0 invokeSearchEvent$default(SearchActivityViewModel searchActivityViewModel0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = searchActivityViewModel0.getCurrentQuery();
        }
        return searchActivityViewModel0.invokeSearchEvent(s);
    }

    public final S isRecentKeywordVisibleLiveData() {
        return this.B;
    }

    public final boolean isSearchHistoryListNotEmpty() {
        Collection collection0 = (Collection)this.A.getValue();
        return collection0 == null || collection0.isEmpty() ? 0 : 1;
    }

    public final boolean isSkipClickLogOnce() {
        Boolean boolean0 = (Boolean)((i)this.v).getValue();
        boolean0.getClass();
        this.tryEmit(this.v, Boolean.FALSE);
        return boolean0.booleanValue();
    }

    public final N0 onTabReselected() {
        return CafeStateViewModel.launch$default(this, null, new p(null) {
            int label;

            {
                SearchActivityViewModel.this = searchActivityViewModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.SearchActivityViewModel.onTabReselected.1(SearchActivityViewModel.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.SearchActivityViewModel.onTabReselected.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return SearchActivityViewModel.this.emit(SearchActivityViewModel.this.getViewPagerEventFlow(), ViewPagerEvent.TabReselected, this) == object1 ? object1 : L.INSTANCE;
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

    public final N0 setErrorEvent(Ra.b b0) {
        A.checkNotNullParameter(b0, "event");
        return CafeStateViewModel.launch$default(this, null, new p(b0, null) {
            final Ra.b $event;
            int label;

            {
                SearchActivityViewModel.this = searchActivityViewModel0;
                this.$event = b0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.SearchActivityViewModel.setErrorEvent.1(SearchActivityViewModel.this, this.$event, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.SearchActivityViewModel.setErrorEvent.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return SearchActivityViewModel.this.emit(SearchActivityViewModel.this.getErrorEventFlow(), this.$event, this) == object1 ? object1 : L.INSTANCE;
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

    public final void setRecentKeywordVisible(boolean z) {
        this.B.setValue(Boolean.valueOf(z));
    }

    public final N0 updateCurrentQuery(String s) {
        A.checkNotNullParameter(s, "query");
        return CafeStateViewModel.launch$default(this, null, new p(s, null) {
            final String $query;
            int label;

            {
                SearchActivityViewModel.this = searchActivityViewModel0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.search.SearchActivityViewModel.updateCurrentQuery.1(SearchActivityViewModel.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.search.SearchActivityViewModel.updateCurrentQuery.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return SearchActivityViewModel.this.emit(SearchActivityViewModel.this.w, this.$query, this) == object1 ? object1 : L.INSTANCE;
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
}

