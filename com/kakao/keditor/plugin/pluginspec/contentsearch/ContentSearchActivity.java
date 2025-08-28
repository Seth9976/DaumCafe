package com.kakao.keditor.plugin.pluginspec.contentsearch;

import U7.l;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.databinding.W;
import androidx.databinding.i;
import com.kakao.common.util.ResourcesUtilKt;
import com.kakao.common.view.SoftInputKt;
import com.kakao.keditor.plugin.R.layout;
import com.kakao.keditor.plugin.databinding.KeActivityContentSearchBinding;
import com.kakao.keditor.plugin.extension.IntentKt;
import com.kakao.keditor.plugin.itemspec.contentsearch.util.ViewKt;
import com.kakao.keditor.plugin.pluginspec.contentsearch.webview.ContentSearchWebView;
import com.kakao.keditor.plugin.pluginspec.contentsearch.webview.ContentSearchWebViewJavascriptInterface.OnActionListener;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import l.C;
import l.w;

@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000F\u0010\u0005\u001A\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000F\u0010\b\u001A\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001A\u00020\f2\b\u0010\u000B\u001A\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000EJ\u0017\u0010\u0011\u001A\u00020\f2\u0006\u0010\u0010\u001A\u00020\u000FH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000F\u0010\u0013\u001A\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0003R\u0016\u0010\u0015\u001A\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/contentsearch/ContentSearchActivity;", "Ll/w;", "<init>", "()V", "", "isConfigurationChangeableNightMode", "()Z", "com/kakao/keditor/plugin/pluginspec/contentsearch/ContentSearchActivity$createOnActionListener$1", "createOnActionListener", "()Lcom/kakao/keditor/plugin/pluginspec/contentsearch/ContentSearchActivity$createOnActionListener$1;", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/L;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "finish", "Lcom/kakao/keditor/plugin/databinding/KeActivityContentSearchBinding;", "binding", "Lcom/kakao/keditor/plugin/databinding/KeActivityContentSearchBinding;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ContentSearchActivity extends w {
    private KeActivityContentSearchBinding binding;

    public ContentSearchActivity() {
        super();
    }

    private final com.kakao.keditor.plugin.pluginspec.contentsearch.ContentSearchActivity.createOnActionListener.1 createOnActionListener() {
        return new OnActionListener() {
            {
                ContentSearchActivity.this = contentSearchActivity0;
                super();
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.contentsearch.webview.ContentSearchWebViewJavascriptInterface$OnActionListener
            public void close() {
                ContentSearchActivity.this.finish();
            }

            @Override  // com.kakao.keditor.plugin.pluginspec.contentsearch.webview.ContentSearchWebViewJavascriptInterface$OnActionListener
            public void onInsertContent(String s) {
                A.checkNotNullParameter(s, "cdmItemJson");
                Intent intent0 = new Intent();
                intent0.putExtra("cdmItemJson", s);
                ContentSearchActivity.this.setResult(-1, intent0);
                ContentSearchActivity.this.finish();
            }
        };
    }

    @Override  // android.app.Activity
    public void finish() {
        SoftInputKt.hideSoftInput(this);
        super.finish();
    }

    private final boolean isConfigurationChangeableNightMode() {
        return C.getDefaultNightMode() != 1 && C.getDefaultNightMode() != 2;
    }

    @Override  // l.w
    public void onConfigurationChanged(Configuration configuration0) {
        A.checkNotNullParameter(configuration0, "newConfig");
        super.onConfigurationChanged(configuration0);
        if(this.isConfigurationChangeableNightMode()) {
            boolean z = ResourcesUtilKt.isUseNightMode(configuration0);
            KeActivityContentSearchBinding keActivityContentSearchBinding0 = this.binding;
            KeActivityContentSearchBinding keActivityContentSearchBinding1 = null;
            if(keActivityContentSearchBinding0 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                keActivityContentSearchBinding0 = null;
            }
            A.checkNotNullExpressionValue(keActivityContentSearchBinding0.keContentSearchWebView, "keContentSearchWebView");
            ViewKt.setKePrimaryBackgroundColorBy(keActivityContentSearchBinding0.keContentSearchWebView, z);
            KeActivityContentSearchBinding keActivityContentSearchBinding2 = this.binding;
            if(keActivityContentSearchBinding2 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                keActivityContentSearchBinding1 = keActivityContentSearchBinding2;
            }
            A.checkNotNullExpressionValue(keActivityContentSearchBinding1.keContentSearchWebViewLoadingView, "keContentSearchWebViewLoadingView");
            ViewKt.setKePrimaryBackgroundColorBy(keActivityContentSearchBinding1.keContentSearchWebViewLoadingView, z);
        }
    }

    @Override  // androidx.fragment.app.O
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        W w0 = i.setContentView(this, layout.ke_activity_content_search);
        A.checkNotNullExpressionValue(w0, "setContentView(...)");
        KeActivityContentSearchBinding keActivityContentSearchBinding0 = (KeActivityContentSearchBinding)w0;
        this.binding = keActivityContentSearchBinding0;
        if(keActivityContentSearchBinding0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            keActivityContentSearchBinding0 = null;
        }
        ContentSearchWebView contentSearchWebView0 = keActivityContentSearchBinding0.keContentSearchWebView;
        Intent intent0 = this.getIntent();
        A.checkNotNullExpressionValue(intent0, "getIntent(...)");
        ContentSearchPhase contentSearchPhase0 = (ContentSearchPhase)IntentKt.getSerializableExtraCompat(intent0, "phase", ContentSearchPhase.class);
        if(contentSearchPhase0 == null) {
            contentSearchPhase0 = ContentSearchPhase.PRODUCTION;
        }
        contentSearchWebView0.setPhase(contentSearchPhase0);
        contentSearchWebView0.setOnLoadingListener(new l() {
            {
                ContentSearchActivity.this = contentSearchActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }

            public final void invoke(boolean z) {
                KeActivityContentSearchBinding keActivityContentSearchBinding0 = ContentSearchActivity.this.binding;
                if(keActivityContentSearchBinding0 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    keActivityContentSearchBinding0 = null;
                }
                A.checkNotNullExpressionValue(keActivityContentSearchBinding0.keContentSearchWebViewLoadingView, "keContentSearchWebViewLoadingView");
                keActivityContentSearchBinding0.keContentSearchWebViewLoadingView.setVisibility((z ? 0 : 8));
            }
        });
        contentSearchWebView0.initOnActionListener(this.createOnActionListener());
        String s = this.getIntent().getStringExtra("serviceType");
        String s1 = "";
        if(s == null) {
            s = "";
        }
        A.checkNotNull(s);
        String s2 = this.getIntent().getStringExtra("contentType");
        if(s2 != null) {
            s1 = s2;
        }
        A.checkNotNull(s1);
        contentSearchWebView0.loadUrlWith(s, s1);
    }
}

