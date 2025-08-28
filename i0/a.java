package I0;

import android.view.autofill.AutofillId;

public final class a {
    public final AutofillId a;

    public a(AutofillId autofillId0) {
        super();
        this.a = autofillId0;
    }

    public AutofillId toAutofillId() {
        return this.a;
    }

    public static a toAutofillIdCompat(AutofillId autofillId0) {
        return new a(autofillId0);
    }
}

