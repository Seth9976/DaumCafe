package B3;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.video.ColorInfo;
import j4.Y;
import j4.v;
import j4.z;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import k4.a;
import k4.e;
import x3.E;
import x3.F;
import x3.o;

public final class f {
    public String a;
    public int audioBitDepth;
    public int channelCount;
    public long codecDelayNs;
    public String codecId;
    public byte[] codecPrivate;
    public int colorRange;
    public int colorSpace;
    public int colorTransfer;
    public E cryptoData;
    public int defaultSampleDurationNs;
    public int displayHeight;
    public int displayUnit;
    public int displayWidth;
    public DrmInitData drmInitData;
    public boolean flagDefault;
    public boolean flagForced;
    public boolean hasColorInfo;
    public boolean hasContentEncryption;
    public int height;
    public int maxBlockAdditionId;
    public int maxContentLuminance;
    public int maxFrameAverageLuminance;
    public float maxMasteringLuminance;
    public float minMasteringLuminance;
    public int nalUnitLengthFieldLength;
    public String name;
    public int number;
    public F output;
    public float primaryBChromaticityX;
    public float primaryBChromaticityY;
    public float primaryGChromaticityX;
    public float primaryGChromaticityY;
    public float primaryRChromaticityX;
    public float primaryRChromaticityY;
    public byte[] projectionData;
    public float projectionPosePitch;
    public float projectionPoseRoll;
    public float projectionPoseYaw;
    public int projectionType;
    public int sampleRate;
    public byte[] sampleStrippedBytes;
    public long seekPreRollNs;
    public int stereoMode;
    public g trueHdSampleRechunker;
    public int type;
    public float whitePointChromaticityX;
    public float whitePointChromaticityY;
    public int width;

