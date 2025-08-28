package ba;

import android.text.InputFilter;
import android.text.Spanned;
import java.util.regex.Pattern;
import kotlin.jvm.internal.A;

public class f implements InputFilter {
    public static final int $stable = 8;
    public final e a;
    public final Pattern b;

    public f(String s, e e0) {
        A.checkNotNullParameter(s, "pattern");
        A.checkNotNullParameter(e0, "inputValidationListener");
        super();
        this.a = e0;
        Pattern pattern0 = Pattern.compile(s);
        A.checkNotNullExpressionValue(pattern0, "compile(...)");
        this.b = pattern0;
    }

    @Override  // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence0, int v, int v1, Spanned spanned0, int v2, int v3) {
        A.checkNotNullParameter(charSequence0, "source");
        A.checkNotNullParameter(spanned0, "dest");
        boolean z = this.b.matcher(charSequence0).matches();
        e e0 = this.a;
        if(!z && !A.areEqual(charSequence0.toString(), "")) {
            e0.onInvalid();
            return "";
        }
        e0.onValid();
        return null;
    }
}

