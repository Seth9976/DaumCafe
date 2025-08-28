package net.daum.android.cafe.activity.write.article.draftlist;

import D9.q;
import U7.a;
import ac.d;
import androidx.lifecycle.D0;
import androidx.lifecycle.S;
import androidx.lifecycle.X;
import androidx.lifecycle.r0;
import java.util.Set;
import kotlin.jvm.internal.A;

public final class m extends D0 {
    public static final int $stable = 8;
    public final i e;
    public final X f;
    public final X g;
    public final X h;
    public final X i;
    public final X j;
    public final d k;

    public m(r0 r00) {
        A.checkNotNullParameter(r00, "handle");
        super();
        Object object0 = r00.get("GRPID");
        A.checkNotNull(object0);
        this.e = new i(((String)object0));
        X x0 = new X();
        this.f = x0;
        this.g = x0;
        X x1 = new X();
        this.h = x1;
        this.i = x1;
        this.j = new X(Mode.List);
        this.k = new d();
        this.loadList();
    }

    public final S getDrafts() {
        return this.g;
    }

    public final d getErrorEvent() {
        return this.k;
    }

    public final S getLoadedContent() {
        return this.i;
    }

    public final X getMode() {
        return this.j;
    }

    public final void loadList() {
        l l0 = new l(this, 0);
        l l1 = new l(this, 1);
        this.e.loadDraftList(l0, l1);
    }

    public final void requestContent(long v, String s) {
        A.checkNotNullParameter(s, "title");
        k k0 = new k(this, v, s);
        Bd.d d0 = new Bd.d(8);
        this.e.loadDraft(v, k0, d0);
    }

    public final void requestRemove(Set set0, a a0) {
        A.checkNotNullParameter(set0, "selectedIds");
        A.checkNotNullParameter(a0, "onDeleted");
        q q0 = new q(23, a0, this);
        Bd.d d0 = new Bd.d(7);
        this.e.delete(set0, q0, d0);
    }

    public final void setMode(Mode mode0) {
        A.checkNotNullParameter(mode0, "mode");
        this.j.setValue(mode0);
    }
}

