package T;

import U7.l;
import android.view.KeyEvent;
import androidx.compose.ui.v;

public final class i extends v implements h {
    public l o;
    public l p;

    public i(l l0, l l1) {
        super();
        this.o = l0;
        this.p = l1;
    }

    public final l getOnEvent() {
        return this.o;
    }

    public final l getOnPreEvent() {
        return this.p;
    }

    @Override  // T.h
    public boolean onKeyEvent-ZmokQxo(KeyEvent keyEvent0) {
        return this.o == null ? false : ((Boolean)this.o.invoke(d.box-impl(keyEvent0))).booleanValue();
    }

    @Override  // T.h
    public boolean onPreKeyEvent-ZmokQxo(KeyEvent keyEvent0) {
        return this.p == null ? false : ((Boolean)this.p.invoke(d.box-impl(keyEvent0))).booleanValue();
    }

    public final void setOnEvent(l l0) {
        this.o = l0;
    }

    public final void setOnPreEvent(l l0) {
        this.p = l0;
    }
}

