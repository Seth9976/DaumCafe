package net.daum.android.cafe.activity.image;

import Ib.B1;
import U7.l;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class v {
    public v(s s0) {
        super();
    }

    public final w create(ViewGroup viewGroup0, l l0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(l0, "onClick");
        B1 b10 = B1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(b10, "inflate(...)");
        return new w(b10, l0);
    }
}

