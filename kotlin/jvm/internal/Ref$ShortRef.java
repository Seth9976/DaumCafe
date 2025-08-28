package kotlin.jvm.internal;

import java.io.Serializable;

public final class Ref.ShortRef implements Serializable {
    public short element;

    public Ref.ShortRef() {
        super();
    }

    @Override
    public String toString() {
        return String.valueOf(this.element);
    }
}

