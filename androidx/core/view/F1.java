package androidx.core.view;

import android.view.ViewStructure;

public final class f1 {
    public final ViewStructure a;

    public f1(ViewStructure viewStructure0) {
        super();
        this.a = viewStructure0;
    }

    public void setClassName(String s) {
        e1.a(this.a, s);
    }

    public void setContentDescription(CharSequence charSequence0) {
        e1.b(this.a, charSequence0);
    }

    public void setDimens(int v, int v1, int v2, int v3, int v4, int v5) {
        e1.c(this.a, v, v1, v2, v3, v4, v5);
    }

    public void setText(CharSequence charSequence0) {
        e1.d(this.a, charSequence0);
    }

    public ViewStructure toViewStructure() {
        return this.a;
    }

    public static f1 toViewStructureCompat(ViewStructure viewStructure0) {
        return new f1(viewStructure0);
    }
}

