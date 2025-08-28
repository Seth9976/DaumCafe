package net.daum.android.cafe.v5.presentation.screen.otable.details.modify;

import U7.l;
import android.os.Bundle;
import android.text.Editable;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.K;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.v5.presentation.model.OtableModify;

public final class b implements l {
    public final int b;
    public final OtableModifyFragment c;

    public b(OtableModifyFragment otableModifyFragment0, int v) {
        this.b = v;
        this.c = otableModifyFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        String s;
        OtableModifyFragment otableModifyFragment0 = this.c;
        if(this.b != 0) {
            if(((Editable)object0) == null) {
                s = "";
            }
            else {
                s = ((Editable)object0).toString();
                if(s == null) {
                    s = "";
                }
            }
            otableModifyFragment0.n().updateDescription(s);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((net.daum.android.cafe.v5.presentation.screen.otable.details.modify.l)object0), "factory");
        long v = otableModifyFragment0.requireTableId();
        Bundle bundle0 = otableModifyFragment0.requireArguments();
        A.checkNotNullExpressionValue(bundle0, "requireArguments(...)");
        return ((K)(((net.daum.android.cafe.v5.presentation.screen.otable.details.modify.l)object0))).create(v, ((OtableModify)y.requireParcelableCompat(bundle0, "TABLE_MODIFY", OtableModify.class)));
    }
}

