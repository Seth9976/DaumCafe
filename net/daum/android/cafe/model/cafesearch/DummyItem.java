package net.daum.android.cafe.model.cafesearch;

import android.view.View;
import java.util.function.Supplier;

public class DummyItem implements Supplier {
    private final View view;

    public DummyItem(View view0) {
        super();
        this.view = view0;
    }

    public View get() {
        return this.view;
    }

    @Override
    public Object get() {
        return this.get();
    }
}

