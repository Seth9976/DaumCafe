package com.airbnb.lottie;

import Ab.k;
import L5.t;
import Q9.i;
import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import com.airbnb.lottie.parser.moshi.b;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import jeb.synthetic.TWR;
import okio.N;
import okio.n;
import org.json.JSONObject;
import q2.c;
import q2.g;
import u2.f;
import v2.y;
import w2.d;

public abstract class r {
    public static final HashMap a;
    public static final HashSet b;
    public static final byte[] c;
    public static final byte[] d;

    static {
        r.a = new HashMap();
        r.b = new HashSet();
        r.c = new byte[]{80, 75, 3, 4};
        r.d = new byte[]{0x1F, (byte)0x8B, 8};
    }

    public static L a(String s, Callable callable0, Runnable runnable0) {
        L l0 = null;
        j j0 = s == null ? null : g.getInstance().get(s);
        if(j0 != null) {
            l0 = new L(j0);
        }
        HashMap hashMap0 = r.a;
        if(s != null && hashMap0.containsKey(s)) {
            l0 = (L)hashMap0.get(s);
        }
        if(l0 != null) {
            if(runnable0 != null) {
                runnable0.run();
            }
            return l0;
        }
        L l1 = new L(callable0);
        if(s != null) {
            AtomicBoolean atomicBoolean0 = new AtomicBoolean(false);
            l1.addListener(new o(s, atomicBoolean0, 0));
            l1.addFailureListener(new o(s, atomicBoolean0, 1));
            if(!atomicBoolean0.get()) {
                hashMap0.put(s, l1);
                if(hashMap0.size() == 1) {
                    r.e();
                }
            }
        }
        return l1;
    }

    public static J b(b b0, String s, boolean z) {
        J j4;
        J j3;
        J j2;
        j j0;
        if(s == null) {
            j0 = null;
        }
        else {
            try {
                j0 = g.getInstance().get(s);
            label_4:
                if(j0 == null) {
                    j j1 = y.parse(b0);
                    if(s != null) {
                        g.getInstance().put(s, j1);
                    }
                    j2 = new J(j1);
                    if(z) {
                        goto label_10;
                    }
                    return j2;
                }
                j3 = new J(j0);
                goto label_23;
            }
            catch(Exception exception0) {
                goto label_15;
            }
            catch(Throwable throwable0) {
                goto label_20;
            }
        }
        goto label_4;
    label_10:
        w2.j.closeQuietly(b0);
        return j2;
        try {
            try {
                j3 = new J(j0);
                goto label_23;
            }
            catch(Exception exception0) {
            }
        label_15:
            j4 = new J(exception0);
            if(z) {
                goto label_17;
            }
            return j4;
        }
        catch(Throwable throwable0) {
            goto label_20;
        }
    label_17:
        w2.j.closeQuietly(b0);
        return j4;
    label_20:
        if(z) {
            w2.j.closeQuietly(b0);
        }
        throw throwable0;
    label_23:
        if(z) {
            w2.j.closeQuietly(b0);
        }
        return j3;
    }

