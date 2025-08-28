package androidx.recyclerview.widget;

public final class g extends H {
    public final i a;

    public g(i i0) {
        this.a = i0;
        super();
    }

    @Override  // androidx.recyclerview.widget.H
    public boolean areContentsTheSame(int v, int v1) {
        i i0 = this.a;
        Object object0 = i0.b.get(v);
        Object object1 = i0.c.get(v1);
        if(object0 != null && object1 != null) {
            return i0.f.b.getDiffCallback().areContentsTheSame(object0, object1);
        }
        if(object0 != null || object1 != null) {
            throw new AssertionError();
        }
        return true;
    }

    @Override  // androidx.recyclerview.widget.H
    public boolean areItemsTheSame(int v, int v1) {
        Object object0 = this.a.b.get(v);
        Object object1 = this.a.c.get(v1);
        return object0 == null || object1 == null ? object0 == null && object1 == null : this.a.f.b.getDiffCallback().areItemsTheSame(object0, object1);
    }

    @Override  // androidx.recyclerview.widget.H
    public Object getChangePayload(int v, int v1) {
        i i0 = this.a;
        Object object0 = i0.b.get(v);
        Object object1 = i0.c.get(v1);
        if(object0 == null || object1 == null) {
            throw new AssertionError();
        }
        return i0.f.b.getDiffCallback().getChangePayload(object0, object1);
    }

    @Override  // androidx.recyclerview.widget.H
    public int getNewListSize() {
        return this.a.c.size();
    }

    @Override  // androidx.recyclerview.widget.H
    public int getOldListSize() {
        return this.a.b.size();
    }
}

