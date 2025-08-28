package me.saket.telephoto.subsamplingimage;

import java.util.List;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.i;

public final class t implements i {
    public final SubSamplingImageState b;

    public t(SubSamplingImageState subSamplingImageState0) {
        super();
        this.b = subSamplingImageState0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((List)object0), d0);
    }

    public final Object emit(List list0, d d0) {
        this.b.setTiles$sub_sampling_image_release(list0);
        return L.INSTANCE;
    }
}

