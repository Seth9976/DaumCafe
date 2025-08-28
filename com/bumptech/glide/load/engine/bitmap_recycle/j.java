package com.bumptech.glide.load.engine.bitmap_recycle;

public final class j implements q {
    public final k a;
    public int b;
    public Class c;

    public j(k k0) {
        super();
        this.a = k0;
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof j && this.b == ((j)object0).b && this.c == ((j)object0).c;
    }

    @Override
    public int hashCode() {
        int v = this.b * 0x1F;
        return this.c == null ? v : v + this.c.hashCode();
    }

    @Override  // com.bumptech.glide.load.engine.bitmap_recycle.q
    public void offer() {
        this.a.offer(this);
    }

    @Override
    public String toString() {
        return "Key{size=" + this.b + "array=" + this.c + '}';
    }
}

