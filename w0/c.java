package W0;

import V0.u;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

public final class c {
    public c() {
        super();
    }

    public boolean handleDeleteSurroundingText(InputConnection inputConnection0, Editable editable0, int v, int v1, boolean z) {
        return u.handleDeleteSurroundingText(inputConnection0, editable0, v, v1, z);
    }

    public void updateEditorInfoAttrs(EditorInfo editorInfo0) {
        if(u.isConfigured()) {
            u.get().updateEditorInfo(editorInfo0);
        }
    }
}