    public static J c(Context context0, ZipInputStream zipInputStream0, String s) {
        byte[] arr_b1;
        E e0;
        FileOutputStream fileOutputStream0;
        File file0;
        String s3;
        String s2;
        j j1;
        ZipEntry zipEntry0;
        j j0;
        HashMap hashMap0 = new HashMap();
        HashMap hashMap1 = new HashMap();
        if(s == null) {
            j0 = null;
        }
        else {
            try {
                j0 = g.getInstance().get(s);
            label_6:
                if(j0 != null) {
                    return new J(j0);
                }
                zipEntry0 = zipInputStream0.getNextEntry();
                j1 = null;
                while(true) {
                label_10:
                    if(zipEntry0 == null) {
                        goto label_56;
                    }
                    String s1 = zipEntry0.getName();
                    if(!s1.contains("__MACOSX")) {
                        if(!zipEntry0.getName().equalsIgnoreCase("manifest.json")) {
                            if(zipEntry0.getName().contains(".json")) {
                            }
                            else if(s1.contains(".png") || (s1.contains(".webp") || s1.contains(".jpg") || s1.contains(".jpeg"))) {
                                String[] arr_s = s1.split("/");
                                hashMap0.put(arr_s[arr_s.length - 1], BitmapFactory.decodeStream(zipInputStream0));
                                goto label_52;
                            }
                            else if(s1.contains(".ttf") || s1.contains(".otf")) {
                                String[] arr_s1 = s1.split("/");
                                s2 = arr_s1[arr_s1.length - 1];
                                s3 = s2.split("\\.")[0];
                                file0 = new File(context0.getCacheDir(), s2);
                                new FileOutputStream(file0);
                                goto label_27;
                            }
                            else {
                                zipInputStream0.closeEntry();
                                goto label_52;
                            }
                            goto label_47;
                        }
                        goto label_49;
                    }
                    goto label_51;
                }
            }
            catch(IOException iOException0) {
                goto label_55;
            }
        }
        goto label_6;
        try {
        label_27:
            fileOutputStream0 = new FileOutputStream(file0);
        }
        catch(Throwable throwable0) {
            goto label_41;
        }
        try {
            byte[] arr_b = new byte[0x1000];
            int v;
            while((v = zipInputStream0.read(arr_b)) != -1) {
                fileOutputStream0.write(arr_b, 0, v);
            }
            fileOutputStream0.flush();
            goto label_38;
        }
        catch(Throwable throwable1) {
            try {
                TWR.safeClose$NT(fileOutputStream0, throwable1);
                throw throwable1;
            label_38:
                fileOutputStream0.close();
                goto label_42;
            }
            catch(Throwable throwable0) {
            }
        }
        try {
        label_41:
            d.warning(("Unable to save font " + s3 + " to the temporary file: " + s2 + ". "), throwable0);
        label_42:
            Typeface typeface0 = Typeface.createFromFile(file0);
            if(!file0.delete()) {
                d.warning(("Failed to delete temp font file " + file0.getAbsolutePath() + "."));
            }
            hashMap1.put(s3, typeface0);
            goto label_52;
        label_47:
            j1 = (j)r.b(b.of(N.buffer(N.source(zipInputStream0))), null, false).getValue();
            goto label_52;
        label_49:
            zipInputStream0.closeEntry();
            goto label_52;
        label_51:
            zipInputStream0.closeEntry();
        label_52:
            zipEntry0 = zipInputStream0.getNextEntry();
            goto label_10;
        label_55:
            return new J(iOException0);
        }
        catch(IOException iOException0) {
            goto label_55;
        }
    label_56:
        if(j1 == null) {
            return new J(new IllegalArgumentException("Unable to parse composition"));
        }
        for(Object object0: hashMap0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            String s4 = (String)map$Entry0.getKey();
            for(Object object1: j1.getImages().values()) {
                e0 = (E)object1;
                if(!e0.getFileName().equals(s4)) {
                    continue;
                }
                goto label_70;
            }
            e0 = null;
        label_70:
            if(e0 != null) {
                e0.setBitmap(w2.j.resizeBitmapIfNeeded(((Bitmap)map$Entry0.getValue()), e0.getWidth(), e0.getHeight()));
            }
        }
        for(Object object2: hashMap1.entrySet()) {
            Map.Entry map$Entry1 = (Map.Entry)object2;
            boolean z = false;
            for(Object object3: j1.getFonts().values()) {
                c c0 = (c)object3;
                if(c0.getFamily().equals(map$Entry1.getKey())) {
                    c0.setTypeface(((Typeface)map$Entry1.getValue()));
                    z = true;
                }
            }
            if(!z) {
                d.warning(("Parsed font for " + ((String)map$Entry1.getKey()) + " however it was not found in the animation."));
            }
        }
        if(hashMap0.isEmpty()) {
            for(Object object4: j1.getImages().entrySet()) {
                E e1 = (E)((Map.Entry)object4).getValue();
                if(e1 == null) {
                    return null;
                }
                String s5 = e1.getFileName();
                BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
                bitmapFactory$Options0.inScaled = true;
                bitmapFactory$Options0.inDensity = 0xA0;
                if(s5.startsWith("data:") && s5.indexOf("base64,") > 0) {
                    try {
                        arr_b1 = Base64.decode(s5.substring(s5.indexOf(44) + 1), 0);
                    }
                    catch(IllegalArgumentException illegalArgumentException0) {
                        d.warning("data URL did not have correct base64 format.", illegalArgumentException0);
                        return null;
                    }
                    e1.setBitmap(w2.j.resizeBitmapIfNeeded(BitmapFactory.decodeByteArray(arr_b1, 0, arr_b1.length, bitmapFactory$Options0), e1.getWidth(), e1.getHeight()));
                }
            }
        }
        if(s != null) {
            g.getInstance().put(s, j1);
        }
        return new J(j1);
    }

