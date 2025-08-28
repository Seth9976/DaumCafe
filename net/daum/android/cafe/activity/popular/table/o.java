package net.daum.android.cafe.activity.popular.table;

import U7.l;
import kotlin.L;
import net.daum.android.cafe.model.popular.PopularCard;

public final class o implements l {
    public final l b;
    public final PopularCard c;

    public o(l l0, PopularCard popularCard0) {
        super();
        this.b = l0;
        this.c = popularCard0;
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        ((Integer)object0).intValue();
        this.b.invoke(this.c.getContent());
        return L.INSTANCE;
    }
}

