package x3;

import N3.g;
import N3.i;
import com.google.android.exoplayer2.metadata.Metadata;
import j4.E;
import java.io.EOFException;

public final class x {
    public final E a;

    public x() {
        super();
        this.a = new E(10);
    }

    public Metadata peekId3Data(n n0, g g0) {
        j j0;
        E e0 = this.a;
        Metadata metadata0 = null;
        int v;
        for(v = 0; true; v += v2) {
            try {
                byte[] arr_b = e0.data;
                j0 = (j)n0;
                j0.peekFully(arr_b, 0, 10);
            }
            catch(EOFException unused_ex) {
                break;
            }
            e0.setPosition(0);
            if(e0.readUnsignedInt24() != 4801587) {
                break;
            }
            e0.skipBytes(3);
            int v1 = e0.readSynchSafeInt();
            int v2 = v1 + 10;
            if(metadata0 == null) {
                byte[] arr_b1 = new byte[v2];
                System.arraycopy(e0.data, 0, arr_b1, 0, 10);
                j0.peekFully(arr_b1, 10, v1);
                metadata0 = new i(g0).decode(arr_b1, v2);
            }
            else {
                j0.advancePeekPosition(v1);
            }
        }
        ((j)n0).resetPeekPosition();
        ((j)n0).advancePeekPosition(v);
        return metadata0;
    }
}

