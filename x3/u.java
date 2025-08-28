package x3;

import N3.i;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import j4.D;
import j4.E;
import j4.p;
import j4.q;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;

public abstract class u {
    public static boolean checkAndPeekStreamMarker(n n0) {
        E e0 = new E(4);
        ((j)n0).peekFully(e0.data, 0, 4);
        return e0.readUnsignedInt() == 0x664C6143L;
    }

    public static int getFrameStartMarker(n n0) {
        ((j)n0).resetPeekPosition();
        E e0 = new E(2);
        ((j)n0).peekFully(e0.data, 0, 2);
        int v = e0.readUnsignedShort();
        if(v >> 2 == 0x3FFE) {
            ((j)n0).resetPeekPosition();
            return v;
        }
        ((j)n0).resetPeekPosition();
        throw new ParserException("First frame does not start with sync code.");
    }

    public static Metadata peekId3Metadata(n n0, boolean z) {
        Metadata metadata0 = new x().peekId3Data(n0, (z ? null : i.NO_FRAMES_PREDICATE));
        return metadata0 == null || metadata0.length() == 0 ? null : metadata0;
    }

    public static Metadata readId3Metadata(n n0, boolean z) {
        ((j)n0).resetPeekPosition();
        long v = ((j)n0).getPeekPosition();
        Metadata metadata0 = u.peekId3Metadata(((j)n0), z);
        ((j)n0).skipFully(((int)(((j)n0).getPeekPosition() - v)));
        return metadata0;
    }

    public static boolean readMetadataBlock(n n0, t t0) {
        ((j)n0).resetPeekPosition();
        D d0 = new D(new byte[4]);
        ((j)n0).peekFully(d0.data, 0, 4);
        boolean z = d0.readBit();
        int v = d0.readBits(7);
        int v1 = d0.readBits(24);
        if(v == 0) {
            byte[] arr_b = new byte[38];
            ((j)n0).readFully(arr_b, 0, 38);
            t0.flacStreamMetadata = new q(arr_b, 4);
            return z;
        }
        q q0 = t0.flacStreamMetadata;
        if(q0 != null) {
            switch(v) {
                case 3: {
                    E e0 = new E(v1 + 4);
                    ((j)n0).readFully(e0.data, 0, v1 + 4);
                    t0.flacStreamMetadata = q0.copyWithSeekTable(u.readSeekTableMetadataBlock(e0));
                    return z;
                }
                case 4: {
                    E e1 = new E(v1 + 4);
                    ((j)n0).readFully(e1.data, 0, v1 + 4);
                    e1.skipBytes(4);
                    t0.flacStreamMetadata = q0.copyWithVorbisComments(Arrays.asList(L.readVorbisCommentHeader(e1, false, false).comments));
                    return z;
                }
                case 6: {
                    E e2 = new E(v1 + 4);
                    ((j)n0).readFully(e2.data, 0, v1 + 4);
                    e2.skipBytes(4);
                    int v2 = e2.readInt();
                    String s = e2.readString(e2.readInt(), Charset.forName("US-ASCII"));
                    String s1 = e2.readString(e2.readInt());
                    int v3 = e2.readInt();
                    int v4 = e2.readInt();
                    int v5 = e2.readInt();
                    int v6 = e2.readInt();
                    int v7 = e2.readInt();
                    byte[] arr_b1 = new byte[v7];
                    e2.readBytes(arr_b1, 0, v7);
                    t0.flacStreamMetadata = q0.copyWithPictureFrames(Collections.singletonList(new PictureFrame(v2, s, s1, v3, v4, v5, v6, arr_b1)));
                    return z;
                }
                default: {
                    ((j)n0).skipFully(v1 + 4);
                    return z;
                }
            }
        }
        throw new IllegalArgumentException();
    }

    public static p readSeekTableMetadataBlock(E e0) {
        e0.skipBytes(1);
        int v = e0.readUnsignedInt24();
        int v1 = e0.getPosition();
        long[] arr_v = new long[v / 18];
        long[] arr_v1 = new long[v / 18];
        for(int v2 = 0; v2 < v / 18; ++v2) {
            long v3 = e0.readLong();
            if(v3 == -1L) {
                arr_v = Arrays.copyOf(arr_v, v2);
                arr_v1 = Arrays.copyOf(arr_v1, v2);
                break;
            }
            arr_v[v2] = v3;
            arr_v1[v2] = e0.readLong();
            e0.skipBytes(2);
        }
        e0.skipBytes(((int)(((long)(v1 + v)) - ((long)e0.getPosition()))));
        return new p(arr_v, arr_v1);
    }

    public static void readStreamMarker(n n0) {
        E e0 = new E(4);
        ((j)n0).readFully(e0.data, 0, 4);
        if(e0.readUnsignedInt() != 0x664C6143L) {
            throw new ParserException("Failed to read FLAC stream marker.");
        }
    }
}

