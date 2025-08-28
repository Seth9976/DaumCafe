package H3;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import j4.E;
import j4.Y;
import j4.a;
import j4.v;
import x3.j;
import x3.n;

public abstract class g {
    public static e peek(n n0) {
        a.checkNotNull(n0);
        E e0 = new E(16);
        if(f.peek(n0, e0).id != 1380533830) {
            return null;
        }
        ((j)n0).peekFully(e0.data, 0, 4);
        e0.setPosition(0);
        int v = e0.readInt();
        if(v != 0x57415645) {
            v.e("WavHeaderReader", "Unsupported RIFF format: " + v);
            return null;
        }
        f f0;
        for(f0 = f.peek(((j)n0), e0); f0.id != 0x666D7420; f0 = f.peek(((j)n0), e0)) {
            ((j)n0).advancePeekPosition(((int)f0.size));
        }
        a.checkState(f0.size >= 16L);
        ((j)n0).peekFully(e0.data, 0, 16);
        e0.setPosition(0);
        int v1 = e0.readLittleEndianUnsignedShort();
        int v2 = e0.readLittleEndianUnsignedShort();
        int v3 = e0.readLittleEndianUnsignedIntToInt();
        int v4 = e0.readLittleEndianUnsignedIntToInt();
        int v5 = e0.readLittleEndianUnsignedShort();
        int v6 = e0.readLittleEndianUnsignedShort();
        int v7 = ((int)f0.size) - 16;
        if(v7 > 0) {
            byte[] arr_b = new byte[v7];
            ((j)n0).peekFully(arr_b, 0, v7);
            return new e(v1, v2, v3, v4, v5, v6, arr_b);
        }
        return new e(v1, v2, v3, v4, v5, v6, Y.EMPTY_BYTE_ARRAY);
    }

    public static Pair skipToData(n n0) {
        a.checkNotNull(n0);
        ((j)n0).resetPeekPosition();
        E e0 = new E(8);
        f f0;
        for(f0 = f.peek(((j)n0), e0); true; f0 = f.peek(((j)n0), e0)) {
            switch(f0.id) {
                case 1684108385: {
                    ((j)n0).skipFully(8);
                    long v = ((j)n0).getPosition();
                    long v1 = f0.size + v;
                    long v2 = ((j)n0).getLength();
                    if(v2 != -1L && v1 > v2) {
                        v.w("WavHeaderReader", "Data exceeds input length: " + v1 + ", " + v2);
                        v1 = v2;
                    }
                    return Pair.create(v, v1);
                }
                case 1380533830: 
                case 0x666D7420: {
                    break;
                }
                default: {
                    v.w("WavHeaderReader", "Ignoring unknown WAV chunk: " + f0.id);
                    break;
                }
            }
            long v3 = f0.id == 1380533830 ? 12L : f0.size + 8L;
            if(v3 > 0x7FFFFFFFL) {
                break;
            }
            ((j)n0).skipFully(((int)v3));
        }
        throw new ParserException("Chunk is too large (~2GB+) to skip; id: " + f0.id);
    }
}

