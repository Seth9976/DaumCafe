package aa;

import Ib.O;
import android.text.Editable;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.z;
import wd.i;

public final class t extends i {
    public final O b;
    public final w c;

    public t(O o0, w w0) {
        this.b = o0;
        this.c = w0;
        super();
    }

    @Override  // wd.i
    public void afterTextChanged(Editable editable0) {
        A.checkNotNullParameter(editable0, "s");
        z.limitByteLength(this.b.createCafeForm.etName, this.b.createCafeForm.tvNameCharCounter, 60);
        String s = w.access$getContext(this.c).getString(Z0.acc_input_text_description);
        CharSequence charSequence0 = this.b.createCafeForm.tvNameCharCounter.getText();
        CharSequence charSequence1 = this.b.createCafeForm.tvNameMax.getText();
        this.b.createCafeForm.llNameCounter.setContentDescription(s + charSequence0 + charSequence1);
    }
}

