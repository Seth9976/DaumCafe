package aa;

import Ib.O;
import U7.l;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.j;

public final class h implements l {
    public final int b;
    public final O c;

    public h(O o0, int v) {
        this.b = v;
        this.c = o0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        if(this.b != 0) {
            A.checkNotNullParameter(((View)object0), "it");
            A.checkNotNullExpressionValue(this.c.createCafeForm.cbPrivateDutyAccept, "cbPrivateDutyAccept");
            return j.getCheckedString(this.c.createCafeForm.cbPrivateDutyAccept) + ", " + this.c.createCafeForm.tvAgreeToObligation.getText();
        }
        A.checkNotNullParameter(((View)object0), "it");
        A.checkNotNullExpressionValue(this.c.createCafeForm.cbTermsAccept, "cbTermsAccept");
        return j.getCheckedString(this.c.createCafeForm.cbTermsAccept) + ", " + this.c.createCafeForm.tvAgreeToCafeTerms.getText();
    }
}

