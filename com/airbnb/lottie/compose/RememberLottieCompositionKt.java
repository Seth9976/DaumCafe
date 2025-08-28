package com.airbnb.lottie.compose;

import O7.f;
import android.content.Context;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import androidx.compose.animation.j0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.S1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.E;
import com.airbnb.lottie.L;
import com.airbnb.lottie.j;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.N;
import kotlin.text.T;
import kotlinx.coroutines.V;
import kotlinx.coroutines.s;
import q2.c;

public abstract class RememberLottieCompositionKt {
    public static final Object a(L l0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        l0.addListener(new t(s0)).addFailureListener(new u(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final Object access$await(L l0, d d0) {
        return RememberLottieCompositionKt.a(l0, d0);
    }

    // 去混淆评级： 低(20)
    public static final String access$ensureLeadingPeriod(String s) {
        return T.isBlank(s) || N.startsWith$default(s, ".", false, 2, null) ? s : "." + s;
    }

    public static final String access$ensureTrailingSlash(String s) {
        if(s != null && !T.isBlank(s)) {
            return T.endsWith$default(s, '/', false, 2, null) ? s : s + "/";
        }
        return null;
    }

    public static final Object access$loadFontsFromAssets(Context context0, j j0, String s, String s1, d d0) {
        return RememberLottieCompositionKt.b(context0, j0, s, s1, d0);
    }

    public static final Object access$loadImagesFromAssets(Context context0, j j0, String s, d d0) {
        return RememberLottieCompositionKt.c(context0, j0, s, d0);
    }

    public static final Object access$lottieComposition(Context context0, q q0, String s, String s1, String s2, String s3, d d0) {
        String s5;
        j j0;
        Context context1;
        String s4;
        RememberLottieCompositionKt.lottieComposition.1 rememberLottieCompositionKt$lottieComposition$10;
        if(d0 instanceof RememberLottieCompositionKt.lottieComposition.1) {
            rememberLottieCompositionKt$lottieComposition$10 = (RememberLottieCompositionKt.lottieComposition.1)d0;
            int v = rememberLottieCompositionKt$lottieComposition$10.label;
            if((v & 0x80000000) == 0) {
                rememberLottieCompositionKt$lottieComposition$10 = new RememberLottieCompositionKt.lottieComposition.1(d0);
            }
            else {
                rememberLottieCompositionKt$lottieComposition$10.label = v ^ 0x80000000;
            }
        }
        else {
            rememberLottieCompositionKt$lottieComposition$10 = new RememberLottieCompositionKt.lottieComposition.1(d0);
        }
        Object object0 = rememberLottieCompositionKt$lottieComposition$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(rememberLottieCompositionKt$lottieComposition$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                L l0 = RememberLottieCompositionKt.d(context0, q0, s3, false);
                if(l0 == null) {
                    throw new IllegalArgumentException(("Unable to create parsing task for " + q0 + ".").toString());
                }
                rememberLottieCompositionKt$lottieComposition$10.L$0 = context0;
                rememberLottieCompositionKt$lottieComposition$10.L$1 = s;
                rememberLottieCompositionKt$lottieComposition$10.L$2 = s1;
                rememberLottieCompositionKt$lottieComposition$10.L$3 = s2;
                rememberLottieCompositionKt$lottieComposition$10.label = 1;
                object0 = RememberLottieCompositionKt.a(l0, rememberLottieCompositionKt$lottieComposition$10);
                if(object0 == object1) {
                    return object1;
                }
                goto label_30;
            }
            case 1: {
                s2 = (String)rememberLottieCompositionKt$lottieComposition$10.L$3;
                s1 = (String)rememberLottieCompositionKt$lottieComposition$10.L$2;
                s = (String)rememberLottieCompositionKt$lottieComposition$10.L$1;
                context0 = (Context)rememberLottieCompositionKt$lottieComposition$10.L$0;
                r.throwOnFailure(object0);
            label_30:
                rememberLottieCompositionKt$lottieComposition$10.L$0 = context0;
                rememberLottieCompositionKt$lottieComposition$10.L$1 = s1;
                rememberLottieCompositionKt$lottieComposition$10.L$2 = s2;
                rememberLottieCompositionKt$lottieComposition$10.L$3 = (j)object0;
                rememberLottieCompositionKt$lottieComposition$10.label = 2;
                if(RememberLottieCompositionKt.c(context0, ((j)object0), s, rememberLottieCompositionKt$lottieComposition$10) == object1) {
                    return object1;
                }
                s4 = s1;
                context1 = context0;
                j0 = (j)object0;
                s5 = s2;
                goto label_46;
            }
            case 2: {
                j0 = (j)rememberLottieCompositionKt$lottieComposition$10.L$3;
                s5 = (String)rememberLottieCompositionKt$lottieComposition$10.L$2;
                s4 = (String)rememberLottieCompositionKt$lottieComposition$10.L$1;
                context1 = (Context)rememberLottieCompositionKt$lottieComposition$10.L$0;
                r.throwOnFailure(object0);
            label_46:
                rememberLottieCompositionKt$lottieComposition$10.L$0 = j0;
                rememberLottieCompositionKt$lottieComposition$10.L$1 = null;
                rememberLottieCompositionKt$lottieComposition$10.L$2 = null;
                rememberLottieCompositionKt$lottieComposition$10.L$3 = null;
                rememberLottieCompositionKt$lottieComposition$10.label = 3;
                if(RememberLottieCompositionKt.b(context1, j0, s4, s5, rememberLottieCompositionKt$lottieComposition$10) == object1) {
                    return object1;
                }
                break;
            }
            case 3: {
                j0 = (j)rememberLottieCompositionKt$lottieComposition$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return j0;
    }

    public static final void access$maybeDecodeBase64Image(E e0) {
        if(e0.getBitmap() == null) {
            String s = e0.getFileName();
            A.checkNotNull(s);
            if(N.startsWith$default(s, "data:", false, 2, null) && T.indexOf$default(s, "base64,", 0, false, 6, null) > 0) {
                try {
                    String s1 = s.substring(T.indexOf$default(s, ',', 0, false, 6, null) + 1);
                    A.checkNotNullExpressionValue(s1, "substring(...)");
                    byte[] arr_b = Base64.decode(s1, 0);
                    BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
                    bitmapFactory$Options0.inScaled = true;
                    bitmapFactory$Options0.inDensity = 0xA0;
                    e0.setBitmap(BitmapFactory.decodeByteArray(arr_b, 0, arr_b.length, bitmapFactory$Options0));
                }
                catch(IllegalArgumentException illegalArgumentException0) {
                    w2.d.warning("data URL did not have correct base64 format.", illegalArgumentException0);
                }
            }
        }
    }

    public static final void access$maybeLoadImageFromAsset(Context context0, E e0, String s) {
        InputStream inputStream0;
        if(e0.getBitmap() == null && s != null) {
            try {
                inputStream0 = context0.getAssets().open(s + e0.getFileName());
            }
            catch(IOException iOException0) {
                w2.d.warning("Unable to open asset.", iOException0);
                return;
            }
            A.checkNotNull(inputStream0);
            try {
                BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
                bitmapFactory$Options0.inScaled = true;
                bitmapFactory$Options0.inDensity = 0xA0;
                e0.setBitmap(w2.j.resizeBitmapIfNeeded(BitmapFactory.decodeStream(inputStream0, null, bitmapFactory$Options0), e0.getWidth(), e0.getHeight()));
            }
            catch(IllegalArgumentException illegalArgumentException0) {
                w2.d.warning("Unable to decode image.", illegalArgumentException0);
            }
        }
    }

    public static final void access$maybeLoadTypefaceFromAssets(Context context0, c c0, String s, String s1) {
        Typeface typeface0;
        String s2 = j0.p(s, c0.getFamily(), s1);
        try {
            typeface0 = Typeface.createFromAsset(context0.getAssets(), s2);
        }
        catch(Exception exception0) {
            w2.d.error(("Failed to find typeface in assets with path " + s2 + "."), exception0);
            return;
        }
        try {
            A.checkNotNull(typeface0);
            String s3 = c0.getStyle();
            A.checkNotNullExpressionValue(s3, "getStyle(...)");
            int v = 0;
            boolean z = T.contains$default(s3, "Italic", false, 2, null);
            boolean z1 = T.contains$default(s3, "Bold", false, 2, null);
            if(z && z1) {
                v = 3;
            }
            else if(z) {
                v = 2;
            }
            else if(z1) {
                v = 1;
            }
            if(typeface0.getStyle() != v) {
                typeface0 = Typeface.create(typeface0, v);
            }
            c0.setTypeface(typeface0);
        }
        catch(Exception exception1) {
            w2.d.error(("Failed to create " + c0.getFamily() + " typeface with style=" + c0.getStyle() + "!"), exception1);
        }
    }

    public static final LottieCompositionResultImpl access$rememberLottieComposition$lambda$1(D0 d00) {
        return (LottieCompositionResultImpl)d00.getValue();
    }

    public static final Object b(Context context0, j j0, String s, String s1, d d0) {
        if(j0.getFonts().isEmpty()) {
            return kotlin.L.INSTANCE;
        }
        Object object0 = kotlinx.coroutines.j.withContext(kotlinx.coroutines.j0.getIO(), new RememberLottieCompositionKt.loadFontsFromAssets.2(j0, context0, s, s1, null), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : kotlin.L.INSTANCE;
    }

    public static final Object c(Context context0, j j0, String s, d d0) {
        if(!j0.hasImages()) {
            return kotlin.L.INSTANCE;
        }
        Object object0 = kotlinx.coroutines.j.withContext(kotlinx.coroutines.j0.getIO(), new RememberLottieCompositionKt.loadImagesFromAssets.2(j0, context0, s, null), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : kotlin.L.INSTANCE;
    }

    public static final L d(Context context0, q q0, String s, boolean z) {
        if(q0 instanceof o) {
            return A.areEqual(s, "__LottieInternalDefaultCacheKey__") ? com.airbnb.lottie.r.fromRawRes(context0, ((o)q0).unbox-impl()) : com.airbnb.lottie.r.fromRawRes(context0, ((o)q0).unbox-impl(), s);
        }
        if(q0 instanceof p) {
            return A.areEqual(s, "__LottieInternalDefaultCacheKey__") ? com.airbnb.lottie.r.fromUrl(context0, ((p)q0).unbox-impl()) : com.airbnb.lottie.r.fromUrl(context0, ((p)q0).unbox-impl(), s);
        }
        if(q0 instanceof m) {
            if(z) {
                return null;
            }
            FileInputStream fileInputStream0 = new FileInputStream(((m)q0).unbox-impl());
            if(A.areEqual(s, "__LottieInternalDefaultCacheKey__")) {
                s = ((m)q0).unbox-impl();
            }
            if(N.endsWith$default(((m)q0).unbox-impl(), "zip", false, 2, null)) {
                return com.airbnb.lottie.r.fromZipStream(new ZipInputStream(fileInputStream0), s);
            }
            return N.endsWith$default(((m)q0).unbox-impl(), "tgs", false, 2, null) ? com.airbnb.lottie.r.fromJsonInputStream(new GZIPInputStream(fileInputStream0), s) : com.airbnb.lottie.r.fromJsonInputStream(fileInputStream0, s);
        }
        if(q0 instanceof k) {
            return A.areEqual(s, "__LottieInternalDefaultCacheKey__") ? com.airbnb.lottie.r.fromAsset(context0, ((k)q0).unbox-impl()) : com.airbnb.lottie.r.fromAsset(context0, ((k)q0).unbox-impl(), s);
        }
        if(q0 instanceof n) {
            if(A.areEqual(s, "__LottieInternalDefaultCacheKey__")) {
                s = String.valueOf(((n)q0).unbox-impl().hashCode());
            }
            return com.airbnb.lottie.r.fromJsonString(((n)q0).unbox-impl(), s);
        }
        if(!(q0 instanceof l)) {
            throw new NoWhenBranchMatchedException();
        }
        InputStream inputStream0 = context0.getContentResolver().openInputStream(((l)q0).unbox-impl());
        if(A.areEqual(s, "__LottieInternalDefaultCacheKey__")) {
            s = ((l)q0).unbox-impl().toString();
        }
        String s1 = ((l)q0).unbox-impl().toString();
        A.checkNotNullExpressionValue(s1, "toString(...)");
        if(N.endsWith$default(s1, "zip", false, 2, null)) {
            return com.airbnb.lottie.r.fromZipStream(new ZipInputStream(inputStream0), s);
        }
        String s2 = ((l)q0).unbox-impl().toString();
        A.checkNotNullExpressionValue(s2, "toString(...)");
        return N.endsWith$default(s2, "tgs", false, 2, null) ? com.airbnb.lottie.r.fromJsonInputStream(new GZIPInputStream(inputStream0), s) : com.airbnb.lottie.r.fromJsonInputStream(inputStream0, s);
    }

    public static final com.airbnb.lottie.compose.j rememberLottieComposition(q q0, String s, String s1, String s2, String s3, U7.q q1, androidx.compose.runtime.o o0, int v, int v1) {
        A.checkNotNullParameter(q0, "spec");
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0xB595CDFE);
        String s4 = (v1 & 16) == 0 ? s3 : "__LottieInternalDefaultCacheKey__";
        U7.q q2 = (v1 & 0x20) == 0 ? q1 : new U7.q(null) {
            int label;

            {
                super(3, d0);
            }

            public final Object invoke(int v, Throwable throwable0, d d0) {
                return new com.airbnb.lottie.compose.RememberLottieCompositionKt.rememberLottieComposition.1(d0).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((Number)object0).intValue(), ((Throwable)object1), ((d)object2));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return O7.a.boxBoolean(false);
            }
        };
        Object object0 = ((androidx.compose.runtime.s)o0).consume(AndroidCompositionLocals_androidKt.getLocalContext());
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0x52C617C2);
        int v2 = v & 14 ^ 6;
        boolean z = v2 > 4 && ((androidx.compose.runtime.s)o0).changed(q0) || (v & 6) == 4;
        Object object1 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if(z || object1 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object1 = S1.mutableStateOf$default(new LottieCompositionResultImpl(), null, 2, null);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object1);
        }
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        ((androidx.compose.runtime.s)o0).startReplaceableGroup(0x52C618E5);
        int v3 = (v2 <= 4 || !((androidx.compose.runtime.s)o0).changed(q0)) && (v & 6) != 4 ? 0 : 1;
        int v4 = ((0xE000 & v ^ 0x6000) <= 0x4000 || !((androidx.compose.runtime.s)o0).changed(s4)) && (v & 0x6000) != 0x4000 ? 0 : 1;
        Object object2 = ((androidx.compose.runtime.s)o0).rememberedValue();
        if((v3 | v4) != 0 || object2 == androidx.compose.runtime.o.Companion.getEmpty()) {
            object2 = RememberLottieCompositionKt.d(((Context)object0), q0, s4, true);
            ((androidx.compose.runtime.s)o0).updateRememberedValue(object2);
        }
        L l0 = (L)object2;
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        EffectsKt.LaunchedEffect(q0, s4, new U7.p(q2, ((Context)object0), q0, ((v1 & 2) == 0 ? s : null), ((v1 & 4) == 0 ? s1 : "fonts/"), ((v1 & 8) == 0 ? s2 : ".ttf"), s4, ((D0)object1), null) {
            final String $cacheKey;
            final Context $context;
            final String $fontAssetsFolder;
            final String $fontFileExtension;
            final String $imageAssetsFolder;
            final U7.q $onRetry;
            final D0 $result$delegate;
            final q $spec;
            int I$0;
            Object L$0;
            int label;

            {
                this.$onRetry = q0;
                this.$context = context0;
                this.$spec = q1;
                this.$imageAssetsFolder = s;
                this.$fontAssetsFolder = s1;
                this.$fontFileExtension = s2;
                this.$cacheKey = s3;
                this.$result$delegate = d00;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new com.airbnb.lottie.compose.RememberLottieCompositionKt.rememberLottieComposition.3(this.$onRetry, this.$context, this.$spec, this.$imageAssetsFolder, this.$fontAssetsFolder, this.$fontFileExtension, this.$cacheKey, this.$result$delegate, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((com.airbnb.lottie.compose.RememberLottieCompositionKt.rememberLottieComposition.3)this.create(v0, d0)).invokeSuspend(kotlin.L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Throwable throwable0;
                int v;
                Object object1 = a.getCOROUTINE_SUSPENDED();
            alab1:
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        v = 0;
                        throwable0 = null;
                        break;
                    }
                    case 1: {
                        v = this.I$0;
                        throwable0 = (Throwable)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_24;
                    }
                    case 2: {
                        v = this.I$0;
                        throwable0 = (Throwable)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            while(true) {
                            label_14:
                                RememberLottieCompositionKt.access$rememberLottieComposition$lambda$1(this.$result$delegate).complete$lottie_compose_release(((j)object0));
                                break alab1;
                            }
                        }
                        catch(Throwable throwable1) {
                            throwable0 = throwable1;
                            ++v;
                            break;
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            label_15:
                if(!RememberLottieCompositionKt.access$rememberLottieComposition$lambda$1(this.$result$delegate).isSuccess()) {
                    if(v != 0) {
                        A.checkNotNull(throwable0);
                        this.L$0 = throwable0;
                        this.I$0 = v;
                        this.label = 1;
                        object0 = this.$onRetry.invoke(O7.a.boxInt(v), throwable0, this);
                        if(object0 == object1) {
                            return object1;
                        }
                    label_24:
                        if(((Boolean)object0).booleanValue()) {
                            goto label_25;
                        }
                        goto label_38;
                    }
                    try {
                    label_25:
                        String s = RememberLottieCompositionKt.access$ensureTrailingSlash(this.$imageAssetsFolder);
                        String s1 = RememberLottieCompositionKt.access$ensureTrailingSlash(this.$fontAssetsFolder);
                        String s2 = RememberLottieCompositionKt.access$ensureLeadingPeriod(this.$fontFileExtension);
                        this.L$0 = throwable0;
                        this.I$0 = v;
                        this.label = 2;
                        object0 = RememberLottieCompositionKt.access$lottieComposition(this.$context, this.$spec, s, s1, s2, this.$cacheKey, this);
                        if(object0 != object1) {
                            goto label_14;
                        }
                        return object1;
                    }
                    catch(Throwable throwable1) {
                        throwable0 = throwable1;
                        ++v;
                        goto label_15;
                    }
                }
            label_38:
                if(!RememberLottieCompositionKt.access$rememberLottieComposition$lambda$1(this.$result$delegate).isComplete() && throwable0 != null) {
                    RememberLottieCompositionKt.access$rememberLottieComposition$lambda$1(this.$result$delegate).completeExceptionally$lottie_compose_release(throwable0);
                }
                return kotlin.L.INSTANCE;
            }
        }, ((androidx.compose.runtime.s)o0), v & 14 | 0x200 | v >> 9 & 0x70);
        com.airbnb.lottie.compose.j j0 = (LottieCompositionResultImpl)((D0)object1).getValue();
        ((androidx.compose.runtime.s)o0).endReplaceableGroup();
        return j0;
    }
}

