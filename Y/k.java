package Y;

import android.os.Bundle;
import android.view.ViewStructure;

public final class k {
    public final ViewStructure a;

    public k(ViewStructure viewStructure0) {
        super();
        this.a = viewStructure0;
    }

    public Bundle getExtras() {
        return j.a(this.a);
    }

    public void setClassName(String s) {
        j.b(this.a, s);
    }

    public void setContentDescription(CharSequence charSequence0) {
        j.c(this.a, charSequence0);
    }

    public void setDimens(int v, int v1, int v2, int v3, int v4, int v5) {
        j.d(this.a, v, v1, v2, v3, v4, v5);
    }

    public void setId(int v, String s, String s1, String s2) {
        this.a.setId(v, s, s1, s2);
    }

    public void setText(CharSequence charSequence0) {
        j.e(this.a, charSequence0);
    }

    public void setTextStyle(float f, int v, int v1, int v2) {
        j.f(this.a, f, v, v1, v2);
    }

    public ViewStructure toViewStructure() {
        return this.a;
    }

    public static k toViewStructureCompat(ViewStructure viewStructure0) {
        return new k(viewStructure0);
    }
}

