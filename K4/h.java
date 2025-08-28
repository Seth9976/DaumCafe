package k4;

import I3.a;
import I3.b;
import I3.c;
import I3.d;
import I3.l;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException;
import com.google.android.exoplayer2.video.DummySurface;
import j4.S;
import j4.Y;
import j4.z;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import r3.F;
import v3.e;

public final class h extends b {
    public final int A0;
    public final boolean B0;
    public final long[] C0;
    public final long[] D0;
    public f E0;
    public boolean F0;
    public boolean G0;
    public Surface H0;
    public DummySurface I0;
    public int J0;
    public boolean K0;
    public long L0;
    public long M0;
    public long N0;
    public int O0;
    public int P0;
    public int Q0;
    public long R0;
    public int S0;
    public float T0;
    public MediaFormat U0;
    public int V0;
    public int W0;
    public int X0;
    public float Y0;
    public int Z0;
    public int a1;
    public int b1;
    public float c1;
    public boolean d1;
    public int e1;
    public g f1;
    public long g1;
    public long h1;
    public int i1;
    public m j1;
    public static final int[] k1;
    public static boolean l1;
    public static boolean m1;
    public final Context w0;
    public final p x0;
    public final v y0;
    public final long z0;

    static {
        h.k1 = new int[]{0x780, 1600, 0x5A0, 0x500, 960, 854, 640, 540, 480};
    }

    public h(Context context0, d d0) {
        this(context0, d0, 0L);
    }

    public h(Context context0, d d0, long v) {
        this(context0, d0, v, null, null, -1);
    }

    public h(Context context0, d d0, long v, Handler handler0, w w0, int v1) {
        this(context0, d0, v, null, false, handler0, w0, v1);
    }

    @Deprecated
    public h(Context context0, d d0, long v, w3.p p0, boolean z, Handler handler0, w w0, int v1) {
        this(context0, d0, v, p0, z, false, handler0, w0, v1);
    }

    @Deprecated
    public h(Context context0, d d0, long v, w3.p p0, boolean z, boolean z1, Handler handler0, w w0, int v1) {
        super(2, d0, p0, z, z1, 30.0f);
        this.z0 = v;
        this.A0 = v1;
        Context context1 = context0.getApplicationContext();
        this.w0 = context1;
        this.x0 = new p(context1);
        this.y0 = new v(handler0, w0);
        this.B0 = "NVIDIA".equals(Y.MANUFACTURER);
        this.C0 = new long[10];
        this.D0 = new long[10];
        this.h1 = 0x8000000000000001L;
        this.g1 = 0x8000000000000001L;
        this.M0 = 0x8000000000000001L;
        this.V0 = -1;
        this.W0 = -1;
        this.Y0 = -1.0f;
        this.T0 = -1.0f;
        this.J0 = 1;
        this.Z0 = -1;
        this.a1 = -1;
        this.c1 = -1.0f;
        this.b1 = -1;
    }

    public h(Context context0, d d0, long v, boolean z, Handler handler0, w w0, int v1) {
        this(context0, d0, v, null, false, z, handler0, w0, v1);
    }

    // 去混淆评级： 低(20)
    @Override  // I3.b
    public final void A(MediaCodec mediaCodec0, MediaFormat mediaFormat0) {
        this.U0 = mediaFormat0;
        boolean z = mediaFormat0.containsKey("crop-right") && mediaFormat0.containsKey("crop-left") && mediaFormat0.containsKey("crop-bottom") && mediaFormat0.containsKey("crop-top");
        this.V(mediaCodec0, (z ? mediaFormat0.getInteger("crop-right") - mediaFormat0.getInteger("crop-left") + 1 : mediaFormat0.getInteger("width")), (z ? mediaFormat0.getInteger("crop-bottom") - mediaFormat0.getInteger("crop-top") + 1 : mediaFormat0.getInteger("height")));
    }

    @Override  // I3.b
    public final void B(long v) {
        if(!this.d1) {
            --this.Q0;
        }
        int v1;
        while((v1 = this.i1) != 0) {
            long[] arr_v = this.D0;
            if(v < arr_v[0]) {
                break;
            }
            this.h1 = this.C0[0];
            this.i1 = v1 - 1;
            System.arraycopy(this.C0, 1, this.C0, 0, v1 - 1);
            System.arraycopy(arr_v, 1, arr_v, 0, this.i1);
            this.O();
        }
    }

