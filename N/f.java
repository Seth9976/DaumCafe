package N;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;

public final class f {
    public static final int $stable;
    public static final f INSTANCE;

    static {
        f.INSTANCE = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final AutofillId getAutofillId(ViewStructure viewStructure0) {
        return viewStructure0.getAutofillId();
    }

    public final boolean isDate(AutofillValue autofillValue0) {
        return autofillValue0.isDate();
    }

    public final boolean isList(AutofillValue autofillValue0) {
        return autofillValue0.isList();
    }

    public final boolean isText(AutofillValue autofillValue0) {
        return autofillValue0.isText();
    }

    public final boolean isToggle(AutofillValue autofillValue0) {
        return autofillValue0.isToggle();
    }

    public final void setAutofillHints(ViewStructure viewStructure0, String[] arr_s) {
        viewStructure0.setAutofillHints(arr_s);
    }

    public final void setAutofillId(ViewStructure viewStructure0, AutofillId autofillId0, int v) {
        viewStructure0.setAutofillId(autofillId0, v);
    }

    public final void setAutofillType(ViewStructure viewStructure0, int v) {
        viewStructure0.setAutofillType(v);
    }

    public final CharSequence textValue(AutofillValue autofillValue0) {
        return autofillValue0.getTextValue();
    }
}

