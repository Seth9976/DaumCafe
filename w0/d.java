package W0;

import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;

public final class d extends InputConnectionWrapper {
    public final EditText a;
    public final c b;

    public d(EditText editText0, InputConnection inputConnection0, EditorInfo editorInfo0) {
        c c0 = new c();
        super(inputConnection0, false);
        this.a = editText0;
        this.b = c0;
        c0.updateEditorInfoAttrs(editorInfo0);
    }

    @Override  // android.view.inputmethod.InputConnectionWrapper
    public boolean deleteSurroundingText(int v, int v1) {
        Editable editable0 = this.a.getEditableText();
        return this.b.handleDeleteSurroundingText(this, editable0, v, v1, false) || super.deleteSurroundingText(v, v1);
    }

    @Override  // android.view.inputmethod.InputConnectionWrapper
    public boolean deleteSurroundingTextInCodePoints(int v, int v1) {
        Editable editable0 = this.a.getEditableText();
        return this.b.handleDeleteSurroundingText(this, editable0, v, v1, true) || super.deleteSurroundingTextInCodePoints(v, v1);
    }
}