    @Override  // I3.b
    public final void C(e e0) {
        if(!this.d1) {
            ++this.Q0;
        }
        this.g1 = Math.max(e0.timeUs, this.g1);
        if(Y.SDK_INT < 23 && this.d1) {
            this.U(e0.timeUs);
        }
    }

    @Override  // I3.b
    public final boolean E(long v, long v1, MediaCodec mediaCodec0, ByteBuffer byteBuffer0, int v2, int v3, long v4, boolean z, boolean z1, Format format0) {
        if(this.L0 == 0x8000000000000001L) {
            this.L0 = v;
        }
        long v5 = v4 - this.h1;
        if(z && !z1) {
            this.Z(mediaCodec0, v2);
            return true;
        }
        long v6 = v4 - v;
        if(this.H0 == this.I0) {
            if(v6 < -30000L) {
                this.Z(mediaCodec0, v2);
                return true;
            }
            return false;
        }
        long v7 = SystemClock.elapsedRealtime();
        boolean z2 = this.getState() == 2;
        if(Long.compare(this.M0, 0x8000000000000001L) == 0 && v >= this.h1 && (!this.K0 || z2 && v6 < -30000L && v7 * 1000L - this.R0 > 100000L)) {
            long v8 = System.nanoTime();
            MediaFormat mediaFormat0 = this.U0;
            m m0 = this.j1;
            if(m0 != null) {
                m0.onVideoFrameAboutToBeRendered(v5, v8, format0, mediaFormat0);
            }
            if(Y.SDK_INT >= 21) {
                this.X(mediaCodec0, v2, v8);
                return true;
            }
            this.W(mediaCodec0, v2);
            return true;
        }
        if(!z2 || v == this.L0) {
            return false;
        }
        long v9 = System.nanoTime();
        long v10 = this.x0.adjustReleaseTime(v4, (v6 - (v7 * 1000L - v1)) * 1000L + v9);
        long v11 = (v10 - v9) / 1000L;
        boolean z3 = this.M0 != 0x8000000000000001L;
        if(v11 < -500000L && !z1) {
            int v12 = this.g.skipData(v - this.i);
            if(v12 != 0) {
                v3.d d0 = this.u0;
                ++d0.droppedToKeyframeCount;
                int v13 = this.Q0 + v12;
                if(z3) {
                    d0.skippedOutputBufferCount += v13;
                }
                else {
                    this.a0(v13);
                }
                if(this.p()) {
                    this.w();
                }
                return false;
            }
        }
        if(v11 < -30000L && !z1) {
            if(z3) {
                this.Z(mediaCodec0, v2);
                return true;
            }
            S.beginSection("dropVideoBuffer");
            mediaCodec0.releaseOutputBuffer(v2, false);
            S.endSection();
            this.a0(1);
            return true;
        }
        if(Y.SDK_INT >= 21) {
            if(v11 < 50000L) {
                MediaFormat mediaFormat1 = this.U0;
                m m1 = this.j1;
                if(m1 != null) {
                    m1.onVideoFrameAboutToBeRendered(v5, v10, format0, mediaFormat1);
                }
                this.X(mediaCodec0, v2, v10);
                return true;
            }
        }
        else if(v11 < 30000L) {
            if(v11 > 11000L) {
                try {
                    Thread.sleep((v11 - 10000L) / 1000L);
                }
                catch(InterruptedException unused_ex) {
                    Thread.currentThread().interrupt();
                    return false;
                }
            }
            MediaFormat mediaFormat2 = this.U0;
            m m2 = this.j1;
            if(m2 != null) {
                m2.onVideoFrameAboutToBeRendered(v5, v10, format0, mediaFormat2);
            }
            this.W(mediaCodec0, v2);
            return true;
        }
        return false;
    }

    @Override  // I3.b
    public final void G() {
        try {
            super.G();
            this.Q0 = 0;
        }
        catch(Throwable throwable0) {
            this.Q0 = 0;
            throw throwable0;
        }
    }

    @Override  // I3.b
    public final boolean K(a a0) {
        return this.H0 != null || this.Y(a0);
    }