    public static void clearCache(Context context0) {
        r.a.clear();
        g.getInstance().clear();
        f f0 = com.airbnb.lottie.c.networkCache(context0);
        if(f0 != null) {
            f0.clear();
        }
    }

    public static Boolean d(n n0, byte[] arr_b) {
        try {
            n n1 = n0.peek();
            for(int v = 0; v < arr_b.length; ++v) {
                int v1 = arr_b[v];
                if(n1.readByte() != v1) {
                    return false;
                }
            }
            n1.close();
            return true;
        }
        catch(NoSuchMethodError unused_ex) {
        }
        catch(Exception exception0) {
            d.error("Failed to check zip file header", exception0);
            return false;
        }
        return false;
    }

    public static void e() {
        ArrayList arrayList0 = new ArrayList(r.b);
        if(arrayList0.size() <= 0) {
            return;
        }
        arrayList0.get(0).getClass();
        throw new ClassCastException();
    }

    public static String f(Context context0, int v) {
        return "rawRes" + ((context0.getResources().getConfiguration().uiMode & 0x30) == 0x20 ? "_night_" : "_day_") + v;
    }

    public static L fromAsset(Context context0, String s) {
        return r.fromAsset(context0, s, "asset_" + s);
    }

    public static L fromAsset(Context context0, String s, String s1) {
        return r.a(s1, new l(context0.getApplicationContext(), 0, s, s1), null);
    }

    public static J fromAssetSync(Context context0, String s) {
        return r.fromAssetSync(context0, s, "asset_" + s);
    }

    public static J fromAssetSync(Context context0, String s, String s1) {
        j j0 = s1 == null ? null : g.getInstance().get(s1);
        if(j0 != null) {
            return new J(j0);
        }
        try {
            n n0 = N.buffer(N.source(context0.getAssets().open(s)));
            if(r.d(n0, r.c).booleanValue()) {
                return r.fromZipStreamSync(context0, new ZipInputStream(n0.inputStream()), s1);
            }
            return r.d(n0, r.d).booleanValue() ? r.fromJsonInputStreamSync(new GZIPInputStream(n0.inputStream()), s1) : r.fromJsonInputStreamSync(n0.inputStream(), s1);
        }
        catch(IOException iOException0) {
            return new J(iOException0);
        }
    }

    @Deprecated
    public static L fromJson(JSONObject jSONObject0, String s) {
        return r.a(s, new t(3, jSONObject0, s), null);
    }

    public static L fromJsonInputStream(InputStream inputStream0, String s) {
        return r.a(s, new t(2, inputStream0, s), new k(inputStream0, 18));
    }

    public static L fromJsonInputStream(InputStream inputStream0, String s, boolean z) {
        return r.a(s, new p(inputStream0, s, z), new i(inputStream0, z));
    }

    public static J fromJsonInputStreamSync(InputStream inputStream0, String s) {
        return r.fromJsonInputStreamSync(inputStream0, s, true);
    }

    public static J fromJsonInputStreamSync(InputStream inputStream0, String s, boolean z) {
        return r.fromJsonReaderSync(b.of(N.buffer(N.source(inputStream0))), s, z);
    }

    public static L fromJsonReader(b b0, String s) {
        return r.a(s, new t(4, b0, s), new k(b0, 17));
    }

    public static J fromJsonReaderSync(b b0, String s) {
        return r.fromJsonReaderSync(b0, s, true);
    }

    public static J fromJsonReaderSync(b b0, String s, boolean z) {
        return r.b(b0, s, z);
    }

    public static L fromJsonString(String s, String s1) {
        return r.a(s1, new q(s, s1, 0), null);
    }

    public static J fromJsonStringSync(String s, String s1) {
        return r.fromJsonReaderSync(b.of(N.buffer(N.source(new ByteArrayInputStream(s.getBytes())))), s1);
    }

    @Deprecated
    public static J fromJsonSync(JSONObject jSONObject0, String s) {
        return r.fromJsonStringSync(jSONObject0.toString(), s);
    }