    public void initializeOutput(o o0, int v) {
        int v21;
        int v20;
        ColorInfo colorInfo0;
        byte[] arr_b4;
        float f;
        int v17;
        Format format0;
        Pair pair0;
        String s2;
        List list0;
        int v12;
        int v16;
        int v2;
        int v13;
        List list1;
        String s = this.codecId;
        s.getClass();
        String s1 = "video/x-unknown";
        switch(s) {
            case "A_AAC": {
                list0 = Collections.singletonList(this.codecPrivate);
                s2 = "audio/mp4a-latm";
                v13 = -1;
                v16 = -1;
                list1 = list0;
                s1 = s2;
                break;
            }
            case "A_AC3": {
                s1 = "audio/ac3";
                list1 = null;
                v13 = -1;
                v16 = -1;
                break;
            }
            case "A_DTS": {
                s1 = "audio/vnd.dts";
                list1 = null;
                v13 = -1;
                v16 = -1;
                break;
            }
            case "A_DTS/EXPRESS": {
                s1 = "audio/vnd.dts";
                list1 = null;
                v13 = -1;
                v16 = -1;
                break;
            }
            case "A_DTS/LOSSLESS": {
                s1 = "audio/vnd.dts.hd";
                list1 = null;
                v13 = -1;
                v16 = -1;
                break;
            }
            case "A_EAC3": {
                s1 = "audio/eac3";
                list1 = null;
                v13 = -1;
                v16 = -1;
                break;
            }
            case "A_FLAC": {
                list0 = Collections.singletonList(this.codecPrivate);
                s2 = "audio/flac";
                v13 = -1;
                v16 = -1;
                list1 = list0;
                s1 = s2;
                break;
            }
            case "A_MPEG/L2": {
                s1 = "audio/mpeg-L2";
                list1 = null;
                v13 = 0x1000;
                v16 = -1;
                break;
            }
            case "A_MPEG/L3": {
                s1 = "audio/mpeg";
                list1 = null;
                v13 = 0x1000;
                v16 = -1;
                break;
            }
            case "A_MS/ACM": {
                j4.E e0 = new j4.E(this.codecPrivate);
                try {
                    int v1 = e0.readLittleEndianUnsignedShort();
                    if(v1 == 1) {
                        goto label_20;
                    }
                    else if(v1 == 0xFFFE) {
                        e0.setPosition(24);
                        if(e0.readLong() != h.e0.getMostSignificantBits() || e0.readLong() != h.e0.getLeastSignificantBits()) {
                            goto label_16;
                        }
                        else {
                            goto label_20;
                        }
                    }
                    else {
                        goto label_18;
                    }
                    break;
                }
                catch(ArrayIndexOutOfBoundsException unused_ex) {
                    throw new ParserException("Error parsing MS/ACM codec private");
                }
            label_16:
                v.w("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                goto label_23;
            label_18:
                v.w("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                goto label_23;
            label_20:
                v2 = Y.getPcmEncoding(this.audioBitDepth);
                if(v2 == 0) {
                    v.w("MatroskaExtractor", "Unsupported PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                label_23:
                    s1 = "audio/x-unknown";
                    list1 = null;
                    v13 = -1;
                    v16 = -1;
                    break;
                }
                else {
                    goto label_138;
                }
                break;
            }
            case "A_OPUS": {
                list0 = new ArrayList(3);
                ((ArrayList)list0).add(this.codecPrivate);
                ByteBuffer byteBuffer0 = ByteBuffer.allocate(8);
                ByteOrder byteOrder0 = ByteOrder.LITTLE_ENDIAN;
                ((ArrayList)list0).add(byteBuffer0.order(byteOrder0).putLong(this.codecDelayNs).array());
                ((ArrayList)list0).add(ByteBuffer.allocate(8).order(byteOrder0).putLong(this.seekPreRollNs).array());
                s2 = "audio/opus";
                v12 = 5760;
            label_171:
                v13 = v12;
                v16 = -1;
                list1 = list0;
                s1 = s2;
                break;
            }
            case "A_PCM/INT/LIT": {
                v2 = Y.getPcmEncoding(this.audioBitDepth);
                if(v2 == 0) {
                    v.w("MatroskaExtractor", "Unsupported PCM bit depth: " + this.audioBitDepth + ". Setting mimeType to audio/x-unknown");
                    s1 = "audio/x-unknown";
                    list1 = null;
                    v13 = -1;
                    v16 = -1;
                    break;
                }
                else {
                label_138:
                    v16 = v2;
                    s1 = "audio/raw";
                    list1 = null;
                    v13 = -1;
                }
                break;
            }
            case "A_TRUEHD": {
                this.trueHdSampleRechunker = new g();
                s1 = "audio/true-hd";
                list1 = null;
                v13 = -1;
                v16 = -1;
                break;
            }
            case "A_VORBIS": {
                try {
                    byte[] arr_b = this.codecPrivate;
                    if(arr_b[0] != 2) {
                        throw new ParserException("Error parsing vorbis codec private");
                    }
                    int v3 = 0;
                    int v4 = 1;
                    int v5;
                    while((v5 = arr_b[v4]) == -1) {
                        v3 += 0xFF;
                        ++v4;
                    }
                    int v6 = v4 + 1;
                    int v7 = v3 + v5;
                    int v8 = 0;
                    int v9;
                    while((v9 = arr_b[v6]) == -1) {
                        v8 += 0xFF;
                        ++v6;
                    }
                    if(arr_b[v6 + 1] != 1) {
                        throw new ParserException("Error parsing vorbis codec private");
                    }
                    byte[] arr_b1 = new byte[v7];
                    System.arraycopy(arr_b, v6 + 1, arr_b1, 0, v7);
                    int v10 = v6 + 1 + v7;
                    if(arr_b[v10] != 3) {
                        throw new ParserException("Error parsing vorbis codec private");
                    }
                    int v11 = v10 + (v8 + v9);
                    if(arr_b[v11] != 5) {
                        throw new ParserException("Error parsing vorbis codec private");
                    }
                    byte[] arr_b2 = new byte[arr_b.length - v11];
                    System.arraycopy(arr_b, v11, arr_b2, 0, arr_b.length - v11);
                    list0 = new ArrayList(2);
                    ((ArrayList)list0).add(arr_b1);
                    ((ArrayList)list0).add(arr_b2);
                    s2 = "audio/vorbis";
                    v12 = 0x2000;
                    goto label_171;
                }
                catch(ArrayIndexOutOfBoundsException unused_ex) {
                    throw new ParserException("Error parsing vorbis codec private");
                }
            }
            case "S_DVBSUB": {
                list1 = Collections.singletonList(new byte[]{this.codecPrivate[0], this.codecPrivate[1], this.codecPrivate[2], this.codecPrivate[3]});
                s1 = "application/dvbsubs";
                v13 = -1;
                v16 = -1;
                break;
            }
            case "S_HDMV/PGS": {
                s1 = "application/pgs";
                list1 = null;
                v13 = -1;
                v16 = -1;
                break;
            }
            case "S_TEXT/ASS": {
                s1 = "text/x-ssa";
                list1 = null;
                v13 = -1;
                v16 = -1;
                break;
            }
            case "S_TEXT/UTF8": {
                s1 = "application/x-subrip";
                list1 = null;
                v13 = -1;
                v16 = -1;
                break;
            }
            case "S_VOBSUB": {
                list1 = Collections.singletonList(this.codecPrivate);
                s1 = "application/vobsub";
                v13 = -1;
                v16 = -1;
                break;
            }
            case "V_AV1": {
                s1 = "video/av01";
                list1 = null;
                v13 = -1;
                v16 = -1;
                break;
            }
            case "V_MPEG2": {
                s1 = "video/mpeg2";
                list1 = null;
                v13 = -1;
                v16 = -1;
                break;
            }
            case "V_MPEG4/ISO/AP": 
            case "V_MPEG4/ISO/SP": {
                list0 = this.codecPrivate == null ? null : Collections.singletonList(this.codecPrivate);
                s2 = "video/mp4v-es";
                v13 = -1;
                v16 = -1;
                list1 = list0;
                s1 = s2;
                break;
            }
            case "V_MPEG4/ISO/ASP": {
                list0 = this.codecPrivate == null ? null : Collections.singletonList(this.codecPrivate);
                s2 = "video/mp4v-es";
                v13 = -1;
                v16 = -1;
                list1 = list0;
                s1 = s2;
                break;
            }
            case "V_MPEG4/ISO/AVC": {
                a a0 = a.parse(new j4.E(this.codecPrivate));
                list1 = a0.initializationData;
                this.nalUnitLengthFieldLength = a0.nalUnitLengthFieldLength;
                s1 = "video/avc";
                v13 = -1;
                v16 = -1;
                break;
            }
            case "V_MPEGH/ISO/HEVC": {
                e e2 = e.parse(new j4.E(this.codecPrivate));
                list1 = e2.initializationData;
                this.nalUnitLengthFieldLength = e2.nalUnitLengthFieldLength;
                s1 = "video/hevc";
                v13 = -1;
                v16 = -1;
                break;
            }
            case "V_MS/VFW/FOURCC": {
                j4.E e1 = new j4.E(this.codecPrivate);
                try {
                    e1.skipBytes(16);
                    long v14 = e1.readLittleEndianUnsignedInt();
                    if(v14 == 1482049860L) {
                        goto label_93;
                    }
                    else if(v14 == 0x33363248L) {
                        pair0 = new Pair("video/3gpp", null);
                    }
                    else {
                        if(v14 == 0x31435657L) {
                            int v15 = e1.getPosition() + 20;
                            byte[] arr_b3 = e1.data;
                            while(true) {
                                if(v15 >= arr_b3.length - 4) {
                                    throw new ParserException("Failed to find FourCC VC1 initialization data");
                                }
                                if(arr_b3[v15] == 0 && arr_b3[v15 + 1] == 0 && arr_b3[v15 + 2] == 1 && arr_b3[v15 + 3] == 15) {
                                    break;
                                }
                                ++v15;
                            }
                            pair0 = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(arr_b3, v15, arr_b3.length)));
                            goto label_96;
                        }
                        goto label_90;
                    }
                    goto label_96;
                }
                catch(ArrayIndexOutOfBoundsException unused_ex) {
                    throw new ParserException("Error parsing FourCC private data");
                }
            label_90:
                v.w("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                pair0 = new Pair("video/x-unknown", null);
                goto label_96;
                try {
                label_93:
                    pair0 = new Pair("video/divx", null);
                }
                catch(ArrayIndexOutOfBoundsException unused_ex) {
                    throw new ParserException("Error parsing FourCC private data");
                }
            label_96:
                s2 = (String)pair0.first;
                list0 = (List)pair0.second;
                v13 = -1;
                v16 = -1;
                list1 = list0;
                s1 = s2;
                break;
            }
            case "V_THEORA": {
                list1 = null;
                v13 = -1;
                v16 = -1;
                break;
            }
            case "V_VP8": {
                s1 = "video/x-vnd.on2.vp8";
                list1 = null;
                v13 = -1;
                v16 = -1;
                break;
            }
            case "V_VP9": {
                s1 = "video/x-vnd.on2.vp9";
                list1 = null;
                v13 = -1;
                v16 = -1;
                break;
            }
            default: {
                throw new ParserException("Unrecognized codec identifier.");
            }
        }
        boolean z = this.flagDefault;
        if(z.isAudio(s1)) {
            format0 = Format.createAudioSampleFormat(Integer.toString(v), s1, null, -1, v13, this.channelCount, this.sampleRate, v16, list1, this.drmInitData, z, this.a);
            v17 = 1;
        }
        else if(z.isVideo(s1)) {
            if(this.displayUnit == 0) {
                this.displayWidth = this.displayWidth == -1 ? this.width : this.displayWidth;
                this.displayHeight = this.displayHeight == -1 ? this.height : this.displayHeight;
            }
            int v18 = this.displayWidth;
            if(v18 == -1) {
                f = -1.0f;
            }
            else {
                int v19 = this.displayHeight;
                f = v19 == -1 ? -1.0f : ((float)(this.height * v18)) / ((float)(this.width * v19));
            }
            if(this.hasColorInfo) {
                if(this.primaryRChromaticityX == -1.0f || this.primaryRChromaticityY == -1.0f || this.primaryGChromaticityX == -1.0f || this.primaryGChromaticityY == -1.0f || this.primaryBChromaticityX == -1.0f || this.primaryBChromaticityY == -1.0f || this.whitePointChromaticityX == -1.0f || this.whitePointChromaticityY == -1.0f || this.maxMasteringLuminance == -1.0f || this.minMasteringLuminance == -1.0f) {
                    arr_b4 = null;
                }
                else {
                    arr_b4 = new byte[25];
                    ByteBuffer byteBuffer1 = ByteBuffer.wrap(arr_b4).order(ByteOrder.LITTLE_ENDIAN);
                    byteBuffer1.put(0);
                    byteBuffer1.putShort(((short)(((int)(this.primaryRChromaticityX * 50000.0f + 0.5f)))));
                    byteBuffer1.putShort(((short)(((int)(this.primaryRChromaticityY * 50000.0f + 0.5f)))));
                    byteBuffer1.putShort(((short)(((int)(this.primaryGChromaticityX * 50000.0f + 0.5f)))));
                    byteBuffer1.putShort(((short)(((int)(this.primaryGChromaticityY * 50000.0f + 0.5f)))));
                    byteBuffer1.putShort(((short)(((int)(this.primaryBChromaticityX * 50000.0f + 0.5f)))));
                    byteBuffer1.putShort(((short)(((int)(this.primaryBChromaticityY * 50000.0f + 0.5f)))));
                    byteBuffer1.putShort(((short)(((int)(this.whitePointChromaticityX * 50000.0f + 0.5f)))));
                    byteBuffer1.putShort(((short)(((int)(this.whitePointChromaticityY * 50000.0f + 0.5f)))));
                    byteBuffer1.putShort(((short)(((int)(this.maxMasteringLuminance + 0.5f)))));
                    byteBuffer1.putShort(((short)(((int)(this.minMasteringLuminance + 0.5f)))));
                    byteBuffer1.putShort(((short)this.maxContentLuminance));
                    byteBuffer1.putShort(((short)this.maxFrameAverageLuminance));
                }
                colorInfo0 = new ColorInfo(this.colorSpace, this.colorRange, this.colorTransfer, arr_b4);
            }
            else {
                colorInfo0 = null;
            }
            if("htc_video_rotA-000".equals(this.name)) {
                v20 = 0;
            }
            else if("htc_video_rotA-090".equals(this.name)) {
                v20 = 90;
            }
            else if("htc_video_rotA-180".equals(this.name)) {
                v20 = 180;
            }
            else {
                v20 = "htc_video_rotA-270".equals(this.name) ? 270 : -1;
            }
            if(this.projectionType != 0 || Float.compare(this.projectionPoseYaw, 0.0f) != 0 || Float.compare(this.projectionPosePitch, 0.0f) != 0) {
                v21 = v20;
            }
            else if(Float.compare(this.projectionPoseRoll, 0.0f) == 0) {
                v21 = 0;
            }
            else if(Float.compare(this.projectionPosePitch, 90.0f) == 0) {
                v21 = 90;
            }
            else if(Float.compare(this.projectionPosePitch, -180.0f) == 0 || Float.compare(this.projectionPosePitch, 180.0f) == 0) {
                v21 = 180;
            }
            else if(Float.compare(this.projectionPosePitch, -90.0f) == 0) {
                v21 = 270;
            }
            else {
                v21 = v20;
            }
            format0 = Format.createVideoSampleFormat(Integer.toString(v), s1, null, -1, v13, this.width, this.height, -1.0f, list1, v21, f, this.projectionData, this.stereoMode, colorInfo0, this.drmInitData);
            v17 = 2;
        }
        else {
            if("application/x-subrip".equals(s1)) {
                format0 = Format.createTextSampleFormat(Integer.toString(v), s1, z, this.a, this.drmInitData);
            }
            else if("text/x-ssa".equals(s1)) {
                ArrayList arrayList0 = new ArrayList(2);
                arrayList0.add(h.c0);
                arrayList0.add(this.codecPrivate);
                format0 = Format.createTextSampleFormat(Integer.toString(v), s1, null, -1, z, this.a, -1, this.drmInitData, 0x7FFFFFFFFFFFFFFFL, arrayList0);
            }
            else {
                if(!"application/vobsub".equals(s1) && !"application/pgs".equals(s1) && !"application/dvbsubs".equals(s1)) {
                    throw new ParserException("Unexpected MIME type.");
                }
                format0 = Format.createImageSampleFormat(Integer.toString(v), s1, null, -1, z, list1, this.a, this.drmInitData);
            }
            v17 = 3;
        }
        F f1 = o0.track(this.number, v17);
        this.output = f1;
        f1.format(format0);
    }

    public void outputPendingSampleMetadata() {
        g g0 = this.trueHdSampleRechunker;
        if(g0 != null) {
            g0.outputPendingSampleMetadata(this);
        }
    }

    public void reset() {
        g g0 = this.trueHdSampleRechunker;
        if(g0 != null) {
            g0.reset();
        }
    }
}

