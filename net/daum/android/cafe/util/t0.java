package net.daum.android.cafe.util;

import B.e;
import Qb.m;
import Qb.z;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.DisplayMetrics;
import androidx.core.graphics.drawable.IconCompat;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.image.c;
import net.daum.android.cafe.image.g;
import v0.i;

public final class t0 {
    public t0() {
        super();
    }

    public static void a(Activity activity0, String s, String s1, Bitmap bitmap0) {
        StringBuilder stringBuilder0 = e.x(s, "@");
        stringBuilder0.append(System.currentTimeMillis());
        Intent intent0 = new Intent();
        intent0.setAction("net.daum.android.cafe.RUN_SHORTCUT");
        intent0.putExtra("grpCode", s);
        intent0.addFlags(0x34000000);
        i.requestPinShortcut(activity0, new v0.e(activity0, stringBuilder0.toString()).setShortLabel(s1).setIcon(IconCompat.createWithBitmap(bitmap0)).setIntent(intent0).build(), null);
    }

    public static void goAppHomeWithScheme(Context context0, Intent intent0) {
        Uri uri0 = intent0.getData();
        context0.startActivity(HomeMainActivity.newIntentForShortcut(context0, (uri0 == null ? intent0.getStringExtra("grpCode") : uri0.getQueryParameter("grpcode")), 0x4000000));
    }

    public static void installShortcut(Activity activity0, String s, String s1, String s2) {
        DisplayMetrics displayMetrics0 = activity0.getResources().getDisplayMetrics();
        int v = (int)(48.0f * displayMetrics0.density + 0.5f);
        int v1 = Math.max(1, Math.min(((int)Math.ceil(displayMetrics0.density)), 4));
        String s3 = c.convertImageSize(s2, new g(0x30, 0x30).density(v1));
        m.loadBitmap(activity0, s3, z.Companion.getBorderCircle().size(v, v), new net.daum.android.cafe.activity.articleview.article.i(2, s, activity0, s1), new s0(activity0, s, s1, s3, v));
    }

    public static boolean isNewShortcut(Intent intent0) {
        return intent0 != null && net.daum.android.cafe.util.z.isNotEmpty(intent0.getStringExtra("grpCode"));
    }

    public static boolean isOldShortcut(Intent intent0) {
        if("android.intent.action.VIEW".equals(intent0.getAction()) && intent0.hasCategory("android.intent.category.DEFAULT") && intent0.hasCategory("android.intent.category.BROWSABLE")) {
            Uri uri0 = intent0.getData();
            return uri0 != null && "daumcafe".equals(uri0.getScheme()) && "cafehome".equals(uri0.getHost()) && net.daum.android.cafe.util.z.isNotEmpty(uri0.getQueryParameter("grpcode"));
        }
        return false;
    }

    // 去混淆评级： 低(20)
    public static boolean isShortcut(Intent intent0) {
        return t0.isNewShortcut(intent0) || t0.isOldShortcut(intent0);
    }

    public static void takeShortcut(Activity activity0, String s) {
        CafeActivity.intent(activity0).flags(0x24000000).grpCode(s).start();
    }
}

