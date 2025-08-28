package com.kakao.sdk.common.util;

import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import com.kakao.sdk.auth.a;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import com.kakao.sdk.common.model.KakaoSdkError;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\u0004\b\u0001\u0010\u00032\u00020\u0004B\u0011\b\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000B\u001A\u0004\u0018\u00018\u00002\u0006\u0010\n\u001A\u00020\tH&¢\u0006\u0004\b\u000B\u0010\fJ\u0017\u0010\u000E\u001A\u00020\r2\u0006\u0010\n\u001A\u00020\tH&¢\u0006\u0004\b\u000E\u0010\u000FJ\u0017\u0010\u0011\u001A\u00020\u00102\u0006\u0010\n\u001A\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001A\u00020\u00142\u0006\u0010\u0013\u001A\u00028\u0000H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001A\u00020\u00142\u0006\u0010\u0017\u001A\u00020\rH&¢\u0006\u0004\b\u0018\u0010\u0019J\u001F\u0010\u001E\u001A\u00020\u00142\u0006\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u001D\u001A\u00020\u001CH\u0014¢\u0006\u0004\b\u001E\u0010\u001FJ\u0015\u0010 \u001A\u00020\u00142\u0006\u0010\u001D\u001A\u00020\u001C¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001A\u00020\u00142\u0006\u0010\u001D\u001A\u00020\u001C¢\u0006\u0004\b\"\u0010!J\r\u0010#\u001A\u00020\u0014¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0006\u001A\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010%R.\u0010\'\u001A\u0004\u0018\u00018\u00012\b\u0010&\u001A\u0004\u0018\u00018\u00018\u0006@DX\u0086\u000E¢\u0006\u0012\n\u0004\b\'\u0010(\u001A\u0004\b)\u0010*\"\u0004\b+\u0010\u0016¨\u0006,"}, d2 = {"Lcom/kakao/sdk/common/util/BaseResultReceiver;", "", "T", "E", "Landroid/os/ResultReceiver;", "", "identifier", "<init>", "(Ljava/lang/String;)V", "Landroid/net/Uri;", "url", "parseResponse", "(Landroid/net/Uri;)Ljava/lang/Object;", "", "parseError", "(Landroid/net/Uri;)Ljava/lang/Throwable;", "", "isError", "(Landroid/net/Uri;)Z", "response", "Lkotlin/L;", "onSuccess", "(Ljava/lang/Object;)V", "error", "onError", "(Ljava/lang/Throwable;)V", "", "resultCode", "Landroid/os/Bundle;", "resultData", "onReceiveResult", "(ILandroid/os/Bundle;)V", "receiveOk", "(Landroid/os/Bundle;)V", "receiveCanceled", "processError", "()V", "Ljava/lang/String;", "<set-?>", "emitter", "Ljava/lang/Object;", "getEmitter", "()Ljava/lang/Object;", "setEmitter", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public abstract class BaseResultReceiver extends ResultReceiver {
    private Object emitter;
    private final String identifier;

    public BaseResultReceiver(String s) {
        A.checkNotNullParameter(s, "identifier");
        super(new Handler(Looper.getMainLooper()));
        this.identifier = s;
    }

    public final Object getEmitter() {
        return this.emitter;
    }

    public abstract boolean isError(Uri arg1);

    public abstract void onError(Throwable arg1);

    @Override  // android.os.ResultReceiver
    public void onReceiveResult(int v, Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "resultData");
        SdkLog.Companion.d("***** " + this.identifier + " Status: " + bundle0);
        switch(v) {
            case -1: {
                this.receiveOk(bundle0);
                break;
            }
            case 0: {
                this.receiveCanceled(bundle0);
                break;
            }
            default: {
                this.processError();
            }
        }
        this.emitter = null;
    }

    public abstract void onSuccess(Object arg1);

    public abstract Throwable parseError(Uri arg1);

    public abstract Object parseResponse(Uri arg1);

    public final void processError() {
        this.onError(new IllegalStateException("Unknown resultCode in " + this.getClass().getSimpleName() + "#onReceivedResult()"));
    }

    public final void receiveCanceled(Bundle bundle0) {
        KakaoSdkError kakaoSdkError0;
        A.checkNotNullParameter(bundle0, "resultData");
        if(Build.VERSION.SDK_INT >= 33) {
            kakaoSdkError0 = (KakaoSdkError)a.i(bundle0);
        }
        else {
            Serializable serializable0 = bundle0.getSerializable("key.exception");
            if(serializable0 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.kakao.sdk.common.model.KakaoSdkError");
            }
            kakaoSdkError0 = (KakaoSdkError)serializable0;
        }
        if(kakaoSdkError0 != null) {
            this.onError(kakaoSdkError0);
        }
    }

    public final void receiveOk(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "resultData");
        Uri uri0 = Build.VERSION.SDK_INT < 33 ? ((Uri)bundle0.getParcelable("key.url")) : ((Uri)a.r(bundle0));
        if(uri0 == null) {
            throw new IllegalStateException();
        }
        if(this.isError(uri0)) {
            this.onError(this.parseError(uri0));
            return;
        }
        Object object0 = this.parseResponse(uri0);
        if(object0 == null) {
            this.onError(new ClientError(ClientErrorCause.Unknown, "Failed to parse response\n" + uri0));
            return;
        }
        this.onSuccess(object0);
    }

    public final void setEmitter(Object object0) {
        this.emitter = object0;
    }
}

