package com.kakao.sdk.auth;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager.ApplicationInfoFlags;
import android.content.pm.PackageManager.PackageInfoFlags;
import android.content.pm.PackageManager.ResolveInfoFlags;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.kakao.sdk.common.model.KakaoSdkError;
import java.io.Serializable;
import k5.c;

public abstract class a {
    public static PackageManager.ApplicationInfoFlags a() {
        return PackageManager.ApplicationInfoFlags.of(0x80L);
    }

    public static PackageManager.PackageInfoFlags b() {
        return PackageManager.PackageInfoFlags.of(0x8000000L);
    }

    public static PackageManager.ResolveInfoFlags c() {
        return PackageManager.ResolveInfoFlags.of(0x10000L);
    }

    public static OnBackInvokedCallback e(Object object0) [...] // Inlined contents

    public static OnBackInvokedDispatcher f(Activity activity0) {
        return activity0.getOnBackInvokedDispatcher();
    }

    public static OnBackInvokedDispatcher g(View view0) {
        return view0.findOnBackInvokedDispatcher();
    }

    public static OnBackInvokedDispatcher h(Object object0) [...] // Inlined contents

    public static Serializable i(Bundle bundle0) {
        return bundle0.getSerializable("key.exception", KakaoSdkError.class);
    }

    public static Object k(Bundle bundle0) {
        return bundle0.getParcelable("key.full_authorize_uri", Uri.class);
    }

    public static void m(OnBackInvokedDispatcher onBackInvokedDispatcher0, int v, OnBackInvokedCallback onBackInvokedCallback0) {
        onBackInvokedDispatcher0.registerOnBackInvokedCallback(v, onBackInvokedCallback0);
    }

    public static void n(OnBackInvokedDispatcher onBackInvokedDispatcher0, OnBackInvokedCallback onBackInvokedCallback0) {
        onBackInvokedDispatcher0.unregisterOnBackInvokedCallback(onBackInvokedCallback0);
    }

    public static void o(OnBackInvokedDispatcher onBackInvokedDispatcher0, c c0) {
        onBackInvokedDispatcher0.registerOnBackInvokedCallback(1000000, c0);
    }

    public static PackageManager.ResolveInfoFlags p() {
        return PackageManager.ResolveInfoFlags.of(0L);
    }

    public static Object q(Bundle bundle0) {
        return bundle0.getParcelable("key.login.intent", Intent.class);
    }

    public static Object r(Bundle bundle0) {
        return bundle0.getParcelable("key.url", Uri.class);
    }
}

