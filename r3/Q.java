package r3;

import I3.d;
import J3.f;
import W3.k;
import W3.l;
import android.content.Context;
import android.os.Handler;
import com.google.android.exoplayer2.metadata.a;
import j4.v;
import java.util.ArrayList;
import k4.h;
import k4.w;
import l4.b;
import t3.E;
import t3.I;
import t3.g;
import t3.j;
import t3.n;
import w3.p;

public final class q implements a0 {
    public static final long DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS = 5000L;
    public static final int EXTENSION_RENDERER_MODE_OFF = 0;
    public static final int EXTENSION_RENDERER_MODE_ON = 1;
    public static final int EXTENSION_RENDERER_MODE_PREFER = 2;
    public final Context a;
    public final p b;
    public int c;
    public long d;
    public boolean e;
    public boolean f;
    public d g;

    public q(Context context0) {
        super();
        this.a = context0;
        this.c = 0;
        this.d = 5000L;
        this.g = d.DEFAULT;
    }

    @Deprecated
    public q(Context context0, int v) {
        this(context0, v, 5000L);
    }

    @Deprecated
    public q(Context context0, int v, long v1) {
        this(context0, null, v, v1);
    }

    @Deprecated
    public q(Context context0, p p0) {
        this(context0, p0, 0);
    }

    @Deprecated
    public q(Context context0, p p0, int v) {
        this(context0, p0, v, 5000L);
    }

    @Deprecated
    public q(Context context0, p p0, int v, long v1) {
        super();
        this.a = context0;
        this.c = v;
        this.d = v1;
        this.b = p0;
        this.g = d.DEFAULT;
    }

    @Override  // r3.a0
    public X[] createRenderers(Handler handler0, w w0, n n0, k k0, f f0, p p0) {
        int v7;
        int v6;
        int v5;
        int v3;
        int v2;
        p p1 = p0 == null ? this.b : p0;
        ArrayList arrayList0 = new ArrayList();
        long v = this.d;
        Class class0 = w.class;
        int v1 = this.c;
        arrayList0.add(new h(this.a, this.g, this.d, p1, this.e, this.f, handler0, w0, 50));
        Class class1 = Handler.class;
        if(v1 != 0) {
            try {
                v2 = v1 == 2 ? arrayList0.size() - 1 : arrayList0.size();
                X x0 = (X)Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, class1, class0, Integer.TYPE).newInstance(v, handler0, w0, 50);
                v3 = v2 + 1;
                try {
                    arrayList0.add(v2, x0);
                    v.i("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                }
                catch(ClassNotFoundException unused_ex) {
                    v2 = v3;
                    v3 = v2;
                }
            }
            catch(ClassNotFoundException unused_ex) {
                v3 = v2;
            }
            catch(Exception exception0) {
                throw new RuntimeException("Error instantiating VP9 extension", exception0);
            }
            try {
                arrayList0.add(v3, ((X)Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, class1, class0, Integer.TYPE).newInstance(v, handler0, w0, 50)));
                v.i("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
                goto label_24;
            }
            catch(ClassNotFoundException exception1) {
            }
            catch(Exception unused_ex) {
                goto label_24;
            }
            throw new RuntimeException("Error instantiating AV1 extension", exception1);
        }
    label_24:
        int v4 = this.c;
        d d0 = this.g;
        boolean z = this.e;
        boolean z1 = this.f;
        j[] arr_j = new j[0];
        E e0 = new E(g.getCapabilities(this.a), arr_j);
        Class class2 = n.class;
        Class class3 = j[].class;
        arrayList0.add(new I(this.a, d0, p1, z, z1, handler0, n0, e0));
        if(v4 != 0) {
            try {
                v5 = v4 == 2 ? arrayList0.size() - 1 : arrayList0.size();
                X x1 = (X)Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(class1, class2, class3).newInstance(handler0, n0, arr_j);
                v6 = v5 + 1;
                try {
                    arrayList0.add(v5, x1);
                    v.i("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                }
                catch(ClassNotFoundException unused_ex) {
                    v5 = v6;
                    v6 = v5;
                }
            }
            catch(ClassNotFoundException unused_ex) {
                v6 = v5;
            }
            catch(Exception exception2) {
                throw new RuntimeException("Error instantiating Opus extension", exception2);
            }
            try {
                X x2 = (X)Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(class1, class2, class3).newInstance(handler0, n0, arr_j);
                v7 = v6 + 1;
                try {
                    arrayList0.add(v6, x2);
                    v.i("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                }
                catch(ClassNotFoundException unused_ex) {
                    v6 = v7;
                    v7 = v6;
                }
            }
            catch(ClassNotFoundException unused_ex) {
                v7 = v6;
            }
            catch(Exception exception3) {
                throw new RuntimeException("Error instantiating FLAC extension", exception3);
            }
            try {
                arrayList0.add(v7, ((X)Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(class1, class2, class3).newInstance(handler0, n0, arr_j)));
                v.i("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                goto label_60;
            }
            catch(ClassNotFoundException exception4) {
            }
            catch(Exception unused_ex) {
                goto label_60;
            }
            throw new RuntimeException("Error instantiating FFmpeg extension", exception4);
        }
    label_60:
        arrayList0.add(new l(k0, handler0.getLooper()));
        arrayList0.add(new a(f0, handler0.getLooper()));
        arrayList0.add(new b());
        return (X[])arrayList0.toArray(new X[0]);
    }

    public q setAllowedVideoJoiningTimeMs(long v) {
        this.d = v;
        return this;
    }

    public q setEnableDecoderFallback(boolean z) {
        this.f = z;
        return this;
    }

    public q setExtensionRendererMode(int v) {
        this.c = v;
        return this;
    }

    public q setMediaCodecSelector(d d0) {
        this.g = d0;
        return this;
    }

    public q setPlayClearSamplesWithoutKeys(boolean z) {
        this.e = z;
        return this;
    }
}

