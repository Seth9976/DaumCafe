package androidx.compose.runtime.tooling;

public interface b extends a {
    static b access$find$jd(b b0, Object object0) {
        return b0.super.find(object0);
    }

    static int access$getGroupSize$jd(b b0) {
        return b0.super.getGroupSize();
    }

    static Object access$getIdentity$jd(b b0) {
        return b0.super.getIdentity();
    }

    static int access$getSlotsSize$jd(b b0) {
        return b0.super.getSlotsSize();
    }

    @Override  // androidx.compose.runtime.tooling.a
    default b find(Object object0) {
        return a.super.find(object0);
    }

    @Override  // androidx.compose.runtime.tooling.a
    Iterable getCompositionGroups();

    Iterable getData();

    default int getGroupSize() {
        return 0;
    }

    default Object getIdentity() {
        return null;
    }

    Object getKey();

    Object getNode();

    default int getSlotsSize() {
        return 0;
    }

    String getSourceInfo();

    @Override  // androidx.compose.runtime.tooling.a
    boolean isEmpty();
}

