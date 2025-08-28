package net.daum.android.cafe.v5.di;

import U7.l;
import Yb.g;
import androidx.datastore.core.i;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.feature.login.di.LoginComponentManager;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.OcafeFavoriteGuideLastShown;
import net.daum.android.cafe.model.OcafePostVisit;
import net.daum.android.cafe.model.RecentKeyword;
import net.daum.android.cafe.model.SearchHistory;
import net.daum.android.cafe.model.SearchHistoryCompat;
import net.daum.android.cafe.util.setting.DataStoreAdapterImpl;
import net.daum.android.cafe.util.setting.DataStoreManager;
import net.daum.android.cafe.util.setting.UserDataStoreManager;
import net.daum.android.cafe.util.setting.b;
import net.daum.android.cafe.v5.data.model.RecentShotQueryEntity;
import net.daum.android.cafe.v5.domain.feature.OcafeFavoriteGuideRepositoryImpl;
import net.daum.android.cafe.v5.domain.feature.h;

public final class DataStoreModule {
    public static final int $stable;
    public static final DataStoreModule INSTANCE;

    static {
        DataStoreModule.INSTANCE = new DataStoreModule();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final r0 provideDataStore(LoginComponentManager loginComponentManager0) {
        A.checkNotNullParameter(loginComponentManager0, "loginComponentManager");
        i i0 = UserDataStoreManager.INSTANCE.getDataStore$app_prodRelease();
        if(i0 != null && loginComponentManager0.getLastLoginState() != null) {
            g g0 = loginComponentManager0.getLastLoginState();
            A.checkNotNull(g0);
            return new r0(i0, g0.getUserId());
        }
        return new r0(DataStoreManager.INSTANCE.getDataStore$app_prodRelease(), null, 2, null);
    }

    public final net.daum.android.cafe.v5.domain.feature.i provideOcafeFavoriteGuideRepository(r0 r00, V v0) {
        A.checkNotNullParameter(r00, "dataStore");
        A.checkNotNullParameter(v0, "scope");
        String s = r00.getUserId();
        return s != null && s.length() != 0 ? new OcafeFavoriteGuideRepositoryImpl(r00.getUserId(), new DataStoreAdapterImpl(r00, v0, OcafePostVisit.Companion.serializer(), "otablePostVisit", 0x270F), new DataStoreAdapterImpl(r00, v0, OcafeFavoriteGuideLastShown.Companion.serializer(), "otableFavoritePromptlastShown", 0x270F)) : h.INSTANCE;
    }

    public final b provideRecentKeywordDataStore(r0 r00, V v0) {
        A.checkNotNullParameter(r00, "dataStore");
        A.checkNotNullParameter(v0, "scope");
        b b0 = new DataStoreAdapterImpl(r00, v0, RecentKeyword.Companion.serializer(), "recentKeywords", 20);
        DataStoreAdapterImpl.onMigration$default(((DataStoreAdapterImpl)b0), null, new l(null) {
            final DataStoreAdapterImpl $this_apply;
            int I$0;
            Object L$0;
            Object L$1;
            int label;

            {
                this.$this_apply = dataStoreAdapterImpl0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new net.daum.android.cafe.v5.di.DataStoreModule.provideRecentKeywordDataStore.1.1(this.$this_apply, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((net.daum.android.cafe.v5.di.DataStoreModule.provideRecentKeywordDataStore.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        List list0 = net.daum.android.cafe.db.h.INSTANCE.getRecentKeywords();
                        DataStoreAdapterImpl dataStoreAdapterImpl0 = this.$this_apply;
                        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                        for(Object object2: list0) {
                            String s = ((SearchHistoryCompat)object2).getQuery();
                            A.checkNotNullExpressionValue(s, "getQuery(...)");
                            OffsetDateTime offsetDateTime0 = OffsetDateTime.now();
                            A.checkNotNullExpressionValue(offsetDateTime0, "now(...)");
                            arrayList0.add(new RecentKeyword(s, offsetDateTime0));
                        }
                        this.L$0 = list0;
                        this.L$1 = null;
                        this.I$0 = 0;
                        this.label = 1;
                        if(b.insertAll$default(dataStoreAdapterImpl0, arrayList0, null, this, 2, null) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        List list1 = (List)this.L$1;
                        List list2 = (List)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                net.daum.android.cafe.db.h.INSTANCE.removeAllRecentKeywords();
                return L.INSTANCE;
            }
        }, 1, null);
        return b0;
    }

    public final b provideRecentShotQueryDataStore(r0 r00, V v0) {
        A.checkNotNullParameter(r00, "dataStore");
        A.checkNotNullParameter(v0, "scope");
        return new DataStoreAdapterImpl(r00, v0, RecentShotQueryEntity.Companion.serializer(), "recentShotQueries", 20);
    }

    public final b provideSearchHistoryDataStore(r0 r00, V v0) {
        A.checkNotNullParameter(r00, "dataStore");
        A.checkNotNullParameter(v0, "scope");
        b b0 = new DataStoreAdapterImpl(r00, v0, SearchHistory.Companion.serializer(), "searchHistory", 20);
        ((DataStoreAdapterImpl)b0).onMigration(LoginFacade.INSTANCE.getUserId(), new l(null) {
            final DataStoreAdapterImpl $this_apply;
            int I$0;
            Object L$0;
            Object L$1;
            int label;

            {
                this.$this_apply = dataStoreAdapterImpl0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new net.daum.android.cafe.v5.di.DataStoreModule.provideSearchHistoryDataStore.1.1(this.$this_apply, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((net.daum.android.cafe.v5.di.DataStoreModule.provideSearchHistoryDataStore.1.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        List list0 = net.daum.android.cafe.db.h.INSTANCE.getRecentSearchHistory();
                        DataStoreAdapterImpl dataStoreAdapterImpl0 = this.$this_apply;
                        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                        for(Object object2: list0) {
                            String s = ((SearchHistoryCompat)object2).getQuery();
                            A.checkNotNullExpressionValue(s, "getQuery(...)");
                            OffsetDateTime offsetDateTime0 = OffsetDateTime.now();
                            A.checkNotNullExpressionValue(offsetDateTime0, "now(...)");
                            arrayList0.add(new SearchHistory(s, offsetDateTime0));
                        }
                        this.L$0 = list0;
                        this.L$1 = null;
                        this.I$0 = 0;
                        this.label = 1;
                        if(b.insertAll$default(dataStoreAdapterImpl0, arrayList0, null, this, 2, null) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        List list1 = (List)this.L$1;
                        List list2 = (List)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                String s1 = LoginFacade.INSTANCE.getUserId();
                net.daum.android.cafe.db.h.INSTANCE.removeAllSearchHistoryByUserId(s1);
                return L.INSTANCE;
            }
        });
        return b0;
    }
}

