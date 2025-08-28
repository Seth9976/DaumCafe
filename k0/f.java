package K0;

import Bd.g;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import androidx.core.util.l;

public final class f {
    public static final int INPUT_CONTENT_GRANT_READ_URI_PERMISSION = 1;

    @Deprecated
    public f() {
        super();
    }

    public static boolean commitContent(InputConnection inputConnection0, EditorInfo editorInfo0, i i0, int v, Bundle bundle0) {
        return d.a(inputConnection0, ((InputContentInfo)i0.unwrap()), v, bundle0);
    }

    public static InputConnection createWrapper(View view0, InputConnection inputConnection0, EditorInfo editorInfo0) {
        l.checkNotNull(view0);
        return f.createWrapper(inputConnection0, editorInfo0, new g(view0, 4));
    }

    @Deprecated
    public static InputConnection createWrapper(InputConnection inputConnection0, EditorInfo editorInfo0, e e0) {
        androidx.core.util.f.requireNonNull(inputConnection0, "inputConnection must be non-null");
        androidx.core.util.f.requireNonNull(editorInfo0, "editorInfo must be non-null");
        androidx.core.util.f.requireNonNull(e0, "onCommitContentListener must be non-null");
        return new c(inputConnection0, e0);
    }
}

