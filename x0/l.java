package x0;

import android.graphics.Path;
import java.util.ArrayList;

public abstract class l {
    public static float[] a(float[] arr_f, int v) {
        if(v < 0) {
            throw new IllegalArgumentException();
        }
        if(arr_f.length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        float[] arr_f1 = new float[v];
        System.arraycopy(arr_f, 0, arr_f1, 0, Math.min(v, arr_f.length));
        return arr_f1;
    }

    public static boolean canMorph(k[] arr_k, k[] arr_k1) {
        if(arr_k == null || arr_k1 == null || arr_k.length != arr_k1.length) {
            return false;
        }
        int v = 0;
        while(v < arr_k.length) {
            if(arr_k[v].a == arr_k1[v].a) {
                float[] arr_f = arr_k[v].b;
                float[] arr_f1 = arr_k1[v].b;
                if(arr_f.length != arr_f1.length) {
                    return false;
                }
                ++v;
                continue;
            }
            return false;
        }
        return true;
    }

    public static k[] createNodesFromPathData(String s) {
        float[] arr_f1;
        ArrayList arrayList0 = new ArrayList();
        int v = 0;
        int v1 = 1;
        while(v1 < s.length()) {
            while(v1 < s.length()) {
                int v2 = s.charAt(v1);
                if(((v2 - 90) * (v2 - 65) <= 0 || (v2 - 0x7A) * (v2 - 97) <= 0) && v2 != 101 && v2 != 69) {
                    break;
                }
                ++v1;
            }
            String s1 = s.substring(v, v1).trim();
            if(!s1.isEmpty()) {
                if(s1.charAt(0) == 90 || s1.charAt(0) == 0x7A) {
                    arr_f1 = new float[0];
                }
                else {
                    try {
                        float[] arr_f = new float[s1.length()];
                        int v3 = s1.length();
                        int v4 = 0;
                        for(int v5 = 1; v5 < v3; v5 = z3 ? v6 : v6 + 1) {
                            boolean z = false;
                            boolean z1 = false;
                            boolean z2 = false;
                            boolean z3 = false;
                            int v6;
                            for(v6 = v5; v6 < s1.length(); ++v6) {
                                switch(s1.charAt(v6)) {
                                    case 0x20: 
                                    case 44: {
                                        z = false;
                                        z2 = true;
                                        break;
                                    }
                                    case 45: {
                                        if(v6 == v5 || z) {
                                            z = false;
                                            break;
                                        }
                                        z = false;
                                        z2 = true;
                                        z3 = true;
                                        break;
                                    }
                                    case 46: {
                                        if(!z1) {
                                            z = false;
                                            z1 = true;
                                            break;
                                        }
                                        z = false;
                                        z2 = true;
                                        z3 = true;
                                        break;
                                    }
                                    case 69: 
                                    case 101: {
                                        z = true;
                                        break;
                                    }
                                    default: {
                                        z = false;
                                    }
                                }
                                if(z2) {
                                    break;
                                }
                            }
                            if(v5 < v6) {
                                arr_f[v4] = Float.parseFloat(s1.substring(v5, v6));
                                ++v4;
                            }
                        }
                        arr_f1 = l.a(arr_f, v4);
                        goto label_57;
                    }
                    catch(NumberFormatException numberFormatException0) {
                    }
                    throw new RuntimeException("error in parsing \"" + s1 + "\"", numberFormatException0);
                }
            label_57:
                arrayList0.add(new k(s1.charAt(0), arr_f1));
            }
            v = v1;
            ++v1;
        }
        if(v1 - v == 1 && v < s.length()) {
            arrayList0.add(new k(s.charAt(v), new float[0]));
        }
        return (k[])arrayList0.toArray(new k[0]);
    }

    public static Path createPathFromPathData(String s) {
        Path path0 = new Path();
        k[] arr_k = l.createNodesFromPathData(s);
        try {
            k.nodesToPath(arr_k, path0);
            return path0;
        }
        catch(RuntimeException runtimeException0) {
            throw new RuntimeException("Error in parsing " + s, runtimeException0);
        }
    }

    public static k[] deepCopyNodes(k[] arr_k) {
        k[] arr_k1 = new k[arr_k.length];
        for(int v = 0; v < arr_k.length; ++v) {
            arr_k1[v] = new k(arr_k[v]);
        }
        return arr_k1;
    }

    public static void interpolatePathDataNodes(k[] arr_k, float f, k[] arr_k1, k[] arr_k2) {
        if(!l.interpolatePathDataNodes(arr_k, arr_k1, arr_k2, f)) {
            throw new IllegalArgumentException("Can\'t interpolate between two incompatible pathData");
        }
    }

    @Deprecated
    public static boolean interpolatePathDataNodes(k[] arr_k, k[] arr_k1, k[] arr_k2, float f) {
        if(arr_k.length != arr_k1.length || arr_k1.length != arr_k2.length) {
            throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes must have the same length");
        }
        if(!l.canMorph(arr_k1, arr_k2)) {
            return false;
        }
        for(int v = 0; v < arr_k.length; ++v) {
            arr_k[v].interpolatePathDataNode(arr_k1[v], arr_k2[v], f);
        }
        return true;
    }

    public static void nodesToPath(k[] arr_k, Path path0) {
        int v5;
        int v7;
        int v6;
        float[] arr_f1;
        float f15;
        float f14;
        float f34;
        float f33;
        float f27;
        float f26;
        float f25;
        float f24;
        float f21;
        float f20;
        int v3;
        float f = 0.0f;
        float f1 = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        int v = 109;
        int v1 = 0;
        while(v1 < arr_k.length) {
            k k0 = arr_k[v1];
            int v2 = k0.a;
            float[] arr_f = k0.b;
            float f6 = f;
            float f7 = f1;
            float f8 = f2;
            float f9 = f3;
            switch(v2) {
                case 65: 
                case 97: {
                    v3 = 7;
                    break;
                }
                case 67: 
                case 99: {
                    v3 = 6;
                    break;
                }
                case 81: 
                case 83: 
                case 0x71: 
                case 0x73: {
                    v3 = 4;
                    break;
                }
                case 72: 
                case 86: 
                case 104: 
                case 0x76: {
                    v3 = 1;
                    break;
                }
                case 90: 
                case 0x7A: {
                    path0.close();
                    path0.moveTo(f4, f5);
                    f6 = f4;
                    f8 = f6;
                    f7 = f5;
                    f9 = f7;
                    v3 = 2;
                    break;
                }
                default: {
                    v3 = 2;
                }
            }
            float f10 = f4;
            float f11 = f5;
            float f12 = f6;
            float f13 = f7;
            int v4 = 0;
            while(v4 < arr_f.length) {
                switch(v2) {
                    case 65: {
                        v5 = v4;
                        arr_f1 = arr_f;
                        v6 = 65;
                        v7 = v1;
                        k.d(path0, f12, f13, arr_f1[v5 + 5], arr_f1[v5 + 6], arr_f1[v5], arr_f1[v5 + 1], arr_f1[v5 + 2], arr_f1[v5 + 3] != 0.0f, arr_f1[v5 + 4] != 0.0f);
                        f12 = arr_f1[v5 + 5];
                        f13 = arr_f1[v5 + 6];
                        f9 = f13;
                        f8 = f12;
                        break;
                    }
                    case 67: {
                        v5 = v4;
                        arr_f1 = arr_f;
                        v6 = 67;
                        v7 = v1;
                        path0.cubicTo(arr_f1[v5], arr_f1[v5 + 1], arr_f1[v5 + 2], arr_f1[v5 + 3], arr_f1[v5 + 4], arr_f1[v5 + 5]);
                        f12 = arr_f1[v5 + 4];
                        f13 = arr_f1[v5 + 5];
                        f8 = arr_f1[v5 + 2];
                        f9 = arr_f1[v5 + 3];
                        break;
                    }
                    case 72: {
                        v5 = v4;
                        arr_f1 = arr_f;
                        v6 = 72;
                        v7 = v1;
                        path0.lineTo(arr_f1[v5], f13);
                        f12 = arr_f1[v5];
                        break;
                    }
                    case 76: {
                        v5 = v4;
                        path0.lineTo(arr_f[v5], arr_f[v5 + 1]);
                        f12 = arr_f[v5];
                        f13 = arr_f[v5 + 1];
                        arr_f1 = arr_f;
                        v6 = v2;
                        v7 = v1;
                        break;
                    }
                    case 77: {
                        v5 = v4;
                        f12 = arr_f[v5];
                        f13 = arr_f[v5 + 1];
                        if(v5 > 0) {
                            path0.lineTo(f12, f13);
                        }
                        else {
                            path0.moveTo(f12, f13);
                            f11 = f13;
                            f10 = f12;
                        }
                        arr_f1 = arr_f;
                        v6 = v2;
                        v7 = v1;
                        break;
                    }
                    case 81: {
                        v5 = v4;
                        arr_f1 = arr_f;
                        v6 = 81;
                        v7 = v1;
                        path0.quadTo(arr_f1[v5], arr_f1[v5 + 1], arr_f1[v5 + 2], arr_f1[v5 + 3]);
                        float f18 = arr_f1[v5];
                        float f19 = arr_f1[v5 + 1];
                        f12 = arr_f1[v5 + 2];
                        f13 = arr_f1[v5 + 3];
                        f8 = f18;
                        f9 = f19;
                        break;
                    }
                    case 83: {
                        v5 = v4;
                        if(v == 99 || v == 0x73 || v == 67 || v == 83) {
                            f21 = f13 * 2.0f - f9;
                            f20 = f12 * 2.0f - f8;
                        }
                        else {
                            f20 = f12;
                            f21 = f13;
                        }
                        path0.cubicTo(f20, f21, arr_f[v5], arr_f[v5 + 1], arr_f[v5 + 2], arr_f[v5 + 3]);
                        float f22 = arr_f[v5];
                        float f23 = arr_f[v5 + 1];
                        f12 = arr_f[v5 + 2];
                        f13 = arr_f[v5 + 3];
                        f9 = f23;
                        f8 = f22;
                        arr_f1 = arr_f;
                        v6 = v2;
                        v7 = v1;
                        break;
                    }
                    case 84: {
                        v5 = v4;
                        if(v == 81 || v == 84 || v == 0x71 || v == 0x74) {
                            f24 = f12 * 2.0f - f8;
                            f25 = f13 * 2.0f - f9;
                        }
                        else {
                            f24 = f12;
                            f25 = f13;
                        }
                        path0.quadTo(f24, f25, arr_f[v5], arr_f[v5 + 1]);
                        f26 = arr_f[v5];
                        f27 = arr_f[v5 + 1];
                        goto label_212;
                    }
                    case 86: {
                        v5 = v4;
                        arr_f1 = arr_f;
                        v6 = 86;
                        v7 = v1;
                        path0.lineTo(f12, arr_f1[v5]);
                        f13 = arr_f1[v5];
                        break;
                    }
                    case 97: {
                        v5 = v4;
                        arr_f1 = arr_f;
                        v6 = 97;
                        v7 = v1;
                        k.d(path0, f12, f13, arr_f[v5 + 5] + f12, arr_f[v5 + 6] + f13, arr_f[v5], arr_f[v5 + 1], arr_f[v5 + 2], arr_f[v5 + 3] != 0.0f, arr_f[v5 + 4] != 0.0f);
                        f12 += arr_f1[v5 + 5];
                        f13 += arr_f1[v5 + 6];
                        f9 = f13;
                        f8 = f12;
                        break;
                    }
                    case 99: {
                        v5 = v4;
                        path0.rCubicTo(arr_f[v5], arr_f[v5 + 1], arr_f[v5 + 2], arr_f[v5 + 3], arr_f[v5 + 4], arr_f[v5 + 5]);
                        f24 = f12 + arr_f[v5 + 2];
                        f25 = f13 + arr_f[v5 + 3];
                        f26 = f12 + arr_f[v5 + 4];
                        f27 = arr_f[v5 + 5] + f13;
                        goto label_212;
                    }
                    case 104: {
                        v5 = v4;
                        path0.rLineTo(arr_f[v5], 0.0f);
                        f12 += arr_f[v5];
                        arr_f1 = arr_f;
                        v6 = v2;
                        v7 = v1;
                        break;
                    }
                    case 108: {
                        v5 = v4;
                        path0.rLineTo(arr_f[v5], arr_f[v5 + 1]);
                        f12 += arr_f[v5];
                        f13 += arr_f[v5 + 1];
                        arr_f1 = arr_f;
                        v6 = v2;
                        v7 = v1;
                        break;
                    }
                    case 109: {
                        v5 = v4;
                        float f28 = arr_f[v5];
                        f12 += f28;
                        float f29 = arr_f[v5 + 1];
                        f13 += f29;
                        if(v5 > 0) {
                            path0.rLineTo(f28, f29);
                        }
                        else {
                            path0.rMoveTo(f28, f29);
                            f11 = f13;
                            f10 = f12;
                        }
                        arr_f1 = arr_f;
                        v6 = v2;
                        v7 = v1;
                        break;
                    }
                    case 0x71: {
                        v5 = v4;
                        path0.rQuadTo(arr_f[v5], arr_f[v5 + 1], arr_f[v5 + 2], arr_f[v5 + 3]);
                        float f30 = f12 + arr_f[v5];
                        float f31 = arr_f[v5 + 1] + f13;
                        float f32 = f12 + arr_f[v5 + 2];
                        f13 += arr_f[v5 + 3];
                        f9 = f31;
                        f8 = f30;
                        arr_f1 = arr_f;
                        v6 = 0x71;
                        v7 = v1;
                        f12 = f32;
                        break;
                    }
                    case 0x73: {
                        if(v == 99 || v == 0x73 || v == 67 || v == 83) {
                            f34 = f13 - f9;
                            f33 = f12 - f8;
                        }
                        else {
                            f33 = 0.0f;
                            f34 = 0.0f;
                        }
                        v5 = v4;
                        path0.rCubicTo(f33, f34, arr_f[v4], arr_f[v4 + 1], arr_f[v4 + 2], arr_f[v4 + 3]);
                        f24 = f12 + arr_f[v5];
                        f25 = f13 + arr_f[v4 + 1];
                        f26 = f12 + arr_f[v4 + 2];
                        f27 = arr_f[v4 + 3] + f13;
                    label_212:
                        f9 = f25;
                        f8 = f24;
                        arr_f1 = arr_f;
                        v6 = v2;
                        v7 = v1;
                        f12 = f26;
                        f13 = f27;
                        break;
                    }
                    case 0x76: {
                        v5 = v4;
                        path0.rLineTo(0.0f, arr_f[v5]);
                        f13 += arr_f[v5];
                        arr_f1 = arr_f;
                        v6 = v2;
                        v7 = v1;
                        break;
                    }
                    default: {
                        if(v2 == 0x74) {
                            if(v == 0x71 || v == 0x74 || v == 81 || v == 84) {
                                f15 = f12 - f8;
                                f14 = f13 - f9;
                            }
                            else {
                                f14 = 0.0f;
                                f15 = 0.0f;
                            }
                            path0.rQuadTo(f15, f14, arr_f[v4], arr_f[v4 + 1]);
                            float f16 = f15 + f12;
                            float f17 = f14 + f13;
                            f12 += arr_f[v4];
                            f13 += arr_f[v4 + 1];
                            f9 = f17;
                            v5 = v4;
                            arr_f1 = arr_f;
                            v6 = 0x74;
                            v7 = v1;
                            f8 = f16;
                        }
                        else {
                            v5 = v4;
                            arr_f1 = arr_f;
                            v6 = v2;
                            v7 = v1;
                        }
                        break;
                    }
                }
                v4 = v5 + v3;
                v = v6;
                v2 = v;
                arr_f = arr_f1;
                v1 = v7;
            }
            f = f12;
            f1 = f13;
            f2 = f8;
            f3 = f9;
            f4 = f10;
            f5 = f11;
            v = k0.a;
            ++v1;
        }
    }

    public static void updateNodes(k[] arr_k, k[] arr_k1) {
        for(int v = 0; v < arr_k1.length; ++v) {
            arr_k[v].a = arr_k1[v].a;
            for(int v1 = 0; v1 < arr_k1[v].b.length; ++v1) {
                arr_k[v].b[v1] = arr_k1[v].b[v1];
            }
        }
    }
}

