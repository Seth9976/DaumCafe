package kotlin.reflect;

import java.util.List;

public interface B extends f {
    String getName();

    List getUpperBounds();

    KVariance getVariance();

    boolean isReified();
}

