package g9;

import android.view.View;
import java.util.function.Supplier;

public final class n implements Supplier {
    public View a;

    public View get() {
        return this.a;
    }

    @Override
    public Object get() {
        return this.get();
    }
}

