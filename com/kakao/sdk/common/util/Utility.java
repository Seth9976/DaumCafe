package com.kakao.sdk.common.util;

import A6.a;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.Signature;
import android.os.Build.VERSION;
import android.os.Build;
import android.provider.Settings.Secure;
import android.util.Base64;
import androidx.compose.animation.j0;
import com.google.gson.f;
import com.google.gson.j;
import com.google.gson.k;
import com.kakao.sdk.common.KakaoSdk.Type;
import com.kakao.sdk.common.model.SdkIdentifier;
import java.io.File;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.collections.i0;
import kotlin.io.q;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.Regex;
import kotlin.text.T;
import kotlin.text.e;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ)\u0010\u000E\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\n2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\f¢\u0006\u0004\b\u000E\u0010\u000FJ\u001D\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u000B\u001A\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u001F\u0010\u0014\u001A\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001A\u00020\u00042\u0006\u0010\u0013\u001A\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0005\u001A\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001B\u001A\u000E\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u001A2\b\u0010\u0019\u001A\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001B\u0010\u001CJ#\u0010\u001E\u001A\u00020\u00062\u0014\u0010\u001D\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001A¢\u0006\u0004\b\u001E\u0010\u001FJ\u0015\u0010!\u001A\u00020\u00062\u0006\u0010 \u001A\u00020\u0006¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001A\u00020\u00102\u0006\u0010 \u001A\u00020\u0006¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001A\u00020%2\u0006\u0010 \u001A\u00020\u0006¢\u0006\u0004\b&\u0010\'J\u001D\u0010*\u001A\u00020)2\u0006\u0010(\u001A\u00020\u00102\u0006\u0010\u0013\u001A\u00020\u0006¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001A\u00020\u00062\u0006\u0010,\u001A\u00020\u0006¢\u0006\u0004\b-\u0010\"¨\u0006."}, d2 = {"Lcom/kakao/sdk/common/util/Utility;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "getKeyHash", "(Landroid/content/Context;)Ljava/lang/String;", "getKeyHashDeprecated", "Lcom/kakao/sdk/common/KakaoSdk$Type;", "sdkType", "Lcom/kakao/sdk/common/model/SdkIdentifier;", "sdkIdentifier", "getKAHeader", "(Landroid/content/Context;Lcom/kakao/sdk/common/KakaoSdk$Type;Lcom/kakao/sdk/common/model/SdkIdentifier;)Ljava/lang/String;", "Lcom/google/gson/k;", "getExtras", "(Landroid/content/Context;Lcom/kakao/sdk/common/KakaoSdk$Type;)Lcom/google/gson/k;", "key", "getMetadata", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "", "androidId", "(Landroid/content/Context;)[B", "queries", "", "parseQuery", "(Ljava/lang/String;)Ljava/util/Map;", "params", "buildQuery", "(Ljava/util/Map;)Ljava/lang/String;", "path", "getJson", "(Ljava/lang/String;)Ljava/lang/String;", "getJsonObject", "(Ljava/lang/String;)Lcom/google/gson/k;", "Lcom/google/gson/f;", "getJsonArray", "(Ljava/lang/String;)Lcom/google/gson/f;", "jsonObject", "", "hasAndNotNull", "(Lcom/google/gson/k;Ljava/lang/String;)Z", "uri", "uriPathToFilePath", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class Utility {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[Type.values().length];
            arr_v[Type.RX_KOTLIN.ordinal()] = 1;
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final Utility INSTANCE;

    static {
        Utility.INSTANCE = new Utility();
    }

    private Utility() {
        super();
    }

    @SuppressLint({"HardwareIds"})
    public final byte[] androidId(Context context0) {
        byte[] arr_b1;
        A.checkNotNullParameter(context0, "context");
        try {
            String s = Settings.Secure.getString(context0.getContentResolver(), "android_id");
            A.checkNotNullExpressionValue(s, "androidId");
            String s1 = new Regex("[0\\s]").replace(s, "");
            MessageDigest messageDigest0 = MessageDigest.getInstance("SHA-256");
            messageDigest0.reset();
            byte[] arr_b = ("SDK-" + s1).getBytes(e.UTF_8);
            A.checkNotNullExpressionValue(arr_b, "this as java.lang.String).getBytes(charset)");
            messageDigest0.update(arr_b);
            arr_b1 = messageDigest0.digest();
            A.checkNotNullExpressionValue(arr_b1, "{\n            val androi…    md.digest()\n        }");
        }
        catch(Exception unused_ex) {
            arr_b1 = ("xxxx" + Build.PRODUCT + "a23456789012345bcdefg").getBytes(e.UTF_8);
            A.checkNotNullExpressionValue(arr_b1, "this as java.lang.String).getBytes(charset)");
        }
        return arr_b1;
    }

    public final String buildQuery(Map map0) {
        if(map0 != null && !map0.isEmpty()) {
            ArrayList arrayList0 = new ArrayList(map0.size());
            for(Object object0: map0.entrySet()) {
                arrayList0.add(((String)((Map.Entry)object0).getKey()) + '=' + ((String)((Map.Entry)object0).getValue()));
            }
            Iterator iterator1 = arrayList0.iterator();
            if(!iterator1.hasNext()) {
                throw new UnsupportedOperationException("Empty collection can\'t be reduced.");
            }
            Object object1;
            for(object1 = iterator1.next(); iterator1.hasNext(); object1 = ((String)object1) + '&' + ((String)object2)) {
                Object object2 = iterator1.next();
            }
            return (String)object1;
        }
        return "";
    }

    public final k getExtras(Context context0, Type kakaoSdk$Type0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(kakaoSdk$Type0, "sdkType");
        k k0 = new k();
        k0.addProperty("appPkg", context0.getPackageName());
        k0.addProperty("keyHash", this.getKeyHash(context0));
        k0.addProperty("KA", Utility.getKAHeader$default(this, context0, kakaoSdk$Type0, null, 4, null));
        return k0;
    }

    public final String getJson(String s) {
        A.checkNotNullParameter(s, "path");
        ClassLoader classLoader0 = Utility.class.getClassLoader();
        classLoader0.getClass();
        return new String(q.readBytes(new File(classLoader0.getResource(s).getPath())), e.UTF_8);
    }

    public final f getJsonArray(String s) {
        A.checkNotNullParameter(s, "path");
        String s1 = this.getJson(s);
        return (f)KakaoJson.INSTANCE.fromJson(s1, f.class);
    }

    public final k getJsonObject(String s) {
        A.checkNotNullParameter(s, "path");
        String s1 = this.getJson(s);
        return (k)KakaoJson.INSTANCE.fromJson(s1, k.class);
    }

    public final String getKAHeader(Context context0, Type kakaoSdk$Type0, SdkIdentifier sdkIdentifier0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(kakaoSdk$Type0, "sdkType");
        int v = Build.VERSION.SDK_INT;
        String s = v < 33 ? context0.getPackageManager().getPackageInfo(context0.getPackageName(), 0).versionName : context0.getPackageManager().getPackageInfo(context0.getPackageName(), a.e()).versionName;
        String s1 = WhenMappings.$EnumSwitchMapping$0[kakaoSdk$Type0.ordinal()] == 1 ? "rx-kotlin" : "kotlin";
        String s2 = Locale.getDefault().getLanguage();
        A.checkNotNullExpressionValue(s2, "getDefault().language");
        Locale locale0 = Locale.ROOT;
        String s3 = s2.toLowerCase(locale0);
        A.checkNotNullExpressionValue(s3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        String s4 = Locale.getDefault().getCountry();
        A.checkNotNullExpressionValue(s4, "getDefault().country");
        String s5 = s4.toUpperCase(locale0);
        A.checkNotNullExpressionValue(s5, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String s6 = this.getKeyHash(context0);
        String s7 = Build.MODEL;
        A.checkNotNullExpressionValue(s7, "MODEL");
        Locale locale1 = Locale.US;
        A.checkNotNullExpressionValue(locale1, "US");
        String s8 = s7.toUpperCase(locale1);
        A.checkNotNullExpressionValue(s8, "this as java.lang.String).toUpperCase(locale)");
        String s9 = new Regex("[^\\p{ASCII}]").replace(s8, "*");
        String s10 = j0.n(17, "%s/%s %s/%s %s/android-%s %s/%s-%s %s/%s %s/%s %s/%s %s/%s", "format(format, *args)", new Object[]{"sdk", "2.20.3", "sdk_type", s1, "os", v, "lang", s3, s5, "origin", s6, "device", new Regex("\\s").replace(s9, "-"), "android_pkg", context0.getPackageName(), "app_ver", s});
        if(sdkIdentifier0 != null) {
            String s11 = sdkIdentifier0.getIdentifiers();
            if(s11 != null) {
                String s12 = s10 + s11;
                return s12 == null ? s10 : s12;
            }
        }
        return s10;
    }

    public static String getKAHeader$default(Utility utility0, Context context0, Type kakaoSdk$Type0, SdkIdentifier sdkIdentifier0, int v, Object object0) {
        if((v & 4) != 0) {
            sdkIdentifier0 = null;
        }
        return utility0.getKAHeader(context0, kakaoSdk$Type0, sdkIdentifier0);
    }

    @TargetApi(28)
    public final String getKeyHash(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return this.getKeyHashDeprecated(context0);
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    public final String getKeyHashDeprecated(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Signature[] arr_signature = context0.getPackageManager().getPackageInfo(context0.getPackageName(), 0x40).signatures;
        A.checkNotNullExpressionValue(arr_signature, "packageInfo.signatures");
        if(arr_signature.length <= 0) {
            throw new IllegalStateException();
        }
        Signature signature0 = arr_signature[0];
        MessageDigest messageDigest0 = MessageDigest.getInstance("SHA");
        messageDigest0.update(signature0.toByteArray());
        String s = Base64.encodeToString(messageDigest0.digest(), 2);
        A.checkNotNullExpressionValue(s, "encodeToString(md.digest(), Base64.NO_WRAP)");
        return s;
    }

    public final String getMetadata(Context context0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "key");
        ApplicationInfo applicationInfo0 = Build.VERSION.SDK_INT < 33 ? context0.getPackageManager().getApplicationInfo(context0.getPackageName(), 0x80) : context0.getPackageManager().getApplicationInfo(context0.getPackageName(), com.kakao.sdk.auth.a.a());
        A.checkNotNullExpressionValue(applicationInfo0, "if (Build.VERSION.SDK_IN…A\n            )\n        }");
        return applicationInfo0.metaData.getString(s);
    }

    public final boolean hasAndNotNull(k k0, String s) {
        A.checkNotNullParameter(k0, "jsonObject");
        A.checkNotNullParameter(s, "key");
        return k0.has(s) && !(k0.get(s) instanceof j);
    }

    public final Map parseQuery(String s) {
        if(s == null) {
            return G0.emptyMap();
        }
        Iterable iterable0 = T.split$default(s, new String[]{"&"}, false, 0, 6, null);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(T.split$default(((String)object0), new String[]{"="}, false, 0, 6, null));
        }
        ArrayList arrayList1 = new ArrayList();
        for(Object object1: arrayList0) {
            if(((List)object1).size() > 1) {
                arrayList1.add(object1);
            }
        }
        ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(arrayList1, 10));
        for(Object object2: arrayList1) {
            arrayList2.add(new Pair(((List)object2).get(0), ((List)object2).get(1)));
        }
        Map map0 = new LinkedHashMap();
        for(Object object3: arrayList2) {
            String s1 = URLDecoder.decode(((String)((Pair)object3).getSecond()), "UTF-8");
            A.checkNotNullExpressionValue(s1, "decode(pair.second, \"UTF-8\")");
            map0.put(((Pair)object3).getFirst(), s1);
        }
        return map0;
    }

    public final String uriPathToFilePath(String s) {
        A.checkNotNullParameter(s, "uri");
        return N.replace$default(T.removePrefix(s, "/"), "/", "_", false, 4, null);
    }
}

