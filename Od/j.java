package od;

import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.tiara.Layer;

public final class j implements l {
    public static final int $stable;
    public final Layer a;

    public j(Layer layer0) {
        A.checkNotNullParameter(layer0, "layer");
        super();
        this.a = layer0;
    }

    public final Layer component1() {
        return this.a;
    }

    public final j copy(Layer layer0) {
        A.checkNotNullParameter(layer0, "layer");
        return new j(layer0);
    }

    public static j copy$default(j j0, Layer layer0, int v, Object object0) {
        if((v & 1) != 0) {
            layer0 = j0.a;
        }
        return j0.copy(layer0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof j ? this.a == ((j)object0).a : false;
    }

    public final Layer getLayer() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Share(layer=" + this.a + ")";
    }
}

