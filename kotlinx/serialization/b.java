package kotlinx.serialization;

import J8.j;
import J8.l;
import kotlinx.serialization.descriptors.r;

public interface b extends a, h {
    @Override  // kotlinx.serialization.a
    Object deserialize(j arg1);

    @Override  // kotlinx.serialization.h, kotlinx.serialization.a
    r getDescriptor();

    @Override  // kotlinx.serialization.h
    void serialize(l arg1, Object arg2);
}

