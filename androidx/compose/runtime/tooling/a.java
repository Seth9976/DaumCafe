package androidx.compose.runtime.tooling;

public interface a {
    default b find(Object object0) {
        return null;
    }

    Iterable getCompositionGroups();

    boolean isEmpty();
}

