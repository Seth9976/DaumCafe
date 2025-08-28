package kotlin.reflect;

import java.util.List;
import java.util.Map;

public interface z extends c {
    @Override  // kotlin.reflect.c
    Object call(Object[] arg1);

    @Override  // kotlin.reflect.c
    Object callBy(Map arg1);

    @Override  // kotlin.reflect.c
    List getAnnotations();

    s getGetter();

    @Override  // kotlin.reflect.c
    String getName();

    @Override  // kotlin.reflect.c
    List getParameters();

    @Override  // kotlin.reflect.c
    A getReturnType();

    @Override  // kotlin.reflect.c
    List getTypeParameters();

    @Override  // kotlin.reflect.c
    KVisibility getVisibility();

    @Override  // kotlin.reflect.c
    boolean isAbstract();

    boolean isConst();

    @Override  // kotlin.reflect.c
    boolean isFinal();

    boolean isLateinit();

    @Override  // kotlin.reflect.c
    boolean isOpen();

    @Override  // kotlin.reflect.c
    boolean isSuspend();
}

