package kotlin.jvm.internal;

import java.io.Serializable;

public final class Ref.DoubleRef implements Serializable {
    public double element;

    public Ref.DoubleRef() {
        super();
    }

    @Override
    public String toString() {
        return String.valueOf(this.element);
    }
}

