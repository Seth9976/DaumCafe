package v2;

import android.graphics.Path.FillType;
import com.airbnb.lottie.j;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.MergePaths.MergePathsMode;
import com.airbnb.lottie.model.content.PolystarShape.Type;
import com.airbnb.lottie.model.content.ShapeStroke.LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke.LineJoinType;
import com.airbnb.lottie.model.content.ShapeTrimPath.Type;
import com.airbnb.lottie.parser.moshi.a;
import com.airbnb.lottie.parser.moshi.b;
import java.util.ArrayList;
import java.util.Collections;
import r2.f;
import r2.n;
import r2.o;
import s2.c;
import s2.e;
import s2.i;
import s2.k;
import s2.l;
import s2.m;
import s2.s;
import s2.t;

public abstract class h {
    public static final a a;

    static {
        h.a = a.of(new String[]{"ty", "d"});
    }

    public static c a(b b0, j j0) {
        c c0;
        String s;
        boolean z = false;
        b0.beginObject();
        int v = 2;
    alab1:
        while(true) {
            s = null;
            c0 = null;
            if(!b0.hasNext()) {
                break;
            }
            switch(b0.selectName(h.a)) {
                case 0: {
                    s = b0.nextString();
                    break alab1;
                }
                case 1: {
                    v = b0.nextInt();
                    break;
                }
                default: {
                    b0.skipName();
                    b0.skipValue();
                }
            }
        }
        if(s == null) {
            return null;
        }
        switch(s) {
            case "el": {
                boolean z1 = v == 3;
                boolean z2 = false;
                String s1 = null;
                o o0 = null;
                f f0 = null;
                while(b0.hasNext()) {
                    switch(b0.selectName(v2.f.a)) {
                        case 0: {
                            s1 = b0.nextString();
                            break;
                        }
                        case 1: {
                            o0 = v2.a.a(b0, j0);
                            break;
                        }
                        case 2: {
                            f0 = d.c(b0, j0);
                            break;
                        }
                        case 3: {
                            z2 = b0.nextBoolean();
                            break;
                        }
                        case 4: {
                            if(b0.nextInt() == 3) {
                                z1 = true;
                                continue;
                            }
                            else {
                                z1 = false;
                                break;
                            }
                            z2 = b0.nextBoolean();
                            break;
                        }
                        default: {
                            b0.skipName();
                            b0.skipValue();
                        }
                    }
                }
                c0 = new s2.b(s1, o0, f0, z1, z2);
                break;
            }
            case "fl": {
                boolean z3 = false;
                boolean z4 = false;
                int v1 = 1;
                String s2 = null;
                r2.a a0 = null;
                while(b0.hasNext()) {
                    switch(b0.selectName(I.a)) {
                        case 0: {
                            s2 = b0.nextString();
                            break;
                        }
                        case 1: {
                            a0 = d.a(b0, j0);
                            break;
                        }
                        case 2: {
                            c0 = d.b(b0, j0);
                            break;
                        }
                        case 3: {
                            z3 = b0.nextBoolean();
                            break;
                        }
                        case 4: {
                            v1 = b0.nextInt();
                            break;
                        }
                        case 5: {
                            z4 = b0.nextBoolean();
                            break;
                        }
                        default: {
                            b0.skipName();
                            b0.skipValue();
                        }
                    }
                }
                r2.d d0 = c0 == null ? new r2.d(Collections.singletonList(new x2.a(100))) : c0;
                c0 = new s2.o(s2, z3, (v1 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD), a0, d0, z4);
                break;
            }
            case "gf": {
                Path.FillType path$FillType0 = Path.FillType.WINDING;
                boolean z5 = false;
                String s3 = null;
                GradientType gradientType0 = null;
                r2.c c1 = null;
                f f1 = null;
                f f2 = null;
                while(b0.hasNext()) {
                    switch(b0.selectName(p.a)) {
                        case 0: {
                            s3 = b0.nextString();
                            break;
                        }
                        case 1: {
                            b0.beginObject();
                            int v2 = -1;
                            while(b0.hasNext()) {
                                switch(b0.selectName(p.b)) {
                                    case 0: {
                                        v2 = b0.nextInt();
                                        break;
                                    }
                                    case 1: {
                                        c1 = new r2.c(v.a(b0, j0, 1.0f, new v2.o(v2), false));
                                        break;
                                    }
                                    default: {
                                        b0.skipName();
                                        b0.skipValue();
                                    }
                                }
                            }
                            b0.endObject();
                            break;
                        }
                        case 2: {
                            c0 = d.b(b0, j0);
                            break;
                        }
                        case 3: {
                            gradientType0 = b0.nextInt() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                            break;
                        }
                        case 4: {
                            f1 = d.c(b0, j0);
                            break;
                        }
                        case 5: {
                            f2 = d.c(b0, j0);
                            break;
                        }
                        case 6: {
                            path$FillType0 = b0.nextInt() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        }
                        case 7: {
                            z5 = b0.nextBoolean();
                            break;
                        }
                        default: {
                            b0.skipName();
                            b0.skipValue();
                        }
                    }
                }
                r2.d d1 = c0 == null ? new r2.d(Collections.singletonList(new x2.a(100))) : c0;
                c0 = new e(s3, gradientType0, path$FillType0, c1, d1, f1, f2, null, null, z5);
                break;
            }
            case "gr": {
                ArrayList arrayList0 = new ArrayList();
                while(b0.hasNext()) {
                alab2:
                    switch(b0.selectName(J.a)) {
                        case 0: {
                            c0 = b0.nextString();
                            continue;
                        }
                        case 1: {
                            z = b0.nextBoolean();
                            continue;
                        }
                        case 2: {
                            b0.beginArray();
                            while(true) {
                                if(!b0.hasNext()) {
                                    break alab2;
                                }
                                c c2 = h.a(b0, j0);
                                if(c2 != null) {
                                    arrayList0.add(c2);
                                }
                            }
                        }
                        default: {
                            b0.skipValue();
                            continue;
                        }
                    }
                    b0.endArray();
                }
                c0 = new s2.p(((String)c0), arrayList0, z);
                break;
            }
            case "gs": {
                ArrayList arrayList1 = new ArrayList();
                boolean z6 = false;
                r2.d d2 = null;
                String s4 = null;
                GradientType gradientType1 = null;
                r2.c c3 = null;
                f f3 = null;
                f f4 = null;
                r2.b b1 = null;
                ShapeStroke.LineCapType shapeStroke$LineCapType0 = null;
                ShapeStroke.LineJoinType shapeStroke$LineJoinType0 = null;
                r2.b b2 = null;
                float f5 = 0.0f;
                while(b0.hasNext()) {
                    switch(b0.selectName(q.a)) {
                        case 0: {
                            s4 = b0.nextString();
                            continue;
                        }
                        case 1: {
                            b0.beginObject();
                            int v3 = -1;
                            while(b0.hasNext()) {
                                switch(b0.selectName(q.b)) {
                                    case 0: {
                                        v3 = b0.nextInt();
                                        break;
                                    }
                                    case 1: {
                                        c3 = new r2.c(v.a(b0, j0, 1.0f, new v2.o(v3), false));
                                        break;
                                    }
                                    default: {
                                        b0.skipName();
                                        b0.skipValue();
                                    }
                                }
                            }
                            b0.endObject();
                            continue;
                        }
                        case 2: {
                            d2 = d.b(b0, j0);
                            continue;
                        }
                        case 3: {
                            gradientType1 = b0.nextInt() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                            continue;
                        }
                        case 4: {
                            f3 = d.c(b0, j0);
                            continue;
                        }
                        case 5: {
                            f4 = d.c(b0, j0);
                            continue;
                        }
                        case 6: {
                            b1 = d.parseFloat(b0, j0);
                            continue;
                        }
                        case 7: {
                            ShapeStroke.LineCapType[] arr_shapeStroke$LineCapType = ShapeStroke.LineCapType.values();
                            shapeStroke$LineCapType0 = arr_shapeStroke$LineCapType[b0.nextInt() - 1];
                            continue;
                        }
                        case 8: {
                            ShapeStroke.LineJoinType[] arr_shapeStroke$LineJoinType = ShapeStroke.LineJoinType.values();
                            shapeStroke$LineJoinType0 = arr_shapeStroke$LineJoinType[b0.nextInt() - 1];
                            continue;
                        }
                        case 9: {
                            f5 = (float)b0.nextDouble();
                            continue;
                        }
                        case 10: {
                            z6 = b0.nextBoolean();
                            continue;
                        }
                        case 11: {
                            b0.beginArray();
                            break;
                        }
                        default: {
                            b0.skipName();
                            b0.skipValue();
                            continue;
                        }
                    }
                    while(b0.hasNext()) {
                        b0.beginObject();
                        String s5 = null;
                        r2.b b3 = null;
                        while(b0.hasNext()) {
                            switch(b0.selectName(q.c)) {
                                case 0: {
                                    s5 = b0.nextString();
                                    break;
                                }
                                case 1: {
                                    b3 = d.parseFloat(b0, j0);
                                    break;
                                }
                                default: {
                                    b0.skipName();
                                    b0.skipValue();
                                }
                            }
                        }
                        b0.endObject();
                        if(s5.equals("o")) {
                            b2 = b3;
                        }
                        else {
                            if(!s5.equals("d") && !s5.equals("g")) {
                                continue;
                            }
                            j0.setHasDashPattern(true);
                            arrayList1.add(b3);
                        }
                    }
                    b0.endArray();
                    if(arrayList1.size() == 1) {
                        arrayList1.add(((r2.b)arrayList1.get(0)));
                    }
                }
                c0 = new s2.f(s4, gradientType1, c3, (d2 == null ? new r2.d(Collections.singletonList(new x2.a(100))) : d2), f3, f4, b1, shapeStroke$LineCapType0, shapeStroke$LineJoinType0, f5, arrayList1, b2, z6);
                break;
            }
            case "mm": {
                MergePaths.MergePathsMode mergePaths$MergePathsMode0 = null;
                while(b0.hasNext()) {
                    switch(b0.selectName(z.a)) {
                        case 0: {
                            c0 = b0.nextString();
                            break;
                        }
                        case 1: {
                            mergePaths$MergePathsMode0 = MergePaths.MergePathsMode.forId(b0.nextInt());
                            break;
                        }
                        case 2: {
                            z = b0.nextBoolean();
                            break;
                        }
                        default: {
                            b0.skipName();
                            b0.skipValue();
                        }
                    }
                }
                i i0 = new i(((String)c0), mergePaths$MergePathsMode0, z);
                j0.addWarning("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                c0 = i0;
                break;
            }
            case "rc": {
                boolean z7 = false;
                String s6 = null;
                o o1 = null;
                o o2 = null;
                r2.b b4 = null;
                while(b0.hasNext()) {
                    switch(b0.selectName(D.a)) {
                        case 0: {
                            s6 = b0.nextString();
                            break;
                        }
                        case 1: {
                            o1 = v2.a.a(b0, j0);
                            break;
                        }
                        case 2: {
                            o2 = d.c(b0, j0);
                            break;
                        }
                        case 3: {
                            b4 = d.parseFloat(b0, j0);
                            break;
                        }
                        case 4: {
                            z7 = b0.nextBoolean();
                            break;
                        }
                        default: {
                            b0.skipValue();
                        }
                    }
                }
                c0 = new k(s6, o1, o2, b4, z7);
                break;
            }
            case "rd": {
                String s7 = null;
                o o3 = null;
                while(b0.hasNext()) {
                    switch(b0.selectName(F.a)) {
                        case 0: {
                            s7 = b0.nextString();
                            break;
                        }
                        case 1: {
                            o3 = d.parseFloat(b0, j0, true);
                            break;
                        }
                        case 2: {
                            z = b0.nextBoolean();
                            break;
                        }
                        default: {
                            b0.skipValue();
                        }
                    }
                }
                if(!z) {
                    c0 = new m(s7, o3);
                }
                break;
            }
            case "rp": {
                boolean z8 = false;
                String s8 = null;
                r2.b b5 = null;
                r2.b b6 = null;
                n n0 = null;
                while(b0.hasNext()) {
                    switch(b0.selectName(E.a)) {
                        case 0: {
                            s8 = b0.nextString();
                            break;
                        }
                        case 1: {
                            b5 = d.parseFloat(b0, j0, false);
                            break;
                        }
                        case 2: {
                            b6 = d.parseFloat(b0, j0, false);
                            break;
                        }
                        case 3: {
                            n0 = v2.c.parse(b0, j0);
                            break;
                        }
                        case 4: {
                            z8 = b0.nextBoolean();
                            break;
                        }
                        default: {
                            b0.skipValue();
                        }
                    }
                }
                c0 = new l(s8, b5, b6, n0, z8);
                break;
            }
            case "sh": {
                int v4 = 0;
                boolean z9 = false;
                r2.h h0 = null;
                while(b0.hasNext()) {
                    switch(b0.selectName(K.a)) {
                        case 0: {
                            c0 = b0.nextString();
                            break;
                        }
                        case 1: {
                            v4 = b0.nextInt();
                            break;
                        }
                        case 2: {
                            h0 = new r2.h(v.a(b0, j0, w2.j.dpScale(), H.INSTANCE, false));
                            break;
                        }
                        case 3: {
                            z9 = b0.nextBoolean();
                            break;
                        }
                        default: {
                            b0.skipValue();
                        }
                    }
                }
                c0 = new s2.q(((String)c0), v4, h0, z9);
                break;
            }
            case "sr": {
                boolean z10 = v == 3;
                boolean z11 = false;
                String s9 = null;
                PolystarShape.Type polystarShape$Type0 = null;
                r2.b b7 = null;
                o o4 = null;
                r2.b b8 = null;
                r2.b b9 = null;
                r2.b b10 = null;
                r2.b b11 = null;
                r2.b b12 = null;
                while(b0.hasNext()) {
                    switch(b0.selectName(C.a)) {
                        case 0: {
                            s9 = b0.nextString();
                            break;
                        }
                        case 1: {
                            polystarShape$Type0 = PolystarShape.Type.forValue(b0.nextInt());
                            break;
                        }
                        case 2: {
                            b7 = d.parseFloat(b0, j0, false);
                            break;
                        }
                        case 3: {
                            o4 = v2.a.a(b0, j0);
                            break;
                        }
                        case 4: {
                            b8 = d.parseFloat(b0, j0, false);
                            break;
                        }
                        case 5: {
                            b10 = d.parseFloat(b0, j0);
                            break;
                        }
                        case 6: {
                            b12 = d.parseFloat(b0, j0, false);
                            break;
                        }
                        case 7: {
                            b9 = d.parseFloat(b0, j0);
                            break;
                        }
                        case 8: {
                            b11 = d.parseFloat(b0, j0, false);
                            break;
                        }
                        case 9: {
                            z11 = b0.nextBoolean();
                            break;
                        }
                        case 10: {
                            if(b0.nextInt() == 3) {
                                z10 = true;
                            }
                            else {
                                goto label_360;
                            }
                            break;
                        }
                        default: {
                            b0.skipName();
                            b0.skipValue();
                        }
                    }
                    continue;
                label_360:
                    z10 = false;
                }
                c0 = new s2.j(s9, polystarShape$Type0, b7, o4, b8, b9, b10, b11, b12, z11, z10);
                break;
            }
            case "st": {
                ArrayList arrayList2 = new ArrayList();
                boolean z12 = false;
                r2.d d3 = null;
                ShapeStroke.LineCapType shapeStroke$LineCapType1 = null;
                ShapeStroke.LineJoinType shapeStroke$LineJoinType1 = null;
                String s10 = null;
                r2.b b13 = null;
                r2.a a1 = null;
                r2.b b14 = null;
                float f6 = 0.0f;
                while(b0.hasNext()) {
                    switch(b0.selectName(L.a)) {
                        case 0: {
                            s10 = b0.nextString();
                            continue;
                        }
                        case 1: {
                            a1 = d.a(b0, j0);
                            continue;
                        }
                        case 2: {
                            b14 = d.parseFloat(b0, j0);
                            continue;
                        }
                        case 3: {
                            d3 = d.b(b0, j0);
                            continue;
                        }
                        case 4: {
                            ShapeStroke.LineCapType[] arr_shapeStroke$LineCapType1 = ShapeStroke.LineCapType.values();
                            shapeStroke$LineCapType1 = arr_shapeStroke$LineCapType1[b0.nextInt() - 1];
                            continue;
                        }
                        case 5: {
                            ShapeStroke.LineJoinType[] arr_shapeStroke$LineJoinType1 = ShapeStroke.LineJoinType.values();
                            shapeStroke$LineJoinType1 = arr_shapeStroke$LineJoinType1[b0.nextInt() - 1];
                            continue;
                        }
                        case 6: {
                            f6 = (float)b0.nextDouble();
                            continue;
                        }
                        case 7: {
                            z12 = b0.nextBoolean();
                            continue;
                        }
                        case 8: {
                            b0.beginArray();
                            break;
                        }
                        default: {
                            b0.skipValue();
                            continue;
                        }
                    }
                    while(b0.hasNext()) {
                        b0.beginObject();
                        Object object0 = null;
                        r2.b b15 = null;
                        while(b0.hasNext()) {
                            switch(b0.selectName(L.b)) {
                                case 0: {
                                    object0 = b0.nextString();
                                    break;
                                }
                                case 1: {
                                    b15 = d.parseFloat(b0, j0);
                                    break;
                                }
                                default: {
                                    b0.skipName();
                                    b0.skipValue();
                                }
                            }
                        }
                        b0.endObject();
                        object0.getClass();
                        switch(((String)object0).hashCode()) {
                            case 100: {
                                if(!((String)object0).equals("d")) {
                                    continue;
                                }
                                j0.setHasDashPattern(true);
                                arrayList2.add(b15);
                                continue;
                            }
                            case 103: {
                                if(!((String)object0).equals("g")) {
                                    continue;
                                }
                                j0.setHasDashPattern(true);
                                arrayList2.add(b15);
                                continue;
                            }
                            case 0x6F: {
                                if(!((String)object0).equals("o")) {
                                    continue;
                                }
                                b13 = b15;
                            }
                        }
                    }
                    b0.endArray();
                    if(arrayList2.size() == 1) {
                        arrayList2.add(((r2.b)arrayList2.get(0)));
                    }
                }
                c0 = new s(s10, b13, arrayList2, a1, (d3 == null ? new r2.d(Collections.singletonList(new x2.a(100))) : d3), b14, (shapeStroke$LineCapType1 == null ? ShapeStroke.LineCapType.BUTT : shapeStroke$LineCapType1), (shapeStroke$LineJoinType1 == null ? ShapeStroke.LineJoinType.MITER : shapeStroke$LineJoinType1), f6, z12);
                break;
            }
            case "tm": {
                boolean z13 = false;
                String s11 = null;
                ShapeTrimPath.Type shapeTrimPath$Type0 = null;
                r2.b b16 = null;
                r2.b b17 = null;
                r2.b b18 = null;
                while(b0.hasNext()) {
                    switch(b0.selectName(M.a)) {
                        case 0: {
                            b16 = d.parseFloat(b0, j0, false);
                            break;
                        }
                        case 1: {
                            b17 = d.parseFloat(b0, j0, false);
                            break;
                        }
                        case 2: {
                            b18 = d.parseFloat(b0, j0, false);
                            break;
                        }
                        case 3: {
                            s11 = b0.nextString();
                            break;
                        }
                        case 4: {
                            shapeTrimPath$Type0 = ShapeTrimPath.Type.forId(b0.nextInt());
                            break;
                        }
                        case 5: {
                            z13 = b0.nextBoolean();
                            break;
                        }
                        default: {
                            b0.skipValue();
                        }
                    }
                }
                c0 = new t(s11, shapeTrimPath$Type0, b16, b17, b18, z13);
                break;
            }
            case "tr": {
                c0 = v2.c.parse(b0, j0);
                break;
            }
            default: {
                w2.d.warning(("Unknown shape type " + s));
            }
        }
        while(b0.hasNext()) {
            b0.skipValue();
        }
        b0.endObject();
        return c0;
    }
}

