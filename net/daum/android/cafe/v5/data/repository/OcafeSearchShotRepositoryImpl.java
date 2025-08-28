package net.daum.android.cafe.v5.data.repository;

import Dc.j;
import Hb.C;
import U7.p;
import java.time.OffsetDateTime;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.j0;
import net.daum.android.cafe.util.setting.DataStoreAdapterImpl;
import net.daum.android.cafe.util.setting.b;
import net.daum.android.cafe.v5.data.model.RecentShotQueryEntity;
import net.daum.android.cafe.v5.data.model.request.ShotSuggestRequestDTO;
import net.daum.android.cafe.v5.domain.model.ShotSearchRequestModel;
import net.daum.android.cafe.v5.domain.usecase.compat.CafeApiCoroutineConverter;

public final class OcafeSearchShotRepositoryImpl implements j, A {
    public static final int $stable = 8;
    public final b a;
    public final CafeApiCoroutineConverter b;
    public final Cc.b c;
    public final C d;

    public OcafeSearchShotRepositoryImpl(b b0, CafeApiCoroutineConverter cafeApiCoroutineConverter0, Cc.b b1, C c0) {
        kotlin.jvm.internal.A.checkNotNullParameter(b0, "dataStore");
        kotlin.jvm.internal.A.checkNotNullParameter(cafeApiCoroutineConverter0, "converter");
        kotlin.jvm.internal.A.checkNotNullParameter(b1, "ocafeApi");
        kotlin.jvm.internal.A.checkNotNullParameter(c0, "searchApi");
        super();
        this.a = b0;
        this.b = cafeApiCoroutineConverter0;
        this.c = b1;
        this.d = c0;
    }

    @Override  // Dc.j
    public Object deleteRecentShotQuery(String s, d d0) {
        Object object0 = kotlinx.coroutines.j.withContext(j0.getIO(), new p(s, null) {
            final String $query;
            int label;

            {
                OcafeSearchShotRepositoryImpl.this = ocafeSearchShotRepositoryImpl0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.data.repository.OcafeSearchShotRepositoryImpl.deleteRecentShotQuery.2(OcafeSearchShotRepositoryImpl.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.OcafeSearchShotRepositoryImpl.deleteRecentShotQuery.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return ((DataStoreAdapterImpl)OcafeSearchShotRepositoryImpl.this.a).remove(this.$query, this) == object1 ? object1 : L.INSTANCE;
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
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // Dc.j
    public h getRecentShotQueries(int v) {
        return new net.daum.android.cafe.v5.data.repository.L(((DataStoreAdapterImpl)this.a).getAll());
    }

    @Override  // Dc.j
    public h getShotSearchResult(ShotSearchRequestModel shotSearchRequestModel0) {
        kotlin.jvm.internal.A.checkNotNullParameter(shotSearchRequestModel0, "request");
        G9.a a0 = new G9.a(7, this, shotSearchRequestModel0);
        return this.toModel(this.b.invoke(a0));
    }

    @Override  // Dc.j
    public Object getShotSuggestResult(String s, d d0) {
        ShotSuggestRequestDTO shotSuggestRequestDTO0 = new ShotSuggestRequestDTO(s);
        return this.c.getShotSuggest(shotSuggestRequestDTO0);
    }

    @Override  // Dc.j
    public Object insertOrReplaceRecentShotQuery(String s, d d0) {
        Object object0 = kotlinx.coroutines.j.withContext(j0.getIO(), new p(s, null) {
            final String $query;
            int label;

            {
                OcafeSearchShotRepositoryImpl.this = ocafeSearchShotRepositoryImpl0;
                this.$query = s;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.data.repository.OcafeSearchShotRepositoryImpl.insertOrReplaceRecentShotQuery.2(OcafeSearchShotRepositoryImpl.this, this.$query, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.android.cafe.v5.data.repository.OcafeSearchShotRepositoryImpl.insertOrReplaceRecentShotQuery.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        OffsetDateTime offsetDateTime0 = OffsetDateTime.now();
                        kotlin.jvm.internal.A.checkNotNullExpressionValue(offsetDateTime0, "now(...)");
                        RecentShotQueryEntity recentShotQueryEntity0 = new RecentShotQueryEntity(this.$query, offsetDateTime0);
                        this.label = 1;
                        return b.insertOrReplace$default(OcafeSearchShotRepositoryImpl.this.a, recentShotQueryEntity0, null, this, 2, null) == object1 ? object1 : L.INSTANCE;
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
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // net.daum.android.cafe.v5.data.repository.A
    public h toListModel(h h0) {
        return A.super.toListModel(h0);
    }

    @Override  // net.daum.android.cafe.v5.data.repository.A
    public h toModel(h h0) {
        return A.super.toModel(h0);
    }
}

