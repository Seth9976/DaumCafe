package Tc;

import Aa.b;
import U7.a;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class l extends j {
    public static final int $stable;
    public static final k Companion;
    public final D0 b;

    static {
        l.Companion = new k(null);
    }

    public l() {
        this(null, null, 3, null);
    }

    public l(List list0, v v0) {
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(v0, "loadState");
        super(list0);
        this.b = S1.mutableStateOf$default(v0, null, 2, null);
    }

    public l(List list0, v v0, int v1, s s0) {
        if((v1 & 1) != 0) {
            list0 = h0.emptyList();
        }
        if((v1 & 2) != 0) {
            v0 = Tc.s.INSTANCE;
        }
        this(list0, v0);
    }

    public final ErrorLayoutType errorLayout() {
        return this.getLoadState().getErrorLayout();
    }

    public final v getLoadState() {
        return (v)this.b.getValue();
    }

    public final boolean isEmpty() {
        return this.getItems().isEmpty();
    }

    public final boolean isLoading() {
        return A.areEqual(this.getLoadState(), t.INSTANCE);
    }

    public final void setLoadState(v v0) {
        A.checkNotNullParameter(v0, "<set-?>");
        this.b.setValue(v0);
    }

    @Override
    public String toString() {
        return "CafeLazyListItems(items=" + this.getItems() + ", loadStates=" + this.getLoadState() + ")";
    }

    @Override  // Tc.j
    public j update(a a0) {
        return this.update(a0);
    }

    public l update(a a0) {
        A.checkNotNullParameter(a0, "block");
        a0.invoke();
        return this;
    }

    public final l update$app_prodRelease(CafeAsyncState cafeAsyncState0) {
        A.checkNotNullParameter(cafeAsyncState0, "state");
        return this.update(new b(12, this, cafeAsyncState0));
    }
}

