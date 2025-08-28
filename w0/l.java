package W0;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;

public final class l {
    public final j a;

    public l(TextView textView0) {
        this(textView0, true);
    }

    public l(TextView textView0, boolean z) {
        super();
        androidx.core.util.l.checkNotNull(textView0, "textView cannot be null");
        if(!z) {
            this.a = new k(textView0);
            return;
        }
        this.a = new i(textView0);
    }

    public InputFilter[] getFilters(InputFilter[] arr_inputFilter) {
        return this.a.a(arr_inputFilter);
    }

    public boolean isEnabled() {
        return this.a.isEnabled();
    }

    public void setAllCaps(boolean z) {
        this.a.b(z);
    }

    public void setEnabled(boolean z) {
        this.a.c(z);
    }

    public void updateTransformationMethod() {
        this.a.d();
    }

    public TransformationMethod wrapTransformationMethod(TransformationMethod transformationMethod0) {
        return this.a.e(transformationMethod0);
    }
}

