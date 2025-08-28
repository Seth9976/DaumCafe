package v2;

import com.airbnb.lottie.j;
import com.airbnb.lottie.parser.moshi.JsonReader.Token;
import com.airbnb.lottie.parser.moshi.b;
import java.util.ArrayList;
import r2.e;
import r2.i;
import r2.o;

public abstract class a {
    public static final com.airbnb.lottie.parser.moshi.a a;

    static {
        a.a = com.airbnb.lottie.parser.moshi.a.of(new String[]{"k", "x", "y"});
    }

    public static o a(b b0, j j0) {
        b0.beginObject();
        o o0 = null;
        r2.b b1 = null;
        boolean z = false;
        r2.b b2 = null;
        while(b0.peek() != JsonReader.Token.END_OBJECT) {
            switch(b0.selectName(a.a)) {
                case 0: {
                    o0 = a.parse(b0, j0);
                    continue;
                }
                case 1: {
                    if(b0.peek() == JsonReader.Token.STRING) {
                        b0.skipValue();
                        break;
                    }
                    else {
                        b2 = d.parseFloat(b0, j0);
                        continue;
                    }
                    goto label_17;
                }
                case 2: {
                label_17:
                    if(b0.peek() == JsonReader.Token.STRING) {
                        b0.skipValue();
                    }
                    else {
                        goto label_21;
                    }
                    break;
                }
                default: {
                    b0.skipName();
                    b0.skipValue();
                    continue;
                }
            }
            z = true;
            continue;
        label_21:
            b1 = d.parseFloat(b0, j0);
        }
        b0.endObject();
        if(z) {
            j0.addWarning("Lottie doesn\'t support expressions.");
        }
        return o0 != null ? o0 : new i(b2, b1);
    }

    public static e parse(b b0, j j0) {
        ArrayList arrayList0 = new ArrayList();
        if(b0.peek() == JsonReader.Token.BEGIN_ARRAY) {
            b0.beginArray();
            while(b0.hasNext()) {
                boolean z = b0.peek() == JsonReader.Token.BEGIN_OBJECT;
                arrayList0.add(new o2.o(j0, u.b(b0, j0, w2.j.dpScale(), A.INSTANCE, z, false)));
            }
            b0.endArray();
            v.setEndFrames(arrayList0);
            return new e(arrayList0);
        }
        arrayList0.add(new x2.a(t.b(b0, w2.j.dpScale())));
        return new e(arrayList0);
    }
}

