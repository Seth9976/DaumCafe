package androidx.glance.appwidget.protobuf;

public abstract class o implements r {
    public final Byte next() {
        return this.nextByte();
    }

    @Override
    public Object next() {
        return this.next();
    }

    @Override  // androidx.glance.appwidget.protobuf.r
    public abstract byte nextByte();

    @Override
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}