    @Override  // I3.b
    public final int L(d d0, w3.p p0, Format format0) {
        int v = 0;
        if(!z.isVideo(format0.sampleMimeType)) {
            return r3.Y.create(0);
        }
        DrmInitData drmInitData0 = format0.drmInitData;
        List list0 = h.R(d0, format0, drmInitData0 != null, false);
        if(drmInitData0 != null && list0.isEmpty()) {
            list0 = h.R(d0, format0, false, false);
        }
        if(list0.isEmpty()) {
            return r3.Y.create(1);
        }
        if(drmInitData0 != null && !w3.z.class.equals(format0.exoMediaCryptoType) && (format0.exoMediaCryptoType != null || !(p0 == null ? false : p0.canAcquireSession(drmInitData0)))) {
            return r3.Y.create(2);
        }
        a a0 = (a)list0.get(0);
        boolean z = a0.isFormatSupported(format0);
        int v1 = a0.isSeamlessAdaptationSupported(format0) ? 16 : 8;
        if(z) {
            List list1 = h.R(d0, format0, drmInitData0 != null, true);
            if(!list1.isEmpty()) {
                a a1 = (a)list1.get(0);
                if(a1.isFormatSupported(format0) && a1.isSeamlessAdaptationSupported(format0)) {
                    v = 0x20;
                }
            }
        }
        return z ? 4 | v1 | v : 3 | v1 | v;
    }

    public final void O() {
        this.K0 = false;
        if(Y.SDK_INT >= 23 && this.d1) {
            MediaCodec mediaCodec0 = this.F;
            if(mediaCodec0 != null) {
                this.f1 = new g(this, mediaCodec0);
            }
        }
    }

