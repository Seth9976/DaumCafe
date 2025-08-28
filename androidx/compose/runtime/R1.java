package androidx.compose.runtime;

import U7.p;

public interface r1 extends u {
    void deactivate();

    @Override  // androidx.compose.runtime.u
    void dispose();

    @Override  // androidx.compose.runtime.u
    boolean getHasInvalidations();

    @Override  // androidx.compose.runtime.u
    boolean isDisposed();

    @Override  // androidx.compose.runtime.u
    void setContent(p arg1);

    void setContentWithReuse(p arg1);
}

