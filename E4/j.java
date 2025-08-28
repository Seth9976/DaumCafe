package e4;

import W3.c;
import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import j4.E;
import java.util.ArrayList;

public final class j extends c {
    public final i o;
    public final E p;
    public final e q;
    public final a r;
    public final ArrayList s;

    public j() {
        super("WebvttDecoder");
        this.o = new i();
        this.p = new E();
        this.q = new e();
        this.r = new a();
        this.s = new ArrayList();
    }

    @Override  // W3.c
    public final W3.e c(byte[] arr_b, int v, boolean z) {
        E e0 = this.p;
        e0.reset(arr_b, v);
        e e1 = this.q;
        e1.reset();
        ArrayList arrayList0 = this.s;
        arrayList0.clear();
        try {
            k.validateWebvttHeaderLine(e0);
        }
        catch(ParserException parserException0) {
            throw new SubtitleDecoderException(parserException0);
        }
        while(!TextUtils.isEmpty(e0.readLine())) {
        }
        ArrayList arrayList1 = new ArrayList();
        while(true) {
            int v1 = 0;
            int v2 = -1;
            while(v2 == -1) {
                v1 = e0.getPosition();
                String s = e0.readLine();
                if(s == null) {
                    v2 = 0;
                }
                else if("STYLE".equals(s)) {
                    v2 = 2;
                }
                else {
                    v2 = s.startsWith("NOTE") ? 1 : 3;
                }
            }
            e0.setPosition(v1);
            switch(v2) {
                case 0: {
                    return new l(arrayList1);
                }
                case 1: {
                    while(!TextUtils.isEmpty(e0.readLine())) {
                    }
                    break;
                }
                case 2: {
                    if(!arrayList1.isEmpty()) {
                        throw new SubtitleDecoderException("A style block was found after the first cue.");
                    }
                    e0.readLine();
                    arrayList0.addAll(this.r.parseBlock(e0));
                    break;
                }
                case 3: {
                    if(!this.o.parseCue(e0, e1, arrayList0)) {
                        break;
                    }
                    arrayList1.add(e1.build());
                    e1.reset();
                }
            }
        }
    }
}

