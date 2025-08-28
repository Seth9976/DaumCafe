package W0;

import D0.c;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import androidx.core.util.l;

public final class a {
    public final c a;
    public int b;
    public int c;

    public a(EditText editText0) {
        this(editText0, true);
    }

    public a(EditText editText0, boolean z) {
        super();
        this.b = 0x7FFFFFFF;
        this.c = 0;
        l.checkNotNull(editText0, "editText cannot be null");
        c c0 = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        c0.a = editText0;
        n n0 = new n(editText0, z);
        c0.b = n0;
        editText0.addTextChangedListener(n0);
        editText0.setEditableFactory(b.getInstance());
        this.a = c0;
    }

    public int getEmojiReplaceStrategy() {
        return this.c;
    }

    public KeyListener getKeyListener(KeyListener keyListener0) {
        this.a.getClass();
        if(!(keyListener0 instanceof h)) {
            if(keyListener0 == null) {
                return null;
            }
            if(!(keyListener0 instanceof NumberKeyListener)) {
                return new h(keyListener0);
            }
        }
        return keyListener0;
    }

    public int getMaxEmojiCount() {
        return this.b;
    }

    public boolean isEnabled() {
        return ((n)this.a.b).isEnabled();
    }

    public InputConnection onCreateInputConnection(InputConnection inputConnection0, EditorInfo editorInfo0) {
        if(inputConnection0 == null) {
            return null;
        }
        c c0 = this.a;
        c0.getClass();
        return !(inputConnection0 instanceof d) ? new d(((EditText)c0.a), inputConnection0, editorInfo0) : inputConnection0;
    }

    public void setEmojiReplaceStrategy(int v) {
        this.c = v;
        ((n)this.a.b).f = v;
    }

    public void setEnabled(boolean z) {
        ((n)this.a.b).setEnabled(z);
    }

    public void setMaxEmojiCount(int v) {
        l.checkArgumentNonnegative(v, "maxEmojiCount should be greater than 0");
        this.b = v;
        ((n)this.a.b).e = v;
    }
}

