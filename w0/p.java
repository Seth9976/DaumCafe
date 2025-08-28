package w0;

import android.content.res.Resources.Theme;
import android.content.res.Resources;
import androidx.core.util.f;

public final class p {
    public final Resources a;
    public final Resources.Theme b;

    public p(Resources resources0, Resources.Theme resources$Theme0) {
        super();
        this.a = resources0;
        this.b = resources$Theme0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return p.class == class0 && (this.a.equals(((p)object0).a) && f.equals(this.b, ((p)object0).b));
        }
        return false;
    }

    @Override
    public int hashCode() {
        return f.hash(new Object[]{this.a, this.b});
    }
}

