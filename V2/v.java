package v2;

import com.airbnb.lottie.j;
import com.airbnb.lottie.parser.moshi.JsonReader.Token;
import com.airbnb.lottie.parser.moshi.a;
import com.airbnb.lottie.parser.moshi.b;
import java.util.ArrayList;
import java.util.List;
import o2.o;

public abstract class v {
    public static final a a;

    static {
        v.a = a.of(new String[]{"k"});
    }

    public static ArrayList a(b b0, j j0, float f, N n0, boolean z) {
        ArrayList arrayList0 = new ArrayList();
        if(b0.peek() == JsonReader.Token.STRING) {
            j0.addWarning("Lottie doesn\'t support expressions.");
            return arrayList0;
        }
        b0.beginObject();
        while(b0.hasNext()) {
            if(b0.selectName(v.a) != 0) {
                b0.skipValue();
            }
            else if(b0.peek() == JsonReader.Token.BEGIN_ARRAY) {
                b0.beginArray();
                if(b0.peek() == JsonReader.Token.NUMBER) {
                    arrayList0.add(u.b(b0, j0, f, n0, false, z));
                }
                else {
                    while(b0.hasNext()) {
                        arrayList0.add(u.b(b0, j0, f, n0, true, z));
                    }
                }
                b0.endArray();
            }
            else {
                arrayList0.add(u.b(b0, j0, f, n0, false, z));
            }
        }
        b0.endObject();
        v.setEndFrames(arrayList0);
        return arrayList0;
    }

    public static void setEndFrames(List list0) {
        int v = list0.size();
        int v1 = 0;
        while(v1 < v - 1) {
            x2.a a0 = (x2.a)list0.get(v1);
            ++v1;
            x2.a a1 = (x2.a)list0.get(v1);
            a0.endFrame = a1.startFrame;
            if(a0.endValue == null) {
                Object object0 = a1.startValue;
                if(object0 != null) {
                    a0.endValue = object0;
                    if(a0 instanceof o) {
                        ((o)a0).createPath();
                    }
                }
            }
        }
        x2.a a2 = (x2.a)list0.get(v - 1);
        if((a2.startValue == null || a2.endValue == null) && list0.size() > 1) {
            list0.remove(a2);
        }
    }
}

