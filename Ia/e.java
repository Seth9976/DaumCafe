package ia;

import android.text.Editable;
import android.text.TextWatcher;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.util.z;

public final class e implements TextWatcher {
    public final LockScreenActivity b;

    public e(LockScreenActivity lockScreenActivity0) {
        super();
        this.b = lockScreenActivity0;
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        A.checkNotNullParameter(editable0, "s");
        if(z.isNotEmpty(editable0.toString())) {
            a a0 = LockScreenActivity.access$getViewAction$p(this.b);
            String s = a0 == null ? null : a0.getInputPw();
            LockScreenActivity.access$onPwTextChange(this.b, s);
        }
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        A.checkNotNullParameter(charSequence0, "s");
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        A.checkNotNullParameter(charSequence0, "s");
    }
}

