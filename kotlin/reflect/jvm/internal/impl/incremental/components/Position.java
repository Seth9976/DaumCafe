package kotlin.reflect.jvm.internal.impl.incremental.components;

import g8.e;
import java.io.Serializable;

public final class Position implements Serializable {
    public static final e Companion;
    private static final Position NO_POSITION;
    private final int column;
    private final int line;

    static {
        Position.Companion = new e(null);
        Position.NO_POSITION = new Position(-1, -1);
    }

    public Position(int v, int v1) {
        super();
        this.line = v;
        this.column = v1;
    }

    public static final Position access$getNO_POSITION$cp() {
        return Position.NO_POSITION;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Position)) {
            return false;
        }
        return this.line == ((Position)object0).line ? this.column == ((Position)object0).column : false;
    }

    @Override
    public int hashCode() {
        return this.column + this.line * 0x1F;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("Position(line=");
        stringBuilder0.append(this.line);
        stringBuilder0.append(", column=");
        return B.e.r(stringBuilder0, this.column, ')');
    }
}

