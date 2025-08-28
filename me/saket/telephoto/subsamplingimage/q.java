package me.saket.telephoto.subsamplingimage;

import androidx.compose.runtime.Y;
import kotlin.collections.h0;

public final class q implements Y {
    public final SubSamplingImageState a;

    public q(SubSamplingImageState subSamplingImageState0) {
        this.a = subSamplingImageState0;
        super();
    }

    @Override  // androidx.compose.runtime.Y
    public void dispose() {
        this.a.setTiles$sub_sampling_image_release(h0.emptyList());
    }
}

