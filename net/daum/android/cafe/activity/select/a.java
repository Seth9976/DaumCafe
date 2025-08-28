package net.daum.android.cafe.activity.select;

import android.os.Bundle;
import android.view.View;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;

public abstract class a extends net.daum.android.cafe.activity.a {
    public static final int $stable;
    public static final Wa.a Companion;
    public View r;
    public static final int s;

    static {
        a.Companion = new Wa.a(null);
        a.$stable = 8;
        a.s = T0.activity_searchable_select_layout_for_fragments;
    }

    public a() {
        super();
    }

    public static final int access$getRESOURCE_ID_CONTAINER$cp() {
        return a.s;
    }

    public final View getView() {
        return this.r;
    }

    public abstract void initArgs();

    public abstract void initFragment();

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(V0.activity_searchable_select);
        this.r = this.findViewById(a.s);
        this.initArgs();
        this.initFragment();
    }
}

