package net.daum.android.cafe.activity.cafe.articlelist.read;

import Bc.c;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.history.ReadUnreadCheckable;

public final class n {
    public static final int $stable = 8;
    public l a;
    public l b;

    public n() {
        super();
    }

    public final void applyLastIdState(View view0, ReadUnreadCheckable readUnreadCheckable0, Long long0) {
        A.checkNotNullParameter(readUnreadCheckable0, "item");
        if(view0 == null) {
            return;
        }
        view0.setSelected(false);
        l l0 = this.b;
        if(l0 != null) {
            l0.load(view0, readUnreadCheckable0, new c(15, view0, long0));
        }
    }

    public final void applyReadState(i i0, ReadUnreadCheckable readUnreadCheckable0) {
        A.checkNotNullParameter(readUnreadCheckable0, "item");
        if(i0 == null) {
            return;
        }
        l l0 = this.a;
        if(l0 != null) {
            l0.load(i0.getView(), readUnreadCheckable0, new m(i0));
        }
    }

    public final void lastId(U7.l l0) {
        A.checkNotNullParameter(l0, "request");
        this.b = new l(l0);
    }

    public final void readState(U7.l l0) {
        A.checkNotNullParameter(l0, "request");
        this.a = new l(l0);
    }
}

