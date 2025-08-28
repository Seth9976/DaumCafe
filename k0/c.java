package K0;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

public final class c extends InputConnectionWrapper {
    public final e a;

    public c(InputConnection inputConnection0, e e0) {
        this.a = e0;
        super(inputConnection0, false);
    }

    @Override  // android.view.inputmethod.InputConnectionWrapper
    public boolean commitContent(InputContentInfo inputContentInfo0, int v, Bundle bundle0) {
        i i0 = i.wrap(inputContentInfo0);
        return this.a.onCommitContent(i0, v, bundle0) ? true : super.commitContent(inputContentInfo0, v, bundle0);
    }
}

