package kotlin.reflect;

import java.util.List;
import java.util.Map;

public interface o extends p, y {
    @Override  // kotlin.reflect.y, kotlin.reflect.p
    Object call(Object[] arg1);

    @Override  // kotlin.reflect.y, kotlin.reflect.p
    Object callBy(Map arg1);

    @Override  // kotlin.reflect.y
    Object get(Object arg1, Object arg2);

    @Override  // kotlin.reflect.y, kotlin.reflect.p
    List getAnnotations();

    @Override  // kotlin.reflect.y
    Object getDelegate(Object arg1, Object arg2);

    @Override  // kotlin.reflect.y, kotlin.reflect.p
    s getGetter();

    @Override  // kotlin.reflect.y
    x getGetter();

    @Override  // kotlin.reflect.y, kotlin.reflect.p
    String getName();

    @Override  // kotlin.reflect.y, kotlin.reflect.p
    List getParameters();

    @Override  // kotlin.reflect.y, kotlin.reflect.p
    A getReturnType();

    @Override  // kotlin.reflect.p
    i getSetter();

    n getSetter();

    @Override  // kotlin.reflect.y, kotlin.reflect.p
    List getTypeParameters();

    @Override  // kotlin.reflect.y, kotlin.reflect.p
    KVisibility getVisibility();

    @Override  // kotlin.reflect.y
    Object invoke(Object arg1, Object arg2);

    @Override  // kotlin.reflect.y, kotlin.reflect.p
    boolean isAbstract();

    @Override  // kotlin.reflect.y, kotlin.reflect.p
    boolean isConst();

    @Override  // kotlin.reflect.y, kotlin.reflect.p
    boolean isFinal();

    @Override  // kotlin.reflect.y, kotlin.reflect.p
    boolean isLateinit();

    @Override  // kotlin.reflect.y, kotlin.reflect.p
    boolean isOpen();

    @Override  // kotlin.reflect.y, kotlin.reflect.p
    boolean isSuspend();

    void set(Object arg1, Object arg2, Object arg3);
}

