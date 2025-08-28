package gd;

import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileSelect.Item;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.view.OcafeProfileSelectDisabledLayout;

public final class c extends z1 {
    public static final int $stable;
    public static final b Companion;
    public final OcafeProfileSelectDisabledLayout b;

    static {
        c.Companion = new b(null);
        c.$stable = 8;
    }

    public c(OcafeProfileSelectDisabledLayout ocafeProfileSelectDisabledLayout0) {
        A.checkNotNullParameter(ocafeProfileSelectDisabledLayout0, "layout");
        super(ocafeProfileSelectDisabledLayout0);
        this.b = ocafeProfileSelectDisabledLayout0;
    }

    public final void bind(Item ocafeProfileSelect$Item0) {
        A.checkNotNullParameter(ocafeProfileSelect$Item0, "item");
        OcafeProfile ocafeProfile0 = ocafeProfileSelect$Item0.toOcafeProfile();
        this.b.bind(ocafeProfile0);
    }

    public final OcafeProfileSelectDisabledLayout getLayout() {
        return this.b;
    }
}

