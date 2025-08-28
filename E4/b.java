package e4;

import W3.c;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import j4.E;
import j4.Y;
import java.util.ArrayList;
import java.util.Collections;

public final class b extends c {
    public final E o;
    public final e p;

    public b() {
        super("Mp4WebvttDecoder");
        this.o = new E();
        this.p = new e();
    }

    @Override  // W3.c
    public final W3.e c(byte[] arr_b, int v, boolean z) {
        E e0 = this.o;
        e0.reset(arr_b, v);
        ArrayList arrayList0 = new ArrayList();
        while(e0.bytesLeft() > 0) {
            if(e0.bytesLeft() < 8) {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int v1 = e0.readInt();
            if(e0.readInt() == 0x76747463) {
                int v2 = v1 - 8;
                e e1 = this.p;
                e1.reset();
                while(v2 > 0) {
                    if(v2 < 8) {
                        throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
                    }
                    int v3 = e0.readInt();
                    int v4 = e0.readInt();
                    String s = Y.fromUtf8Bytes(e0.data, e0.getPosition(), v3 - 8);
                    e0.skipBytes(v3 - 8);
                    v2 = v2 - 8 - (v3 - 8);
                    if(v4 == 1937011815) {
                        i.c(s, e1);
                    }
                    else if(v4 == 0x7061796C) {
                        i.d(null, s.trim(), e1, Collections.emptyList());
                    }
                }
                arrayList0.add(e1.build());
            }
            else {
                e0.skipBytes(v1 - 8);
            }
        }
        return new e4.c(arrayList0);
    }
}

