package androidx.compose.ui.graphics;

import O.i;
import java.util.List;
import kotlin.jvm.internal.s;

public final class N1 {
    public final int a;
    public final float[] b;
    public final float[] c;
    public final int[] d;
    public final short[] e;

    public N1(int v, List list0, List list1, List list2, List list3, s s0) {
        super();
        this.a = v;
        Vertices.outOfBounds.1 vertices$outOfBounds$10 = new Vertices.outOfBounds.1(list0);
        if(list1.size() != list0.size()) {
            throw new IllegalArgumentException("positions and textureCoordinates lengths must match.");
        }
        if(list2.size() != list0.size()) {
            throw new IllegalArgumentException("positions and colors lengths must match.");
        }
        int v1 = list3.size();
        for(int v3 = 0; v3 < v1; ++v3) {
            if(((Boolean)vertices$outOfBounds$10.invoke(list3.get(v3))).booleanValue()) {
                throw new IllegalArgumentException("indices values must be valid indices in the positions list.");
            }
        }
        this.b = N1.a(list0);
        this.c = N1.a(list1);
        int v4 = list2.size();
        int[] arr_v = new int[v4];
        for(int v5 = 0; v5 < v4; ++v5) {
            arr_v[v5] = e0.toArgb-8_81llA(((b0)list2.get(v5)).unbox-impl());
        }
        this.d = arr_v;
        int v6 = list3.size();
        short[] arr_v1 = new short[v6];
        for(int v2 = 0; v2 < v6; ++v2) {
            arr_v1[v2] = (short)((Number)list3.get(v2)).intValue();
        }
        this.e = arr_v1;
    }

    public static float[] a(List list0) {
        int v = list0.size();
        float[] arr_f = new float[v * 2];
        for(int v1 = 0; v1 < v * 2; ++v1) {
            long v2 = ((i)list0.get(v1 / 2)).unbox-impl();
            arr_f[v1] = v1 % 2 == 0 ? i.getX-impl(v2) : i.getY-impl(v2);
        }
        return arr_f;
    }

    public final int[] getColors() {
        return this.d;
    }

    public final short[] getIndices() {
        return this.e;
    }

    public final float[] getPositions() {
        return this.b;
    }

    public final float[] getTextureCoordinates() {
        return this.c;
    }

    public final int getVertexMode-c2xauaI() {
        return this.a;
    }
}

