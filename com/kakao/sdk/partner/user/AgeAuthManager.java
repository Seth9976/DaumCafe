package com.kakao.sdk.partner.user;

import android.content.Context;
import android.content.Intent;
import android.net.Uri.Builder;
import android.net.Uri;
import com.kakao.sdk.auth.TokenManagerProvider;
import com.kakao.sdk.auth.UnitResultReceiver;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.common.KakaoSdk;
import com.kakao.sdk.common.model.Description;
import com.kakao.sdk.common.util.SdkLog;
import com.kakao.sdk.partner.user.model.AgeAuthError;
import com.kakao.sdk.partner.user.model.AgeAuthErrorCause;
import com.kakao.sdk.partner.user.model.AgeAuthLevel;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;
import r6.c;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001A2\u00020\u0001:\u0001\u001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jg\u0010\u0012\u001A\u00020\u00102\u0006\u0010\u0005\u001A\u00020\u00042\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001A\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000B\u001A\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\n2\u0014\u0010\u0011\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000F\u0012\u0004\u0012\u00020\u00100\u000E¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0015\u001A\u00020\u00142\u0014\u0010\u0011\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000F\u0012\u0004\u0012\u00020\u00100\u000E¢\u0006\u0004\b\u0015\u0010\u0016JA\u0010\u0018\u001A\u00020\u00172\b\u0010\u0007\u001A\u0004\u0018\u00010\u00062\b\u0010\t\u001A\u0004\u0018\u00010\b2\b\u0010\u000B\u001A\u0004\u0018\u00010\n2\b\u0010\f\u001A\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\n¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001B"}, d2 = {"Lcom/kakao/sdk/partner/user/AgeAuthManager;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "ageLimit", "Lcom/kakao/sdk/partner/user/model/AgeAuthLevel;", "authLevel", "", "skipTerms", "adultsOnly", "underAge", "Lkotlin/Function1;", "", "Lkotlin/L;", "callback", "verifyAgeWithAuthentication", "(Landroid/content/Context;Ljava/lang/Integer;Lcom/kakao/sdk/partner/user/model/AgeAuthLevel;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;LU7/l;)V", "Lcom/kakao/sdk/auth/UnitResultReceiver;", "resultReceiver", "(LU7/l;)Lcom/kakao/sdk/auth/UnitResultReceiver;", "Landroid/net/Uri;", "makeUri", "(Ljava/lang/Integer;Lcom/kakao/sdk/partner/user/model/AgeAuthLevel;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Landroid/net/Uri;", "Companion", "partner-user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class AgeAuthManager {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001A\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001A\u0004\b\u0007\u0010\b¨\u0006\u000B"}, d2 = {"Lcom/kakao/sdk/partner/user/AgeAuthManager$Companion;", "", "<init>", "()V", "Lcom/kakao/sdk/partner/user/AgeAuthManager;", "instance$delegate", "Lkotlin/l;", "getInstance", "()Lcom/kakao/sdk/partner/user/AgeAuthManager;", "getInstance$annotations", "instance", "partner-user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final AgeAuthManager getInstance() {
            return (AgeAuthManager)AgeAuthManager.instance$delegate.getValue();
        }

        public static void getInstance$annotations() {
        }
    }

    public static final Companion Companion;
    private static final l instance$delegate;

    static {
        AgeAuthManager.Companion = new Companion(null);
        AgeAuthManager.instance$delegate = n.lazy(AgeAuthManager.Companion.instance.2.INSTANCE);
    }

    public AgeAuthManager() {
        super();
    }

    public static final AgeAuthManager getInstance() {
        return AgeAuthManager.Companion.getInstance();
    }

    public final Uri makeUri(Integer integer0, AgeAuthLevel ageAuthLevel0, Boolean boolean0, Boolean boolean1, Boolean boolean2) {
        Uri.Builder uri$Builder0 = new Uri.Builder().scheme("https").authority(KakaoSdk.INSTANCE.getHosts().getMobileAccount()).path("ageauths/main.html").appendQueryParameter("return_url", A.stringPlus(KakaoSdk.INSTANCE.getApplicationContextInfo().getCustomScheme(), "://ageauth")).appendQueryParameter("token_type", "api");
        OAuthToken oAuthToken0 = TokenManagerProvider.Companion.getInstance().getManager().getToken();
        Uri.Builder uri$Builder1 = uri$Builder0.appendQueryParameter("access_token", (oAuthToken0 == null ? null : oAuthToken0.getAccessToken())).appendQueryParameter("auth_from", KakaoSdk.INSTANCE.getAppKey());
        if(ageAuthLevel0 != null) {
            Field field0 = AgeAuthLevel.class.getField(ageAuthLevel0.name());
            if(field0 != null) {
                c c0 = (c)field0.getAnnotation(c.class);
                if(c0 != null) {
                    String s = c0.value();
                    if(s != null) {
                        uri$Builder1.appendQueryParameter("auth_level", s);
                    }
                }
            }
        }
        if(integer0 != null) {
            uri$Builder1.appendQueryParameter("age_limit", String.valueOf(integer0.intValue()));
        }
        if(boolean0 != null) {
            uri$Builder1.appendQueryParameter("skip_term", String.valueOf(boolean0.booleanValue()));
        }
        if(boolean1 != null) {
            uri$Builder1.appendQueryParameter("adults_only", String.valueOf(boolean1.booleanValue()));
        }
        if(boolean2 != null) {
            uri$Builder1.appendQueryParameter("under_age", String.valueOf(boolean2.booleanValue()));
        }
        Uri uri0 = uri$Builder1.build();
        A.checkNotNullExpressionValue(uri0, "Builder().scheme(com.kak…ng()) }\n        }.build()");
        return uri0;
    }

    public static Uri makeUri$default(AgeAuthManager ageAuthManager0, Integer integer0, AgeAuthLevel ageAuthLevel0, Boolean boolean0, Boolean boolean1, Boolean boolean2, int v, Object object0) {
        if((v & 16) != 0) {
            boolean2 = Boolean.FALSE;
        }
        return ageAuthManager0.makeUri(integer0, ageAuthLevel0, boolean0, boolean1, boolean2);
    }

    public final UnitResultReceiver resultReceiver(U7.l l0) {
        A.checkNotNullParameter(l0, "callback");
        return UnitResultReceiver.Companion.create(l0, "AgeAuth", com.kakao.sdk.partner.user.AgeAuthManager.resultReceiver.1.INSTANCE, com.kakao.sdk.partner.user.AgeAuthManager.resultReceiver.2.INSTANCE);

        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "uri", "Landroid/net/Uri;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
        final class com.kakao.sdk.partner.user.AgeAuthManager.resultReceiver.1 extends Lambda implements U7.l {
            public static final com.kakao.sdk.partner.user.AgeAuthManager.resultReceiver.1 INSTANCE;

            static {
                com.kakao.sdk.partner.user.AgeAuthManager.resultReceiver.1.INSTANCE = new com.kakao.sdk.partner.user.AgeAuthManager.resultReceiver.1();
            }

            public com.kakao.sdk.partner.user.AgeAuthManager.resultReceiver.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Uri)object0));
            }

            public final Throwable invoke(Uri uri0) {
                AgeAuthErrorCause ageAuthErrorCause0;
                A.checkNotNullParameter(uri0, "uri");
                String s = uri0.getQueryParameter("status");
                String s1 = null;
                Integer integer0 = s == null ? null : Integer.parseInt(s);
                AgeAuthErrorCause[] arr_ageAuthErrorCause = AgeAuthErrorCause.values();
                int v = 0;
                while(v < arr_ageAuthErrorCause.length) {
                    ageAuthErrorCause0 = arr_ageAuthErrorCause[v];
                    ++v;
                    if(integer0 == null || ageAuthErrorCause0.getStatus() != ((int)integer0)) {
                        continue;
                    }
                    goto label_12;
                }
                ageAuthErrorCause0 = null;
            label_12:
                if(ageAuthErrorCause0 != null) {
                    Field field0 = AgeAuthErrorCause.class.getField(ageAuthErrorCause0.name());
                    if(field0 != null) {
                        Description description0 = (Description)field0.getAnnotation(Description.class);
                        if(description0 != null) {
                            s1 = description0.value();
                        }
                    }
                }
                if(ageAuthErrorCause0 != null && s1 != null) {
                    SdkLog.Companion.i("status " + ageAuthErrorCause0.getStatus() + " , description " + s1);
                    return new AgeAuthError(ageAuthErrorCause0, s1);
                }
                return new AgeAuthError(AgeAuthErrorCause.UNKNOWN, "unknown error");
            }
        }


        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "uri", "Landroid/net/Uri;", "invoke", "(Landroid/net/Uri;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
        final class com.kakao.sdk.partner.user.AgeAuthManager.resultReceiver.2 extends Lambda implements U7.l {
            public static final com.kakao.sdk.partner.user.AgeAuthManager.resultReceiver.2 INSTANCE;

            static {
                com.kakao.sdk.partner.user.AgeAuthManager.resultReceiver.2.INSTANCE = new com.kakao.sdk.partner.user.AgeAuthManager.resultReceiver.2();
            }

            public com.kakao.sdk.partner.user.AgeAuthManager.resultReceiver.2() {
                super(1);
            }

            public final Boolean invoke(Uri uri0) {
                A.checkNotNullParameter(uri0, "uri");
                String s = uri0.getQueryParameter("status");
                return Boolean.valueOf(((boolean)((s == null || Integer.parseInt(s) != 0 ? 0 : 1) ^ 1)));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((Uri)object0));
            }
        }

    }

    public final void verifyAgeWithAuthentication(Context context0, Integer integer0, AgeAuthLevel ageAuthLevel0, Boolean boolean0, Boolean boolean1, Boolean boolean2, U7.l l0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "callback");
        Uri uri0 = this.makeUri(integer0, ageAuthLevel0, boolean0, boolean1, boolean2);
        UnitResultReceiver unitResultReceiver0 = this.resultReceiver(l0);
        Intent intent0 = AgeAuthIntentFactory.INSTANCE.ageAuth(context0, uri0, unitResultReceiver0);
        try {
            context0.startActivity(intent0);
        }
        catch(Throwable throwable0) {
            SdkLog.Companion.e(throwable0);
            l0.invoke(throwable0);
        }
    }

    public static void verifyAgeWithAuthentication$default(AgeAuthManager ageAuthManager0, Context context0, Integer integer0, AgeAuthLevel ageAuthLevel0, Boolean boolean0, Boolean boolean1, Boolean boolean2, U7.l l0, int v, Object object0) {
        ageAuthManager0.verifyAgeWithAuthentication(context0, ((v & 2) == 0 ? integer0 : null), ((v & 4) == 0 ? ageAuthLevel0 : null), ((v & 8) == 0 ? boolean0 : null), ((v & 16) == 0 ? boolean1 : null), ((v & 0x20) == 0 ? boolean2 : Boolean.FALSE), l0);
    }
}

