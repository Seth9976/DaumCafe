package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import i8.n;
import i8.w;
import java.util.Collection;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.name.i;

public interface b {
    n findFieldByName(i arg1);

    Collection findMethodsByName(i arg1);

    w findRecordComponentByName(i arg1);

    Set getFieldNames();

    Set getMethodNames();

    Set getRecordComponentNames();
}

