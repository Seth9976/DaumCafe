package androidx.recyclerview.widget;

import java.util.List;

public final class x0 implements j {
    public final y0 a;

    public x0(y0 y00) {
        super();
        this.a = y00;
    }

    @Override  // androidx.recyclerview.widget.j
    public void onCurrentListChanged(List list0, List list1) {
        this.a.onCurrentListChanged(list0, list1);
    }
}

