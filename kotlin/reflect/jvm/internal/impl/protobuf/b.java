package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.NoSuchElementException;

public final class B implements e {
    public int b;
    public final int c;
    public final C d;

    public B(C c0) {
        super();
        this.d = c0;
        this.b = 0;
        this.c = c0.size();
    }

    @Override
    public boolean hasNext() {
        return this.b < this.c;
    }

    public Byte next() {
        return this.nextByte();
    }

    @Override
    public Object next() {
        return this.next();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.e
    public byte nextByte() {
        try {
            int v = this.b;
            this.b = v + 1;
            return this.d.b[v];
        }
        catch(ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException0) {
            throw new NoSuchElementException(arrayIndexOutOfBoundsException0.getMessage());
        }
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}

