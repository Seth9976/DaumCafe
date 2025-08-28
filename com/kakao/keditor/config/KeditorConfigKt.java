package com.kakao.keditor.config;

import android.content.Context;
import com.google.common.base.z;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.delegate.JsonConverterKt;
import com.kakao.keditor.exception.MissingJsonConverterException;
import com.kakao.keditor.plugin.KeditorPlugin;
import com.kakao.keditor.standard.KeditorStandardKt;
import com.squareup.moshi.e0;
import com.squareup.moshi.h0;
import f7.d;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.c;
import kotlin.io.x;
import kotlin.jvm.internal.A;
import kotlin.text.e;

@Metadata(d1 = {"\u0000*\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001A4\u0010\u0000\u001A\u0004\u0018\u0001H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0003\u001A\u00020\u00042\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u0001H\u0001H\u0086\b¢\u0006\u0002\u0010\u0006\u001A\"\u0010\u0007\u001A\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u00010\b*\u00020\n2\u0006\u0010\u000B\u001A\u00020\u0004H\u0000\u001A$\u0010\f\u001A\u0004\u0018\u0001H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u00020\r2\u0006\u0010\u000B\u001A\u00020\u0004H\u0086\b¢\u0006\u0002\u0010\u000E¨\u0006\u000F"}, d2 = {"config", "T", "Lcom/kakao/keditor/plugin/KeditorPlugin;", "key", "", "defaultValue", "(Lcom/kakao/keditor/plugin/KeditorPlugin;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "loadConfig", "", "", "Lcom/kakao/keditor/Keditor;", "fileName", "loadJsonFromAssert", "Landroid/content/Context;", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/Object;", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class KeditorConfigKt {
    public static final Object config(KeditorPlugin keditorPlugin0, String s, Object object0) {
        Object object1;
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        A.checkNotNullParameter(s, "key");
        Keditor keditor0 = Keditor.INSTANCE;
        Integer integer0 = keditorPlugin0.getEditorId();
        if(KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) != null && ((Map)z.h(keditor0, integer0)).containsKey(s)) {
            object1 = ((Map)z.h(keditor0, integer0)).get(s);
            A.reifiedOperationMarker(2, "T");
            return object1 == null ? null : object1;
        }
        object1 = keditor0.getConfig().get(s);
        A.reifiedOperationMarker(2, "T");
        return object1 == null ? null : object1;
    }

    public static Object config$default(KeditorPlugin keditorPlugin0, String s, Object object0, int v, Object object1) {
        Object object2;
        A.checkNotNullParameter(keditorPlugin0, "<this>");
        A.checkNotNullParameter(s, "key");
        Keditor keditor0 = Keditor.INSTANCE;
        Integer integer0 = keditorPlugin0.getEditorId();
        if(KeditorStandardKt.getOr(keditor0.getLocalConfigs(), integer0, null) != null && ((Map)z.h(keditor0, integer0)).containsKey(s)) {
            object2 = ((Map)z.h(keditor0, integer0)).get(s);
            A.reifiedOperationMarker(2, "T");
            return object2 == null ? null : object2;
        }
        object2 = keditor0.getConfig().get(s);
        A.reifiedOperationMarker(2, "T");
        return object2 == null ? null : object2;
    }

    public static final Map loadConfig(Keditor keditor0, String s) {
        String s1;
        A.checkNotNullParameter(keditor0, "<this>");
        A.checkNotNullParameter(s, "fileName");
        InputStream inputStream0 = keditor0.getContext().getAssets().open(s);
        A.checkNotNullExpressionValue(inputStream0, "open(...)");
        BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0, e.UTF_8), 0x2000);
        try {
            s1 = x.readText(bufferedReader0);
        }
        catch(Throwable throwable0) {
            c.closeFinally(bufferedReader0, throwable0);
            throw throwable0;
        }
        c.closeFinally(bufferedReader0, null);
        Class class0 = JsonConverterKt.jsonConverterClass();
        boolean z = A.areEqual(class0, h0.class);
        Class class1 = Map.class;
        if(z) {
            return (Map)new e0().add(new d()).build().adapter(class1).fromJson(s1);
        }
        if(!A.areEqual(class0, com.google.gson.d.class)) {
            throw new MissingJsonConverterException();
        }
        return (Map)new com.google.gson.e().create().fromJson(s1, class1);
    }

    public static final Object loadJsonFromAssert(Context context0, String s) {
        String s1;
        A.checkNotNullParameter(context0, "<this>");
        A.checkNotNullParameter(s, "fileName");
        InputStream inputStream0 = context0.getAssets().open(s);
        A.checkNotNullExpressionValue(inputStream0, "open(...)");
        BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0, e.UTF_8), 0x2000);
        try {
            s1 = x.readText(bufferedReader0);
        }
        catch(Throwable throwable0) {
            c.closeFinally(bufferedReader0, throwable0);
            throw throwable0;
        }
        c.closeFinally(bufferedReader0, null);
        Class class0 = JsonConverterKt.jsonConverterClass();
        boolean z = A.areEqual(class0, h0.class);
        Class class1 = Object.class;
        if(z) {
            h0 h00 = new e0().add(new d()).build();
            A.reifiedOperationMarker(4, "T");
            return h00.adapter(class1).fromJson(s1);
        }
        if(!A.areEqual(class0, com.google.gson.d.class)) {
            throw new MissingJsonConverterException();
        }
        com.google.gson.d d0 = new com.google.gson.e().create();
        A.reifiedOperationMarker(4, "T");
        return d0.fromJson(s1, class1);
    }
}

