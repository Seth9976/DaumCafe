package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import Tc.n;
import U7.l;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.otable.TableFavoriteStateInfo;

public final class f implements l {
    public final int b;
    public final TableFavoriteStateInfo c;

    public f(TableFavoriteStateInfo tableFavoriteStateInfo0, int v) {
        this.b = v;
        this.c = tableFavoriteStateInfo0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        TableFavoriteStateInfo tableFavoriteStateInfo0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((x)object0), "$this$setState");
            n n0 = ((x)object0).getPagingItems();
            return x.copy$default(((x)object0), null, ((n)n0.update(new r(n0, tableFavoriteStateInfo0, tableFavoriteStateInfo0))), 0, 5, null);
        }
        A.checkNotNullParameter(((w)object0), "$this$setState");
        n n1 = ((w)object0).getPagingItems();
        return w.copy$default(((w)object0), null, ((n)n1.update(new h(n1, tableFavoriteStateInfo0, tableFavoriteStateInfo0))), 0, 5, null);
    }
}

