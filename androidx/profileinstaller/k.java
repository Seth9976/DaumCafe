package androidx.profileinstaller;

import androidx.compose.animation.j0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Map.Entry;
import java.util.TreeMap;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;
import jeb.synthetic.TWR;

public abstract class k {
    public static final byte[] a;
    public static final byte[] b;

    static {
        k.a = new byte[]{0x70, 0x72, 0x6F, 0};
        k.b = new byte[]{0x70, 0x72, 109, 0};
    }

    public static byte[] a(byte[] arr_b) {
        Deflater deflater0 = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream0 = new DeflaterOutputStream(byteArrayOutputStream0, deflater0);
            try {
                deflaterOutputStream0.write(arr_b);
            }
            catch(Throwable throwable1) {
                TWR.safeClose$NT(deflaterOutputStream0, throwable1);
                throw throwable1;
            }
            deflaterOutputStream0.close();
        }
        catch(Throwable throwable0) {
            deflater0.end();
            throw throwable0;
        }
        deflater0.end();
        return byteArrayOutputStream0.toByteArray();
    }

    public static byte[] b(b[] arr_b, byte[] arr_b1) {
        int v = 0;
        int v2 = 0;
        for(int v1 = 0; v1 < arr_b.length; ++v1) {
            b b0 = arr_b[v1];
            byte[] arr_b2 = k.d(arr_b1, b0.a, b0.b).getBytes(StandardCharsets.UTF_8);
            v2 += (b0.g * 2 + 7 & -8) / 8 + (b0.e * 2 + (arr_b2.length + 16) + b0.f);
        }
        ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream(v2);
        if(Arrays.equals(arr_b1, p.c)) {
            while(v < arr_b.length) {
                b b1 = arr_b[v];
                k.p(byteArrayOutputStream0, b1, k.d(arr_b1, b1.a, b1.b));
                k.o(byteArrayOutputStream0, b1);
                ++v;
            }
        }
        else {
            for(int v3 = 0; v3 < arr_b.length; ++v3) {
                b b2 = arr_b[v3];
                k.p(byteArrayOutputStream0, b2, k.d(arr_b1, b2.a, b2.b));
            }
            while(v < arr_b.length) {
                k.o(byteArrayOutputStream0, arr_b[v]);
                ++v;
            }
        }
        if(byteArrayOutputStream0.size() != v2) {
            throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream0.size() + " expected=" + v2);
        }
        return byteArrayOutputStream0.toByteArray();
    }

    public static boolean c(File file0) {
        if(file0.isDirectory()) {
            File[] arr_file = file0.listFiles();
            if(arr_file == null) {
                return false;
            }
            boolean z = true;
            for(int v = 0; v < arr_file.length; ++v) {
                z = k.c(arr_file[v]) && z;
            }
            return z;
        }
        file0.delete();
        return true;
    }

    public static String d(byte[] arr_b, String s, String s1) {
        String s2;
        byte[] arr_b1 = p.e;
        boolean z = Arrays.equals(arr_b, arr_b1);
        byte[] arr_b2 = p.d;
        if(z) {
            s2 = ":";
        }
        else if(!Arrays.equals(arr_b, arr_b2)) {
            s2 = "!";
        }
        else {
            s2 = ":";
        }
        if(s.length() <= 0) {
            if("!".equals(s2)) {
                return s1.replace(":", "!");
            }
            return ":".equals(s2) ? s1.replace("!", ":") : s1;
        }
        if(s1.equals("classes.dex")) {
            return s;
        }
        if(!s1.contains("!") && !s1.contains(":")) {
            if(s1.endsWith(".apk")) {
                return s1;
            }
            StringBuilder stringBuilder0 = j0.s(s);
            if(Arrays.equals(arr_b, arr_b1)) {
                return j0.r(stringBuilder0, ":", s1);
            }
            return Arrays.equals(arr_b, arr_b2) ? j0.r(stringBuilder0, ":", s1) : j0.r(stringBuilder0, "!", s1);
        }
        if("!".equals(s2)) {
            return s1.replace(":", "!");
        }
        return ":".equals(s2) ? s1.replace("!", ":") : s1;
    }

    public static byte[] e(InputStream inputStream0, int v) {
        byte[] arr_b = new byte[v];
        for(int v1 = 0; v1 < v; v1 += v2) {
            int v2 = inputStream0.read(arr_b, v1, v - v1);
            if(v2 < 0) {
                throw new IllegalStateException("Not enough bytes to read: " + v);
            }
        }
        return arr_b;
    }

    public static int[] f(ByteArrayInputStream byteArrayInputStream0, int v) {
        int[] arr_v = new int[v];
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            v2 += (int)k.l(byteArrayInputStream0, 2);
            arr_v[v1] = v2;
        }
        return arr_v;
    }

    public static byte[] g(FileInputStream fileInputStream0, int v, int v1) {
        byte[] arr_b;
        Inflater inflater0 = new Inflater();
        try {
            arr_b = new byte[v1];
            byte[] arr_b1 = new byte[0x800];
            int v2 = 0;
            int v3 = 0;
            while(!inflater0.finished() && !inflater0.needsDictionary() && v2 < v) {
                int v4 = fileInputStream0.read(arr_b1);
                if(v4 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + v + " bytes");
                }
                inflater0.setInput(arr_b1, 0, v4);
                try {
                    v3 += inflater0.inflate(arr_b, v3, v1 - v3);
                    v2 += v4;
                }
                catch(DataFormatException dataFormatException0) {
                    throw new IllegalStateException(dataFormatException0.getMessage());
                }
            }
            if(v2 != v) {
                throw new IllegalStateException("Didn\'t read enough bytes during decompression. expected=" + v + " actual=" + v2);
            }
            if(!inflater0.finished()) {
                throw new IllegalStateException("Inflater did not finish");
            }
        }
        catch(Throwable throwable0) {
            inflater0.end();
            throw throwable0;
        }
        inflater0.end();
        return arr_b;
    }

    public static b[] h(FileInputStream fileInputStream0, byte[] arr_b, byte[] arr_b1, b[] arr_b2) {
        b[] arr_b7;
        b[] arr_b5;
        byte[] arr_b3 = p.f;
        if(Arrays.equals(arr_b, arr_b3)) {
            if(Arrays.equals(p.a, arr_b1)) {
                throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            if(!Arrays.equals(arr_b, arr_b3)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int v = (int)k.l(fileInputStream0, 1);
            long v1 = k.l(fileInputStream0, 4);
            byte[] arr_b4 = k.g(fileInputStream0, ((int)k.l(fileInputStream0, 4)), ((int)v1));
            if(fileInputStream0.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b4);
            try {
                arr_b5 = k.i(byteArrayInputStream0, v, arr_b2);
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(byteArrayInputStream0, throwable0);
                throw throwable0;
            }
            byteArrayInputStream0.close();
            return arr_b5;
        }
        if(!Arrays.equals(arr_b, p.g)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int v2 = (int)k.l(fileInputStream0, 2);
        long v3 = k.l(fileInputStream0, 4);
        byte[] arr_b6 = k.g(fileInputStream0, ((int)k.l(fileInputStream0, 4)), ((int)v3));
        if(fileInputStream0.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream1 = new ByteArrayInputStream(arr_b6);
        try {
            arr_b7 = k.j(byteArrayInputStream1, arr_b1, v2, arr_b2);
        }
        catch(Throwable throwable1) {
            TWR.safeClose$NT(byteArrayInputStream1, throwable1);
            throw throwable1;
        }
        byteArrayInputStream1.close();
        return arr_b7;
    }

    public static b[] i(ByteArrayInputStream byteArrayInputStream0, int v, b[] arr_b) {
        if(byteArrayInputStream0.available() == 0) {
            return new b[0];
        }
        if(v != arr_b.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] arr_s = new String[v];
        int[] arr_v = new int[v];
        for(int v2 = 0; v2 < v; ++v2) {
            int v3 = (int)k.l(byteArrayInputStream0, 2);
            arr_v[v2] = (int)k.l(byteArrayInputStream0, 2);
            arr_s[v2] = new String(k.e(byteArrayInputStream0, v3), StandardCharsets.UTF_8);
        }
        for(int v1 = 0; v1 < v; ++v1) {
            b b0 = arr_b[v1];
            if(!b0.b.equals(arr_s[v1])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int v4 = arr_v[v1];
            b0.e = v4;
            b0.h = k.f(byteArrayInputStream0, v4);
        }
        return arr_b;
    }

    public static b[] j(ByteArrayInputStream byteArrayInputStream0, byte[] arr_b, int v, b[] arr_b1) {
        if(byteArrayInputStream0.available() == 0) {
            return new b[0];
        }
        if(v != arr_b1.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for(int v1 = 0; v1 < v; ++v1) {
            k.l(byteArrayInputStream0, 2);
            String s = new String(k.e(byteArrayInputStream0, ((int)k.l(byteArrayInputStream0, 2))), StandardCharsets.UTF_8);
            long v2 = k.l(byteArrayInputStream0, 4);
            int v3 = (int)k.l(byteArrayInputStream0, 2);
            b b0 = null;
            if(arr_b1.length > 0) {
                int v4 = s.indexOf("!") >= 0 ? s.indexOf("!") : s.indexOf(":");
                String s1 = v4 <= 0 ? s : s.substring(v4 + 1);
                for(int v5 = 0; v5 < arr_b1.length; ++v5) {
                    if(arr_b1[v5].b.equals(s1)) {
                        b0 = arr_b1[v5];
                        break;
                    }
                }
            }
            if(b0 == null) {
                throw new IllegalStateException("Missing profile key: " + s);
            }
            b0.d = v2;
            int[] arr_v = k.f(byteArrayInputStream0, v3);
            if(Arrays.equals(arr_b, p.e)) {
                b0.e = v3;
                b0.h = arr_v;
            }
        }
        return arr_b1;
    }

    public static b[] k(FileInputStream fileInputStream0, byte[] arr_b, String s) {
        b[] arr_b2;
        if(!Arrays.equals(arr_b, p.b)) {
            throw new IllegalStateException("Unsupported version");
        }
        int v = (int)k.l(fileInputStream0, 1);
        long v1 = k.l(fileInputStream0, 4);
        byte[] arr_b1 = k.g(fileInputStream0, ((int)k.l(fileInputStream0, 4)), ((int)v1));
        if(fileInputStream0.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(arr_b1);
        try {
            arr_b2 = k.m(byteArrayInputStream0, s, v);
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(byteArrayInputStream0, throwable0);
            throw throwable0;
        }
        byteArrayInputStream0.close();
        return arr_b2;
    }

    public static long l(InputStream inputStream0, int v) {
        byte[] arr_b = k.e(inputStream0, v);
        long v1 = 0L;
        for(int v2 = 0; v2 < v; ++v2) {
            v1 += ((long)(arr_b[v2] & 0xFF)) << v2 * 8;
        }
        return v1;
    }

    public static b[] m(ByteArrayInputStream byteArrayInputStream0, String s, int v) {
        TreeMap treeMap1;
        if(byteArrayInputStream0.available() == 0) {
            return new b[0];
        }
        b[] arr_b = new b[v];
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = (int)k.l(byteArrayInputStream0, 2);
            int v3 = (int)k.l(byteArrayInputStream0, 2);
            long v4 = k.l(byteArrayInputStream0, 4);
            long v5 = k.l(byteArrayInputStream0, 4);
            long v6 = k.l(byteArrayInputStream0, 4);
            String s1 = new String(k.e(byteArrayInputStream0, v2), StandardCharsets.UTF_8);
            TreeMap treeMap0 = new TreeMap();
            arr_b[v1] = new b(s, s1, v5, v3, ((int)v4), ((int)v6), new int[v3], treeMap0);
        }
        for(int v7 = 0; v7 < v; ++v7) {
            b b0 = arr_b[v7];
            int v8 = byteArrayInputStream0.available() - b0.f;
            int v9 = 0;
            while(true) {
                int v10 = byteArrayInputStream0.available();
                treeMap1 = b0.i;
                if(v10 <= v8) {
                    break;
                }
                v9 += (int)k.l(byteArrayInputStream0, 2);
                treeMap1.put(v9, 1);
                for(int v11 = (int)k.l(byteArrayInputStream0, 2); v11 > 0; --v11) {
                    k.l(byteArrayInputStream0, 2);
                    int v12 = (int)k.l(byteArrayInputStream0, 1);
                    if(v12 != 6 && v12 != 7) {
                        while(v12 > 0) {
                            k.l(byteArrayInputStream0, 1);
                            for(int v13 = (int)k.l(byteArrayInputStream0, 1); v13 > 0; --v13) {
                                k.l(byteArrayInputStream0, 2);
                            }
                            --v12;
                        }
                    }
                }
            }
            if(byteArrayInputStream0.available() != v8) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            b0.h = k.f(byteArrayInputStream0, b0.e);
            int v14 = b0.g;
            BitSet bitSet0 = BitSet.valueOf(k.e(byteArrayInputStream0, (v14 * 2 + 7 & -8) / 8));
            for(int v15 = 0; v15 < v14; ++v15) {
                int v16 = bitSet0.get(v15) ? 2 : 0;
                if(bitSet0.get(v15 + v14)) {
                    v16 |= 4;
                }
                if(v16 != 0) {
                    Integer integer0 = (Integer)treeMap1.get(v15);
                    if(integer0 == null) {
                        integer0 = 0;
                    }
                    treeMap1.put(v15, ((int)(v16 | ((int)integer0))));
                }
            }
        }
        return arr_b;
    }

    public static boolean n(ByteArrayOutputStream byteArrayOutputStream0, byte[] arr_b, b[] arr_b1) {
        int v13;
        ArrayList arrayList3;
        q q2;
        ArrayList arrayList2;
        byte[] arr_b7;
        byte[] arr_b6;
        q q1;
        q q0;
        byte[] arr_b2 = p.a;
        if(Arrays.equals(arr_b, arr_b2)) {
            ArrayList arrayList0 = new ArrayList(3);
            ArrayList arrayList1 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream1 = new ByteArrayOutputStream();
            try {
                k.t(byteArrayOutputStream1, arr_b1.length);
                int v1 = 2;
                for(int v = 0; v < arr_b1.length; ++v) {
                    b b0 = arr_b1[v];
                    k.s(byteArrayOutputStream1, b0.c, 4);
                    k.s(byteArrayOutputStream1, b0.d, 4);
                    k.s(byteArrayOutputStream1, ((long)b0.g), 4);
                    String s = k.d(arr_b2, b0.a, b0.b);
                    Charset charset0 = StandardCharsets.UTF_8;
                    byte[] arr_b3 = s.getBytes(charset0);
                    k.t(byteArrayOutputStream1, arr_b3.length);
                    v1 = v1 + 14 + arr_b3.length;
                    byteArrayOutputStream1.write(s.getBytes(charset0));
                }
                byte[] arr_b4 = byteArrayOutputStream1.toByteArray();
                if(v1 != arr_b4.length) {
                    throw new IllegalStateException("Expected size " + v1 + ", does not match actual size " + arr_b4.length);
                }
                q0 = new q(FileSectionType.DEX_FILES, arr_b4, false);
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(byteArrayOutputStream1, throwable0);
                throw throwable0;
            }
            byteArrayOutputStream1.close();
            arrayList0.add(q0);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            int v3 = 0;
            try {
                for(int v2 = 0; v2 < arr_b1.length; ++v2) {
                    b b1 = arr_b1[v2];
                    k.t(byteArrayOutputStream2, v2);
                    k.t(byteArrayOutputStream2, b1.e);
                    v3 = v3 + 4 + b1.e * 2;
                    int[] arr_v = b1.h;
                    int v4 = 0;
                    for(int v5 = 0; v4 < arr_v.length; v5 = v6) {
                        int v6 = arr_v[v4];
                        k.t(byteArrayOutputStream2, v6 - v5);
                        ++v4;
                    }
                }
                byte[] arr_b5 = byteArrayOutputStream2.toByteArray();
                if(v3 != arr_b5.length) {
                    throw new IllegalStateException("Expected size " + v3 + ", does not match actual size " + arr_b5.length);
                }
                q1 = new q(FileSectionType.CLASSES, arr_b5, true);
            }
            catch(Throwable throwable1) {
                TWR.safeClose$NT(byteArrayOutputStream2, throwable1);
                throw throwable1;
            }
            byteArrayOutputStream2.close();
            arrayList0.add(q1);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int v8 = 0;
            try {
                for(int v7 = 0; v7 < arr_b1.length; ++v7) {
                    b b2 = arr_b1[v7];
                    int v9 = 0;
                    for(Object object0: b2.i.entrySet()) {
                        v9 |= (int)(((Integer)((Map.Entry)object0).getValue()));
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        k.q(byteArrayOutputStream4, v9, b2);
                        arr_b6 = byteArrayOutputStream4.toByteArray();
                    }
                    catch(Throwable throwable3) {
                        TWR.safeClose$NT(byteArrayOutputStream4, throwable3);
                        throw throwable3;
                    }
                    byteArrayOutputStream4.close();
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        k.r(byteArrayOutputStream5, b2);
                        arr_b7 = byteArrayOutputStream5.toByteArray();
                    }
                    catch(Throwable throwable4) {
                        TWR.safeClose$NT(byteArrayOutputStream5, throwable4);
                        throw throwable4;
                    }
                    byteArrayOutputStream5.close();
                    k.t(byteArrayOutputStream3, v7);
                    int v10 = arr_b6.length + 2 + arr_b7.length;
                    k.s(byteArrayOutputStream3, ((long)v10), 4);
                    k.t(byteArrayOutputStream3, v9);
                    byteArrayOutputStream3.write(arr_b6);
                    byteArrayOutputStream3.write(arr_b7);
                    v8 = v8 + 6 + v10;
                }
                arrayList2 = arrayList1;
                byte[] arr_b8 = byteArrayOutputStream3.toByteArray();
                if(v8 != arr_b8.length) {
                    throw new IllegalStateException("Expected size " + v8 + ", does not match actual size " + arr_b8.length);
                }
                q2 = new q(FileSectionType.METHODS, arr_b8, true);
            }
            catch(Throwable throwable2) {
                TWR.safeClose$NT(byteArrayOutputStream3, throwable2);
                throw throwable2;
            }
            byteArrayOutputStream3.close();
            arrayList0.add(q2);
            long v11 = 12L + ((long)(arrayList0.size() * 16));
            k.s(byteArrayOutputStream0, ((long)arrayList0.size()), 4);
            int v12 = 0;
            while(v12 < arrayList0.size()) {
                q q3 = (q)arrayList0.get(v12);
                k.s(byteArrayOutputStream0, q3.a.getValue(), 4);
                k.s(byteArrayOutputStream0, v11, 4);
                byte[] arr_b9 = q3.b;
                if(q3.c) {
                    byte[] arr_b10 = k.a(arr_b9);
                    arrayList3 = arrayList2;
                    arrayList3.add(arr_b10);
                    k.s(byteArrayOutputStream0, ((long)arr_b10.length), 4);
                    k.s(byteArrayOutputStream0, ((long)arr_b9.length), 4);
                    v13 = arr_b10.length;
                }
                else {
                    arrayList3 = arrayList2;
                    arrayList3.add(arr_b9);
                    k.s(byteArrayOutputStream0, ((long)arr_b9.length), 4);
                    k.s(byteArrayOutputStream0, 0L, 4);
                    v13 = arr_b9.length;
                }
                v11 += (long)v13;
                ++v12;
                arrayList2 = arrayList3;
            }
            for(int v14 = 0; v14 < arrayList2.size(); ++v14) {
                byteArrayOutputStream0.write(((byte[])arrayList2.get(v14)));
            }
            return true;
        }
        byte[] arr_b11 = p.b;
        if(Arrays.equals(arr_b, arr_b11)) {
            byte[] arr_b12 = k.b(arr_b1, arr_b11);
            k.s(byteArrayOutputStream0, ((long)arr_b1.length), 1);
            k.s(byteArrayOutputStream0, ((long)arr_b12.length), 4);
            byte[] arr_b13 = k.a(arr_b12);
            k.s(byteArrayOutputStream0, ((long)arr_b13.length), 4);
            byteArrayOutputStream0.write(arr_b13);
            return true;
        }
        byte[] arr_b14 = p.d;
        if(Arrays.equals(arr_b, arr_b14)) {
            k.s(byteArrayOutputStream0, ((long)arr_b1.length), 1);
            for(int v15 = 0; v15 < arr_b1.length; ++v15) {
                b b3 = arr_b1[v15];
                String s1 = k.d(arr_b14, b3.a, b3.b);
                Charset charset1 = StandardCharsets.UTF_8;
                k.t(byteArrayOutputStream0, s1.getBytes(charset1).length);
                k.t(byteArrayOutputStream0, b3.h.length);
                k.s(byteArrayOutputStream0, ((long)(b3.i.size() * 4)), 4);
                k.s(byteArrayOutputStream0, b3.c, 4);
                byteArrayOutputStream0.write(s1.getBytes(charset1));
                for(Object object1: b3.i.keySet()) {
                    k.t(byteArrayOutputStream0, ((int)(((Integer)object1))));
                    k.t(byteArrayOutputStream0, 0);
                }
                int[] arr_v1 = b3.h;
                for(int v16 = 0; v16 < arr_v1.length; ++v16) {
                    k.t(byteArrayOutputStream0, arr_v1[v16]);
                }
            }
            return true;
        }
        byte[] arr_b15 = p.c;
        if(Arrays.equals(arr_b, arr_b15)) {
            byte[] arr_b16 = k.b(arr_b1, arr_b15);
            k.s(byteArrayOutputStream0, ((long)arr_b1.length), 1);
            k.s(byteArrayOutputStream0, ((long)arr_b16.length), 4);
            byte[] arr_b17 = k.a(arr_b16);
            k.s(byteArrayOutputStream0, ((long)arr_b17.length), 4);
            byteArrayOutputStream0.write(arr_b17);
            return true;
        }
        byte[] arr_b18 = p.e;
        if(Arrays.equals(arr_b, arr_b18)) {
            k.t(byteArrayOutputStream0, arr_b1.length);
            for(int v17 = 0; v17 < arr_b1.length; ++v17) {
                b b4 = arr_b1[v17];
                String s2 = k.d(arr_b18, b4.a, b4.b);
                Charset charset2 = StandardCharsets.UTF_8;
                k.t(byteArrayOutputStream0, s2.getBytes(charset2).length);
                k.t(byteArrayOutputStream0, b4.i.size());
                k.t(byteArrayOutputStream0, b4.h.length);
                k.s(byteArrayOutputStream0, b4.c, 4);
                byteArrayOutputStream0.write(s2.getBytes(charset2));
                for(Object object2: b4.i.keySet()) {
                    k.t(byteArrayOutputStream0, ((int)(((Integer)object2))));
                }
                int[] arr_v2 = b4.h;
                for(int v18 = 0; v18 < arr_v2.length; ++v18) {
                    k.t(byteArrayOutputStream0, arr_v2[v18]);
                }
            }
            return true;
        }
        return false;
    }

    public static void o(ByteArrayOutputStream byteArrayOutputStream0, b b0) {
        k.r(byteArrayOutputStream0, b0);
        int[] arr_v = b0.h;
        int v = 0;
        for(int v1 = 0; v < arr_v.length; v1 = v2) {
            int v2 = arr_v[v];
            k.t(byteArrayOutputStream0, v2 - v1);
            ++v;
        }
        int v3 = b0.g;
        byte[] arr_b = new byte[(v3 * 2 + 7 & -8) / 8];
        for(Object object0: b0.i.entrySet()) {
            int v4 = (int)(((Integer)((Map.Entry)object0).getKey()));
            int v5 = (int)(((Integer)((Map.Entry)object0).getValue()));
            if((v5 & 2) != 0) {
                arr_b[v4 / 8] = (byte)(arr_b[v4 / 8] | 1 << v4 % 8);
            }
            if((v5 & 4) != 0) {
                int v6 = v4 + v3;
                arr_b[v6 / 8] = (byte)(1 << v6 % 8 | arr_b[v6 / 8]);
            }
        }
        byteArrayOutputStream0.write(arr_b);
    }

    public static void p(ByteArrayOutputStream byteArrayOutputStream0, b b0, String s) {
        Charset charset0 = StandardCharsets.UTF_8;
        k.t(byteArrayOutputStream0, s.getBytes(charset0).length);
        k.t(byteArrayOutputStream0, b0.e);
        k.s(byteArrayOutputStream0, ((long)b0.f), 4);
        k.s(byteArrayOutputStream0, b0.c, 4);
        k.s(byteArrayOutputStream0, ((long)b0.g), 4);
        byteArrayOutputStream0.write(s.getBytes(charset0));
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream0, int v, b b0) {
        int v1 = b0.g;
        byte[] arr_b = new byte[(Integer.bitCount(v & -2) * v1 + 7 & -8) / 8];
        for(Object object0: b0.i.entrySet()) {
            int v2 = (int)(((Integer)((Map.Entry)object0).getKey()));
            int v3 = (int)(((Integer)((Map.Entry)object0).getValue()));
            int v4 = 0;
            for(int v5 = 1; v5 <= 4; v5 <<= 1) {
                if(v5 != 1 && (v5 & v) != 0) {
                    if((v5 & v3) == v5) {
                        int v6 = v4 * v1 + v2;
                        arr_b[v6 / 8] = (byte)(1 << v6 % 8 | arr_b[v6 / 8]);
                    }
                    ++v4;
                }
            }
        }
        byteArrayOutputStream0.write(arr_b);
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream0, b b0) {
        int v = 0;
        for(Object object0: b0.i.entrySet()) {
            int v1 = (int)(((Integer)((Map.Entry)object0).getKey()));
            if((((int)(((Integer)((Map.Entry)object0).getValue()))) & 1) != 0) {
                k.t(byteArrayOutputStream0, v1 - v);
                k.t(byteArrayOutputStream0, 0);
                v = v1;
            }
        }
    }

    public static void s(ByteArrayOutputStream byteArrayOutputStream0, long v, int v1) {
        byte[] arr_b = new byte[v1];
        for(int v2 = 0; v2 < v1; ++v2) {
            arr_b[v2] = (byte)(((int)(v >> v2 * 8 & 0xFFL)));
        }
        byteArrayOutputStream0.write(arr_b);
    }

    public static void t(ByteArrayOutputStream byteArrayOutputStream0, int v) {
        k.s(byteArrayOutputStream0, ((long)v), 2);
    }
}

