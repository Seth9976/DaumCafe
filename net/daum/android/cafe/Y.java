package net.daum.android.cafe;

import dagger.internal.a;
import dagger.internal.e;
import net.daum.android.cafe.feature.login.di.LoginComponentManager;
import net.daum.android.cafe.util.setting.b;
import net.daum.android.cafe.v5.di.m0;
import net.daum.android.cafe.v5.di.r0;
import net.daum.android.cafe.v5.domain.feature.i;

public final class y extends C0 {
    public final F a;
    public final e b;
    public final e c;
    public final e d;
    public final e e;

    public y(F f0) {
        super();
        this.a = f0;
        this.b = a.provider(new x(f0, this, 0));
        this.c = a.provider(new x(f0, this, 1));
        this.d = a.provider(new x(f0, this, 2));
        this.e = a.provider(new x(f0, this, 3));
    }

    public final r0 a() {
        return m0.provideDataStore(((LoginComponentManager)this.a.J.get()));
    }

    @Override  // net.daum.android.cafe.C0
    public i otablePostVisitFeature() {
        return (i)this.e.get();
    }

    @Override  // net.daum.android.cafe.C0
    public b recentKeywordDataStore() {
        return (b)this.d.get();
    }

    @Override  // net.daum.android.cafe.C0
    public b recentShotQueryDataStore() {
        return (b)this.b.get();
    }

    @Override  // net.daum.android.cafe.C0
    public b searchHistoryDataStore() {
        return (b)this.c.get();
    }
}

