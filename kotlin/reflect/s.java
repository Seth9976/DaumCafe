package kotlin.reflect;

import java.util.List;
import java.util.Map;

public interface s extends h, r {
    @Override  // kotlin.reflect.h
    Object call(Object[] arg1);

    @Override  // kotlin.reflect.h
    Object callBy(Map arg1);

    @Override  // kotlin.reflect.h
    List getAnnotations();

    @Override  // kotlin.reflect.h
    String getName();

    @Override  // kotlin.reflect.h
    List getParameters();

    @Override  // kotlin.reflect.r
    z getProperty();

    @Override  // kotlin.reflect.h
    A getReturnType();

    @Override  // kotlin.reflect.h
    List getTypeParameters();

    @Override  // kotlin.reflect.h
    KVisibility getVisibility();

    @Override  // kotlin.reflect.h
    boolean isAbstract();

    @Override  // kotlin.reflect.h
    boolean isExternal();

    @Override  // kotlin.reflect.h
    boolean isFinal();

    @Override  // kotlin.reflect.h
    boolean isInfix();

    @Override  // kotlin.reflect.h
    boolean isInline();

    @Override  // kotlin.reflect.h
    boolean isOpen();

    @Override  // kotlin.reflect.h
    boolean isOperator();

    @Override  // kotlin.reflect.h
    boolean isSuspend();
}

