package ia;

import android.text.SpannableStringBuilder;
import android.text.method.PasswordTransformationMethod;
import android.text.style.ImageSpan;
import android.view.View;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;

public final class f extends PasswordTransformationMethod {
    public final g b;

    public f(g g0) {
        this.b = g0;
        super();
    }

    @Override  // android.text.method.PasswordTransformationMethod
    public CharSequence getTransformation(CharSequence charSequence0, View view0) {
        A.checkNotNullParameter(charSequence0, "source");
        A.checkNotNullParameter(view0, "view");
        CharSequence charSequence1 = new SpannableStringBuilder();
        if(charSequence0.length() > 0) {
            ((SpannableStringBuilder)charSequence1).append("i");
            ((SpannableStringBuilder)charSequence1).setSpan(new ImageSpan(this.b.a, S0.ico_24_point_circle, 0), 0, 1, 33);
        }
        return charSequence1;
    }
}

