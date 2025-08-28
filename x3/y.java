package x3;

public final class y {
    public static final int MAX_FRAME_SIZE_BYTES = 0x1000;
    public static final String[] a;
    public static final int[] b;
    public int bitrate;
    public static final int[] c;
    public int channels;
    public static final int[] d;
    public static final int[] e;
    public static final int[] f;
    public int frameSize;
    public static final int[] g;
    public String mimeType;
    public int sampleRate;
    public int samplesPerFrame;
    public int version;

    static {
        y.a = new String[]{"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
        y.b = new int[]{44100, 48000, 32000};
        y.c = new int[]{32000, 0xFA00, 96000, 0x1F400, 160000, 192000, 224000, 256000, 288000, 320000, 0x55F00, 384000, 416000, 448000};
        y.d = new int[]{32000, 48000, 56000, 0xFA00, 80000, 96000, 112000, 0x1F400, 144000, 160000, 176000, 192000, 224000, 256000};
        y.e = new int[]{32000, 48000, 56000, 0xFA00, 80000, 96000, 112000, 0x1F400, 160000, 192000, 224000, 256000, 320000, 384000};
        y.f = new int[]{32000, 40000, 48000, 56000, 0xFA00, 80000, 96000, 112000, 0x1F400, 160000, 192000, 224000, 256000, 320000};
        y.g = new int[]{8000, 16000, 24000, 32000, 40000, 48000, 56000, 0xFA00, 80000, 96000, 112000, 0x1F400, 144000, 160000};
    }

    public y() {
        super();
    }

    public static int getFrameSampleCount(int v) {
        if((v & 0xFFE00000) != 0xFFE00000) {
            return -1;
        }
        int v1 = v >>> 19 & 3;
        if(v1 == 1) {
            return -1;
        }
        int v2 = v >>> 17 & 3;
        if(v2 == 0) {
            return -1;
        }
        if((v >>> 12 & 15) != 0 && (v >>> 12 & 15) != 15 && (v >>> 10 & 3) != 3) {
            switch(v2) {
                case 1: {
                    return v1 == 3 ? 0x480 : 0x240;
                }
                case 2: {
                    return 0x480;
                }
                case 3: {
                    return 0x180;
                }
                default: {
                    throw new IllegalArgumentException();
                }
            }
        }
        return -1;
    }

    public static int getFrameSize(int v) {
        int v7;
        if((v & 0xFFE00000) != 0xFFE00000) {
            return -1;
        }
        int v1 = v >>> 19 & 3;
        if(v1 == 1) {
            return -1;
        }
        int v2 = v >>> 17 & 3;
        if(v2 == 0) {
            return -1;
        }
        int v3 = v >>> 12 & 15;
        if(v3 != 0 && v3 != 15) {
            int v4 = v >>> 10 & 3;
            if(v4 == 3) {
                return -1;
            }
            int v5 = y.b[v4];
            if(v1 == 2) {
                v5 /= 2;
            }
            else if(v1 == 0) {
                v5 /= 4;
            }
            int v6 = v >>> 9 & 1;
            if(v2 == 3) {
                return v1 == 3 ? (y.c[v3 - 1] * 12 / v5 + v6) * 4 : (y.d[v3 - 1] * 12 / v5 + v6) * 4;
            }
            if(v1 != 3) {
                v7 = y.g[v3 - 1];
            }
            else if(v2 == 2) {
                v7 = y.e[v3 - 1];
            }
            else {
                v7 = y.f[v3 - 1];
            }
            int v8 = 0x90;
            if(v1 == 3) {
                return v7 * 0x90 / v5 + v6;
            }
            if(v2 == 1) {
                v8 = 72;
            }
            return v8 * v7 / v5 + v6;
        }
        return -1;
    }

    public static boolean populateHeader(int v, y y0) {
        int v10;
        int v9;
        if((v & 0xFFE00000) != 0xFFE00000) {
            return false;
        }
        int v1 = v >>> 19 & 3;
        if(v1 == 1) {
            return false;
        }
        int v2 = v >>> 17 & 3;
        if(v2 == 0) {
            return false;
        }
        int v3 = v >>> 12 & 15;
        if(v3 != 0 && v3 != 15) {
            int v4 = v >>> 10 & 3;
            if(v4 == 3) {
                return false;
            }
            int v5 = y.b[v4];
            int v6 = 2;
            if(v1 == 2) {
                v5 /= 2;
            }
            else if(v1 == 0) {
                v5 /= 4;
            }
            int v7 = v >>> 9 & 1;
            int v8 = 0x480;
            switch(v2) {
                case 1: {
                    if(v1 != 3) {
                        v8 = 0x240;
                    }
                    break;
                }
                case 2: {
                    break;
                }
                case 3: {
                    v8 = 0x180;
                    break;
                }
                default: {
                    throw new IllegalArgumentException();
                }
            }
            if(v2 == 3) {
                v9 = v1 == 3 ? y.c[v3 - 1] : y.d[v3 - 1];
                v10 = (v9 * 12 / v5 + v7) * 4;
            }
            else if(v1 == 3) {
                v9 = v2 == 2 ? y.e[v3 - 1] : y.f[v3 - 1];
                v10 = v9 * 0x90 / v5 + v7;
            }
            else {
                v9 = y.g[v3 - 1];
                v10 = (v2 == 1 ? 72 : 0x90) * v9 / v5 + v7;
            }
            String s = y.a[3 - v2];
            if((v >> 6 & 3) == 3) {
                v6 = 1;
            }
            y0.version = v1;
            y0.mimeType = s;
            y0.frameSize = v10;
            y0.sampleRate = v5;
            y0.channels = v6;
            y0.bitrate = v9;
            y0.samplesPerFrame = v8;
            return true;
        }
        return false;
    }
}

