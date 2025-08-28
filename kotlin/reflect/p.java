package kotlin.reflect;

import java.util.List;
import java.util.Map;

public interface p extends z {
    @Override  // kotlin.reflect.z
    Object call(Object[] arg1);

    @Override  // kotlin.reflect.z
    Object callBy(Map arg1);

    @Override  // kotlin.reflect.z
    List getAnnotations();

    @Override  // kotlin.reflect.z
    s getGetter();

    @Override  // kotlin.reflect.z
    String getName();

    @Override  // kotlin.reflect.z
    List getParameters();

    @Override  // kotlin.reflect.z
    A getReturnType();

    i getSetter();

    @Override  // kotlin.reflect.z
    List getTypeParameters();

    @Override  // kotlin.reflect.z
    KVisibility getVisibility();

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

