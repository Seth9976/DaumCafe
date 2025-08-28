package com.kakao.sdk.auth;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.kakao.sdk.common.KakaoSdk;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\b2\u0006\u0010\t\u001A\u00020\n2\u0006\u0010\u000B\u001A\u00020\fJ-\u0010\r\u001A\u00020\u0004\"\n\b\u0000\u0010\u000E\u0018\u0001*\u00020\u000F2\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u000B\u001A\u00020\f2\u0006\u0010\u0007\u001A\u00020\bH\u0086\bJ>\u0010\u0010\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0011\u001A\u00020\u00122\u0006\u0010\u0013\u001A\u00020\n2\u0006\u0010\t\u001A\u00020\n2\u0006\u0010\u0014\u001A\u00020\n2\u0006\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u000B\u001A\u00020\fJ\u0006\u0010\u0017\u001A\u00020\u0004¨\u0006\u0018"}, d2 = {"Lcom/kakao/sdk/auth/IntentFactory;", "", "()V", "account", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "fullUri", "Landroid/net/Uri;", "redirectUri", "", "resultReceiver", "Landroid/os/ResultReceiver;", "apps", "T", "Lcom/kakao/sdk/auth/CustomTabLauncherActivity;", "talk", "requestCode", "", "clientId", "kaHeader", "extras", "Landroid/os/Bundle;", "talkBase", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class IntentFactory {
    public static final IntentFactory INSTANCE;

    static {
        IntentFactory.INSTANCE = new IntentFactory();
    }

    private IntentFactory() {
        super();
    }

    public final Intent account(Context context0, Uri uri0, String s, ResultReceiver resultReceiver0) {
        Class class0;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(uri0, "fullUri");
        A.checkNotNullParameter(s, "redirectUri");
        A.checkNotNullParameter(resultReceiver0, "resultReceiver");
        if(KakaoSdk.INSTANCE.isAutomotive()) {
            try {
                class0 = Class.forName("com.kakao.sdk.automotive.AutomotiveWebViewActivity");
            }
            catch(ClassNotFoundException unused_ex) {
                throw new ClientError(ClientErrorCause.IllegalState, "Please initialize the SDK using \'KakaoSdk.initForAutomotive()\'");
            }
        }
        else {
            class0 = AuthCodeHandlerActivity.class;
        }
        Intent intent0 = new Intent(context0, class0);
        Bundle bundle0 = new Bundle();
        bundle0.putParcelable("key.result.receiver", resultReceiver0);
        bundle0.putParcelable("key.full_authorize_uri", uri0);
        bundle0.putString("key.redirect_uri", s);
        Intent intent1 = intent0.putExtra("key.bundle", bundle0).addFlags(0x10000000);
        A.checkNotNullExpressionValue(intent1, "Intent(context, cls)\n   …t.FLAG_ACTIVITY_NEW_TASK)");
        return intent1;
    }

    public final Intent apps(Context context0, ResultReceiver resultReceiver0, Uri uri0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(resultReceiver0, "resultReceiver");
        A.checkNotNullParameter(uri0, "fullUri");
        A.reifiedOperationMarker(4, "T");
        Intent intent0 = new Intent(context0, CustomTabLauncherActivity.class);
        Bundle bundle0 = new Bundle();
        bundle0.putParcelable("key.result.receiver", resultReceiver0);
        bundle0.putParcelable("key.full_authorize_uri", uri0);
        Intent intent1 = intent0.putExtra("key.bundle", bundle0).addFlags(0x10000000);
        A.checkNotNullExpressionValue(intent1, "Intent(context, T::class…t.FLAG_ACTIVITY_NEW_TASK)");
        return intent1;
    }

    public final Intent talk(Context context0, int v, String s, String s1, String s2, Bundle bundle0, ResultReceiver resultReceiver0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "clientId");
        A.checkNotNullParameter(s1, "redirectUri");
        A.checkNotNullParameter(s2, "kaHeader");
        A.checkNotNullParameter(bundle0, "extras");
        A.checkNotNullParameter(resultReceiver0, "resultReceiver");
        Intent intent0 = new Intent(context0, TalkAuthCodeActivity.class).putExtra("key.login.intent", this.talkBase().putExtra("com.kakao.sdk.talk.appKey", s).putExtra("com.kakao.sdk.talk.redirectUri", s1).putExtra("com.kakao.sdk.talk.kaHeader", s2).putExtra("com.kakao.sdk.talk.extraparams", bundle0)).putExtra("key.request.code", v);
        Bundle bundle1 = new Bundle();
        bundle1.putParcelable("key.result.receiver", resultReceiver0);
        Intent intent1 = intent0.putExtra("key.bundle", bundle1);
        A.checkNotNullExpressionValue(intent1, "Intent(context, TalkAuth…tReceiver)\n            })");
        return intent1;
    }

    public final Intent talkBase() {
        Intent intent0 = new Intent("com.kakao.talk.intent.action.CAPRI_LOGGED_IN_ACTIVITY").addCategory("android.intent.category.DEFAULT");
        A.checkNotNullExpressionValue(intent0, "Intent(Constants.CAPRI_L…(Intent.CATEGORY_DEFAULT)");
        return intent0;
    }
}

