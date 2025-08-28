package kotlinx.coroutines;

import U7.l;
import kotlin.coroutines.d;
import kotlin.coroutines.m;

public interface r extends d {
    boolean cancel(Throwable arg1);

    void completeResume(Object arg1);

    @Override  // kotlin.coroutines.d
    m getContext();

    void initCancellability();

    void invokeOnCancellation(l arg1);

    boolean isActive();

    boolean isCancelled();

    boolean isCompleted();

    void resume(Object arg1, l arg2);

    void resumeUndispatched(L arg1, Object arg2);

    void resumeUndispatchedWithException(L arg1, Throwable arg2);

    @Override  // kotlin.coroutines.d
    void resumeWith(Object arg1);

    Object tryResume(Object arg1, Object arg2);

    Object tryResume(Object arg1, Object arg2, l arg3);

    Object tryResumeWithException(Throwable arg1);
}

