package me.saket.telephoto.subsamplingimage;

import U7.a;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class SubSamplingImageState {
    public static final int $stable;
    public final m a;
    public final D0 b;
    public final a2 c;
    public final a2 d;
    public final D0 e;
    public final D0 f;
    public boolean g;

    public SubSamplingImageState(m m0) {
        A.checkNotNullParameter(m0, "imageSource");
        super();
        this.a = m0;
        this.b = S1.mutableStateOf$default(null, null, 2, null);
        this.c = N1.derivedStateOf(new a() {
            {
                SubSamplingImageState.this = subSamplingImageState0;
                super(0);
            }

            public final Boolean invoke() {
                boolean z = false;
                if(SubSamplingImageState.this.getCanvasSize-bOM6tXw$sub_sampling_image_release() != null && !SubSamplingImageState.this.getTiles$sub_sampling_image_release().isEmpty()) {
                    List list0 = SubSamplingImageState.this.getTiles$sub_sampling_image_release();
                    int v = list0.size();
                    for(int v1 = 0; v1 < v; ++v1) {
                        me.saket.telephoto.subsamplingimage.internal.m m0 = (me.saket.telephoto.subsamplingimage.internal.m)list0.get(v1);
                        if(m0.isBaseTile() && m0.getBitmap() != null) {
                            z = true;
                            return Boolean.valueOf(z);
                        }
                    }
                    List list1 = SubSamplingImageState.this.getTiles$sub_sampling_image_release();
                    int v2 = list1.size();
                    for(int v3 = 0; v3 < v2; ++v3) {
                        if(((me.saket.telephoto.subsamplingimage.internal.m)list1.get(v3)).getBitmap() == null) {
                            return Boolean.valueOf(z);
                        }
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.d = N1.derivedStateOf(new a() {
            {
                SubSamplingImageState.this = subSamplingImageState0;
                super(0);
            }

            public final Boolean invoke() {
                boolean z = false;
                if(SubSamplingImageState.this.isImageLoaded()) {
                    List list0 = SubSamplingImageState.this.getTiles$sub_sampling_image_release();
                    SubSamplingImageState subSamplingImageState0 = SubSamplingImageState.this;
                    int v = list0.size();
                    for(int v1 = 0; true; ++v1) {
                        if(v1 >= v) {
                            z = true;
                            break;
                        }
                        me.saket.telephoto.subsamplingimage.internal.m m0 = (me.saket.telephoto.subsamplingimage.internal.m)list0.get(v1);
                        if(m0.getBitmap() == null || A.areEqual(m0.getBitmap(), SubSamplingImageState.access$getImageSource$p(subSamplingImageState0).getPreview())) {
                            break;
                        }
                    }
                }
                return Boolean.valueOf(z);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.e = S1.mutableStateOf$default(h0.emptyList(), null, 2, null);
        this.f = S1.mutableStateOf$default(null, null, 2, null);
    }

    public static final m access$getImageSource$p(SubSamplingImageState subSamplingImageState0) {
        return subSamplingImageState0.a;
    }

    public final g0.A getCanvasSize-bOM6tXw$sub_sampling_image_release() {
        return (g0.A)this.f.getValue();
    }

    public final g0.A getImageSize-bOM6tXw() {
        return (g0.A)this.b.getValue();
    }

    public final boolean getShowTileBounds$sub_sampling_image_release() {
        return this.g;
    }

    public final List getTiles$sub_sampling_image_release() {
        return (List)this.e.getValue();
    }

    public final boolean isImageLoaded() {
        return ((Boolean)this.c.getValue()).booleanValue();
    }

    public final boolean isImageLoadedInFullQuality() {
        return ((Boolean)this.d.getValue()).booleanValue();
    }

    public final void setCanvasSize-fhxjrPA$sub_sampling_image_release(g0.A a0) {
        this.f.setValue(a0);
    }

    public final void setImageSize-fhxjrPA$sub_sampling_image_release(g0.A a0) {
        this.b.setValue(a0);
    }

    public final void setShowTileBounds$sub_sampling_image_release(boolean z) {
        this.g = z;
    }

    public final void setTiles$sub_sampling_image_release(List list0) {
        A.checkNotNullParameter(list0, "<set-?>");
        this.e.setValue(list0);
    }
}

