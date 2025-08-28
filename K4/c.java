package k4;

import j4.E;

public final class c {
    public final String codecs;
    public final int level;
    public final int profile;

    public c(int v, int v1, String s) {
        super();
        this.profile = v;
        this.level = v1;
        this.codecs = s;
    }

    public static c parse(E e0) {
        e0.skipBytes(2);
        int v = e0.readUnsignedByte();
        int v1 = e0.readUnsignedByte() >> 3 & 0x1F | (v & 1) << 5;
        if(v >> 1 != 4 && v >> 1 != 5) {
            switch(v >> 1) {
                case 7: {
                    break;
                }
                case 8: {
                    return new c(v >> 1, v1, "hev1.0" + (v >> 1) + ".0" + v1);
                }
                case 9: {
                    return new c(v >> 1, v1, "avc3.0" + (v >> 1) + ".0" + v1);
                }
                default: {
                    return null;
                }
            }
        }
        return new c(v >> 1, v1, "dvhe.0" + (v >> 1) + ".0" + v1);
    }
}

