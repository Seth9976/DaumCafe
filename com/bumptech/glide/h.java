package com.bumptech.glide;

import A7.o;
import G5.n;
import G5.p;
import G5.x;
import V0.P;
import V0.Q;
import V0.S;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.ImageView.ScaleType;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.G0;
import androidx.emoji2.text.flatbuffer.j;
import androidx.recyclerview.widget.T0;
import androidx.work.impl.utils.futures.g;
import com.google.android.gms.measurement.internal.e;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.google.common.base.j0;
import com.google.common.base.z;
import com.google.common.util.concurrent.f;
import com.google.common.util.concurrent.q;
import com.google.common.util.concurrent.r1;
import com.google.common.util.concurrent.r;
import com.google.common.util.concurrent.x1;
import com.google.firebase.components.DependencyCycleException;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.operators.maybe.V0;
import io.reactivex.internal.operators.single.t0;
import java.io.IOException;
import java.io.InputStream;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import r.J0;
import v.J;
import v.m0;
import v7.H;
import v7.U;
import v7.d;
import v7.w;
import y0.c;

public abstract class h implements T0, J0 {
    public static e a;

    public abstract int A(ViewGroup.MarginLayoutParams arg1);

    public abstract int B();

    public static String C(Context context0, int v) {
        if(context0 == null) {
            return "";
        }
        switch(v) {
            case 1: {
                return context0.getString(m0.fingerprint_error_hw_not_available);
            }
            case 7: 
            case 9: {
                return context0.getString(m0.fingerprint_error_lockout);
            }
            case 10: {
                return context0.getString(m0.fingerprint_error_user_canceled);
            }
            case 11: {
                return context0.getString(m0.fingerprint_error_no_fingerprints);
            }
            case 12: {
                return context0.getString(m0.fingerprint_error_hw_not_present);
            }
            default: {
                Log.e("BiometricUtils", "Unknown error code: " + v);
                return context0.getString(m0.default_error_msg);
            }
        }
    }

    public abstract int D();

    public abstract int E();

    public abstract int F();

    public abstract int G(View arg1);

    public static String H(int v, String[] arr_s, int[] arr_v, int[] arr_v1) {
        StringBuilder stringBuilder0 = new StringBuilder("$");
        for(int v1 = 0; v1 < v; ++v1) {
            switch(arr_v[v1]) {
                case 1: 
                case 2: {
                    stringBuilder0.append('[');
                    stringBuilder0.append(arr_v1[v1]);
                    stringBuilder0.append(']');
                    break;
                }
                case 3: 
                case 4: 
                case 5: {
                    stringBuilder0.append('.');
                    String s = arr_s[v1];
                    if(s != null) {
                        stringBuilder0.append(s);
                    }
                }
            }
        }
        return stringBuilder0.toString();
    }

    public abstract int I();

    public static void J(byte b, byte b1, byte b2, byte b3, char[] arr_c, int v) {
        if(h.O(b1) || b1 + 0x70 + (b << 28) >> 30 != 0 || h.O(b2) || h.O(b3)) {
            throw new IllegalArgumentException("Invalid UTF-8");
        }
        int v1 = (b & 7) << 18 | (b1 & 0x3F) << 12 | (b2 & 0x3F) << 6 | b3 & 0x3F;
        arr_c[v] = (char)((v1 >>> 10) + 0xD7C0);
        arr_c[v + 1] = (char)((v1 & 0x3FF) + 0xDC00);
    }

    public static void K(byte b, byte b1, byte b2, char[] arr_c, int v) {
        if(h.O(b1) || b == 0xFFFFFFE0 && b1 < 0xFFFFFFA0 || b == -19 && b1 >= 0xFFFFFFA0 || h.O(b2)) {
            throw new IllegalArgumentException("Invalid UTF-8");
        }
        arr_c[v] = (char)((b & 15) << 12 | (b1 & 0x3F) << 6 | b2 & 0x3F);
    }

    public static void L(byte b, byte b1, char[] arr_c, int v) {
        if(b < -62) {
            throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
        }
        if(h.O(b1)) {
            throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
        }
        arr_c[v] = (char)((b & 0x1F) << 6 | b1 & 0x3F);
    }

    public static boolean M(int v) {
        return (v & 0x8000) != 0;
    }

    public abstract boolean N(float arg1);

    public static boolean O(byte b) {
        return b > -65;
    }

    public static boolean P(byte b) {
        return b >= 0;
    }

    public abstract boolean Q(View arg1);

