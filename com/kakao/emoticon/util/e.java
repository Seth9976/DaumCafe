package com.kakao.emoticon.util;

import A9.a;
import B6.d;
import B6.h;
import U6.b;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.net.Uri;
import com.kakao.emoticon.KakaoEmoticon;
import com.kakao.emoticon.controller.EmoticonManager;
import com.kakao.emoticon.controller.c;
import java.util.List;

public final class e {
    public e() {
        super();
    }

    public static Intent a(Application application0) {
        Intent intent0 = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.kakao.talk"));
        intent0.addFlags(0x80000);
        return e.b(application0, intent0) ? intent0 : new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=com.kakao.talk")).addFlags(0x80000);
    }

    public static boolean b(Application application0, Intent intent0) {
        List list0 = application0.getPackageManager().queryIntentActivities(intent0, 0x10000);
        return list0 == null ? false : !list0.isEmpty();
    }

    public static void goToEmoticonStore(String s, String s1) {
        Intent intent0 = new Intent("android.intent.action.VIEW", Uri.parse(("kakaotalk://store?referer=e_sdk_" + s + "_" + s1)));
        if(!e.b(KakaoEmoticon.getApplication(), intent0)) {
            intent0 = e.a(KakaoEmoticon.getApplication());
        }
        intent0.setFlags(0x10800000);
        EmoticonManager.INSTANCE.setNeedSyncKeyboard(true);
        KakaoEmoticon.getApplication().startActivity(intent0);
    }

    public static void goToEmoticonStoreAlert(Context context0, String s, String s1) {
        if(c.getInstance().isStoreGuideNeverAskAgain()) {
            if(s1.equals("my")) {
                ActionTracker.pushLog("A002", "02", null);
            }
            else {
                ActionTracker.pushLog("A001", "05", null);
            }
            e.goToEmoticonStore(s, s1);
            return;
        }
        if(s1.equals("my")) {
            ActionTracker.pushLog("A002", "01", null);
        }
        else {
            ActionTracker.pushLog("A001", "04", null);
        }
        b b0 = new b(context0);
        b0.setTitle(h.label_store_guide_title);
        b0.setMessage(h.label_store_guide_msg);
        b0.setMsgIcon(d.icon_dialog_rian, ScreenUtils.INSTANCE.dp2px(65.0f), ScreenUtils.INSTANCE.dp2px(60.0f));
        b0.setNegativeButton(h.label_cancel, null);
        b0.setPositiveButton(h.label_go_to_store, new a(16, s1, s));
        b0.show();
    }

    public static void goToEmoticonStoreAndShowItem(String s, String s1, String s2) {
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("kakaotalk://store/emoticon/", s, "?referer=e_sdk_", s1, "_");
        stringBuilder0.append(s2);
        stringBuilder0.append("&calltime=");
        stringBuilder0.append(System.currentTimeMillis());
        Intent intent0 = new Intent("android.intent.action.VIEW", Uri.parse(stringBuilder0.toString()));
        if(!e.b(KakaoEmoticon.getApplication(), intent0)) {
            intent0 = e.a(KakaoEmoticon.getApplication());
        }
        intent0.setFlags(0x10800000);
        EmoticonManager.INSTANCE.setNeedSyncKeyboard(true);
        KakaoEmoticon.getApplication().startActivity(intent0);
    }

    public static boolean isInstalledApplication(Context context0, String s) {
        try {
            if(context0.getPackageManager().getApplicationInfo(s, 0x80) != null) {
                return true;
            }
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
        }
        return false;
    }

    public static void shareItemUrl(Context context0, String s) {
        Intent intent0 = new Intent("android.intent.action.SEND");
        intent0.setType("text/plain");
        intent0.putExtra("android.intent.extra.TEXT", s);
        context0.startActivity(Intent.createChooser(intent0, "Kakao Emoticon"));
    }
}

