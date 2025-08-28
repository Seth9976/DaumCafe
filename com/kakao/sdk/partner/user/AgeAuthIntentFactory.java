package com.kakao.sdk.partner.user;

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

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001E\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\u0007\u001A\u00020\b2\u0006\u0010\t\u001A\u00020\n¨\u0006\u000B"}, d2 = {"Lcom/kakao/sdk/partner/user/AgeAuthIntentFactory;", "", "()V", "ageAuth", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "resultReceiver", "Landroid/os/ResultReceiver;", "partner-user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AgeAuthIntentFactory {
    public static final AgeAuthIntentFactory INSTANCE;

    static {
        AgeAuthIntentFactory.INSTANCE = new AgeAuthIntentFactory();
    }

    private AgeAuthIntentFactory() {
        super();
    }

    public final Intent ageAuth(Context context0, Uri uri0, ResultReceiver resultReceiver0) {
        Class class0;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(uri0, "uri");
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
            class0 = AgeAuthActivity.class;
        }
        Intent intent0 = new Intent(context0, class0);
        Bundle bundle0 = new Bundle();
        bundle0.putParcelable("key.result.receiver", resultReceiver0);
        bundle0.putParcelable("key.full_authorize_uri", uri0);
        Intent intent1 = intent0.putExtra("key.bundle", bundle0).addFlags(0x10000000);
        A.checkNotNullExpressionValue(intent1, "Intent(context, cls)\n   …t.FLAG_ACTIVITY_NEW_TASK)");
        return intent1;
    }
}

