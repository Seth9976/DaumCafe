package androidx.compose.ui.graphics.layer;

import U7.l;
import androidx.collection.o0;
import androidx.collection.y0;
import androidx.compose.ui.graphics.E0;
import kotlin.jvm.internal.A;

public final class a {
    public GraphicsLayer a;
    public GraphicsLayer b;
    public o0 c;
    public o0 d;
    public boolean e;

    public a() {
        super();
    }

    public final boolean onDependencyAdded(GraphicsLayer graphicsLayer0) {
        if(!this.e) {
            E0.throwIllegalArgumentException("Only add dependencies during a tracking");
        }
        o0 o00 = this.c;
        if(o00 != null) {
            A.checkNotNull(o00);
            o00.add(graphicsLayer0);
        }
        else if(this.a == null) {
            this.a = graphicsLayer0;
        }
        else {
            o0 o01 = y0.mutableScatterSetOf();
            GraphicsLayer graphicsLayer1 = this.a;
            A.checkNotNull(graphicsLayer1);
            o01.add(graphicsLayer1);
            o01.add(graphicsLayer0);
            this.c = o01;
            this.a = null;
        }
        o0 o02 = this.d;
        if(o02 != null) {
            A.checkNotNull(o02);
            return !o02.remove(graphicsLayer0);
        }
        if(this.b != graphicsLayer0) {
            return true;
        }
        this.b = null;
        return false;
    }

    public final void removeDependencies(l l0) {
        GraphicsLayer graphicsLayer0 = this.a;
        if(graphicsLayer0 != null) {
            l0.invoke(graphicsLayer0);
            this.a = null;
        }
        o0 o00 = this.c;
        if(o00 != null) {
            Object[] arr_object = o00.elements;
            long[] arr_v = o00.metadata;
            int v = arr_v.length - 2;
            if(v >= 0) {
                for(int v1 = 0; true; ++v1) {
                    long v2 = arr_v[v1];
                    if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                        int v3 = 8 - (~(v1 - v) >>> 0x1F);
                        for(int v4 = 0; v4 < v3; ++v4) {
                            if((0xFFL & v2) < 0x80L) {
                                l0.invoke(arr_object[(v1 << 3) + v4]);
                            }
                            v2 >>= 8;
                        }
                        if(v3 != 8) {
                            o00.clear();
                            return;
                        }
                    }
                    if(v1 == v) {
                        break;
                    }
                }
                o00.clear();
                return;
            }
            o00.clear();
        }
    }

    public final void withTracking(l l0, U7.a a0) {
        this.b = this.a;
        o0 o00 = this.c;
        if(o00 != null && o00.isNotEmpty()) {
            o0 o01 = this.d;
            if(o01 == null) {
                o01 = y0.mutableScatterSetOf();
                this.d = o01;
            }
            o01.addAll(o00);
            o00.clear();
        }
        this.e = true;
        a0.invoke();
        this.e = false;
        GraphicsLayer graphicsLayer0 = this.b;
        if(graphicsLayer0 != null) {
            l0.invoke(graphicsLayer0);
        }
        o0 o02 = this.d;
        if(o02 != null && o02.isNotEmpty()) {
            Object[] arr_object = o02.elements;
            long[] arr_v = o02.metadata;
            int v = arr_v.length - 2;
            if(v >= 0) {
                for(int v1 = 0; true; ++v1) {
                    long v2 = arr_v[v1];
                    if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                        int v3 = 8 - (~(v1 - v) >>> 0x1F);
                        for(int v4 = 0; v4 < v3; ++v4) {
                            if((0xFFL & v2) < 0x80L) {
                                l0.invoke(arr_object[(v1 << 3) + v4]);
                            }
                            v2 >>= 8;
                        }
                        if(v3 != 8) {
                            o02.clear();
                            return;
                        }
                    }
                    if(v1 == v) {
                        break;
                    }
                }
                o02.clear();
                return;
            }
            o02.clear();
        }
    }
}

