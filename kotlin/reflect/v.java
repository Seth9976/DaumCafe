package kotlin.reflect;

import U7.l;
import java.util.List;
import java.util.Map;

public interface v extends l, s {
    @Override  // kotlin.reflect.s
    Object call(Object[] arg1);

    @Override  // kotlin.reflect.s
    Object callBy(Map arg1);

    @Override  // kotlin.reflect.s
    List getAnnotations();

    @Override  // kotlin.reflect.s
    String getName();

    @Override  // kotlin.reflect.s
    List getParameters();

    @Override  // kotlin.reflect.s
    z getProperty();

    @Override  // kotlin.reflect.s
    A getReturnType();

    @Override  // kotlin.reflect.s
    List getTypeParameters();

    @Override  // kotlin.reflect.s
    KVisibility getVisibility();

    @Override  // U7.l
    Object invoke(Object arg1);

    @Override  // kotlin.reflect.s
    boolean isAbstract();

    @Override  // kotlin.reflect.s
    boolean isExternal();

    @Override  // kotlin.reflect.s
    boolean isFinal();

    @Override  // kotlin.reflect.s
    boolean isInfix();

    @Override  // kotlin.reflect.s
    boolean isInline();

    @Override  // kotlin.reflect.s
    boolean isOpen();

    @Override  // kotlin.reflect.s
    boolean isOperator();

    @Override  // kotlin.reflect.s
    boolean isSuspend();
}

