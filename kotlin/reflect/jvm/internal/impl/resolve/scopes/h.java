package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import kotlin.jvm.internal.s;

public final class h {
    public h(s s0) {
        super();
    }

    public static final int access$nextMask(h h0) {
        h0.getClass();
        int v = i.access$getNextMaskValue$cp();
        i.access$setNextMaskValue$cp(i.access$getNextMaskValue$cp() << 1);
        return v;
    }

    public final int getALL_KINDS_MASK() {
        return i.access$getALL_KINDS_MASK$cp();
    }

    public final int getCLASSIFIERS_MASK() {
        return i.access$getCLASSIFIERS_MASK$cp();
    }

    public final int getFUNCTIONS_MASK() {
        return i.access$getFUNCTIONS_MASK$cp();
    }

    public final int getNON_SINGLETON_CLASSIFIERS_MASK() {
        return i.access$getNON_SINGLETON_CLASSIFIERS_MASK$cp();
    }

    public final int getPACKAGES_MASK() {
        return i.access$getPACKAGES_MASK$cp();
    }

    public final int getSINGLETON_CLASSIFIERS_MASK() {
        return i.access$getSINGLETON_CLASSIFIERS_MASK$cp();
    }

    public final int getTYPE_ALIASES_MASK() {
        return i.access$getTYPE_ALIASES_MASK$cp();
    }

    public final int getVARIABLES_MASK() {
        return i.access$getVARIABLES_MASK$cp();
    }
}

