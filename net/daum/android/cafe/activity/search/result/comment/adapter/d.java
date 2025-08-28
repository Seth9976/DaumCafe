package net.daum.android.cafe.activity.search.result.comment.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.V0;

public final class d {
    public d(s s0) {
        super();
    }

    public final e create(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        View view0 = LayoutInflater.from(viewGroup0.getContext()).inflate(V0.item_cafe_name_loading, viewGroup0, false);
        A.checkNotNull(view0);
        return new e(view0);
    }
}

