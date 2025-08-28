package net.daum.android.cafe.activity.select.fragment.adapter.type;

import kotlin.jvm.internal.s;

public abstract class g {
    public static final int $stable;
    public final CafeAndTableSelectAdapter.ItemType a;

    public g(CafeAndTableSelectAdapter.ItemType cafeAndTableSelectAdapter$ItemType0, s s0) {
        super();
        this.a = cafeAndTableSelectAdapter$ItemType0;
    }

    public final int typeIdx() {
        return this.a.ordinal();
    }
}