    // 去混淆评级： 低(39)
    public static boolean P(String s) {
        int v = 0;
        if(s.startsWith("OMX.google")) {
            return false;
        }
        Class class0 = h.class;
        __monitor_enter(class0);
        try {
            if(!h.l1) {
                String s1 = Y.DEVICE;
                if("dangal".equals(s1)) {
                    h.m1 = true;
                }
                else {
                    int v1 = Y.SDK_INT;
                    if(v1 <= 27 && "HWEML".equals(s1)) {
                        h.m1 = true;
                    }
                    else if(v1 < 27) {
                        switch(s1) {
                            case "1601": 
                            case "1713": 
                            case "1714": 
                            case "A10-70F": 
                            case "A10-70L": 
                            case "A1601": 
                            case "A2016a40": 
                            case "A7000-a": 
                            case "A7000plus": 
                            case "A7010a48": 
                            case "A7020a48": 
                            case "ASUS_X00AD_2": 
                            case "AquaPowerM": 
                            case "Aura_Note_2": 
                            case "BLACK-1X": 
                            case "BRAVIA_ATV2": 
                            case "BRAVIA_ATV3_4K": 
                            case "C1": 
                            case "CP8676_I02": 
                            case "CPH1609": 
                            case "CPY83_I00": 
                            case "ComioS1": 
                            case "E5643": 
                            case "ELUGA_A3_Pro": 
                            case "ELUGA_Note": 
                            case "ELUGA_Prim": 
                            case "ELUGA_Ray_X": 
                            case "EverStar_S": 
                            case "F3111": 
                            case "F3113": 
                            case "F3116": 
                            case "F3211": 
                            case "F3213": 
                            case "F3215": 
                            case "F3311": 
                            case "GIONEE_GBL7360": 
                            case "GIONEE_SWW1609": 
                            case "GIONEE_SWW1627": 
                            case "GIONEE_SWW1631": 
                            case "GIONEE_WBL5708": 
                            case "GIONEE_WBL7365": 
                            case "GIONEE_WBL7519": 
                            case "GiONEE_CBL7513": 
                            case "GiONEE_GBL7319": 
                            case "HWBLN-H": 
                            case "HWCAM-H": 
                            case "HWVNS-H": 
                            case "HWWAS-H": 
                            case "Infinix-X572": 
                            case "JGZ": 
                            case "K50a40": 
                            case "LS-5017": 
                            case "M5c": 
                            case "MEIZU_M5": 
                            case "MX6": 
                            case "NX541J": 
                            case "NX573J": 
                            case "OnePlus5T": 
                            case "P681": 
                            case "P85": 
                            case "PB2-670M": 
                            case "PGN528": 
                            case "PGN610": 
                            case "PGN611": 
                            case "PLE": 
                            case "PRO7S": 
                            case "Phantom6": 
                            case "Pixi4-7_3G": 
                            case "Pixi5-10_4G": 
                            case "Q350": 
                            case "Q4260": 
                            case "Q427": 
                            case "Q4310": 
                            case "Q5": 
                            case "QM16XE_U": 
                            case "QX1": 
                            case "SVP-DTV15": 
                            case "Slate_Pro": 
                            case "TB3-730F": 
                            case "TB3-730X": 
                            case "TB3-850F": 
                            case "TB3-850M": 
                            case "V1": 
                            case "V23GB": 
                            case "V5": 
                            case "X3_HK": 
                            case "XE2X": 
                            case "XT1663": 
                            case "Z12_PRO": 
                            case "Z80": 
                            case "cv1": 
                            case "cv3": 
                            case "deb": 
                            case "flo": 
                            case "fugu": 
                            case "griffin": 
                            case "htc_e56ml_dtul": 
                            case "hwALE-H": 
                            case "i9031": 
                            case "iball8735_9806": 
                            case "iris60": 
                            case "itel_S41": 
                            case "j2xlteins": 
                            case "kate": 
                            case "l5460": 
                            case "le_x6": 
                            case "manning": 
                            case "marino_f": 
                            case "mh": 
                            case "mido": 
                            case "namath": 
                            case "nicklaus_f": 
                            case "p212": 
                            case "panell_d": 
                            case "panell_dl": 
                            case "panell_ds": 
                            case "panell_dt": 
                            case "s905x018": 
                            case "santoni": 
                            case "taido_row": 
                            case "tcl_eu": 
                            case "vernee_M5": 
                            case "watson": 
                            case "whyred": 
                            case "woods_f": 
                            case "woods_fn": {
                                h.m1 = true;
                            }
                        }
                        switch(Y.MODEL) {
                            case "AFTA": {
                                break;
                            }
                            case "AFTN": {
                                v = 1;
                                break;
                            }
                            case "JSN-L21": {
                                v = 2;
                                break;
                            }
                            default: {
                                v = -1;
                            }
                        }
                        if(v == 0 || v == 1 || v == 2) {
                            h.m1 = true;
                        }
                    }
                }
                h.l1 = true;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return h.m1;
    }

    public static int Q(a a0, String s, int v, int v1) {
        if(v != -1 && v1 != -1) {
            s.getClass();
            switch(s) {
                case "video/3gpp": {
                    return v * v1 * 3 / 4;
                }
                case "video/avc": {
                    return "BRAVIA 4K 2015".equals(Y.MODEL) || "Amazon".equals(Y.MANUFACTURER) && ("KFSOWI".equals(Y.MODEL) || "AFTS".equals(Y.MODEL) && a0.secure) ? -1 : (v1 + 15) / 16 * ((v + 15) / 16) * 0x300 / 4;
                }
                case "video/hevc": {
                    return v * v1 * 3 / 8;
                }
                case "video/mp4v-es": {
                    return v * v1 * 3 / 4;
                }
                case "video/x-vnd.on2.vp8": {
                    return v * v1 * 3 / 4;
                }
                case "video/x-vnd.on2.vp9": {
                    return v * v1 * 3 / 8;
                }
                default: {
                    return -1;
                }
            }
        }
        return -1;
    }

    public static List R(d d0, Format format0, boolean z, boolean z1) {
        String s = format0.sampleMimeType;
        if(s == null) {
            return Collections.emptyList();
        }
        List list0 = l.getDecoderInfosSortedByFormatSupport(((c)d0).getDecoderInfos(s, z, z1), format0);
        if("video/dolby-vision".equals(s)) {
            Pair pair0 = l.getCodecProfileAndLevel(format0);
            if(pair0 != null) {
                switch(((int)(((Integer)pair0.first)))) {
                    case 16: 
                    case 0x100: {
                        list0.addAll(((c)d0).getDecoderInfos("video/hevc", z, z1));
                        break;
                    }
                    case 0x200: {
                        list0.addAll(((c)d0).getDecoderInfos("video/avc", z, z1));
                        return Collections.unmodifiableList(list0);
                    }
                    default: {
                        return Collections.unmodifiableList(list0);
                    }
                }
            }
        }
        return Collections.unmodifiableList(list0);
    }

    public static int S(a a0, Format format0) {
        if(format0.maxInputSize != -1) {
            int v = format0.initializationData.size();
            int v2 = 0;
            for(int v1 = 0; v1 < v; ++v1) {
                v2 += ((byte[])format0.initializationData.get(v1)).length;
            }
            return format0.maxInputSize + v2;
        }
        return h.Q(a0, format0.sampleMimeType, format0.width, format0.height);
    }

    public final void T() {
        int v = this.V0;
        if((v != -1 || this.W0 != -1) && (this.Z0 != v || this.a1 != this.W0 || this.b1 != this.X0 || this.c1 != this.Y0)) {
            this.y0.videoSizeChanged(v, this.W0, this.X0, this.Y0);
            this.Z0 = this.V0;
            this.a1 = this.W0;
            this.b1 = this.X0;
            this.c1 = this.Y0;
        }
    }

    public final void U(long v) {
        Format format0 = (Format)this.t.pollFloor(v);
        if(format0 != null) {
            this.y = format0;
        }
        if(format0 != null) {
            this.V(this.F, format0.width, format0.height);
        }
        this.T();
        ++this.u0.renderedOutputBufferCount;
        if(!this.K0) {
            this.K0 = true;
            this.y0.renderedFirstFrame(this.H0);
        }
        this.B(v);
    }

    public final void V(MediaCodec mediaCodec0, int v, int v1) {
        this.V0 = v;
        this.W0 = v1;
        float f = this.T0;
        this.Y0 = f;
        if(Y.SDK_INT < 21) {
            this.X0 = this.S0;
        }
        else if(this.S0 == 90 || this.S0 == 270) {
            this.V0 = v1;
            this.W0 = v;
            this.Y0 = 1.0f / f;
        }
        mediaCodec0.setVideoScalingMode(this.J0);
    }

    public final void W(MediaCodec mediaCodec0, int v) {
        this.T();
        S.beginSection("releaseOutputBuffer");
        mediaCodec0.releaseOutputBuffer(v, true);
        S.endSection();
        this.R0 = SystemClock.elapsedRealtime() * 1000L;
        ++this.u0.renderedOutputBufferCount;
        this.P0 = 0;
        if(!this.K0) {
            this.K0 = true;
            this.y0.renderedFirstFrame(this.H0);
        }
    }

    public final void X(MediaCodec mediaCodec0, int v, long v1) {
        this.T();
        S.beginSection("releaseOutputBuffer");
        mediaCodec0.releaseOutputBuffer(v, v1);
        S.endSection();
        this.R0 = SystemClock.elapsedRealtime() * 1000L;
        ++this.u0.renderedOutputBufferCount;
        this.P0 = 0;
        if(!this.K0) {
            this.K0 = true;
            this.y0.renderedFirstFrame(this.H0);
        }
    }

    // 去混淆评级： 低(40)
    public final boolean Y(a a0) {
        return Y.SDK_INT >= 23 && !this.d1 && !h.P(a0.name) && (!a0.secure || DummySurface.isSecureSupported(this.w0));
    }

    public final void Z(MediaCodec mediaCodec0, int v) {
        S.beginSection("skipVideoBuffer");
        mediaCodec0.releaseOutputBuffer(v, false);
        S.endSection();
        ++this.u0.skippedOutputBufferCount;
    }

    public final void a0(int v) {
        this.u0.droppedBufferCount += v;
        this.O0 += v;
        int v1 = this.P0 + v;
        this.P0 = v1;
        this.u0.maxConsecutiveDroppedBufferCount = Math.max(v1, this.u0.maxConsecutiveDroppedBufferCount);
        if(this.A0 > 0 && (this.O0 >= this.A0 && this.O0 > 0)) {
            long v2 = SystemClock.elapsedRealtime();
            this.y0.droppedFrames(this.O0, v2 - this.N0);
            this.O0 = 0;
            this.N0 = v2;
        }
    }

    @Override  // I3.b
    public final void b() {
        v v0 = this.y0;
        this.g1 = 0x8000000000000001L;
        this.h1 = 0x8000000000000001L;
        this.i1 = 0;
        this.U0 = null;
        this.Z0 = -1;
        this.a1 = -1;
        this.c1 = -1.0f;
        this.b1 = -1;
        this.O();
        this.x0.disable();
        this.f1 = null;
        try {
            super.b();
        }
        catch(Throwable throwable0) {
            v0.disabled(this.u0);
            throw throwable0;
        }
        v0.disabled(this.u0);
    }

    @Override  // I3.b
    public final void c(boolean z) {
        super.c(z);
        int v = this.e1;
        this.e1 = this.d.tunnelingAudioSessionId;
        this.d1 = this.d.tunnelingAudioSessionId != 0;
        if(this.d.tunnelingAudioSessionId != v) {
            this.G();
        }
        this.y0.enabled(this.u0);
        this.x0.enable();
    }

    @Override  // I3.b
    public final void d(long v, boolean z) {
        super.d(v, z);
        this.O();
        long v1 = 0x8000000000000001L;
        this.L0 = 0x8000000000000001L;
        this.P0 = 0;
        this.g1 = 0x8000000000000001L;
        int v2 = this.i1;
        if(v2 != 0) {
            this.h1 = this.C0[v2 - 1];
            this.i1 = 0;
        }
        if(z) {
            long v3 = this.z0;
            if(v3 > 0L) {
                v1 = SystemClock.elapsedRealtime() + v3;
            }
            this.M0 = v1;
            return;
        }
        this.M0 = 0x8000000000000001L;
    }

    @Override  // I3.b
    public final void e() {
        DummySurface dummySurface0;
        try {
            super.e();
            dummySurface0 = this.I0;
        }
        catch(Throwable throwable0) {
            if(this.I0 != null) {
                DummySurface dummySurface1 = this.I0;
                if(this.H0 == dummySurface1) {
                    this.H0 = null;
                }
                dummySurface1.release();
                this.I0 = null;
            }
            throw throwable0;
        }
        if(dummySurface0 != null) {
            if(this.H0 == dummySurface0) {
                this.H0 = null;
            }
            dummySurface0.release();
            this.I0 = null;
        }
    }

    @Override  // I3.b
    public final void f() {
        this.O0 = 0;
        this.N0 = SystemClock.elapsedRealtime();
        this.R0 = SystemClock.elapsedRealtime() * 1000L;
    }

    @Override  // I3.b
    public final void g() {
        this.M0 = 0x8000000000000001L;
        if(this.O0 > 0) {
            long v = SystemClock.elapsedRealtime();
            this.y0.droppedFrames(this.O0, v - this.N0);
            this.O0 = 0;
            this.N0 = v;
        }
    }

    @Override  // r3.j
    public final void h(Format[] arr_format, long v) {
        if(this.h1 == 0x8000000000000001L) {
            this.h1 = v;
            return;
        }
        int v1 = this.i1;
        long[] arr_v = this.C0;
        if(v1 == arr_v.length) {
            j4.v.w("MediaCodecVideoRenderer", "Too many stream changes, so dropping offset: " + arr_v[this.i1 - 1]);
        }
        else {
            this.i1 = v1 + 1;
        }
        int v2 = this.i1;
        arr_v[v2 - 1] = v;
        this.D0[v2 - 1] = this.g1;
    }

    @Override  // r3.j
    public void handleMessage(int v, Object object0) {
        switch(v) {
            case 1: {
                Surface surface0 = (Surface)object0;
                if(surface0 == null) {
                    DummySurface dummySurface0 = this.I0;
                    if(dummySurface0 == null) {
                        a a0 = this.K;
                        if(a0 != null && this.Y(a0)) {
                            surface0 = DummySurface.newInstanceV17(this.w0, a0.secure);
                            this.I0 = surface0;
                        }
                    }
                    else {
                        surface0 = dummySurface0;
                    }
                }
                v v1 = this.y0;
                if(this.H0 != surface0) {
                    this.H0 = surface0;
                    int v2 = this.getState();
                    MediaCodec mediaCodec0 = this.F;
                    if(mediaCodec0 != null) {
                        if(Y.SDK_INT < 23 || surface0 == null || this.F0) {
                            this.G();
                            this.w();
                        }
                        else {
                            mediaCodec0.setOutputSurface(surface0);
                        }
                    }
                    if(surface0 == null || surface0 == this.I0) {
                        goto label_34;
                    }
                    int v3 = this.Z0;
                    if(v3 != -1 || this.a1 != -1) {
                        v1.videoSizeChanged(v3, this.a1, this.b1, this.c1);
                    }
                    this.O();
                    if(v2 == 2) {
                        this.M0 = this.z0 <= 0L ? 0x8000000000000001L : SystemClock.elapsedRealtime() + this.z0;
                        return;
                    label_34:
                        this.Z0 = -1;
                        this.a1 = -1;
                        this.c1 = -1.0f;
                        this.b1 = -1;
                        this.O();
                        return;
                    }
                }
                else if(surface0 != null && surface0 != this.I0) {
                    int v4 = this.Z0;
                    if(v4 != -1 || this.a1 != -1) {
                        v1.videoSizeChanged(v4, this.a1, this.b1, this.c1);
                    }
                    if(this.K0) {
                        v1.renderedFirstFrame(this.H0);
                        return;
                    }
                }
                break;
            }
            case 4: {
                int v5 = (int)(((Integer)object0));
                this.J0 = v5;
                MediaCodec mediaCodec1 = this.F;
                if(mediaCodec1 != null) {
                    mediaCodec1.setVideoScalingMode(v5);
                    return;
                }
                break;
            }
            case 6: {
                this.j1 = (m)object0;
                return;
            }
            default: {
                super.handleMessage(v, object0);
            }
        }
    }

    @Override  // I3.b
    public boolean isReady() {
        if(super.isReady() && (this.K0 || (this.I0 != null && this.H0 == this.I0 || this.F == null || this.d1))) {
            this.M0 = 0x8000000000000001L;
            return true;
        }
        if(Long.compare(this.M0, 0x8000000000000001L) == 0) {
            return false;
        }
        if(SystemClock.elapsedRealtime() < this.M0) {
            return true;
        }
        this.M0 = 0x8000000000000001L;
        return false;
    }

    @Override  // I3.b
    public final int j(a a0, Format format0, Format format1) {
        if(a0.isSeamlessAdaptationSupported(format0, format1, true) && (format1.width <= this.E0.width && format1.height <= this.E0.height && h.S(a0, format1) <= this.E0.inputSize)) {
            return format0.initializationDataEquals(format1) ? 3 : 2;
        }
        return 0;
    }

    @Override  // I3.b
    public final void k(a a0, MediaCodec mediaCodec0, Format format0, MediaCrypto mediaCrypto0, float f) {
        Point point2;
        f f1;
        String s = a0.codecMimeType;
        Format[] arr_format = this.h;
        int v = format0.width;
        int v1 = format0.height;
        int v2 = h.S(a0, format0);
        if(arr_format.length != 1) {
            int v5 = 0;
            for(int v4 = 0; v4 < arr_format.length; ++v4) {
                Format format1 = arr_format[v4];
                if(a0.isSeamlessAdaptationSupported(format0, format1, false)) {
                    v5 |= (format1.width == -1 || format1.height == -1 ? 1 : 0);
                    v2 = Math.max(v2, h.S(a0, format1));
                    v1 = Math.max(v1, format1.height);
                    v = Math.max(v, format1.width);
                }
            }
            if(v5 != 0) {
                j4.v.w("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + v + "x" + v1);
                int v6 = format0.height;
                int v7 = format0.width;
                boolean z = v6 > v7;
                int v8 = z ? v6 : v7;
                if(z) {
                    v6 = v7;
                }
                int[] arr_v = h.k1;
                int v9 = 0;
                while(true) {
                    Point point0 = null;
                    if(v9 < 9) {
                        int v10 = arr_v[v9];
                        int v11 = (int)(((float)v10) * (((float)v6) / ((float)v8)));
                        if(v10 > v8 && v11 > v6) {
                            if(Y.SDK_INT >= 21) {
                                int v12 = z ? v11 : v10;
                                if(!z) {
                                    v10 = v11;
                                }
                                Point point1 = a0.alignVideoSizeV21(v12, v10);
                                point0 = point1;
                                if(a0.isVideoSizeAndRateSupportedV21(point1.x, point1.y, ((double)format0.frameRate))) {
                                    point2 = point0;
                                    break;
                                }
                            }
                            else {
                                try {
                                    int v13 = (v10 + 15) / 16 * 16;
                                    int v14 = (v11 + 15) / 16 * 16;
                                    if(v13 * v14 <= l.maxH264DecodableFrameSize()) {
                                        int v15 = z ? v14 : v13;
                                        if(!z) {
                                            v13 = v14;
                                        }
                                        point2 = new Point(v15, v13);
                                        break;
                                    }
                                    ++v9;
                                    continue;
                                }
                                catch(MediaCodecUtil.DecoderQueryException unused_ex) {
                                }
                                point2 = point0;
                                break;
                            }
                            ++v9;
                            continue;
                        }
                    }
                    point2 = point0;
                    break;
                }
                if(point2 != null) {
                    v = Math.max(v, point2.x);
                    v1 = Math.max(v1, point2.y);
                    v2 = Math.max(v2, h.Q(a0, format0.sampleMimeType, v, v1));
                    j4.v.w("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + v + "x" + v1);
                }
            }
        }
        else if(v2 != -1) {
            int v3 = h.Q(a0, format0.sampleMimeType, format0.width, format0.height);
            if(v3 != -1) {
                v2 = Math.min(((int)(((float)v2) * 1.5f)), v3);
            }
        }
        f1 = new f(v, v1, v2);
        this.E0 = f1;
        int v16 = this.e1;
        MediaFormat mediaFormat0 = new MediaFormat();
        mediaFormat0.setString("mime", s);
        mediaFormat0.setInteger("width", format0.width);
        mediaFormat0.setInteger("height", format0.height);
        I3.m.setCsdBuffers(mediaFormat0, format0.initializationData);
        I3.m.maybeSetFloat(mediaFormat0, "frame-rate", format0.frameRate);
        I3.m.maybeSetInteger(mediaFormat0, "rotation-degrees", format0.rotationDegrees);
        I3.m.maybeSetColorInfo(mediaFormat0, format0.colorInfo);
        if("video/dolby-vision".equals(format0.sampleMimeType)) {
            Pair pair0 = l.getCodecProfileAndLevel(format0);
            if(pair0 != null) {
                I3.m.maybeSetInteger(mediaFormat0, "profile", ((int)(((Integer)pair0.first))));
            }
        }
        mediaFormat0.setInteger("max-width", f1.width);
        mediaFormat0.setInteger("max-height", f1.height);
        I3.m.maybeSetInteger(mediaFormat0, "max-input-size", f1.inputSize);
        int v17 = Y.SDK_INT;
        if(v17 >= 23) {
            mediaFormat0.setInteger("priority", 0);
            if(f != -1.0f) {
                mediaFormat0.setFloat("operating-rate", f);
            }
        }
        if(this.B0) {
            mediaFormat0.setInteger("no-post-process", 1);
            mediaFormat0.setInteger("auto-frc", 0);
        }
        if(v16 != 0) {
            mediaFormat0.setFeatureEnabled("tunneled-playback", true);
            mediaFormat0.setInteger("audio-session-id", v16);
        }
        if(this.H0 == null) {
            j4.a.checkState(this.Y(a0));
            if(this.I0 == null) {
                this.I0 = DummySurface.newInstanceV17(this.w0, a0.secure);
            }
            this.H0 = this.I0;
        }
        mediaCodec0.configure(mediaFormat0, this.H0, mediaCrypto0, 0);
        if(v17 >= 23 && this.d1) {
            this.f1 = new g(this, mediaCodec0);
        }
    }

    @Override  // I3.b
    public final boolean p() {
        try {
            boolean z = super.p();
            this.Q0 = 0;
            return z;
        }
        catch(Throwable throwable0) {
            this.Q0 = 0;
            throw throwable0;
        }
    }

    @Override  // I3.b
    public final boolean r() {
        return this.d1 && Y.SDK_INT < 23;
    }

    @Override  // I3.b
    public final float s(float f, Format[] arr_format) {
        float f1 = -1.0f;
        for(int v = 0; v < arr_format.length; ++v) {
            float f2 = arr_format[v].frameRate;
            if(f2 != -1.0f) {
                f1 = Math.max(f1, f2);
            }
        }
        return f1 == -1.0f ? -1.0f : f1 * f;
    }

    @Override  // I3.b
    public final List t(d d0, Format format0, boolean z) {
        return h.R(d0, format0, z, this.d1);
    }

    @Override  // I3.b
    public final void u(e e0) {
        if(!this.G0) {
            return;
        }
        ByteBuffer byteBuffer0 = (ByteBuffer)j4.a.checkNotNull(e0.supplementalData);
        if(byteBuffer0.remaining() >= 7) {
            int v = byteBuffer0.get();
            int v1 = byteBuffer0.getShort();
            int v2 = byteBuffer0.getShort();
            int v3 = byteBuffer0.get();
            int v4 = byteBuffer0.get();
            byteBuffer0.position(0);
            if(v == -75 && v1 == 60 && v2 == 1 && v3 == 4 && v4 == 0) {
                byte[] arr_b = new byte[byteBuffer0.remaining()];
                byteBuffer0.get(arr_b);
                byteBuffer0.position(0);
                MediaCodec mediaCodec0 = this.F;
                Bundle bundle0 = new Bundle();
                bundle0.putByteArray("hdr10-plus-info", arr_b);
                mediaCodec0.setParameters(bundle0);
            }
        }
    }

    @Override  // I3.b
    public final void y(String s, long v, long v1) {
        this.y0.decoderInitialized(s, v, v1);
        this.F0 = h.P(s);
        this.G0 = ((a)j4.a.checkNotNull(this.K)).isHdr10PlusOutOfBandMetadataSupported();
    }

    @Override  // I3.b
    public final void z(F f0) {
        super.z(f0);
        Format format0 = f0.format;
        this.y0.inputFormatChanged(format0);
        this.T0 = format0.pixelWidthHeightRatio;
        this.S0 = format0.rotationDegrees;
    }
}

