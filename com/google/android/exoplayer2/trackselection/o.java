package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.source.TrackGroupArray;
import j4.Y;
import java.util.Arrays;

public final class o {
    public static final int RENDERER_SUPPORT_EXCEEDS_CAPABILITIES_TRACKS = 2;
    public static final int RENDERER_SUPPORT_NO_TRACKS = 0;
    public static final int RENDERER_SUPPORT_PLAYABLE_TRACKS = 3;
    public static final int RENDERER_SUPPORT_UNSUPPORTED_TRACKS = 1;
    public final int a;
    public final int[] b;
    public final TrackGroupArray[] c;
    public final int[] d;
    public final int[][][] e;
    public final TrackGroupArray f;
    @Deprecated
    public final int length;

    public o(int[] arr_v, TrackGroupArray[] arr_trackGroupArray, int[] arr_v1, int[][][] arr3_v, TrackGroupArray trackGroupArray0) {
        super();
        this.b = arr_v;
        this.c = arr_trackGroupArray;
        this.e = arr3_v;
        this.d = arr_v1;
        this.f = trackGroupArray0;
        this.a = arr_v.length;
        this.length = arr_v.length;
    }

    public int getAdaptiveSupport(int v, int v1, boolean z) {
        int v2 = this.c[v].get(v1).length;
        int[] arr_v = new int[v2];
        int v4 = 0;
        for(int v3 = 0; v3 < v2; ++v3) {
            int v5 = this.getTrackSupport(v, v1, v3);
            if(v5 == 4 || z && v5 == 3) {
                arr_v[v4] = v3;
                ++v4;
            }
        }
        return this.getAdaptiveSupport(v, v1, Arrays.copyOf(arr_v, v4));
    }

    public int getAdaptiveSupport(int v, int v1, int[] arr_v) {
        int v2 = 0;
        int v3 = 16;
        String s = null;
        int v4 = 0;
        for(int v5 = 0; v2 < arr_v.length; ++v5) {
            String s1 = this.c[v].get(v1).getFormat(arr_v[v2]).sampleMimeType;
            if(v5 == 0) {
                s = s1;
            }
            else {
                v4 |= !Y.areEqual(s, s1);
            }
            v3 = Math.min(v3, r3.Y.getAdaptiveSupport(this.e[v][v1][v2]));
            ++v2;
        }
        return v4 == 0 ? v3 : Math.min(v3, this.d[v]);
    }

    public int getRendererCount() {
        return this.a;
    }

    public int getRendererSupport(int v) {
        int[][] arr2_v = this.e[v];
        int v2 = 0;
        for(int v1 = 0; v1 < arr2_v.length; ++v1) {
            int[] arr_v = arr2_v[v1];
            for(int v3 = 0; v3 < arr_v.length; ++v3) {
                int v4 = r3.Y.getFormatSupport(arr_v[v3]);
                int v5 = 1;
                if(v4 != 0 && v4 != 1) {
                    switch(v4) {
                        case 2: {
                            break;
                        }
                        case 3: {
                            v5 = 2;
                            break;
                        }
                        case 4: {
                            return 3;
                        }
                        default: {
                            throw new IllegalStateException();
                        }
                    }
                }
                v2 = Math.max(v2, v5);
            }
        }
        return v2;
    }

    public int getRendererType(int v) {
        return this.b[v];
    }

    @Deprecated
    public int getTrackFormatSupport(int v, int v1, int v2) {
        return this.getTrackSupport(v, v1, v2);
    }

    public TrackGroupArray getTrackGroups(int v) {
        return this.c[v];
    }

    public int getTrackSupport(int v, int v1, int v2) {
        return r3.Y.getFormatSupport(this.e[v][v1][v2]);
    }

    @Deprecated
    public int getTrackTypeRendererSupport(int v) {
        return this.getTypeSupport(v);
    }

    public int getTypeSupport(int v) {
        int v2 = 0;
        for(int v1 = 0; v1 < this.a; ++v1) {
            if(this.b[v1] == v) {
                v2 = Math.max(v2, this.getRendererSupport(v1));
            }
        }
        return v2;
    }

    @Deprecated
    public TrackGroupArray getUnassociatedTrackGroups() {
        return this.getUnmappedTrackGroups();
    }

    public TrackGroupArray getUnmappedTrackGroups() {
        return this.f;
    }
}

