package sd;

import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.m;
import androidx.compose.ui.text.input.Y;
import kotlin.jvm.internal.A;

public final class a {
    public static final int $stable;
    public final m a;
    public final FocusRequester b;
    public final D0 c;

    public a(String s, m m0, FocusRequester focusRequester0) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(m0, "focusManager");
        A.checkNotNullParameter(focusRequester0, "focusRequester");
        super();
        this.a = m0;
        this.b = focusRequester0;
        this.c = S1.mutableStateOf$default(new Y(s, 0L, null, 6, null), null, 2, null);
    }

    public final void clearFocus(String s) {
        A.checkNotNullParameter(s, "value");
        m.clearFocus$default(this.a, false, 1, null);
        this.setQuery(new Y(s, 0L, null, 6, null));
    }

    public final FocusRequester getFocusRequester() {
        return this.b;
    }

    public final Y getQuery() {
        return (Y)this.c.getValue();
    }

    public final void requestFocus() {
        this.setQuery(new Y("", 0L, null, 6, null));
        this.b.requestFocus();
    }

    public final void setQuery(Y y0) {
        A.checkNotNullParameter(y0, "<set-?>");
        this.c.setValue(y0);
    }
}