    public static boolean R(int v) {
        switch(v) {
            case 0: {
                return true;
            }
            case 0x8000: {
                return Build.VERSION.SDK_INT >= 30;
            }
            case 0x800F: {
                return Build.VERSION.SDK_INT > 29;
            }
            case 15: 
            case 0xFF: 
            case 0x80FF: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    public abstract boolean S(float arg1, float arg2);

    public abstract void T(Rect arg1);

    public abstract int U(int arg1, int arg2);

    public abstract void V(g arg1, g arg2);

    public abstract void W(q arg1, q arg2);

    public abstract void X(g arg1, Thread arg2);

    public abstract void Y(q arg1, Thread arg2);

    public static j Z(InputStream inputStream0) {
        P p0 = new P(inputStream0);
        Q q0 = h.w(p0);
        long v = p0.getPosition();
        p0.skip(((int)(q0.a - v)));
        long v1 = q0.b;
        ByteBuffer byteBuffer0 = ByteBuffer.allocate(((int)v1));
        int v2 = inputStream0.read(byteBuffer0.array());
        if(((long)v2) != v1) {
            throw new IOException("Needed " + v1 + " bytes, got " + v2);
        }
        return j.getRootAsMetadataList(byteBuffer0);
    }

    public static void a(ExecutorService executorService0, long v, TimeUnit timeUnit0) {
        j0.checkNotNull(executorService0);
        j0.checkNotNull(timeUnit0);
        String s = String.valueOf(executorService0);
        String s1 = z.k(s.length() + 24, "DelayedShutdownHook-for-", s);
        r1 r10 = new r1(executorService0, v, timeUnit0);
        j0.checkNotNull(s1);
        j0.checkNotNull(r10);
        Thread thread0 = x1.platformThreadFactory().newThread(r10);
        try {
            thread0.setName(s1);
        }
        catch(SecurityException unused_ex) {
        }
        Runtime.getRuntime().addShutdownHook(thread0);
    }

    public static void a0(TextInputLayout textInputLayout0, CheckableImageButton checkableImageButton0, ColorStateList colorStateList0) {
        Drawable drawable0 = checkableImageButton0.getDrawable();
        if(checkableImageButton0.getDrawable() != null && colorStateList0 != null && colorStateList0.isStateful()) {
            int[] arr_v = textInputLayout0.getDrawableState();
            int[] arr_v1 = checkableImageButton0.getDrawableState();
            int[] arr_v2 = Arrays.copyOf(arr_v, arr_v.length + arr_v1.length);
            System.arraycopy(arr_v1, 0, arr_v2, arr_v.length, arr_v1.length);
            int v = colorStateList0.getColorForState(arr_v2, colorStateList0.getDefaultColor());
            Drawable drawable1 = drawable0.mutate();
            c.setTintList(drawable1, ColorStateList.valueOf(v));
            checkableImageButton0.setImageDrawable(drawable1);
        }
    }

    public static float b(float f, float f1, int v) {
        return ((float)Math.max(0, v - 1)) * f1 + f;
    }

    public static void b0(CheckableImageButton checkableImageButton0, View.OnLongClickListener view$OnLongClickListener0) {
        boolean z = G0.hasOnClickListeners(checkableImageButton0);
        boolean z1 = false;
        int v = 1;
        if(z || view$OnLongClickListener0 != null) {
            z1 = true;
        }
        checkableImageButton0.setFocusable(z1);
        checkableImageButton0.setClickable(z);
        checkableImageButton0.setPressable(z);
        checkableImageButton0.setLongClickable(view$OnLongClickListener0 != null);
        if(!z1) {
            v = 2;
        }
        G0.setImportantForAccessibility(checkableImageButton0, v);
    }

    public static float c(float f, float f1, int v) {
        return v <= 0 ? f : f1 / 2.0f + f;
    }

    public abstract boolean c0(View arg1, float arg2);

    public static void d(TextInputLayout textInputLayout0, CheckableImageButton checkableImageButton0, ColorStateList colorStateList0, PorterDuff.Mode porterDuff$Mode0) {
        Drawable drawable0 = checkableImageButton0.getDrawable();
        if(drawable0 != null) {
            drawable0 = drawable0.mutate();
            if(colorStateList0 == null || !colorStateList0.isStateful()) {
                c.setTintList(drawable0, colorStateList0);
            }
            else {
                int[] arr_v = textInputLayout0.getDrawableState();
                int[] arr_v1 = checkableImageButton0.getDrawableState();
                int[] arr_v2 = Arrays.copyOf(arr_v, arr_v.length + arr_v1.length);
                System.arraycopy(arr_v1, 0, arr_v2, arr_v.length, arr_v1.length);
                c.setTintList(drawable0, ColorStateList.valueOf(colorStateList0.getColorForState(arr_v2, colorStateList0.getDefaultColor())));
            }
            if(porterDuff$Mode0 != null) {
                c.setTintMode(drawable0, porterDuff$Mode0);
            }
        }
        if(checkableImageButton0.getDrawable() != drawable0) {
            checkableImageButton0.setImageDrawable(drawable0);
        }
    }

    public static boolean d0(Object object0, o o0, d d0) {
        v7.g g0;
        if(object0 instanceof Callable) {
            Callable callable0 = (Callable)object0;
            try {
                Object object1 = callable0.call();
                g0 = object1 == null ? null : ((v7.g)N.requireNonNull(o0.apply(object1), "The mapper returned a null CompletableSource"));
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                EmptyDisposable.error(throwable0, d0);
                return true;
            }
            if(g0 == null) {
                EmptyDisposable.complete(d0);
                return true;
            }
            g0.subscribe(d0);
            return true;
        }
        return false;
    }

    public abstract int e(ViewGroup.MarginLayoutParams arg1);

    public static boolean e0(Object object0, o o0, H h0) {
        w w0;
        if(object0 instanceof Callable) {
            Callable callable0 = (Callable)object0;
            try {
                Object object1 = callable0.call();
                w0 = object1 == null ? null : ((w)N.requireNonNull(o0.apply(object1), "The mapper returned a null MaybeSource"));
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                EmptyDisposable.error(throwable0, h0);
                return true;
            }
            if(w0 == null) {
                EmptyDisposable.complete(h0);
                return true;
            }
            ((v7.q)w0).subscribe(V0.create(h0));
            return true;
        }
        return false;
    }

    public abstract float f(int arg1);

    public static boolean f0(Object object0, o o0, H h0) {
        U u0;
        if(object0 instanceof Callable) {
            Callable callable0 = (Callable)object0;
            try {
                Object object1 = callable0.call();
                u0 = object1 == null ? null : ((U)N.requireNonNull(o0.apply(object1), "The mapper returned a null SingleSource"));
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                EmptyDisposable.error(throwable0, h0);
                return true;
            }
            if(u0 == null) {
                EmptyDisposable.complete(h0);
                return true;
            }
            u0.subscribe(t0.create(h0));
            return true;
        }
        return false;
    }

    public abstract boolean g(androidx.work.impl.utils.futures.h arg1, androidx.work.impl.utils.futures.c arg2, androidx.work.impl.utils.futures.c arg3);

    public abstract void g0(ViewGroup.MarginLayoutParams arg1, int arg2);

    public abstract int getParentInnerEdge(CoordinatorLayout arg1);

    public abstract boolean h(r arg1, f arg2, f arg3);

    public abstract void h0(ViewGroup.MarginLayoutParams arg1, int arg2, int arg3);

    public abstract boolean i(androidx.work.impl.utils.futures.h arg1, Object arg2, Object arg3);

    public static float i0(float f, float f1, float f2, int v) {
        return v <= 0 ? f : f2 / 2.0f + f1;
    }

    public abstract boolean j(r arg1, Object arg2, Object arg3);

    public abstract Object j0(ArrayDeque arg1);

    public abstract boolean k(androidx.work.impl.utils.futures.h arg1, g arg2, g arg3);

    public static void k0(Object[] arr_object, int v) {
        for(int v1 = 0; v1 < v; ++v1) {
            if(arr_object[v1] == null) {
                throw new NullPointerException("at index " + v1);
            }
        }
    }

    public abstract boolean l(r arg1, q arg2, q arg3);

    public static void m(boolean z, double f, RoundingMode roundingMode0) {
        if(!z) {
            throw new ArithmeticException("rounded value is out of range for input " + f + " and rounding mode " + roundingMode0);
        }
    }

    public static void n(String s, int v, int v1, boolean z) {
        if(!z) {
            throw new ArithmeticException("overflow: " + s + "(" + v + ", " + v1 + ")");
        }
    }

    public static void o(boolean z, String s, long v, long v1) {
        if(!z) {
            throw new ArithmeticException("overflow: " + s + "(" + v + ", " + v1 + ")");
        }
    }

    public static void p(int v, String s) {
        if(v < 0) {
            throw new IllegalArgumentException(s + " (" + v + ") must be >= 0");
        }
    }

    public static void q(long v, String s) {
        if(v < 0L) {
            throw new IllegalArgumentException(s + " (" + v + ") must be >= 0");
        }
    }

    public static void r(int v) {
        if(v <= 0) {
            throw new IllegalArgumentException("x (" + v + ") must be > 0");
        }
    }

    public static void s(long v) {
        if(v <= 0L) {
            throw new IllegalArgumentException("x (" + v + ") must be > 0");
        }
    }

    public static void t(boolean z) {
        if(!z) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    public static ImageView.ScaleType u(int v) {
        switch(v) {
            case 0: {
                return ImageView.ScaleType.FIT_XY;
            }
            case 1: {
                return ImageView.ScaleType.FIT_START;
            }
            case 2: {
                return ImageView.ScaleType.FIT_CENTER;
            }
            case 3: {
                return ImageView.ScaleType.FIT_END;
            }
            case 5: {
                return ImageView.ScaleType.CENTER_CROP;
            }
            case 6: {
                return ImageView.ScaleType.CENTER_INSIDE;
            }
            default: {
                return ImageView.ScaleType.CENTER;
            }
        }
    }

    public static void v(ArrayList arrayList0) {
        HashMap hashMap0 = new HashMap(arrayList0.size());
        for(Object object0: arrayList0) {
            G5.c c0 = (G5.c)object0;
            n n0 = new n(c0);
            for(Object object1: c0.getProvidedInterfaces()) {
                x x0 = (x)object1;
                boolean z = c0.isValue();
                G5.o o0 = new G5.o(x0, !z);
                if(!hashMap0.containsKey(o0)) {
                    hashMap0.put(o0, new HashSet());
                }
                Set set0 = (Set)hashMap0.get(o0);
                if(!set0.isEmpty() && z) {
                    throw new IllegalArgumentException("Multiple components provide " + x0 + ".");
                }
                set0.add(n0);
            }
        }
        for(Object object2: hashMap0.values()) {
            for(Object object3: ((Set)object2)) {
                n n1 = (n)object3;
                for(Object object4: n1.a.getDependencies()) {
                    p p0 = (p)object4;
                    if(p0.isDirectInjection()) {
                        Set set1 = (Set)hashMap0.get(new G5.o(p0.getInterface(), p0.isSet()));
                        if(set1 != null) {
                            for(Object object5: set1) {
                                n1.b.add(((n)object5));
                                ((n)object5).c.add(n1);
                            }
                        }
                    }
                }
                if(false) {
                    break;
                }
            }
            if(false) {
                break;
            }
        }
        HashSet hashSet0 = new HashSet();
        for(Object object6: hashMap0.values()) {
            hashSet0.addAll(((Set)object6));
        }
        HashSet hashSet1 = new HashSet();
        for(Object object7: hashSet0) {
            n n2 = (n)object7;
            if(n2.c.isEmpty()) {
                hashSet1.add(n2);
            }
        }
        int v = 0;
        while(!hashSet1.isEmpty()) {
            Object object8 = hashSet1.iterator().next();
            n n3 = (n)object8;
            hashSet1.remove(n3);
            ++v;
            for(Object object9: n3.b) {
                n n4 = (n)object9;
                n4.c.remove(n3);
                if(n4.c.isEmpty()) {
                    hashSet1.add(n4);
                }
            }
        }
        if(v == arrayList0.size()) {
            return;
        }
        ArrayList arrayList1 = new ArrayList();
        for(Object object10: hashSet0) {
            n n5 = (n)object10;
            if(!n5.c.isEmpty() && !n5.b.isEmpty()) {
                arrayList1.add(n5.a);
            }
        }
        throw new DependencyCycleException(arrayList1);
    }

    public static Q w(S s0) {
        long v3;
        s0.skip(4);
        int v = s0.readUnsignedShort();
        if(v > 100) {
            throw new IOException("Cannot read metadata.");
        }
        s0.skip(6);
        int v1 = 0;
        for(int v2 = 0; true; ++v2) {
            v3 = -1L;
            if(v2 >= v) {
                break;
            }
            int v4 = s0.readTag();
            s0.skip(4);
            v3 = s0.readUnsignedInt();
            s0.skip(4);
            if(0x6D657461 == v4) {
                break;
            }
        }
        if(v3 != -1L) {
            s0.skip(((int)(v3 - s0.getPosition())));
            s0.skip(12);
            long v5 = s0.readUnsignedInt();
            while(((long)v1) < v5) {
                int v6 = s0.readTag();
                long v7 = s0.readUnsignedInt();
                long v8 = s0.readUnsignedInt();
                if(0x456D6A69 != v6 && 1701669481 != v6) {
                    ++v1;
                    continue;
                }
                return new Q(v7 + v3, v8);
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public abstract f x(r arg1);

    public abstract q y(r arg1);

    public static int z(J j0, v.H h0) {
        if(j0.getAllowedAuthenticators() != 0) {
            return j0.getAllowedAuthenticators();
        }
        int v = h0 == null ? 0xFF : 15;
        return j0.isDeviceCredentialAllowed() ? 0x8000 | v : v;
    }
}

