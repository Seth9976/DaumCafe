package androidx.recyclerview.widget;

import java.util.List;

public abstract class y0 extends Q0 {
    public final l b;

    public y0(K k0) {
        super();
        x0 x00 = new x0(this);
        l l0 = new l(new d(this), new e(k0).build());
        this.b = l0;
        l0.addListListener(x00);
    }

    public y0(f f0) {
        super();
        x0 x00 = new x0(this);
        l l0 = new l(new d(this), f0);
        this.b = l0;
        l0.addListListener(x00);
    }

    public final Object a(int v) {
        return this.b.getCurrentList().get(v);
    }

    public List getCurrentList() {
        return this.b.getCurrentList();
    }

    @Override  // androidx.recyclerview.widget.Q0
    public int getItemCount() {
        return this.b.getCurrentList().size();
    }

    public void onCurrentListChanged(List list0, List list1) {
    }

    public void submitList(List list0) {
        this.b.submitList(list0);
    }

    public void submitList(List list0, Runnable runnable0) {
        this.b.submitList(list0, runnable0);
    }
}

