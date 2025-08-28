package v2;

import android.graphics.Rect;
import androidx.collection.A0;
import androidx.collection.G;
import com.airbnb.lottie.E;
import com.airbnb.lottie.j;
import com.airbnb.lottie.model.layer.Layer.LayerType;
import com.airbnb.lottie.parser.moshi.a;
import com.airbnb.lottie.parser.moshi.b;
import java.util.ArrayList;
import java.util.HashMap;
import q2.c;
import s2.p;
import t2.g;
import w2.d;

public final class y {
    public static final a a;
    public static final a b;
    public static final a c;
    public static final a d;

    static {
        y.a = a.of(new String[]{"w", "h", "ip", "op", "fr", "v", "layers", "assets", "fonts", "chars", "markers"});
        y.b = a.of(new String[]{"id", "layers", "w", "h", "p", "u"});
        y.c = a.of(new String[]{"list"});
        y.d = a.of(new String[]{"cm", "tm", "dr"});
    }

    public y() {
        super();
    }

    public static j parse(b b0) {
        float f5;
        A0 a01;
        float f4;
        float f12;
        float f7;
        A0 a03;
        A0 a02;
        float f = w2.j.dpScale();
        G g0 = new G();
        ArrayList arrayList0 = new ArrayList();
        HashMap hashMap0 = new HashMap();
        HashMap hashMap1 = new HashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList1 = new ArrayList();
        A0 a00 = new A0();
        j j0 = new j();
        b0.beginObject();
        float f1 = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        int v = 0;
        int v1 = 0;
        while(b0.hasNext()) {
            switch(b0.selectName(y.a)) {
                case 0: {
                    a02 = a00;
                    v = b0.nextInt();
                    a00 = a02;
                    continue;
                }
                case 1: {
                    a02 = a00;
                    v1 = b0.nextInt();
                    a00 = a02;
                    continue;
                }
                case 2: {
                    a02 = a00;
                    f1 = (float)b0.nextDouble();
                    a00 = a02;
                    continue;
                }
                case 3: {
                    a02 = a00;
                    f2 = ((float)b0.nextDouble()) - 0.01f;
                    a00 = a02;
                    continue;
                }
                case 4: {
                    f3 = (float)b0.nextDouble();
                    continue;
                }
                case 5: {
                    f4 = f3;
                    a01 = a00;
                    f5 = f2;
                    String[] arr_s = b0.nextString().split("\\.");
                    if(!w2.j.isAtLeastVersion(Integer.parseInt(arr_s[0]), Integer.parseInt(arr_s[1]), Integer.parseInt(arr_s[2]), 4, 4, 0)) {
                        j0.addWarning("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                }
                case 6: {
                    f4 = f3;
                    a01 = a00;
                    f5 = f2;
                    b0.beginArray();
                    int v2 = 0;
                    while(b0.hasNext()) {
                        g g1 = x.parse(b0, j0);
                        if(g1.getLayerType() == Layer.LayerType.IMAGE) {
                            ++v2;
                        }
                        arrayList0.add(g1);
                        g0.put(g1.getId(), g1);
                        if(v2 > 4) {
                            d.warning(("You have " + v2 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers."));
                        }
                    }
                    b0.endArray();
                    break;
                }
                case 7: {
                    f4 = f3;
                    a01 = a00;
                    f5 = f2;
                    b0.beginArray();
                    while(b0.hasNext()) {
                        ArrayList arrayList2 = new ArrayList();
                        G g2 = new G();
                        b0.beginObject();
                        String s = null;
                        String s1 = null;
                        String s2 = null;
                        int v3 = 0;
                        int v4 = 0;
                        while(b0.hasNext()) {
                            switch(b0.selectName(y.b)) {
                                case 0: {
                                    s = b0.nextString();
                                    break;
                                }
                                case 1: {
                                    b0.beginArray();
                                    while(b0.hasNext()) {
                                        g g3 = x.parse(b0, j0);
                                        g2.put(g3.getId(), g3);
                                        arrayList2.add(g3);
                                    }
                                    b0.endArray();
                                    break;
                                }
                                case 2: {
                                    v3 = b0.nextInt();
                                    break;
                                }
                                case 3: {
                                    v4 = b0.nextInt();
                                    break;
                                }
                                case 4: {
                                    s1 = b0.nextString();
                                    break;
                                }
                                case 5: {
                                    s2 = b0.nextString();
                                    break;
                                }
                                default: {
                                    b0.skipName();
                                    b0.skipValue();
                                }
                            }
                        }
                        b0.endObject();
                        if(s1 == null) {
                            hashMap0.put(s, arrayList2);
                        }
                        else {
                            E e0 = new E(v3, v4, s, s1, s2);
                            hashMap1.put(e0.getId(), e0);
                        }
                    }
                    b0.endArray();
                    break;
                }
                case 8: {
                    f4 = f3;
                    b0.beginObject();
                    while(b0.hasNext()) {
                        if(b0.selectName(y.c) == 0) {
                            b0.beginArray();
                            while(b0.hasNext()) {
                                b0.beginObject();
                                String s3 = null;
                                String s4 = null;
                                String s5 = null;
                                float f6 = 0.0f;
                                while(b0.hasNext()) {
                                    int v5 = b0.selectName(n.a);
                                    if(v5 == 0) {
                                        a03 = a00;
                                        s3 = b0.nextString();
                                    }
                                    else {
                                        a03 = a00;
                                        switch(v5) {
                                            case 1: {
                                                s4 = b0.nextString();
                                                break;
                                            }
                                            case 2: {
                                                s5 = b0.nextString();
                                                break;
                                            }
                                            case 3: {
                                                f6 = (float)b0.nextDouble();
                                                break;
                                            }
                                            default: {
                                                b0.skipName();
                                                b0.skipValue();
                                            }
                                        }
                                    }
                                    a00 = a03;
                                }
                                b0.endObject();
                                c c0 = new c(s3, s4, s5, f6);
                                hashMap2.put(c0.getName(), c0);
                            }
                            b0.endArray();
                        }
                        else {
                            b0.skipName();
                            b0.skipValue();
                        }
                    }
                    a01 = a00;
                    f5 = f2;
                    b0.endObject();
                    break;
                }
                case 9: {
                    f7 = f2;
                    f4 = f3;
                    b0.beginArray();
                    while(b0.hasNext()) {
                        ArrayList arrayList3 = new ArrayList();
                        b0.beginObject();
                        double f8 = 0.0;
                        double f9 = 0.0;
                        String s6 = null;
                        String s7 = null;
                        int v6 = 0;
                        while(b0.hasNext()) {
                            switch(b0.selectName(m.a)) {
                                case 0: {
                                    v6 = b0.nextString().charAt(0);
                                    break;
                                }
                                case 1: {
                                    f8 = b0.nextDouble();
                                    break;
                                }
                                case 2: {
                                    f9 = b0.nextDouble();
                                    break;
                                }
                                case 3: {
                                    s6 = b0.nextString();
                                    break;
                                }
                                case 4: {
                                    s7 = b0.nextString();
                                    break;
                                }
                                case 5: {
                                    b0.beginObject();
                                    while(b0.hasNext()) {
                                        if(b0.selectName(m.b) == 0) {
                                            b0.beginArray();
                                            while(b0.hasNext()) {
                                                arrayList3.add(((p)h.a(b0, j0)));
                                            }
                                            b0.endArray();
                                        }
                                        else {
                                            b0.skipName();
                                            b0.skipValue();
                                        }
                                    }
                                    b0.endObject();
                                    break;
                                }
                                default: {
                                    b0.skipName();
                                    b0.skipValue();
                                }
                            }
                        }
                        b0.endObject();
                        q2.d d0 = new q2.d(arrayList3, ((char)v6), f8, f9, s6, s7);
                        a00.put(d0.hashCode(), d0);
                    }
                    b0.endArray();
                    a01 = a00;
                    f5 = f7;
                    break;
                }
                case 10: {
                    b0.beginArray();
                    while(b0.hasNext()) {
                        b0.beginObject();
                        String s8 = null;
                        float f10 = 0.0f;
                        float f11 = 0.0f;
                        while(b0.hasNext()) {
                            switch(b0.selectName(y.d)) {
                                case 0: {
                                    s8 = b0.nextString();
                                    continue;
                                }
                                case 1: {
                                    f12 = f3;
                                    f10 = (float)b0.nextDouble();
                                    break;
                                }
                                case 2: {
                                    f12 = f3;
                                    f11 = (float)b0.nextDouble();
                                    break;
                                }
                                default: {
                                    b0.skipName();
                                    b0.skipValue();
                                    continue;
                                }
                            }
                            f3 = f12;
                        }
                        b0.endObject();
                        arrayList1.add(new q2.h(s8, f10, f11));
                    }
                    f7 = f2;
                    f4 = f3;
                    b0.endArray();
                    a01 = a00;
                    f5 = f7;
                    break;
                }
                default: {
                    b0.skipName();
                    b0.skipValue();
                    f4 = f3;
                    a01 = a00;
                    f5 = f2;
                }
            }
            f2 = f5;
            a00 = a01;
            f3 = f4;
        }
        j0.init(new Rect(0, 0, ((int)(((float)v) * f)), ((int)(((float)v1) * f))), f1, f2, f3, arrayList0, g0, hashMap0, hashMap1, w2.j.dpScale(), a00, hashMap2, arrayList1, v, v1);
        return j0;
    }
}

