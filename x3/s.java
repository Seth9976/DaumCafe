package x3;

import com.google.android.exoplayer2.ParserException;
import j4.E;
import j4.Y;
import j4.q;

public abstract class s {
    public static boolean checkAndReadFrameHeader(E e0, q q0, int v, r r0) {
        long v6;
        int v1 = e0.getPosition();
        long v2 = e0.readUnsignedInt();
        if(Long.compare(v2 >>> 16, v) != 0) {
            return false;
        }
        boolean z = Long.compare(v2 >>> 16 & 1L, 1L) == 0;
        int v3 = (int)(v2 >> 8 & 15L);
        int v4 = (int)(15L & v2 >> 4);
        int v5 = (int)(v2 >> 1 & 7L);
        if(v4 > 7) {
            if(v4 <= 10 && q0.channels == 2) {
            label_12:
                if((v5 == 0 || v5 == q0.bitsPerSampleLookupKey) && (v2 & 1L) != 1L) {
                    try {
                        v6 = e0.readUtf8EncodedLong();
                        if(!z) {
                            goto label_15;
                        }
                        goto label_16;
                    }
                    catch(NumberFormatException unused_ex) {
                        return false;
                    }
                label_15:
                    v6 *= (long)q0.maxBlockSizeSamples;
                label_16:
                    r0.sampleNumber = v6;
                    int v7 = s.readFrameBlockSizeSamplesFromKey(e0, ((int)(v2 >> 12 & 15L)));
                    if(v7 != -1 && v7 <= q0.maxBlockSizeSamples) {
                        int v8 = q0.sampleRate;
                        if(v3 == 0) {
                            return e0.readUnsignedByte() == Y.crc8(e0.data, v1, e0.getPosition() - 1, 0);
                        }
                        if(v3 <= 11) {
                            return v3 == q0.sampleRateLookupKey ? e0.readUnsignedByte() == Y.crc8(e0.data, v1, e0.getPosition() - 1, 0) : false;
                        }
                        if(v3 == 12) {
                            return e0.readUnsignedByte() * 1000 == v8 ? e0.readUnsignedByte() == Y.crc8(e0.data, v1, e0.getPosition() - 1, 0) : false;
                        }
                        if(v3 <= 14) {
                            int v9 = e0.readUnsignedShort();
                            if(v3 == 14) {
                                v9 *= 10;
                            }
                            return v9 == v8 ? e0.readUnsignedByte() == Y.crc8(e0.data, v1, e0.getPosition() - 1, 0) : false;
                        }
                    }
                }
            }
        }
        else if(v4 == q0.channels - 1) {
            goto label_12;
        }
        return false;
    }

    public static boolean checkFrameHeaderFromPeek(n n0, q q0, int v, r r0) {
        long v1 = ((j)n0).getPeekPosition();
        byte[] arr_b = new byte[2];
        ((j)n0).peekFully(arr_b, 0, 2);
        if(((arr_b[0] & 0xFF) << 8 | arr_b[1] & 0xFF) != v) {
            ((j)n0).resetPeekPosition();
            ((j)n0).advancePeekPosition(((int)(v1 - ((j)n0).getPosition())));
            return false;
        }
        E e0 = new E(16);
        System.arraycopy(arr_b, 0, e0.data, 0, 2);
        e0.setLimit(p.peekToLength(((j)n0), e0.data, 2, 14));
        ((j)n0).resetPeekPosition();
        ((j)n0).advancePeekPosition(((int)(v1 - ((j)n0).getPosition())));
        return s.checkAndReadFrameHeader(e0, q0, v, r0);
    }

    public static long getFirstSampleNumber(n n0, q q0) {
        long v;
        ((j)n0).resetPeekPosition();
        boolean z = true;
        ((j)n0).advancePeekPosition(1);
        byte[] arr_b = new byte[1];
        ((j)n0).peekFully(arr_b, 0, 1);
        if((arr_b[0] & 1) != 1) {
            z = false;
        }
        ((j)n0).advancePeekPosition(2);
        E e0 = new E((z ? 7 : 6));
        e0.setLimit(p.peekToLength(((j)n0), e0.data, 0, (z ? 7 : 6)));
        ((j)n0).resetPeekPosition();
        r r0 = new r();
        try {
            v = e0.readUtf8EncodedLong();
        }
        catch(NumberFormatException unused_ex) {
            throw new ParserException();
        }
        if(!z) {
            v *= (long)q0.maxBlockSizeSamples;
        }
        r0.sampleNumber = v;
        return v;
    }

    public static int readFrameBlockSizeSamplesFromKey(E e0, int v) {
        switch(v) {
            case 1: {
                return 0xC0;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                return 0x240 << v - 2;
            }
            case 6: {
                return e0.readUnsignedByte() + 1;
            }
            case 7: {
                return e0.readUnsignedShort() + 1;
            }
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 15: {
                return 0x100 << v - 8;
            }
            default: {
                return -1;
            }
        }
    }
}

