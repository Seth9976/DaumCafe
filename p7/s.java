package p7;

import android.content.ContextWrapper;
import android.view.LayoutInflater;
import androidx.fragment.app.J;

public final class s extends ContextWrapper {
    public J a;
    public LayoutInflater b;
    public LayoutInflater c;

    @Override  // android.content.ContextWrapper
    public Object getSystemService(String s) {
        if(!"layout_inflater".equals(s)) {
            return this.getBaseContext().getSystemService(s);
        }
        if(this.c == null) {
            if(this.b == null) {
                this.b = (LayoutInflater)this.getBaseContext().getSystemService("layout_inflater");
            }
            this.c = this.b.cloneInContext(this);
        }
        return this.c;
    }
}

