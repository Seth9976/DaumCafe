package net.daum.android.cafe.activity.select.fragment.adapter.type;

public final class e extends g {
    public static final int $stable;
    public final int b;
    public final int c;

    public e(int v, int v1) {
        super(CafeAndTableSelectAdapter.ItemType.Label, null);
        this.b = v;
        this.c = v1;
    }

    public final int getCount() {
        return this.c;
    }

    public final int getResTitle() {
        return this.b;
    }
}

