package net.daum.android.cafe.v5.presentation.screen.otable.restricted;

import android.os.Bundle;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;
import net.daum.android.cafe.v5.presentation.model.TableRestrictedType;

public final class f {
    public f(s s0) {
        super();
    }

    public final Bundle bundle(TableRestrictedType tableRestrictedType0) {
        A.checkNotNullParameter(tableRestrictedType0, "restrictedType");
        return androidx.core.os.f.bundleOf(new Pair[]{t.to("TABLE_RESTRICTED_TYPE", tableRestrictedType0)});
    }
}

