package com.google.android.exoplayer2.trackselection;

import Q3.D;
import android.util.Pair;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import j4.z;
import r3.Y;
import r3.Z;
import r3.j0;
import r3.j;

public abstract class p extends x {
    public o c;

    public p() {
        super();
    }

    public abstract Pair a(o arg1, int[][][] arg2, int[] arg3);

    public final o getCurrentMappedTrackInfo() {
        return this.c;
    }

    @Override  // com.google.android.exoplayer2.trackselection.x
    public final void onSelectionActivated(Object object0) {
        this.c = (o)object0;
    }

    @Override  // com.google.android.exoplayer2.trackselection.x
    public final y selectTracks(Y[] arr_y, TrackGroupArray trackGroupArray0, D d0, j0 j00) {
        int[] arr_v2;
        int[] arr_v = new int[arr_y.length + 1];
        int v = arr_y.length + 1;
        TrackGroup[][] arr2_trackGroup = new TrackGroup[v][];
        int[][][] arr3_v = new int[arr_y.length + 1][][];
        for(int v2 = 0; v2 < v; ++v2) {
            arr2_trackGroup[v2] = new TrackGroup[trackGroupArray0.length];
            arr3_v[v2] = new int[trackGroupArray0.length][];
        }
        int[] arr_v1 = new int[arr_y.length];
        for(int v3 = 0; v3 < arr_y.length; ++v3) {
            arr_v1[v3] = arr_y[v3].supportsMixedMimeTypeAdaptation();
        }
        int v4 = 0;
        for(int v1 = 0; v4 < trackGroupArray0.length; v1 = 0) {
            TrackGroup trackGroup0 = trackGroupArray0.get(v4);
            boolean z = z.getTrackType(trackGroup0.getFormat(0).sampleMimeType) == 4;
            int v5 = arr_y.length;
            int v6 = 1;
            int v7 = 0;
            int v8 = 0;
            while(v7 < arr_y.length) {
                Y y0 = arr_y[v7];
                int v9 = 0;
                while(v1 < trackGroup0.length) {
                    v9 = Math.max(v9, Y.getFormatSupport(y0.supportsFormat(trackGroup0.getFormat(v1))));
                    ++v1;
                }
                int v10 = arr_v[v7] == 0 ? 1 : 0;
                if(v9 > v8 || v9 == v8 && z && v6 == 0 && v10 != 0) {
                    v6 = v10;
                    v8 = v9;
                    v5 = v7;
                }
                ++v7;
                v1 = 0;
            }
            if(v5 == arr_y.length) {
                arr_v2 = new int[trackGroup0.length];
            }
            else {
                Y y1 = arr_y[v5];
                int[] arr_v3 = new int[trackGroup0.length];
                for(int v11 = 0; v11 < trackGroup0.length; ++v11) {
                    arr_v3[v11] = y1.supportsFormat(trackGroup0.getFormat(v11));
                }
                arr_v2 = arr_v3;
            }
            int v12 = arr_v[v5];
            arr2_trackGroup[v5][v12] = trackGroup0;
            arr3_v[v5][v12] = arr_v2;
            arr_v[v5] = v12 + 1;
            ++v4;
        }
        TrackGroupArray[] arr_trackGroupArray = new TrackGroupArray[arr_y.length];
        int[] arr_v4 = new int[arr_y.length];
        for(int v13 = 0; v13 < arr_y.length; ++v13) {
            int v14 = arr_v[v13];
            arr_trackGroupArray[v13] = new TrackGroupArray(((TrackGroup[])j4.Y.nullSafeArrayCopy(arr2_trackGroup[v13], v14)));
            arr3_v[v13] = (int[][])j4.Y.nullSafeArrayCopy(arr3_v[v13], v14);
            arr_v4[v13] = ((j)arr_y[v13]).getTrackType();
        }
        o o0 = new o(arr_v4, arr_trackGroupArray, arr_v1, arr3_v, new TrackGroupArray(((TrackGroup[])j4.Y.nullSafeArrayCopy(arr2_trackGroup[arr_y.length], arr_v[arr_y.length]))));
        Pair pair0 = this.a(o0, arr3_v, arr_v1);
        return new y(((Z[])pair0.first), ((s[])pair0.second), o0);
    }
}

