package net.daum.android.cafe.v5.data.repository;

import B.e;
import U7.a;
import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.activity.write.article.o;

public final class x {
    public static final int $stable;
    public final boolean a;
    public final a b;
    public final l c;
    public final a d;

    public x() {
        this(false, null, null, null, 15, null);
    }

    public x(boolean z, a a0, l l0, a a1) {
        A.checkNotNullParameter(l0, "doOnCompletedWithProfile");
        A.checkNotNullParameter(a1, "doOnLoginCompleted");
        super();
        this.a = z;
        this.b = a0;
        this.c = l0;
        this.d = a1;
    }

    public x(boolean z, a a0, l l0, a a1, int v, s s0) {
        if((v & 1) != 0) {
            z = true;
        }
        if((v & 2) != 0) {
            a0 = null;
        }
        if((v & 4) != 0) {
            l0 = new o(22);
        }
        if((v & 8) != 0) {
            a1 = new net.daum.android.cafe.v5.data.model.request.a(12);
        }
        this(z, a0, l0, a1);
    }

    public final boolean component1() {
        return this.a;
    }

    public final a component2() {
        return this.b;
    }

    public final l component3() {
        return this.c;
    }

    public final a component4() {
        return this.d;
    }

    public final x copy(boolean z, a a0, l l0, a a1) {
        A.checkNotNullParameter(l0, "doOnCompletedWithProfile");
        A.checkNotNullParameter(a1, "doOnLoginCompleted");
        return new x(z, a0, l0, a1);
    }

    public static x copy$default(x x0, boolean z, a a0, l l0, a a1, int v, Object object0) {
        if((v & 1) != 0) {
            z = x0.a;
        }
        if((v & 2) != 0) {
            a0 = x0.b;
        }
        if((v & 4) != 0) {
            l0 = x0.c;
        }
        if((v & 8) != 0) {
            a1 = x0.d;
        }
        return x0.copy(z, a0, l0, a1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof x)) {
            return false;
        }
        if(this.a != ((x)object0).a) {
            return false;
        }
        if(!A.areEqual(this.b, ((x)object0).b)) {
            return false;
        }
        return A.areEqual(this.c, ((x)object0).c) ? A.areEqual(this.d, ((x)object0).d) : false;
    }

    public final l getDoOnCompletedWithProfile() {
        return this.c;
    }

    public final a getDoOnError() {
        return this.b;
    }

    public final a getDoOnLoginCompleted() {
        return this.d;
    }

    @Override
    public int hashCode() {
        int v = Boolean.hashCode(this.a);
        return this.b == null ? this.d.hashCode() + e.b(v * 961, 0x1F, this.c) : this.d.hashCode() + e.b((v * 0x1F + this.b.hashCode()) * 0x1F, 0x1F, this.c);
    }

    public final boolean isShowAlertForLoggedIn() {
        return this.a;
    }

    @Override
    public String toString() {
        return "CheckProfileParam(isShowAlertForLoggedIn=" + this.a + ", doOnError=" + this.b + ", doOnCompletedWithProfile=" + this.c + ", doOnLoginCompleted=" + this.d + ")";
    }
}

