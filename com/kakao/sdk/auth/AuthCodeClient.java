package com.kakao.sdk.auth;

import U7.p;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import com.kakao.sdk.auth.model.Prompt;
import com.kakao.sdk.common.KakaoSdk;
import com.kakao.sdk.common.model.ApplicationInfo;
import com.kakao.sdk.common.model.ApprovalType;
import com.kakao.sdk.common.model.AuthError;
import com.kakao.sdk.common.model.AuthErrorCause;
import com.kakao.sdk.common.model.AuthErrorResponse;
import com.kakao.sdk.common.model.ClientError;
import com.kakao.sdk.common.model.ClientErrorCause;
import com.kakao.sdk.common.model.ContextInfo;
import com.kakao.sdk.common.util.IntentResolveClient;
import com.kakao.sdk.common.util.KakaoJson;
import com.kakao.sdk.common.util.SdkLog;
import java.security.MessageDigest;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import kotlin.r;
import kotlin.text.e;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 12\u00020\u0001:\u00011B/\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001A\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u0012\b\b\u0002\u0010\t\u001A\u00020\b\u00A2\u0006\u0004\b\n\u0010\u000BJ\u0015\u0010\u000F\u001A\u00020\u000E2\u0006\u0010\r\u001A\u00020\f\u00A2\u0006\u0004\b\u000F\u0010\u0010J\u0099\u0001\u0010 \u001A\u00020\u001E2\u0006\u0010\r\u001A\u00020\f2\u0010\b\u0002\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\b\b\u0002\u0010\u0015\u001A\u00020\u00142\n\b\u0002\u0010\u0017\u001A\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\u0018\u001A\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00112\u0010\b\u0002\u0010\u0019\u001A\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00112\n\b\u0002\u0010\u001A\u001A\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001B\u001A\u0004\u0018\u00010\u00162\u001C\u0010\u001F\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001D\u0012\u0004\u0012\u00020\u001E0\u001CH\u0007\u00A2\u0006\u0004\b \u0010!J\u00D1\u0001\u0010\'\u001A\u00020\u001E2\u0006\u0010\r\u001A\u00020\f2\u0010\b\u0002\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0010\b\u0002\u0010\"\u001A\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00112\n\b\u0002\u0010\u0017\u001A\u0004\u0018\u00010\u00162\n\b\u0002\u0010#\u001A\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\u0018\u001A\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00112\u0010\b\u0002\u0010\u0019\u001A\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00112\n\b\u0002\u0010$\u001A\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u001A\u001A\u0004\u0018\u00010\u00162\n\b\u0002\u0010%\u001A\u0004\u0018\u00010\u000E2\n\b\u0002\u0010&\u001A\u0004\u0018\u00010\u000E2\n\b\u0002\u0010\u001B\u001A\u0004\u0018\u00010\u00162\u001C\u0010\u001F\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001D\u0012\u0004\u0012\u00020\u001E0\u001CH\u0007\u00A2\u0006\u0004\b\'\u0010(J3\u0010,\u001A\b\u0012\u0004\u0012\u00020\u00160)2\u001C\u0010\u001F\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001D\u0012\u0004\u0012\u00020\u001E0\u001CH\u0000\u00A2\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001A\u00020\u00048\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001A\u00020\u00068\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0007\u0010/R\u0014\u0010\t\u001A\u00020\b8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\t\u00100\u00A8\u00062"}, d2 = {"Lcom/kakao/sdk/auth/AuthCodeClient;", "", "Lcom/kakao/sdk/common/util/IntentResolveClient;", "intentResolveClient", "Lcom/kakao/sdk/common/model/ApplicationInfo;", "applicationInfo", "Lcom/kakao/sdk/common/model/ContextInfo;", "contextInfo", "Lcom/kakao/sdk/common/model/ApprovalType;", "approvalType", "<init>", "(Lcom/kakao/sdk/common/util/IntentResolveClient;Lcom/kakao/sdk/common/model/ApplicationInfo;Lcom/kakao/sdk/common/model/ContextInfo;Lcom/kakao/sdk/common/model/ApprovalType;)V", "Landroid/content/Context;", "context", "", "isKakaoTalkLoginAvailable", "(Landroid/content/Context;)Z", "", "Lcom/kakao/sdk/auth/model/Prompt;", "prompts", "", "requestCode", "", "nonce", "channelPublicIds", "serviceTerms", "codeVerifier", "kauthTxId", "Lkotlin/Function2;", "", "Lkotlin/L;", "callback", "authorizeWithKakaoTalk", "(Landroid/content/Context;Ljava/util/List;ILjava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;LU7/p;)V", "scopes", "agt", "loginHint", "accountsSkipIntro", "accountsTalkLoginVisible", "authorizeWithKakaoAccount", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;LU7/p;)V", "Lcom/kakao/sdk/auth/SingleResultReceiver;", "resultReceiver$auth_release", "(LU7/p;)Lcom/kakao/sdk/auth/SingleResultReceiver;", "resultReceiver", "Lcom/kakao/sdk/common/util/IntentResolveClient;", "Lcom/kakao/sdk/common/model/ApplicationInfo;", "Lcom/kakao/sdk/common/model/ContextInfo;", "Lcom/kakao/sdk/common/model/ApprovalType;", "Companion", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AuthCodeClient {
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001A\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tR!\u0010\u0010\u001A\u00020\n8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u000B\u0010\f\u0012\u0004\b\u000F\u0010\u0003\u001A\u0004\b\r\u0010\u000ER\u0014\u0010\u0012\u001A\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/sdk/auth/AuthCodeClient$Companion;", "", "<init>", "()V", "", "codeVerifier", "()Ljava/lang/String;", "", "codeChallenge", "([B)Ljava/lang/String;", "Lcom/kakao/sdk/auth/AuthCodeClient;", "instance$delegate", "Lkotlin/l;", "getInstance", "()Lcom/kakao/sdk/auth/AuthCodeClient;", "getInstance$annotations", "instance", "", "DEFAULT_REQUEST_CODE", "I", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final String codeChallenge(byte[] arr_b) {
            A.checkNotNullParameter(arr_b, "codeVerifier");
            String s = Base64.encodeToString(MessageDigest.getInstance("SHA-256").digest(arr_b), 11);
            A.checkNotNullExpressionValue(s, "encodeToString(\n        …64.URL_SAFE\n            )");
            return s;
        }

        public final String codeVerifier() {
            MessageDigest messageDigest0 = MessageDigest.getInstance("SHA-512");
            String s = UUID.randomUUID().toString();
            A.checkNotNullExpressionValue(s, "randomUUID().toString()");
            byte[] arr_b = s.getBytes(e.UTF_8);
            A.checkNotNullExpressionValue(arr_b, "this as java.lang.String).getBytes(charset)");
            String s1 = Base64.encodeToString(messageDigest0.digest(arr_b), 3);
            A.checkNotNullExpressionValue(s1, "encodeToString(\n        ….NO_PADDING\n            )");
            return s1;
        }

        public final AuthCodeClient getInstance() {
            return (AuthCodeClient)AuthCodeClient.instance$delegate.getValue();
        }

        public static void getInstance$annotations() {
        }
    }

    public static final Companion Companion = null;
    public static final int DEFAULT_REQUEST_CODE = 10012;
    private final ApplicationInfo applicationInfo;
    private final ApprovalType approvalType;
    private final ContextInfo contextInfo;
    private static final l instance$delegate;
    private final IntentResolveClient intentResolveClient;

    static {
        AuthCodeClient.Companion = new Companion(null);
        AuthCodeClient.instance$delegate = n.lazy(AuthCodeClient.Companion.instance.2.INSTANCE);
    }

    public AuthCodeClient() {
        this(null, null, null, null, 15, null);
    }

    public AuthCodeClient(IntentResolveClient intentResolveClient0, ApplicationInfo applicationInfo0, ContextInfo contextInfo0, ApprovalType approvalType0) {
        A.checkNotNullParameter(intentResolveClient0, "intentResolveClient");
        A.checkNotNullParameter(applicationInfo0, "applicationInfo");
        A.checkNotNullParameter(contextInfo0, "contextInfo");
        A.checkNotNullParameter(approvalType0, "approvalType");
        super();
        this.intentResolveClient = intentResolveClient0;
        this.applicationInfo = applicationInfo0;
        this.contextInfo = contextInfo0;
        this.approvalType = approvalType0;
    }

    public AuthCodeClient(IntentResolveClient intentResolveClient0, ApplicationInfo applicationInfo0, ContextInfo contextInfo0, ApprovalType approvalType0, int v, s s0) {
        if((v & 1) != 0) {
            intentResolveClient0 = IntentResolveClient.Companion.getInstance();
        }
        if((v & 2) != 0) {
            applicationInfo0 = KakaoSdk.INSTANCE.getApplicationContextInfo();
        }
        if((v & 4) != 0) {
            contextInfo0 = KakaoSdk.INSTANCE.getApplicationContextInfo();
        }
        if((v & 8) != 0) {
            approvalType0 = KakaoSdk.INSTANCE.getApprovalType();
        }
        this(intentResolveClient0, applicationInfo0, contextInfo0, approvalType0);
    }

    public final void authorizeWithKakaoAccount(Context context0, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoAccount$default(this, context0, null, null, null, null, null, null, null, null, null, null, null, p0, 0xFFE, null);
    }

    public final void authorizeWithKakaoAccount(Context context0, List list0, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoAccount$default(this, context0, list0, null, null, null, null, null, null, null, null, null, null, p0, 0xFFC, null);
    }

    public final void authorizeWithKakaoAccount(Context context0, List list0, List list1, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoAccount$default(this, context0, list0, list1, null, null, null, null, null, null, null, null, null, p0, 0xFF8, null);
    }

    public final void authorizeWithKakaoAccount(Context context0, List list0, List list1, String s, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoAccount$default(this, context0, list0, list1, s, null, null, null, null, null, null, null, null, p0, 0xFF0, null);
    }

    public final void authorizeWithKakaoAccount(Context context0, List list0, List list1, String s, String s1, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoAccount$default(this, context0, list0, list1, s, s1, null, null, null, null, null, null, null, p0, 0xFE0, null);
    }

    public final void authorizeWithKakaoAccount(Context context0, List list0, List list1, String s, String s1, List list2, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoAccount$default(this, context0, list0, list1, s, s1, list2, null, null, null, null, null, null, p0, 0xFC0, null);
    }

    public final void authorizeWithKakaoAccount(Context context0, List list0, List list1, String s, String s1, List list2, List list3, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoAccount$default(this, context0, list0, list1, s, s1, list2, list3, null, null, null, null, null, p0, 0xF80, null);
    }

    public final void authorizeWithKakaoAccount(Context context0, List list0, List list1, String s, String s1, List list2, List list3, String s2, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoAccount$default(this, context0, list0, list1, s, s1, list2, list3, s2, null, null, null, null, p0, 0xF00, null);
    }

    public final void authorizeWithKakaoAccount(Context context0, List list0, List list1, String s, String s1, List list2, List list3, String s2, String s3, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoAccount$default(this, context0, list0, list1, s, s1, list2, list3, s2, s3, null, null, null, p0, 0xE00, null);
    }

    public final void authorizeWithKakaoAccount(Context context0, List list0, List list1, String s, String s1, List list2, List list3, String s2, String s3, Boolean boolean0, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoAccount$default(this, context0, list0, list1, s, s1, list2, list3, s2, s3, boolean0, null, null, p0, 0xC00, null);
    }

    public final void authorizeWithKakaoAccount(Context context0, List list0, List list1, String s, String s1, List list2, List list3, String s2, String s3, Boolean boolean0, Boolean boolean1, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoAccount$default(this, context0, list0, list1, s, s1, list2, list3, s2, s3, boolean0, boolean1, null, p0, 0x800, null);
    }

    public final void authorizeWithKakaoAccount(Context context0, List list0, List list1, String s, String s1, List list2, List list3, String s2, String s3, Boolean boolean0, Boolean boolean1, String s4, p p0) {
        String s9;
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UriUtility uriUtility0 = new UriUtility(null, 1, null);
        String s5 = this.applicationInfo.getAppKey();
        String s6 = this.applicationInfo.getRedirectUri();
        String s7 = this.contextInfo.getKaHeader();
        String s8 = this.approvalType.getValue();
        if(s3 == null) {
            s9 = null;
        }
        else {
            byte[] arr_b = s3.getBytes(e.UTF_8);
            A.checkNotNullExpressionValue(arr_b, "this as java.lang.String).getBytes(charset)");
            s9 = AuthCodeClient.Companion.codeChallenge(arr_b);
        }
        Uri uri0 = uriUtility0.authorize(s5, s1, s6, list1, s7, list2, list3, list0, s2, s, s8, s9, (s3 == null ? null : "S256"), boolean0, boolean1, s4);
        SdkLog.Companion.i(uri0);
        try {
            String s10 = this.applicationInfo.getRedirectUri();
            SingleResultReceiver singleResultReceiver0 = this.resultReceiver$auth_release(p0);
            context0.startActivity(IntentFactory.INSTANCE.account(context0, uri0, s10, singleResultReceiver0));
        }
        catch(Throwable throwable0) {
            SdkLog.Companion.e(throwable0);
            p0.invoke(null, throwable0);
        }
    }

    public static void authorizeWithKakaoAccount$default(AuthCodeClient authCodeClient0, Context context0, List list0, List list1, String s, String s1, List list2, List list3, String s2, String s3, Boolean boolean0, Boolean boolean1, String s4, p p0, int v, Object object0) {
        authCodeClient0.authorizeWithKakaoAccount(context0, ((v & 2) == 0 ? list0 : null), ((v & 4) == 0 ? list1 : null), ((v & 8) == 0 ? s : null), ((v & 16) == 0 ? s1 : null), ((v & 0x20) == 0 ? list2 : null), ((v & 0x40) == 0 ? list3 : null), ((v & 0x80) == 0 ? s2 : null), ((v & 0x100) == 0 ? s3 : null), ((v & 0x200) == 0 ? boolean0 : null), ((v & 0x400) == 0 ? boolean1 : null), ((v & 0x800) == 0 ? s4 : null), p0);
    }

    public final void authorizeWithKakaoTalk(Context context0, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoTalk$default(this, context0, null, 0, null, null, null, null, null, p0, 0xFE, null);
    }

    public final void authorizeWithKakaoTalk(Context context0, List list0, int v, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoTalk$default(this, context0, list0, v, null, null, null, null, null, p0, 0xF8, null);
    }

    public final void authorizeWithKakaoTalk(Context context0, List list0, int v, String s, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoTalk$default(this, context0, list0, v, s, null, null, null, null, p0, 0xF0, null);
    }

    public final void authorizeWithKakaoTalk(Context context0, List list0, int v, String s, List list1, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoTalk$default(this, context0, list0, v, s, list1, null, null, null, p0, 0xE0, null);
    }

    public final void authorizeWithKakaoTalk(Context context0, List list0, int v, String s, List list1, List list2, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoTalk$default(this, context0, list0, v, s, list1, list2, null, null, p0, 0xC0, null);
    }

    public final void authorizeWithKakaoTalk(Context context0, List list0, int v, String s, List list1, List list2, String s1, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoTalk$default(this, context0, list0, v, s, list1, list2, s1, null, p0, 0x80, null);
    }

    public final void authorizeWithKakaoTalk(Context context0, List list0, int v, String s, List list1, List list2, String s1, String s2, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        if(!this.isKakaoTalkLoginAvailable(context0)) {
            p0.invoke(null, new ClientError(ClientErrorCause.NotSupported, "KakaoTalk not installed"));
            return;
        }
        try {
            IntentFactory intentFactory0 = IntentFactory.INSTANCE;
            String s3 = this.applicationInfo.getAppKey();
            String s4 = this.applicationInfo.getRedirectUri();
            String s5 = this.contextInfo.getKaHeader();
            Bundle bundle0 = new Bundle();
            if(list1 != null) {
                bundle0.putString("channel_public_id", s0.joinToString$default(list1, ",", null, null, 0, null, null, 62, null));
            }
            if(list2 != null) {
                bundle0.putString("service_terms", s0.joinToString$default(list2, ",", null, null, 0, null, null, 62, null));
            }
            String s6 = this.approvalType.getValue();
            if(s6 != null) {
                bundle0.putString("approval_type", s6);
            }
            if(s1 != null) {
                byte[] arr_b = s1.getBytes(e.UTF_8);
                A.checkNotNullExpressionValue(arr_b, "this as java.lang.String).getBytes(charset)");
                bundle0.putString("code_challenge", AuthCodeClient.Companion.codeChallenge(arr_b));
                bundle0.putString("code_challenge_method", "S256");
            }
            if(list0 != null) {
                bundle0.putString("prompt", s0.joinToString$default(list0, ",", null, null, 0, null, com.kakao.sdk.auth.AuthCodeClient.authorizeWithKakaoTalk.1.5.1.INSTANCE, 30, null));
            }
            if(s != null) {
                bundle0.putString("nonce", s);
            }
            if(s2 != null) {
                bundle0.putString("kauth_tx_id", s2);
            }
            context0.startActivity(intentFactory0.talk(context0, v, s3, s4, s5, bundle0, this.resultReceiver$auth_release(p0)));
        }
        catch(Throwable throwable0) {
            SdkLog.Companion.e(throwable0);
            p0.invoke(null, throwable0);
        }

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "prompt", "Lcom/kakao/sdk/auth/model/Prompt;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
        final class com.kakao.sdk.auth.AuthCodeClient.authorizeWithKakaoTalk.1.5.1 extends Lambda implements U7.l {
            public static final com.kakao.sdk.auth.AuthCodeClient.authorizeWithKakaoTalk.1.5.1 INSTANCE;

            static {
                com.kakao.sdk.auth.AuthCodeClient.authorizeWithKakaoTalk.1.5.1.INSTANCE = new com.kakao.sdk.auth.AuthCodeClient.authorizeWithKakaoTalk.1.5.1();
            }

            public com.kakao.sdk.auth.AuthCodeClient.authorizeWithKakaoTalk.1.5.1() {
                super(1);
            }

            public final CharSequence invoke(Prompt prompt0) {
                A.checkNotNullParameter(prompt0, "prompt");
                return prompt0.getValue();
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Prompt)object0));
            }
        }

    }

    public final void authorizeWithKakaoTalk(Context context0, List list0, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        AuthCodeClient.authorizeWithKakaoTalk$default(this, context0, list0, 0, null, null, null, null, null, p0, 0xFC, null);
    }

    public static void authorizeWithKakaoTalk$default(AuthCodeClient authCodeClient0, Context context0, List list0, int v, String s, List list1, List list2, String s1, String s2, p p0, int v1, Object object0) {
        authCodeClient0.authorizeWithKakaoTalk(context0, ((v1 & 2) == 0 ? list0 : null), ((v1 & 4) == 0 ? v : 10012), ((v1 & 8) == 0 ? s : null), ((v1 & 16) == 0 ? list1 : null), ((v1 & 0x20) == 0 ? list2 : null), ((v1 & 0x40) == 0 ? s1 : null), ((v1 & 0x80) == 0 ? s2 : null), p0);
    }

    public static final AuthCodeClient getInstance() {
        return AuthCodeClient.Companion.getInstance();
    }

    public final boolean isKakaoTalkLoginAvailable(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0 = IntentFactory.INSTANCE.talkBase();
        return this.intentResolveClient.resolveTalkIntent(context0, intent0) != null;
    }

    public final SingleResultReceiver resultReceiver$auth_release(p p0) {
        A.checkNotNullParameter(p0, "callback");
        com.kakao.sdk.auth.AuthCodeClient.resultReceiver.2 authCodeClient$resultReceiver$20 = new U7.l() {
            {
                AuthCodeClient.this = authCodeClient0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Uri)object0));
            }

            public final Throwable invoke(Uri uri0) {
                Object object0;
                A.checkNotNullParameter(uri0, "uri");
                String s = uri0.getQueryParameter("error");
                if(s == null) {
                    s = "unknown";
                }
                String s1 = uri0.getQueryParameter("error_description");
                try {
                    object0 = Result.constructor-impl(((AuthErrorCause)KakaoJson.INSTANCE.fromJson(s, AuthErrorCause.class)));
                }
                catch(Throwable throwable0) {
                    object0 = Result.constructor-impl(r.createFailure(throwable0));
                }
                AuthErrorCause authErrorCause0 = AuthErrorCause.Unknown;
                if(Result.isFailure-impl(object0)) {
                    object0 = authErrorCause0;
                }
                return new AuthError(302, ((AuthErrorCause)object0), new AuthErrorResponse(s, s1));
            }
        };
        return SingleResultReceiver.Companion.create(p0, "Auth Code", com.kakao.sdk.auth.AuthCodeClient.resultReceiver.1.INSTANCE, authCodeClient$resultReceiver$20, com.kakao.sdk.auth.AuthCodeClient.resultReceiver.3.INSTANCE);

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "uri", "Landroid/net/Uri;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
        final class com.kakao.sdk.auth.AuthCodeClient.resultReceiver.1 extends Lambda implements U7.l {
            public static final com.kakao.sdk.auth.AuthCodeClient.resultReceiver.1 INSTANCE;

            static {
                com.kakao.sdk.auth.AuthCodeClient.resultReceiver.1.INSTANCE = new com.kakao.sdk.auth.AuthCodeClient.resultReceiver.1();
            }

            public com.kakao.sdk.auth.AuthCodeClient.resultReceiver.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Uri)object0));
            }

            public final String invoke(Uri uri0) {
                A.checkNotNullParameter(uri0, "uri");
                return uri0.getQueryParameter("code");
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "uri", "Landroid/net/Uri;", "invoke", "(Landroid/net/Uri;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
        final class com.kakao.sdk.auth.AuthCodeClient.resultReceiver.3 extends Lambda implements U7.l {
            public static final com.kakao.sdk.auth.AuthCodeClient.resultReceiver.3 INSTANCE;

            static {
                com.kakao.sdk.auth.AuthCodeClient.resultReceiver.3.INSTANCE = new com.kakao.sdk.auth.AuthCodeClient.resultReceiver.3();
            }

            public com.kakao.sdk.auth.AuthCodeClient.resultReceiver.3() {
                super(1);
            }

            public final Boolean invoke(Uri uri0) {
                A.checkNotNullParameter(uri0, "uri");
                String s = uri0.getQueryParameter("code");
                return s == null || s.length() == 0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Uri)object0));
            }
        }

    }
}

