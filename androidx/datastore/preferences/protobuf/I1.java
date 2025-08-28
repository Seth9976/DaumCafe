package androidx.datastore.preferences.protobuf;

import java.util.List;
import java.util.RandomAccess;

public interface i1 extends List, RandomAccess {
    boolean isModifiable();

    void makeImmutable();

    i1 mutableCopyWithCapacity(int arg1);
}

