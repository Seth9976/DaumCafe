package kotlin.reflect;

import java.util.List;

public interface q extends b {
    @Override  // kotlin.reflect.b
    List getAnnotations();

    int getIndex();

    KParameter.Kind getKind();

    String getName();

    A getType();

    boolean isOptional();

    boolean isVararg();
}

