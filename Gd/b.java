package gd;

import android.content.Context;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.view.OcafeProfileSelectDisabledLayout;

public final class b {
    public b(s s0) {
        super();
    }

    public final c create(ViewGroup viewGroup0) {
        A.checkNotNullParameter(viewGroup0, "parent");
        Context context0 = viewGroup0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        OcafeProfileSelectDisabledLayout ocafeProfileSelectDisabledLayout0 = new OcafeProfileSelectDisabledLayout(context0, null, 0, 0, 14, null);
        ocafeProfileSelectDisabledLayout0.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new c(ocafeProfileSelectDisabledLayout0);
    }
}