    public static L fromRawRes(Context context0, int v) {
        return r.fromRawRes(context0, v, r.f(context0, v));
    }

    public static L fromRawRes(Context context0, int v, String s) {
        return r.a(s, new com.airbnb.lottie.n(new WeakReference(context0), context0.getApplicationContext(), v, s), null);
    }

    public static J fromRawResSync(Context context0, int v) {
        return r.fromRawResSync(context0, v, r.f(context0, v));
    }

    public static J fromRawResSync(Context context0, int v, String s) {
        j j0 = s == null ? null : g.getInstance().get(s);
        if(j0 != null) {
            return new J(j0);
        }
        try {
            n n0 = N.buffer(N.source(context0.getResources().openRawResource(v)));
            if(r.d(n0, r.c).booleanValue()) {
                return r.fromZipStreamSync(context0, new ZipInputStream(n0.inputStream()), s);
            }
            if(!r.d(n0, r.d).booleanValue()) {
                return r.fromJsonInputStreamSync(n0.inputStream(), s);
            }
            try {
                return r.fromJsonInputStreamSync(new GZIPInputStream(n0.inputStream()), s);
            }
            catch(IOException iOException0) {
                return new J(iOException0);
            }
            return new J(resources$NotFoundException0);
        }
        catch(Resources.NotFoundException resources$NotFoundException0) {
            return new J(resources$NotFoundException0);
        }
    }

    public static L fromUrl(Context context0, String s) {
        return r.fromUrl(context0, s, "url_" + s);
    }

    public static L fromUrl(Context context0, String s, String s1) {
        return r.a(s1, new l(context0, 1, s, s1), null);
    }

    public static J fromUrlSync(Context context0, String s) {
        return r.fromUrlSync(context0, s, s);
    }

    public static J fromUrlSync(Context context0, String s, String s1) {
        j j0 = s1 == null ? null : g.getInstance().get(s1);
        if(j0 != null) {
            return new J(j0);
        }
        J j1 = com.airbnb.lottie.c.networkFetcher(context0).fetchSync(context0, s, s1);
        if(s1 != null && j1.getValue() != null) {
            g.getInstance().put(s1, ((j)j1.getValue()));
        }
        return j1;
    }

    public static L fromZipStream(Context context0, ZipInputStream zipInputStream0, String s) {
        return r.a(s, new com.airbnb.lottie.k(context0, zipInputStream0, s, 1), new m(zipInputStream0, 0));
    }

    public static L fromZipStream(Context context0, ZipInputStream zipInputStream0, String s, boolean z) {
        com.airbnb.lottie.k k0 = new com.airbnb.lottie.k(context0, zipInputStream0, s, 0);
        return z ? r.a(s, k0, new m(zipInputStream0, 1)) : r.a(s, k0, null);
    }

    public static L fromZipStream(ZipInputStream zipInputStream0, String s) {
        return r.fromZipStream(null, zipInputStream0, s);
    }

    public static L fromZipStream(ZipInputStream zipInputStream0, String s, boolean z) {
        return r.fromZipStream(null, zipInputStream0, s, z);
    }

    public static J fromZipStreamSync(Context context0, ZipInputStream zipInputStream0, String s) {
        return r.fromZipStreamSync(context0, zipInputStream0, s, true);
    }

    public static J fromZipStreamSync(Context context0, ZipInputStream zipInputStream0, String s, boolean z) {
        J j0;
        try {
            j0 = r.c(context0, zipInputStream0, s);
        }
        catch(Throwable throwable0) {
            if(z) {
                w2.j.closeQuietly(zipInputStream0);
            }
            throw throwable0;
        }
        if(z) {
            w2.j.closeQuietly(zipInputStream0);
        }
        return j0;
    }

    public static J fromZipStreamSync(ZipInputStream zipInputStream0, String s) {
        return r.fromZipStreamSync(zipInputStream0, s, true);
    }

    public static J fromZipStreamSync(ZipInputStream zipInputStream0, String s, boolean z) {
        return r.fromZipStreamSync(null, zipInputStream0, s, z);
    }

    public static void registerLottieTaskIdleListener(M m0) {
        r.b.add(m0);
        r.a.size();
        m0.a();
    }

    public static void setMaxCacheSize(int v) {
        g.getInstance().resize(v);
    }

    public static void unregisterLottieTaskIdleListener(M m0) {
        r.b.remove(m0);
    }
}

