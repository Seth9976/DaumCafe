package kotlin.reflect;

import U7.q;
import java.util.List;
import java.util.Map;

public interface n extends q, i {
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

    @Override  // U7.q
    Object invoke(Object arg1, Object arg2, Object arg3);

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

