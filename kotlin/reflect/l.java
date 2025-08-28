package kotlin.reflect;

import U7.p;
import java.util.List;
import java.util.Map;

public interface l extends p, i {
    @Override  // kotlin.reflect.i
    Object call(Object[] arg1);

    @Override  // kotlin.reflect.i
    Object callBy(Map arg1);

    @Override  // kotlin.reflect.i
    List getAnnotations();

    @Override  // kotlin.reflect.i
    String getName();

    @Override  // kotlin.reflect.i
    List getParameters();

    @Override  // kotlin.reflect.i
    z getProperty();

    @Override  // kotlin.reflect.i
    A getReturnType();

    @Override  // kotlin.reflect.i
    List getTypeParameters();

    @Override  // kotlin.reflect.i
    KVisibility getVisibility();

    @Override  // U7.p
    Object invoke(Object arg1, Object arg2);

    @Override  // kotlin.reflect.i
    boolean isAbstract();

    @Override  // kotlin.reflect.i
    boolean isExternal();

    @Override  // kotlin.reflect.i
    boolean isFinal();

    @Override  // kotlin.reflect.i
    boolean isInfix();

    @Override  // kotlin.reflect.i
    boolean isInline();

    @Override  // kotlin.reflect.i
    boolean isOpen();

    @Override  // kotlin.reflect.i
    boolean isOperator();

    @Override  // kotlin.reflect.i
    boolean isSuspend();
}

