package Tc;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.model.OcafeErrorKt;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class w {
    public static final int $stable;
    public final boolean a;
    public final v b;
    public final v c;

    public w() {
        this(false, null, null, 7, null);
    }

    public w(boolean z, v v0, v v1) {
        A.checkNotNullParameter(v0, "refresh");
        A.checkNotNullParameter(v1, "page");
        super();
        this.a = z;
        this.b = v0;
        this.c = v1;
    }

    public w(boolean z, v v0, v v1, int v2, s s0) {
        if((v2 & 1) != 0) {
            z = false;
        }
        if((v2 & 2) != 0) {
            v0 = Tc.s.INSTANCE;
        }
        if((v2 & 4) != 0) {
            v1 = Tc.s.INSTANCE;
        }
        this(z, v0, v1);
    }

    public final boolean component1() {
        return this.a;
    }

    public final v component2() {
        return this.b;
    }

    public final v component3() {
        return this.c;
    }

    public final w copy(boolean z, v v0, v v1) {
        A.checkNotNullParameter(v0, "refresh");
        A.checkNotNullParameter(v1, "page");
        return new w(z, v0, v1);
    }

    public static w copy$default(w w0, boolean z, v v0, v v1, int v2, Object object0) {
        if((v2 & 1) != 0) {
            z = w0.a;
        }
        if((v2 & 2) != 0) {
            v0 = w0.b;
        }
        if((v2 & 4) != 0) {
            v1 = w0.c;
        }
        return w0.copy(z, v0, v1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof w)) {
            return false;
        }
        if(this.a != ((w)object0).a) {
            return false;
        }
        return A.areEqual(this.b, ((w)object0).b) ? A.areEqual(this.c, ((w)object0).c) : false;
    }

    public final boolean getCanPaginate() {
        return this.a;
    }

    public final ErrorLayoutType getErrorLayout() {
        return this.b.getErrorLayout();
    }

    public final v getPage() {
        return this.c;
    }

    public final v getRefresh() {
        return this.b;
    }

    public final boolean hasErrorLayout() {
        return OcafeErrorKt.hasLayout(this.getErrorLayout());
    }

    @Override
    public int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() + Boolean.hashCode(this.a) * 0x1F) * 0x1F;
    }

    public final boolean isInitial() {
        return A.areEqual(this.b, Tc.s.INSTANCE);
    }

    public final boolean isLoading() {
        return A.areEqual(this.b, t.INSTANCE);
    }

    public final boolean isPaging() {
        return A.areEqual(this.c, t.INSTANCE);
    }

    public final w modifyState$app_prodRelease(PagingLoadType pagingLoadType0, v v0) {
        A.checkNotNullParameter(pagingLoadType0, "loadType");
        A.checkNotNullParameter(v0, "newState");
        return this.modifyState$app_prodRelease(pagingLoadType0, this.a, v0);
    }

    public final w modifyState$app_prodRelease(PagingLoadType pagingLoadType0, boolean z, v v0) {
        A.checkNotNullParameter(pagingLoadType0, "loadType");
        A.checkNotNullParameter(v0, "newState");
        return pagingLoadType0 == PagingLoadType.REFRESH ? w.copy$default(this, z, v0, null, 4, null) : w.copy$default(this, z, null, v0, 2, null);
    }

    @Override
    public String toString() {
        return "PagingLoadStates(canPaginate=" + this.a + ", refresh=" + this.b + ", page=" + this.c + ")";
    }
}

