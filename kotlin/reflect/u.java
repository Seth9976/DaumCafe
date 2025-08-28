package kotlin.reflect;

import U7.a;
import java.util.List;
import java.util.Map;

public interface u extends a, z {
    @Override  // kotlin.reflect.z
    Object call(Object[] arg1);

    @Override  // kotlin.reflect.z
    Object callBy(Map arg1);

    Object get();

    @Override  // kotlin.reflect.z
    List getAnnotations();

    Object getDelegate();

    @Override  // kotlin.reflect.z
    s getGetter();

    t getGetter();

    @Override  // kotlin.reflect.z
    String getName();

    @Override  // kotlin.reflect.z
    List getParameters();

    @Override  // kotlin.reflect.z
    A getReturnType();

    @Override  // kotlin.reflect.z
    List getTypeParameters();

    @Override  // kotlin.reflect.z
    KVisibility getVisibility();

    @Override  // U7.a
    Object invoke();

    @Override  // kotlin.reflect.z
    boolean isAbstract();

    @Override  // kotlin.reflect.z
    boolean isConst();

    @Override  // kotlin.reflect.z
    boolean isFinal();

    @Override  // kotlin.reflect.z
    boolean isLateinit();

    @Override  // kotlin.reflect.z
    boolean isOpen();

    @Override  // kotlin.reflect.z
    boolean isSuspend();
}

