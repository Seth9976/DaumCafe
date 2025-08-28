package net.daum.mf.login.ui.web;

import Ab.c;
import Bb.m;
import U7.l;
import android.app.Activity;
import android.content.ClipData.Item;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient.FileChooserParams;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.f;
import java.util.ArrayList;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.i;
import net.daum.mf.login.util.b;
import net.daum.mf.login.util.v;

public class DaumLoginWebChromeClient extends WebChromeClient implements a {
    public final f a;
    public l b;

    public DaumLoginWebChromeClient(f f0) {
        A.checkNotNullParameter(f0, "fileChooserLauncher");
        super();
        this.a = f0;
    }

    @Override  // net.daum.mf.login.ui.web.a
    public void onFileChooserResult(ActivityResult activityResult0) {
        A.checkNotNullParameter(activityResult0, "result");
        l l0 = this.b;
        if(l0 != null) {
            l0.invoke(activityResult0);
        }
    }

    @Override  // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView0, String s, String s1, JsResult jsResult0) {
        if(webView0 == null) {
            return false;
        }
        if(jsResult0 == null) {
            return false;
        }
        Context context0 = webView0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        Activity activity0 = b.INSTANCE.findActivity(context0);
        if(activity0 == null) {
            return false;
        }
        if(!activity0.isFinishing() && !activity0.isDestroyed()) {
            net.daum.mf.login.ui.a.DaumLoginAlertDialogBuilder(activity0).setMessage(s1).setCancelable(true).setPositiveButton(0x104000A, new Td.a(jsResult0, 5)).setOnCancelListener(new o(jsResult0, 2)).show();
            if(activity0.isInMultiWindowMode()) {
                v.INSTANCE.hideSoftInput(webView0);
            }
            return true;
        }
        jsResult0.cancel();
        return false;
    }

    @Override  // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView0, String s, String s1, JsResult jsResult0) {
        if(webView0 == null) {
            return false;
        }
        if(jsResult0 == null) {
            return false;
        }
        Context context0 = webView0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        Activity activity0 = b.INSTANCE.findActivity(context0);
        if(activity0 == null) {
            return false;
        }
        if(!activity0.isFinishing() && !activity0.isDestroyed()) {
            net.daum.mf.login.ui.a.DaumLoginAlertDialogBuilder(activity0).setTitle(Ud.f.daum_login_sdk_js_before_unload_title).setMessage(s1).setCancelable(true).setPositiveButton(0x104000A, new Td.a(jsResult0, 3)).setNegativeButton(0x1040000, new Td.a(jsResult0, 4)).setOnCancelListener(new o(jsResult0, 1)).show();
            if(activity0.isInMultiWindowMode()) {
                v.INSTANCE.hideSoftInput(webView0);
            }
            return true;
        }
        jsResult0.cancel();
        return false;
    }

    @Override  // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView0, String s, String s1, JsResult jsResult0) {
        if(webView0 == null) {
            return false;
        }
        if(jsResult0 == null) {
            return false;
        }
        Context context0 = webView0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        Activity activity0 = b.INSTANCE.findActivity(context0);
        if(activity0 == null) {
            return false;
        }
        if(!activity0.isFinishing() && !activity0.isDestroyed()) {
            net.daum.mf.login.ui.a.DaumLoginAlertDialogBuilder(activity0).setMessage(s1).setCancelable(true).setPositiveButton(0x104000A, new Td.a(jsResult0, 6)).setNegativeButton(0x1040000, new Td.a(jsResult0, 7)).setOnCancelListener(new o(jsResult0, 0)).show();
            if(activity0.isInMultiWindowMode()) {
                v.INSTANCE.hideSoftInput(webView0);
            }
            return true;
        }
        jsResult0.cancel();
        return false;
    }

    @Override  // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView0, String s, String s1, String s2, JsPromptResult jsPromptResult0) {
        if(webView0 == null) {
            return false;
        }
        if(jsPromptResult0 == null) {
            return false;
        }
        Context context0 = webView0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        Activity activity0 = b.INSTANCE.findActivity(context0);
        if(activity0 == null) {
            return false;
        }
        if(!activity0.isFinishing() && !activity0.isDestroyed()) {
            Vd.a a0 = Vd.a.inflate(activity0.getLayoutInflater());
            A.checkNotNullExpressionValue(a0, "inflate(...)");
            a0.message.setText(s1);
            a0.description.setText(s2);
            net.daum.mf.login.ui.a.DaumLoginAlertDialogBuilder(activity0).setView(a0.getRoot()).setPositiveButton(0x104000A, new m(26, jsPromptResult0, a0)).setNegativeButton(0x1040000, new i(jsPromptResult0, 2)).setOnCancelListener(new c(jsPromptResult0, 7)).setCancelable(true).show();
            if(activity0.isInMultiWindowMode()) {
                v.INSTANCE.hideSoftInput(webView0);
            }
            return true;
        }
        jsPromptResult0.cancel();
        return false;
    }

    @Override  // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView0, ValueCallback valueCallback0, WebChromeClient.FileChooserParams webChromeClient$FileChooserParams0) {
        this.b = new l(this) {
            final ValueCallback $filePathCallback;

            {
                this.$filePathCallback = valueCallback0;
                DaumLoginWebChromeClient.this = daumLoginWebChromeClient0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((ActivityResult)object0));
                return L.INSTANCE;
            }

            public final void invoke(ActivityResult activityResult0) {
                A.checkNotNullParameter(activityResult0, "result");
                Intent intent0 = activityResult0.getData();
                Uri uri0 = intent0 == null ? null : intent0.getData();
                Intent intent1 = activityResult0.getData();
                ClipData clipData0 = intent1 == null ? null : intent1.getClipData();
                if(uri0 != null) {
                    ValueCallback valueCallback0 = this.$filePathCallback;
                    if(valueCallback0 != null) {
                        valueCallback0.onReceiveValue(new Uri[]{uri0});
                    }
                }
                else if(clipData0 == null) {
                    ValueCallback valueCallback2 = this.$filePathCallback;
                    if(valueCallback2 != null) {
                        valueCallback2.onReceiveValue(null);
                    }
                }
                else {
                    int v = clipData0.getItemCount();
                    ArrayList arrayList0 = new ArrayList();
                    for(int v1 = 0; v1 < v; ++v1) {
                        ClipData.Item clipData$Item0 = clipData0.getItemAt(v1);
                        if(clipData$Item0 != null) {
                            Uri uri1 = clipData$Item0.getUri();
                            if(uri1 != null) {
                                arrayList0.add(uri1);
                            }
                        }
                    }
                    ValueCallback valueCallback1 = this.$filePathCallback;
                    if(valueCallback1 != null) {
                        valueCallback1.onReceiveValue(arrayList0.toArray(new Uri[0]));
                    }
                }
                DaumLoginWebChromeClient.this.b = null;
            }
        };
        Intent intent0 = new Intent("android.intent.action.CHOOSER");
        String s = null;
        Intent intent1 = webChromeClient$FileChooserParams0 == null ? null : webChromeClient$FileChooserParams0.createIntent();
        if(intent1 == null) {
            intent1 = new Intent("android.intent.action.GET_CONTENT");
            intent1.addCategory("android.intent.category.OPENABLE");
            if(webChromeClient$FileChooserParams0 == null) {
                s = "*/*";
            }
            else {
                String[] arr_s = webChromeClient$FileChooserParams0.getAcceptTypes();
                if(arr_s == null || arr_s.length == 0) {
                    s = "*/*";
                }
                else {
                    String[] arr_s1 = webChromeClient$FileChooserParams0.getAcceptTypes();
                    if(arr_s1 != null) {
                        s = arr_s1[0];
                    }
                }
            }
            intent1.setType(s);
            if(webChromeClient$FileChooserParams0 != null && webChromeClient$FileChooserParams0.getMode() == 1) {
                intent1.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            }
        }
        intent0.putExtra("android.intent.extra.INTENT", intent1);
        this.a.launch(intent0);
        return true;
    }
}

