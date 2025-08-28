package W0;

import V0.p;
import android.widget.EditText;
import java.lang.ref.WeakReference;

public final class m extends p {
    public final WeakReference a;

    public m(EditText editText0) {
        super();
        this.a = new WeakReference(editText0);
    }

    @Override  // V0.p
    public void onInitialized() {
        super.onInitialized();
        n.a(((EditText)this.a.get()), 1);
    }
}

