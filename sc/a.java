package Sc;

import Tc.r;
import Tc.t;
import Tc.u;
import Tc.v;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Error;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Initial;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Loading;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState.Success;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;

public final class a {
    public static final int $stable;
    public final Object a;
    public final v b;

    public a(Object object0, v v0) {
        A.checkNotNullParameter(v0, "loadState");
        super();
        this.a = object0;
        this.b = v0;
    }

    public a(Object object0, v v0, int v1, s s0) {
        if((v1 & 2) != 0) {
            v0 = Tc.s.INSTANCE;
        }
        this(object0, v0);
    }

    public final Object component1() {
        return this.a;
    }

    public final v component2() {
        return this.b;
    }

    public final a copy(Object object0, v v0) {
        A.checkNotNullParameter(v0, "loadState");
        return new a(object0, v0);
    }

    public final a copy(CafeAsyncState cafeAsyncState0) {
        A.checkNotNullParameter(cafeAsyncState0, "state");
        if(cafeAsyncState0 instanceof Initial) {
            return a.copy$default(this, null, Tc.s.INSTANCE, 1, null);
        }
        if(cafeAsyncState0 instanceof Loading) {
            return a.copy$default(this, null, t.INSTANCE, 1, null);
        }
        if(cafeAsyncState0 instanceof Error) {
            return a.copy$default(this, null, new r(((Error)cafeAsyncState0).getError().getErrorLayoutTypeCompat()), 1, null);
        }
        if(!(cafeAsyncState0 instanceof Success)) {
            throw new NoWhenBranchMatchedException();
        }
        return this.copy(((Success)cafeAsyncState0).getData(), u.INSTANCE);
    }

    public static a copy$default(a a0, Object object0, v v0, int v1, Object object1) {
        if((v1 & 1) != 0) {
            object0 = a0.a;
        }
        if((v1 & 2) != 0) {
            v0 = a0.b;
        }
        return a0.copy(object0, v0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof a)) {
            return false;
        }
        return A.areEqual(this.a, ((a)object0).a) ? A.areEqual(this.b, ((a)object0).b) : false;
    }

    public final Object getData() {
        return this.a;
    }

    public final v getLoadState() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return this.a == null ? this.b.hashCode() : this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public String toString() {
        return "CafeStateHolder(data=" + this.a + ", loadState=" + this.b + ")";
    }
}

