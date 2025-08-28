package Tc;

import U7.a;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.presentation.screen.composable.foundation.lazy.PagingLoadType;

public final class n extends j {
    public static final int $stable;
    public static final m Companion;
    public final D0 b;

    static {
        n.Companion = new m(null);
    }

    public n() {
        this(null, null, 3, null);
    }

    public n(List list0, w w0) {
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(w0, "loadStates");
        super(list0);
        this.b = S1.mutableStateOf$default(w0, null, 2, null);
    }

    public n(List list0, w w0, int v, s s0) {
        if((v & 1) != 0) {
            list0 = h0.emptyList();
        }
        if((v & 2) != 0) {
            w0 = new w(false, null, null, 7, null);
        }
        this(list0, w0);
    }

    public final w getLoadStates() {
        return (w)this.b.getValue();
    }

    public final boolean isEmpty() {
        return this.getItems().isEmpty();
    }

    public final boolean isInitial() {
        return this.getLoadStates().isInitial();
    }

    public final boolean isLoading() {
        return this.getLoadStates().isLoading();
    }

    public final boolean isNotEmpty() {
        return !this.getItems().isEmpty();
    }

    public final void setLoadStates(w w0) {
        A.checkNotNullParameter(w0, "<set-?>");
        this.b.setValue(w0);
    }

    @Override
    public String toString() {
        return "CafeLazyPagingItems(items=" + this.getItems() + ", loadStates=" + this.getLoadStates() + ")";
    }

    @Override  // Tc.j
    public j update(a a0) {
        return this.update(a0);
    }

    public n update(a a0) {
        A.checkNotNullParameter(a0, "block");
        a0.invoke();
        return this;
    }

    public final n update$app_prodRelease(CafeAsyncState cafeAsyncState0, PagingLoadType pagingLoadType0) {
        A.checkNotNullParameter(cafeAsyncState0, "state");
        A.checkNotNullParameter(pagingLoadType0, "loadType");
        return this.update(new d(pagingLoadType0, 1, this, cafeAsyncState0));
    }
}

