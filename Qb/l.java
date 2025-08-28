package Qb;

import android.graphics.drawable.Drawable;
import java.util.function.Consumer;
import kotlinx.coroutines.s;

public final class l implements Consumer {
    public final s b;

    public l(s s0) {
        super();
        this.b = s0;
    }

    public final void accept(Drawable drawable0) {
        this.b.resumeWith(null);
    }

    @Override
    public void accept(Object object0) {
        this.accept(((Drawable)object0));
    }
}

