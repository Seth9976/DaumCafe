package kotlin.jvm.internal;

import D2.s;
import I2.A0;
import I2.C0;
import I2.C;
import I2.G;
import I2.I;
import I2.P;
import I2.i0;
import I2.j0;
import I2.j;
import I2.k0;
import I2.l;
import I2.o0;
import I2.p0;
import I2.q0;
import I2.r0;
import I2.s0;
import I2.u0;
import I2.x0;
import I2.y0;
import O2.e;
import O2.m;
import O2.o;
import R2.a;
import X0.b;
import X0.i;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.hardware.biometrics.BiometricPrompt.CryptoObject;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.ParcelFileDescriptor;
import android.security.identity.IdentityCredential;
import android.security.keystore.KeyGenParameterSpec.Builder;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.TextView;
import androidx.concurrent.futures.c;
import androidx.concurrent.futures.g;
import androidx.concurrent.futures.h;
import androidx.recyclerview.widget.G0;
import androidx.recyclerview.widget.f1;
import androidx.recyclerview.widget.v1;
import com.bumptech.glide.f;
import com.bumptech.glide.load.data.q;
import com.bumptech.glide.load.data.t;
import com.bumptech.glide.load.data.u;
import com.bumptech.glide.load.engine.bitmap_recycle.d;
import com.bumptech.glide.load.resource.bitmap.D;
import com.bumptech.glide.load.resource.bitmap.K;
import com.bumptech.glide.load.resource.bitmap.M;
import com.bumptech.glide.load.resource.bitmap.O;
import com.bumptech.glide.load.resource.bitmap.Q;
import com.bumptech.glide.load.resource.bitmap.Y;
import com.bumptech.glide.load.resource.bitmap.h0;
import com.bumptech.glide.load.resource.bitmap.p;
import com.bumptech.glide.n;
import com.google.android.gms.measurement.internal.P1;
import com.google.common.util.concurrent.w;
import java.io.Closeable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import jeb.synthetic.TWR;
import v.H;
import v.V;
import v.W;
import v.X;

public abstract class z {
    public static int A(int v) {
        for(int v1 = 0; v1 < 6; ++v1) {
            int v2 = new int[]{1, 2, 3, 4, 5, 6}[v1];
            if(v2 == 0) {
                throw null;
            }
            if(v2 - 1 == v) {
                return v2;
            }
        }
        return 1;
    }

    public static HashSet B(SQLiteDatabase sQLiteDatabase0, String s) {
        HashSet hashSet0 = new HashSet();
        Cursor cursor0 = sQLiteDatabase0.rawQuery("SELECT * FROM " + s + " LIMIT 0", null);
        try {
            Collections.addAll(hashSet0, cursor0.getColumnNames());
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(cursor0, throwable0);
            throw throwable0;
        }
        cursor0.close();
        return hashSet0;
    }

