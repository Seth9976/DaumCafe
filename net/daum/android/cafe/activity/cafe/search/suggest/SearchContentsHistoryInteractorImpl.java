package net.daum.android.cafe.activity.cafe.search.suggest;

import U7.l;
import U7.p;
import java.time.OffsetDateTime;
import kotlin.L;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;
import net.daum.android.cafe.model.SearchHistory;
import net.daum.android.cafe.util.setting.DataStoreAdapterImpl;
import net.daum.android.cafe.util.setting.b;

public final class SearchContentsHistoryInteractorImpl implements a {
    public static final int $stable = 8;
    public final b a;
    public final V b;

    public SearchContentsHistoryInteractorImpl(b b0) {
        A.checkNotNullParameter(b0, "dataStore");
        super();
        this.a = b0;
        this.b = W.CoroutineScope(((JobSupport)o1.SupervisorJob$default(null, 1, null)).plus(j0.getMain()));
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.a
    public void addRecentSearchHistory(String s, l l0) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(l0, "successAction");
        net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl.addRecentSearchHistory.1 searchContentsHistoryInteractorImpl$addRecentSearchHistory$10 = new p(s, l0, null) {
            final String $query;
            final l $successAction;
            int label;

            {
                SearchContentsHistoryInteractorImpl.this = searchContentsHistoryInteractorImpl0;
                this.$query = s;
                this.$successAction = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl.addRecentSearchHistory.1(SearchContentsHistoryInteractorImpl.this, this.$query, this.$successAction, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl.addRecentSearchHistory.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        OffsetDateTime offsetDateTime0 = OffsetDateTime.now();
                        A.checkNotNullExpressionValue(offsetDateTime0, "now(...)");
                        SearchHistory searchHistory0 = new SearchHistory(this.$query, offsetDateTime0);
                        this.label = 1;
                        if(b.insertOrReplace$default(SearchContentsHistoryInteractorImpl.this.a, searchHistory0, null, this, 2, null) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.$successAction.invoke(O7.a.boxBoolean(true));
                return L.INSTANCE;
            }
        };
        kotlinx.coroutines.l.launch$default(this.b, null, null, searchContentsHistoryInteractorImpl$addRecentSearchHistory$10, 3, null);
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.a
    public void getRecentSearchHistory(l l0) {
        A.checkNotNullParameter(l0, "successAction");
        net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl.getRecentSearchHistory.1 searchContentsHistoryInteractorImpl$getRecentSearchHistory$10 = new p(this, null) {
            final l $successAction;
            Object L$0;
            int label;

            {
                this.$successAction = l0;
                SearchContentsHistoryInteractorImpl.this = searchContentsHistoryInteractorImpl0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl.getRecentSearchHistory.1(this.$successAction, SearchContentsHistoryInteractorImpl.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl.getRecentSearchHistory.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                l l1;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        l l0 = this.$successAction;
                        h h0 = ((DataStoreAdapterImpl)SearchContentsHistoryInteractorImpl.this.a).getAll();
                        this.L$0 = l0;
                        this.label = 1;
                        Object object2 = j.first(h0, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        l1 = l0;
                        object0 = object2;
                        break;
                    }
                    case 1: {
                        l1 = (l)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                l1.invoke(s0.sortedWith(((Iterable)object0), new net.daum.android.cafe.activity.cafe.search.suggest.d()));
                return L.INSTANCE;
            }
        };
        kotlinx.coroutines.l.launch$default(this.b, null, null, searchContentsHistoryInteractorImpl$getRecentSearchHistory$10, 3, null);
    }

    public final V getScope() {
        return this.b;
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.a
    public void removeAllSearchHistory(U7.a a0) {
        A.checkNotNullParameter(a0, "successAction");
        net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl.removeAllSearchHistory.1 searchContentsHistoryInteractorImpl$removeAllSearchHistory$10 = new p(a0, null) {
            final U7.a $successAction;
            int label;

            {
                SearchContentsHistoryInteractorImpl.this = searchContentsHistoryInteractorImpl0;
                this.$successAction = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl.removeAllSearchHistory.1(SearchContentsHistoryInteractorImpl.this, this.$successAction, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl.removeAllSearchHistory.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        if(b.removeAll$default(SearchContentsHistoryInteractorImpl.this.a, null, this, 1, null) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.$successAction.invoke();
                return L.INSTANCE;
            }
        };
        kotlinx.coroutines.l.launch$default(this.b, null, null, searchContentsHistoryInteractorImpl$removeAllSearchHistory$10, 3, null);
    }

    @Override  // net.daum.android.cafe.activity.cafe.search.suggest.a
    public void removeSearchHistory(String s, U7.a a0) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(a0, "successAction");
        net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl.removeSearchHistory.1 searchContentsHistoryInteractorImpl$removeSearchHistory$10 = new p(s, a0, null) {
            final String $query;
            final U7.a $successAction;
            int label;

            {
                SearchContentsHistoryInteractorImpl.this = searchContentsHistoryInteractorImpl0;
                this.$query = s;
                this.$successAction = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl.removeSearchHistory.1(SearchContentsHistoryInteractorImpl.this, this.$query, this.$successAction, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl.removeSearchHistory.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        if(((DataStoreAdapterImpl)SearchContentsHistoryInteractorImpl.this.a).remove(this.$query, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                this.$successAction.invoke();
                return L.INSTANCE;
            }
        };
        kotlinx.coroutines.l.launch$default(this.b, null, null, searchContentsHistoryInteractorImpl$removeSearchHistory$10, 3, null);
    }
}

