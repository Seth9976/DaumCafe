package v2;

import android.graphics.Color;
import android.graphics.Rect;
import com.airbnb.lottie.j;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask.MaskMode;
import com.airbnb.lottie.model.layer.Layer.LayerType;
import com.airbnb.lottie.model.layer.Layer.MatteType;
import com.airbnb.lottie.parser.moshi.a;
import com.airbnb.lottie.parser.moshi.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import r2.h;
import r2.k;
import r2.n;
import t2.g;

public abstract class x {
    public static final a a;
    public static final a b;
    public static final a c;

    static {
        x.a = a.of(new String[]{"nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd", "ao", "bm"});
        x.b = a.of(new String[]{"d", "a"});
        x.c = a.of(new String[]{"ty", "nm"});
    }

    public static g parse(j j0) {
        Rect rect0 = j0.getBounds();
        List list0 = Collections.emptyList();
        List list1 = Collections.emptyList();
        n n0 = new n();
        float f = (float)rect0.width();
        float f1 = (float)rect0.height();
        List list2 = Collections.emptyList();
        return new g(list0, j0, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, list1, n0, 0, 0, 0, 0.0f, 0.0f, f, f1, null, null, list2, Layer.MatteType.NONE, null, false, null, null, LBlendMode.NORMAL);
    }

