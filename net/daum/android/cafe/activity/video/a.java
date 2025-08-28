package net.daum.android.cafe.activity.video;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;

public abstract class a {
    public static void play(Context context0, String s, String s1) {
        if(TextUtils.isEmpty(s)) {
            bc.a.e("VIDEO serviceCode is empty.", new Object[0]);
            Thread.dumpStack();
            return;
        }
        if(TextUtils.isEmpty(s1)) {
            bc.a.e("VIDEO videoId is empty.", new Object[0]);
            Thread.dumpStack();
            return;
        }
        s.getClass();
        switch(s) {
            case "MD": {
                KakaoTVPlayerActivity.startWithVid(context0, s1);
                return;
            }
            case "MK": {
                KakaoTVPlayerActivity.startWithClipLinkId(context0, s1);
                return;
            }
            case "MY": {
                try {
                    context0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(("vnd.youtube:" + s1))));
                }
                catch(ActivityNotFoundException unused_ex) {
                    try {
                        context0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(("https://www.youtube.com/watch?v=" + s1))));
                    }
                    catch(ActivityNotFoundException unused_ex) {
                        bc.a.e("VIDEO no activity to handle youtube video.", new Object[0]);
                    }
                }
                return;
            }
            default: {
                bc.a.e("VIDEO serviceCode %s is not supported.", new Object[]{s});
                Thread.dumpStack();
            }
        }
    }
}

