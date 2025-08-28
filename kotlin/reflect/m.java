package kotlin.reflect;

import java.util.List;
import java.util.Map;

public interface m extends p, w {
    @Override  // kotlin.reflect.w, kotlin.reflect.p
    Object call(Object[] arg1);

    @Override  // kotlin.reflect.w, kotlin.reflect.p
    Object callBy(Map arg1);

    @Override  // kotlin.reflect.w
    Object get(Object arg1);

    @Override  // kotlin.reflect.w, kotlin.reflect.p
    List getAnnotations();

    @Override  // kotlin.reflect.w
    Object getDelegate(Object arg1);

    @Override  // kotlin.reflect.w, kotlin.reflect.p
    s getGetter();

    @Override  // kotlin.reflect.w
    v getGetter();

    @Override  // kotlin.reflect.w, kotlin.reflect.p
    String getName();

    @Override  // kotlin.reflect.w, kotlin.reflect.p
    List getParameters();

    @Override  // kotlin.reflect.w, kotlin.reflect.p
    A getReturnType();

    @Override  // kotlin.reflect.p
    i getSetter();

    l getSetter();

    @Override  // kotlin.reflect.w, kotlin.reflect.p
    List getTypeParameters();

    @Override  // kotlin.reflect.w, kotlin.reflect.p
    KVisibility getVisibility();

    @Override  // kotlin.reflect.w
    Object invoke(Object arg1);

    @Override  // kotlin.reflect.w, kotlin.reflect.p
    boolean isAbstract();

    @Override  // kotlin.reflect.w, kotlin.reflect.p
    boolean isConst();

    @Override  // kotlin.reflect.w, kotlin.reflect.p
    boolean isFinal();

    @Override  // kotlin.reflect.w, kotlin.reflect.p
    boolean isLateinit();

    @Override  // kotlin.reflect.w, kotlin.reflect.p
    boolean isOpen();

    @Override  // kotlin.reflect.w, kotlin.reflect.p
    boolean isSuspend();

    void set(Object arg1, Object arg2);
}