    public static g parse(b b0, j j0) {
        ArrayList arrayList3;
        String s6;
        ArrayList arrayList6;
        int v10;
        boolean z2;
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        b0.beginObject();
        String s = "UNSET";
        long v = 0L;
        int v1 = 0;
        int v2 = 0;
        int v3 = 0;
        boolean z = false;
        Layer.MatteType layer$MatteType0 = Layer.MatteType.NONE;
        LBlendMode lBlendMode0 = LBlendMode.NORMAL;
        float f = 0.0f;
        float f1 = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 1.0f;
        long v4 = -1L;
        String s1 = null;
        Layer.LayerType layer$LayerType0 = null;
        String s2 = null;
        r2.j j1 = null;
        k k0 = null;
        r2.b b1 = null;
        s2.a a0 = null;
        v2.j j2 = null;
        n n0 = null;
        int v5 = 0;
        float f5 = 0.0f;
        while(b0.hasNext()) {
            switch(b0.selectName(x.a)) {
                case 0: {
                    s = b0.nextString();
                    continue;
                }
                case 1: {
                    v = (long)b0.nextInt();
                    continue;
                }
                case 2: {
                    s2 = b0.nextString();
                    continue;
                }
                case 3: {
                    goto label_39;
                }
                case 4: {
                    v4 = (long)b0.nextInt();
                    continue;
                }
                case 5: {
                    goto label_48;
                }
                case 6: {
                    goto label_51;
                }
                case 7: {
                    v3 = Color.parseColor(b0.nextString());
                    continue;
                }
                case 8: {
                    n0 = c.parse(b0, j0);
                    continue;
                }
                case 9: {
                    goto label_58;
                }
                case 10: {
                    goto label_70;
                }
                case 11: {
                    goto label_112;
                }
                case 12: {
                    goto label_120;
                }
                case 13: {
                    goto label_139;
                }
                case 14: {
                    f4 = (float)b0.nextDouble();
                    continue;
                }
                case 15: {
                    f = (float)b0.nextDouble();
                    continue;
                }
                case 16: {
                    arrayList3 = arrayList0;
                    f1 = (float)(b0.nextDouble() * ((double)w2.j.dpScale()));
                    arrayList0 = arrayList3;
                    continue;
                }
                case 17: {
                    arrayList3 = arrayList0;
                    f2 = (float)(b0.nextDouble() * ((double)w2.j.dpScale()));
                    arrayList0 = arrayList3;
                    continue;
                }
                case 18: {
                    f5 = (float)b0.nextDouble();
                    continue;
                }
                case 19: {
                    f3 = (float)b0.nextDouble();
                    continue;
                }
                case 20: {
                    b1 = d.parseFloat(b0, j0, false);
                    continue;
                }
                case 21: {
                    s1 = b0.nextString();
                    continue;
                }
                case 22: {
                    z = b0.nextBoolean();
                    continue;
                }
                case 23: {
                    v5 = b0.nextInt() == 1 ? 1 : false;
                    continue;
                }
                case 24: {
                    goto label_267;
                }
            }
            b0.skipName();
            b0.skipValue();
            continue;
        label_39:
            int v6 = b0.nextInt();
            Layer.LayerType layer$LayerType1 = Layer.LayerType.UNKNOWN;
            layer$LayerType0 = v6 >= layer$LayerType1.ordinal() ? layer$LayerType1 : Layer.LayerType.values()[v6];
            continue;
        label_48:
            float f6 = (float)b0.nextInt();
            v1 = (int)(w2.j.dpScale() * f6);
            continue;
        label_51:
            float f7 = (float)b0.nextInt();
            v2 = (int)(w2.j.dpScale() * f7);
            continue;
        label_58:
            int v7 = b0.nextInt();
            if(v7 >= Layer.MatteType.values().length) {
                j0.addWarning("Unsupported matte type: " + v7);
            }
            else {
                layer$MatteType0 = Layer.MatteType.values()[v7];
                switch(w.a[layer$MatteType0.ordinal()]) {
                    case 1: {
                        j0.addWarning("Unsupported matte type: Luma");
                        break;
                    }
                    case 2: {
                        j0.addWarning("Unsupported matte type: Luma Inverted");
                    }
                }
                j0.incrementMatteOrMaskCount(1);
            }
            continue;
        label_70:
            ArrayList arrayList2 = arrayList0;
            b0.beginArray();
            while(b0.hasNext()) {
                b0.beginObject();
                boolean z1 = false;
                Mask.MaskMode mask$MaskMode0 = null;
                h h0 = null;
                r2.d d0 = null;
                while(b0.hasNext()) {
                    String s3 = b0.nextName();
                    s3.getClass();
                alab1:
                    switch(s3) {
                        case "inv": {
                            z1 = b0.nextBoolean();
                            continue;
                        }
                        case "mode": {
                            String s4 = b0.nextString();
                            s4.getClass();
                            switch(s4) {
                                case "a": {
                                    mask$MaskMode0 = Mask.MaskMode.MASK_MODE_ADD;
                                    break alab1;
                                }
                                case "i": {
                                    j0.addWarning("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                    mask$MaskMode0 = Mask.MaskMode.MASK_MODE_INTERSECT;
                                    break alab1;
                                }
                                case "n": {
                                    mask$MaskMode0 = Mask.MaskMode.MASK_MODE_NONE;
                                    break alab1;
                                }
                                case "s": {
                                    mask$MaskMode0 = Mask.MaskMode.MASK_MODE_SUBTRACT;
                                    break alab1;
                                }
                                default: {
                                    w2.d.warning(("Unknown mask mode " + s3 + ". Defaulting to Add."));
                                    mask$MaskMode0 = Mask.MaskMode.MASK_MODE_ADD;
                                    break alab1;
                                }
                            }
                        }
                        case "o": {
                            d0 = d.b(b0, j0);
                            continue;
                        }
                        case "pt": {
                            h0 = new h(v.a(b0, j0, w2.j.dpScale(), H.INSTANCE, false));
                            continue;
                        }
                        default: {
                            b0.skipValue();
                        }
                    }
                }
                b0.endObject();
                arrayList2.add(new s2.h(mask$MaskMode0, h0, d0, z1));
            }
            j0.incrementMatteOrMaskCount(arrayList0.size());
            b0.endArray();
            continue;
        label_112:
            b0.beginArray();
            while(b0.hasNext()) {
                s2.c c0 = v2.h.a(b0, j0);
                if(c0 != null) {
                    arrayList1.add(c0);
                }
            }
            b0.endArray();
            continue;
        label_120:
            arrayList3 = arrayList0;
            b0.beginObject();
            while(b0.hasNext()) {
            alab2:
                switch(b0.selectName(x.b)) {
                    case 0: {
                        j1 = new r2.j(v.a(b0, j0, w2.j.dpScale(), i.INSTANCE, false));
                        continue;
                    }
                    case 1: {
                        b0.beginArray();
                        if(b0.hasNext()) {
                            k0 = v2.b.parse(b0, j0);
                        }
                        while(true) {
                            if(!b0.hasNext()) {
                                break alab2;
                            }
                            b0.skipValue();
                        }
                    }
                    default: {
                        b0.skipName();
                        b0.skipValue();
                        continue;
                    }
                }
                b0.endArray();
            }
            b0.endObject();
            arrayList0 = arrayList3;
            continue;
        label_139:
            arrayList3 = arrayList0;
            b0.beginArray();
            ArrayList arrayList4 = new ArrayList();
            while(b0.hasNext()) {
                b0.beginObject();
                while(b0.hasNext()) {
                    switch(b0.selectName(x.c)) {
                        case 0: {
                            int v8 = b0.nextInt();
                            if(v8 == 29) {
                                a0 = null;
                                while(b0.hasNext()) {
                                    if(b0.selectName(e.a) == 0) {
                                        b0.beginArray();
                                        while(b0.hasNext()) {
                                            b0.beginObject();
                                            s2.a a1 = null;
                                        alab3:
                                            while(true) {
                                                z2 = false;
                                            label_162:
                                                if(!b0.hasNext()) {
                                                    goto label_175;
                                                }
                                                switch(b0.selectName(e.b)) {
                                                    case 0: {
                                                        if(b0.nextInt() != 0) {
                                                            break;
                                                        }
                                                        break alab3;
                                                    }
                                                    case 1: {
                                                        goto label_170;
                                                    }
                                                    default: {
                                                        b0.skipName();
                                                        b0.skipValue();
                                                        goto label_162;
                                                    }
                                                }
                                            }
                                            z2 = true;
                                            goto label_162;
                                        label_170:
                                            if(z2) {
                                                a1 = new s2.a(d.parseFloat(b0, j0));
                                            }
                                            else {
                                                b0.skipValue();
                                            }
                                            goto label_162;
                                        label_175:
                                            b0.endObject();
                                            if(a1 != null) {
                                                a0 = a1;
                                            }
                                        }
                                        b0.endArray();
                                    }
                                    else {
                                        b0.skipName();
                                        b0.skipValue();
                                    }
                                }
                                continue;
                            }
                            else {
                                if(v8 != 25) {
                                    continue;
                                }
                                v2.k k1 = new v2.k();
                                while(b0.hasNext()) {
                                    if(b0.selectName(v2.k.f) == 0) {
                                        b0.beginArray();
                                        while(b0.hasNext()) {
                                            b0.beginObject();
                                            String s5 = "";
                                            while(b0.hasNext()) {
                                            alab4:
                                                switch(b0.selectName(v2.k.g)) {
                                                    case 0: {
                                                        s5 = b0.nextString();
                                                        continue;
                                                    }
                                                    case 1: {
                                                        s5.getClass();
                                                        switch(s5) {
                                                            case "Direction": {
                                                                k1.c = d.parseFloat(b0, j0, false);
                                                                break alab4;
                                                            }
                                                            case "Distance": {
                                                                k1.d = d.parseFloat(b0, j0);
                                                                break alab4;
                                                            }
                                                            case "Opacity": {
                                                                k1.b = d.parseFloat(b0, j0, false);
                                                                break alab4;
                                                            }
                                                            case "Shadow Color": {
                                                                k1.a = d.a(b0, j0);
                                                                break alab4;
                                                            }
                                                            case "Softness": {
                                                                k1.e = d.parseFloat(b0, j0);
                                                                break alab4;
                                                            }
                                                            default: {
                                                                b0.skipValue();
                                                                break alab4;
                                                            }
                                                        }
                                                    }
                                                    default: {
                                                        b0.skipName();
                                                        b0.skipValue();
                                                    }
                                                }
                                            }
                                            b0.endObject();
                                        }
                                        b0.endArray();
                                    }
                                    else {
                                        b0.skipName();
                                        b0.skipValue();
                                    }
                                }
                                r2.a a2 = k1.a;
                                if(a2 != null) {
                                    r2.b b2 = k1.b;
                                    if(b2 != null) {
                                        r2.b b3 = k1.c;
                                        if(b3 != null) {
                                            r2.b b4 = k1.d;
                                            if(b4 != null) {
                                                r2.b b5 = k1.e;
                                                if(b5 != null) {
                                                    j2 = new v2.j(a2, b2, b3, b4, b5);
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                }
                                j2 = null;
                                break;
                            }
                            arrayList4.add(b0.nextString());
                            break;
                        }
                        case 1: {
                            arrayList4.add(b0.nextString());
                            break;
                        }
                        default: {
                            b0.skipName();
                            b0.skipValue();
                        }
                    }
                }
                b0.endObject();
            }
            b0.endArray();
            j0.addWarning("Lottie doesn\'t support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList4);
            arrayList0 = arrayList3;
            continue;
        label_267:
            int v9 = b0.nextInt();
            if(v9 >= LBlendMode.values().length) {
                j0.addWarning("Unsupported Blend Mode: " + v9);
                lBlendMode0 = LBlendMode.NORMAL;
            }
            else {
                lBlendMode0 = LBlendMode.values()[v9];
            }
        }
        b0.endObject();
        ArrayList arrayList5 = new ArrayList();
        if(f5 > 0.0f) {
            v10 = v5;
            arrayList6 = arrayList0;
            s6 = s1;
            arrayList5.add(new x2.a(j0, 0.0f, 0.0f, null, 0.0f, f5));
        }
        else {
            v10 = v5;
            arrayList6 = arrayList0;
            s6 = s1;
        }
        if(f3 <= 0.0f) {
            f3 = j0.getEndFrame();
        }
        arrayList5.add(new x2.a(j0, 1.0f, 1.0f, null, f5, f3));
        arrayList5.add(new x2.a(j0, 0.0f, 0.0f, null, f3, 3.402823E+38f));
        if(s.endsWith(".ai") || "ai".equals(s6)) {
            j0.addWarning("Convert your Illustrator layers to shape layers.");
        }
        if(v10) {
            if(n0 == null) {
                n0 = new n();
            }
            n0.setAutoOrient(true);
            return new g(arrayList1, j0, s, v, layer$LayerType0, v4, s2, arrayList6, n0, v1, v2, v3, f4, f, f1, f2, j1, k0, arrayList5, layer$MatteType0, b1, z, a0, j2, lBlendMode0);
        }
        return new g(arrayList1, j0, s, v, layer$LayerType0, v4, s2, arrayList6, n0, v1, v2, v3, f4, f, f1, f2, j1, k0, arrayList5, layer$MatteType0, b1, z, a0, j2, lBlendMode0);
    }
}

