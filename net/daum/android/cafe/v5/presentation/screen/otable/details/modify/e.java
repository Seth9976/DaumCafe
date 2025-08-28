package net.daum.android.cafe.v5.presentation.screen.otable.details.modify;

import android.os.Bundle;
import androidx.core.os.f;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.t;
import net.daum.android.cafe.v5.presentation.model.Otable;
import net.daum.android.cafe.v5.presentation.model.OtableModify;

public final class e {
    public e(s s0) {
        super();
    }

    public final Bundle bundle() {
        return f.bundleOf(new Pair[]{t.to("TABLE_MODIFY", new OtableModify("", "", ""))});
    }

    public final Bundle bundle(Otable otable0) {
        A.checkNotNullParameter(otable0, "table");
        return f.bundleOf(new Pair[]{t.to("TABLE_MODIFY", new OtableModify(otable0.getName(), otable0.getDescription(), otable0.getImage().originOrEmpty()))});
    }
}