    public static void C(P1 p10, SQLiteDatabase sQLiteDatabase0) {
        if(p10 == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        File file0 = new File(sQLiteDatabase0.getPath());
        if(!file0.setReadable(false, false)) {
            p10.zzu().zza("Failed to turn off database read permission");
        }
        if(!file0.setWritable(false, false)) {
            p10.zzu().zza("Failed to turn off database write permission");
        }
        if(!file0.setReadable(true, true)) {
            p10.zzu().zza("Failed to turn on database read permission for owner");
        }
        if(!file0.setWritable(true, true)) {
            p10.zzu().zza("Failed to turn on database write permission for owner");
        }
    }

    public static void D(P1 p10, SQLiteDatabase sQLiteDatabase0, String s, String s1, String s2, String[] arr_s) {
        boolean z;
        Cursor cursor0;
        if(p10 == null) {
            throw new IllegalArgumentException("Monitor must not be null");
        }
        try {
            try {
                cursor0 = null;
                cursor0 = sQLiteDatabase0.query("SQLITE_MASTER", new String[]{"name"}, "name=?", new String[]{s}, null, null, null);
                z = cursor0.moveToFirst();
                goto label_15;
            }
            catch(SQLiteException sQLiteException0) {
            }
            p10.zzu().zza("Error querying for table", s, sQLiteException0);
            if(cursor0 != null) {
                goto label_9;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            goto label_13;
        }
    label_9:
        cursor0.close();
    label_10:
        z = false;
        goto label_16;
    label_13:
        TWR.safeClose$NT(cursor0, throwable0);
        throw throwable0;
    label_15:
        cursor0.close();
    label_16:
        if(!z) {
            sQLiteDatabase0.execSQL(s1);
        }
        try {
            HashSet hashSet0 = z.B(sQLiteDatabase0, s);
            String[] arr_s1 = s2.split(",");
            for(int v1 = 0; v1 < arr_s1.length; ++v1) {
                String s3 = arr_s1[v1];
                if(!hashSet0.remove(s3)) {
                    throw new SQLiteException("Table " + s + " is missing required column: " + s3);
                }
            }
            if(arr_s != null) {
                for(int v = 0; v < arr_s.length; v += 2) {
                    if(!hashSet0.remove(arr_s[v])) {
                        sQLiteDatabase0.execSQL(arr_s[v + 1]);
                    }
                }
            }
            if(!hashSet0.isEmpty()) {
                p10.zzu().zza("Table has extra columns. table, columns", s, TextUtils.join(", ", hashSet0));
            }
            return;
        }
        catch(SQLiteException sQLiteException1) {
        }
        p10.zzg().zza("Failed to verify columns on table that was just created", s);
        throw sQLiteException1;
    }

    public static void a(float f, float[] arr_f) {
        if(Float.compare(f, 0.5f) <= 0) {
            arr_f[0] = 1.0f - f * 2.0f;
            arr_f[1] = 0.0f;
            return;
        }
        arr_f[0] = 0.0f;
        arr_f[1] = f * 2.0f - 1.0f;
    }

    public abstract boolean b(h arg1, c arg2, c arg3);

    public abstract boolean c(h arg1, Object arg2, Object arg3);

    public abstract boolean d(h arg1, g arg2, g arg3);

    public static void e(FileDescriptor fileDescriptor0) {
        try {
            i.a(fileDescriptor0);
        }
        catch(Exception unused_ex) {
            Log.e("ExifInterfaceUtils", "Error closing fd.");
        }
    }

    public static void f(Closeable closeable0) {
        if(closeable0 != null) {
            try {
                closeable0.close();
                return;
            }
            catch(RuntimeException runtimeException0) {
            }
            catch(Exception unused_ex) {
                return;
            }
            throw runtimeException0;
        }
    }

    public abstract void g(w arg1, Set arg2);

    public static int h(v1 v10, G0 g00, View view0, View view1, f1 f10, boolean z) {
        if(f10.getChildCount() != 0 && v10.getItemCount() != 0 && view0 != null && view1 != null) {
            if(!z) {
                return Math.abs(f10.getPosition(view0) - f10.getPosition(view1)) + 1;
            }
            int v = g00.getDecoratedEnd(view1);
            int v1 = g00.getDecoratedStart(view0);
            return Math.min(g00.getTotalSpace(), v - v1);
        }
        return 0;
    }

    public static int i(v1 v10, G0 g00, View view0, View view1, f1 f10, boolean z, boolean z1) {
        if(f10.getChildCount() != 0 && v10.getItemCount() != 0 && view0 != null && view1 != null) {
            int v = z1 ? Math.max(0, v10.getItemCount() - Math.max(f10.getPosition(view0), f10.getPosition(view1)) - 1) : Math.max(0, Math.min(f10.getPosition(view0), f10.getPosition(view1)));
            return z ? Math.round(((float)v) * (((float)Math.abs(g00.getDecoratedEnd(view1) - g00.getDecoratedStart(view0))) / ((float)(Math.abs(f10.getPosition(view0) - f10.getPosition(view1)) + 1))) + ((float)(g00.getStartAfterPadding() - g00.getDecoratedStart(view0)))) : v;
        }
        return 0;
    }

    public static boolean isFinite(double f) {
        return Math.getExponent(f) <= 0x3FF;
    }

    public static int j(v1 v10, G0 g00, View view0, View view1, f1 f10, boolean z) {
        if(f10.getChildCount() != 0 && v10.getItemCount() != 0 && view0 != null && view1 != null) {
            return z ? ((int)(((float)(g00.getDecoratedEnd(view1) - g00.getDecoratedStart(view0))) / ((float)(Math.abs(f10.getPosition(view0) - f10.getPosition(view1)) + 1)) * ((float)v10.getItemCount()))) : v10.getItemCount();
        }
        return 0;
    }

    public static long[] k(Serializable serializable0) {
        if(serializable0 instanceof int[]) {
            long[] arr_v = new long[((int[])serializable0).length];
            for(int v = 0; v < ((int[])serializable0).length; ++v) {
                arr_v[v] = (long)((int[])serializable0)[v];
            }
            return arr_v;
        }
        return serializable0 instanceof long[] ? ((long[])serializable0) : null;
    }

    public static void l(b b0, X0.c c0, int v) {
        byte[] arr_b = new byte[0x2000];
        while(v > 0) {
            int v1 = Math.min(v, 0x2000);
            int v2 = b0.read(arr_b, 0, v1);
            if(v2 != v1) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            v -= v2;
            c0.write(arr_b, 0, v2);
        }
    }

    public static void m(InputStream inputStream0, OutputStream outputStream0) {
        byte[] arr_b = new byte[0x2000];
        int v;
        while((v = inputStream0.read(arr_b)) != -1) {
            outputStream0.write(arr_b, 0, v);
        }
    }

    public static n n(com.bumptech.glide.c c0, List list0, a a0) {
        com.bumptech.glide.load.resource.bitmap.i i0;
        K k0;
        d d0 = c0.getBitmapPool();
        com.bumptech.glide.load.engine.bitmap_recycle.b b0 = c0.getArrayPool();
        Context context0 = c0.e.getApplicationContext();
        n n0 = new n();
        n0.register(new p());
        int v = Build.VERSION.SDK_INT;
        n0.register(new D());
        Resources resources0 = context0.getResources();
        List list1 = n0.getImageHeaderParsers();
        O2.b b1 = new O2.b(context0, list1, d0, b0);
        s s0 = h0.parcel(d0);
        com.bumptech.glide.load.resource.bitmap.z z0 = new com.bumptech.glide.load.resource.bitmap.z(n0.getImageHeaderParsers(), resources0.getDisplayMetrics(), d0, b0);
        if(c0.e.getExperiments().isEnabled(f.class)) {
            k0 = new K();
            i0 = new com.bumptech.glide.load.resource.bitmap.i();
        }
        else {
            i0 = new com.bumptech.glide.load.resource.bitmap.h(z0);
            k0 = new Q(z0, b0);
        }
        s s1 = M2.d.streamDecoder(list1, b0);
        Class class0 = InputStream.class;
        n0.append("Animation", class0, Drawable.class, s1);
        s s2 = M2.d.byteBufferDecoder(list1, b0);
        Class class1 = ByteBuffer.class;
        n0.append("Animation", class1, Drawable.class, s2);
        M2.i i1 = new M2.i(context0);
        Class class2 = Drawable.class;
        com.bumptech.glide.load.resource.bitmap.c c1 = new com.bumptech.glide.load.resource.bitmap.c(b0);
        P2.a a1 = new P2.a();
        P2.d d1 = new P2.d();
        ContentResolver contentResolver0 = context0.getContentResolver();
        n n1 = n0.append(class1, new l()).append(class0, new p0(b0));
        Class class3 = Bitmap.class;
        n1.append("Bitmap", class1, class3, i0).append("Bitmap", class0, class3, k0);
        Class class4 = ParcelFileDescriptor.class;
        if(u.isSupported()) {
            n0.append("Bitmap", class4, class3, new M(z0));
        }
        n n2 = n0.append("Bitmap", class4, class3, s0);
        s s3 = h0.asset(d0);
        n n3 = n2.append("Bitmap", AssetFileDescriptor.class, class3, s3).append(class3, class3, u0.getInstance()).append("Bitmap", class3, class3, new Y()).append(class3, c1);
        com.bumptech.glide.load.resource.bitmap.a a2 = new com.bumptech.glide.load.resource.bitmap.a(resources0, i0);
        Class class5 = AssetFileDescriptor.class;
        Class class6 = BitmapDrawable.class;
        n n4 = n3.append("BitmapDrawable", class1, class6, a2).append("BitmapDrawable", class0, class6, new com.bumptech.glide.load.resource.bitmap.a(resources0, k0)).append("BitmapDrawable", class4, class6, new com.bumptech.glide.load.resource.bitmap.a(resources0, s0)).append(class6, new com.bumptech.glide.load.resource.bitmap.b(d0, c1));
        o o0 = new o(list1, b1, b0);
        Class class7 = e.class;
        n n5 = n4.append("Animation", class0, class7, o0).append("Animation", class1, class7, b1).append(class7, new O2.f()).append(B2.b.class, B2.b.class, u0.getInstance());
        m m0 = new m(d0);
        n n6 = n5.append("Bitmap", B2.b.class, class3, m0);
        Class class8 = Uri.class;
        n n7 = n6.append(class8, class2, i1).append(class8, class3, new O(i1, d0)).register(new L2.a());
        I2.n n8 = new I2.n();
        Class class9 = File.class;
        n7.append(class9, class1, n8).append(class9, class0, new G()).append(class9, class9, new N2.a()).append(class9, class4, new C()).append(class9, class9, u0.getInstance()).register(new q(b0));
        if(u.isSupported()) {
            n0.register(new t());
        }
        I2.Y y0 = I2.z.inputStreamFactory(context0);
        I2.Y y1 = I2.z.assetFileDescriptorFactory(context0);
        I2.Y y2 = I2.z.drawableFactory(context0);
        Class class10 = Integer.TYPE;
        n0.append(class10, class0, y0).append(Integer.class, class0, y0).append(class10, class5, y1).append(Integer.class, class5, y1).append(class10, class2, y2).append(Integer.class, class2, y2).append(class8, class0, o0.newStreamFactory(context0)).append(class8, class5, o0.newAssetFileDescriptorFactory(context0));
        k0 k00 = new k0(resources0);
        i0 i00 = new i0(resources0);
        j0 j00 = new j0(resources0);
        n0.append(Integer.class, class8, k00).append(class10, class8, k00).append(Integer.class, class5, i00).append(class10, class5, i00).append(Integer.class, class0, j00).append(class10, class0, j00);
        I2.s s4 = new I2.s();
        n n9 = n0.append(String.class, class0, s4).append(class8, class0, new I2.s());
        s0 s00 = new s0();
        n n10 = n9.append(String.class, class0, s00);
        r0 r00 = new r0();
        n n11 = n10.append(String.class, class4, r00);
        q0 q00 = new q0();
        n11.append(String.class, class5, q00).append(class8, class0, new I2.c(context0.getAssets())).append(class8, class5, new I2.b(context0.getAssets())).append(class8, class0, new J2.c(context0)).append(class8, class0, new J2.e(context0));
        if(v >= 29) {
            n0.append(class8, class0, new J2.i(context0));
            n0.append(class8, class4, new J2.h(context0));
        }
        n n12 = n0.append(class8, class0, new A0(contentResolver0)).append(class8, class4, new y0(contentResolver0)).append(class8, class5, new x0(contentResolver0)).append(class8, class0, new C0());
        J2.l l0 = new J2.l();
        n n13 = n12.append(URL.class, class0, l0).append(class8, class9, new P(context0));
        J2.a a3 = new J2.a();
        n n14 = n13.append(I.class, class0, a3);
        I2.f f0 = new I2.f();
        n n15 = n14.append(byte[].class, class1, f0);
        j j0 = new j();
        n n16 = n15.append(byte[].class, class0, j0).append(class8, class8, u0.getInstance()).append(class2, class2, u0.getInstance()).append(class2, class2, new M2.j()).register(class3, class6, new P2.b(resources0)).register(class3, byte[].class, a1);
        P2.c c2 = new P2.c(d0, a1, d1);
        n16.register(class2, byte[].class, c2).register(class7, byte[].class, d1);
        s s5 = h0.byteBuffer(d0);
        n0.append(class1, class3, s5);
        n0.append(class1, class6, new com.bumptech.glide.load.resource.bitmap.a(resources0, s5));
        for(Object object0: list0) {
            R2.c c3 = (R2.c)object0;
            try {
                c3.registerComponents(context0, c0, n0);
            }
            catch(AbstractMethodError abstractMethodError0) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you\'re using Glide v4. You\'ll need to find and remove (or update) the offending dependency. The v3 module name is: " + c3.getClass().getName(), abstractMethodError0);
            }
        }
        if(a0 != null) {
            a0.registerComponents(context0, c0, n0);
        }
        return n0;
    }

    public static H o() {
        try {
            KeyStore keyStore0 = KeyStore.getInstance("AndroidKeyStore");
            keyStore0.load(null);
            KeyGenParameterSpec.Builder keyGenParameterSpec$Builder0 = V.b("androidxBiometric", 3);
            V.d(keyGenParameterSpec$Builder0);
            V.e(keyGenParameterSpec$Builder0);
            KeyGenerator keyGenerator0 = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            V.c(keyGenerator0, V.a(keyGenParameterSpec$Builder0));
            keyGenerator0.generateKey();
            SecretKey secretKey0 = (SecretKey)keyStore0.getKey("androidxBiometric", null);
            Cipher cipher0 = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher0.init(1, secretKey0);
            return new H(cipher0);
        }
        catch(NoSuchPaddingException | NoSuchAlgorithmException | CertificateException | KeyStoreException | InvalidKeyException | InvalidAlgorithmParameterException | UnrecoverableKeyException | IOException | NoSuchProviderException noSuchPaddingException0) {
            Log.w("CryptoObjectUtils", "Failed to create fake crypto object.", noSuchPaddingException0);
            return null;
        }
    }

    public abstract int p(w arg1);

    public static double q(double f) {
        com.google.common.base.j0.checkArgument(!Double.isNaN(f));
        return Math.max(f, 0.0);
    }

    public static Set r() {
        try {
            Object object0 = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if(object0 == null) {
                return Collections.emptySet();
            }
            for(Object object1: ((Set)object0)) {
                if(!(object1 instanceof int[])) {
                    return Collections.emptySet();
                }
                if(false) {
                    break;
                }
            }
            return (Set)object0;
        }
        catch(Throwable unused_ex) {
            return Collections.emptySet();
        }
    }

    public static long s(double f) {
        com.google.common.base.j0.checkArgument(z.isFinite(f), "not a normal value");
        long v = Double.doubleToRawLongBits(f);
        return Math.getExponent(f) == 0xFFFFFC01 ? (v & 0xFFFFFFFFFFFFFL) << 1 : v & 0xFFFFFFFFFFFFFL | 0x10000000000000L;
    }

    public static void t(InputStream inputStream0, File file0) {
        GZIPOutputStream gZIPOutputStream1;
        GZIPOutputStream gZIPOutputStream0;
        byte[] arr_b;
        try {
            arr_b = new byte[0x2000];
            gZIPOutputStream0 = null;
            gZIPOutputStream1 = new GZIPOutputStream(new FileOutputStream(file0));
        }
        catch(Throwable throwable0) {
            com.google.firebase.crashlytics.internal.common.i.closeQuietly(gZIPOutputStream0);
            throw throwable0;
        }
        try {
            int v;
            while((v = inputStream0.read(arr_b)) > 0) {
                gZIPOutputStream1.write(arr_b, 0, v);
            }
            gZIPOutputStream1.finish();
        }
        catch(Throwable throwable0) {
            gZIPOutputStream0 = gZIPOutputStream1;
            com.google.firebase.crashlytics.internal.common.i.closeQuietly(gZIPOutputStream0);
            throw throwable0;
        }
        com.google.firebase.crashlytics.internal.common.i.closeQuietly(gZIPOutputStream1);
    }

    public static boolean u(EditText editText0) {
        return editText0.getInputType() != 0;
    }

    public static void v(InputConnection inputConnection0, EditorInfo editorInfo0, TextView textView0) {
        if(inputConnection0 != null && editorInfo0.hintText == null) {
            for(ViewParent viewParent0 = textView0.getParent(); viewParent0 instanceof View; viewParent0 = viewParent0.getParent()) {
            }
        }
    }

    public abstract void w(g arg1, g arg2);

    public abstract void x(g arg1, Thread arg2);

    public static int y(Context context0, int v) {
        TypedArray typedArray0 = context0.obtainStyledAttributes(0x1030001, new int[]{v});
        int v1 = typedArray0.getResourceId(0, -1);
        typedArray0.recycle();
        return v1;
    }

    public static BiometricPrompt.CryptoObject z(H h0) {
        if(h0 == null) {
            return null;
        }
        Cipher cipher0 = h0.getCipher();
        if(cipher0 != null) {
            return W.b(cipher0);
        }
        Signature signature0 = h0.getSignature();
        if(signature0 != null) {
            return W.a(signature0);
        }
        Mac mac0 = h0.getMac();
        if(mac0 != null) {
            return W.c(mac0);
        }
        if(Build.VERSION.SDK_INT >= 30) {
            IdentityCredential identityCredential0 = h0.getIdentityCredential();
            return identityCredential0 == null ? null : X.a(identityCredential0);
        }
        return null;
    }
}

