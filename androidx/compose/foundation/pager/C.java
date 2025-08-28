package androidx.compose.foundation.pager;

import U7.a;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.saveable.ListSaverKt;
import androidx.compose.runtime.saveable.i;

public final class c extends PagerState {
    public static final b Companion;
    public D0 K;
    public static final i L;

    static {
        c.Companion = new b(null);
        c.L = ListSaverKt.listSaver(DefaultPagerState.Companion.Saver.1.INSTANCE, DefaultPagerState.Companion.Saver.2.INSTANCE);
    }

    public c(int v, float f, a a0) {
        super(v, f);
        this.K = S1.mutableStateOf$default(a0, null, 2, null);
    }

    public static final i access$getSaver$cp() {
        return c.L;
    }

    @Override  // androidx.compose.foundation.pager.PagerState
    public int getPageCount() {
        return ((Number)((a)this.K.getValue()).invoke()).intValue();
    }

    public final D0 getPageCountState() {
        return this.K;
    }

    public final void setPageCountState(D0 d00) {
        this.K = d00;
    }
}

