package net.daum.android.cafe.v5.presentation.screen.drawer.composable;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.text.input.Y;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.v5.presentation.model.MessageResData;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Normal;
import net.daum.android.cafe.v5.presentation.model.OcafeError;

public final class a {
    public static final int $stable;
    public final m a;
    public final FocusRequester b;
    public final D0 c;
    public final D0 d;
    public final D0 e;
    public final D0 f;

    public a(m m0, FocusRequester focusRequester0) {
        A.checkNotNullParameter(m0, "focusManager");
        A.checkNotNullParameter(focusRequester0, "focusRequester");
        super();
        this.a = m0;
        this.b = focusRequester0;
        this.c = S1.mutableStateOf$default(new Y(null, 0L, null, 7, null), null, 2, null);
        this.d = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.e = S1.mutableStateOf$default(h0.emptyList(), null, 2, null);
        this.f = S1.mutableStateOf$default(null, null, 2, null);
    }

    public a(m m0, FocusRequester focusRequester0, int v, s s0) {
        if((v & 2) != 0) {
            focusRequester0 = new FocusRequester();
        }
        this(m0, focusRequester0);
    }

    public final void clearFocus() {
        m.clearFocus$default(this.a, false, 1, null);
        this.setQuery(new Y(null, 0L, null, 7, null));
    }

    public final void clearQuery() {
        this.setQuery(new Y(null, 0L, null, 7, null));
    }

    public final OcafeError getFilteredError() {
        return (OcafeError)this.f.getValue();
    }

    public final List getFilteredSideMenuList() {
        return (List)this.e.getValue();
    }

    public final FocusRequester getFocusRequester() {
        return this.b;
    }

    public final Y getQuery() {
        return (Y)this.c.getValue();
    }

    public final boolean isFilterMode() {
        return ((Boolean)this.d.getValue()).booleanValue();
    }

    public final boolean isNotEmptyQuery() {
        return this.getQuery().getText().length() > 0;
    }

    public final void setFilteredError(OcafeError ocafeError0) {
        this.f.setValue(ocafeError0);
    }

    public final void setFilteredList(List list0) {
        A.checkNotNullParameter(list0, "list");
        if(list0.isEmpty()) {
            this.setFilteredSideMenuList(h0.emptyList());
            Normal ocafeError$Normal0 = new Normal();
            ocafeError$Normal0.setMessage(new MessageResData((this.getQuery().getText().length() == 0 ? Z0.OcafeDrawerScreen_find_table_for_start : Z0.OcafeDrawerScreen_find_table_for_empty_matched_list), new Object[0]));
            this.setFilteredError(ocafeError$Normal0);
            return;
        }
        this.setFilteredSideMenuList(list0);
        this.setFilteredError(null);
    }

    public final void setFilteredSideMenuList(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.e.setValue(list0);
    }

    public final void setFocus(boolean z) {
        this.d.setValue(Boolean.valueOf(z));
        if(!z) {
            this.setQuery(new Y(null, 0L, null, 7, null));
            this.setFilteredSideMenuList(h0.emptyList());
        }
    }

    public final void setQuery(Y y0) {
        A.checkNotNullParameter(y0, "<set-?>");
        this.c.setValue(y0);
    }
}

