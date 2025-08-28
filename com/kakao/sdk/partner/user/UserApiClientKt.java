package com.kakao.sdk.partner.user;

import U7.l;
import U7.p;
import android.content.Context;
import com.kakao.sdk.auth.AuthApiClient;
import com.kakao.sdk.auth.AuthCodeClient;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.auth.network.ApiFactoryKt;
import com.kakao.sdk.common.util.KakaoJson;
import com.kakao.sdk.network.ApiCallback;
import com.kakao.sdk.network.ApiFactory;
import com.kakao.sdk.partner.user.model.AgeAuthInfo;
import com.kakao.sdk.partner.user.model.AgeAuthLevel;
import com.kakao.sdk.partner.user.model.AgeCriteria;
import com.kakao.sdk.partner.user.model.PartnerUser;
import com.kakao.sdk.user.UserApi;
import com.kakao.sdk.user.UserApiClient;
import com.kakao.sdk.user.model.ScopeInfo;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u008A\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001A\u009F\u0001\u0010\u0013\u001A\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0010\b\u0002\u0010\u0005\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001A\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001A\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\n\b\u0002\u0010\f\u001A\u0004\u0018\u00010\u000B2\n\b\u0002\u0010\r\u001A\u0004\u0018\u00010\u000B2\u001C\u0010\u0012\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u000F\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00110\u000EH\u0007\u00A2\u0006\u0004\b\u0013\u0010\u0014\u001AM\u0010\u0018\u001A\u00020\u0011*\u00020\u00002\u0010\b\u0002\u0010\u0015\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\b\b\u0002\u0010\u0016\u001A\u00020\u000B2\u001C\u0010\u0012\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00110\u000EH\u0007\u00A2\u0006\u0004\b\u0018\u0010\u0019\u001AA\u0010\u001D\u001A\u00020\u0011*\u00020\u00002\u0016\b\u0002\u0010\u001B\u001A\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001A2\u0014\u0010\u0012\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00110\u001CH\u0007\u00A2\u0006\u0004\b\u001D\u0010\u001E\u001A[\u0010$\u001A\u00020\u0011*\u00020\u00002\n\b\u0002\u0010 \u001A\u0004\u0018\u00010\u001F2\u0010\b\u0002\u0010\u0015\u001A\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\n\b\u0002\u0010\"\u001A\u0004\u0018\u00010!2\u001C\u0010\u0012\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010#\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00110\u000EH\u0007\u00A2\u0006\u0004\b$\u0010%\u001AK\u0010)\u001A\u00020\u0011*\u00020\u00002\f\u0010&\u001A\b\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0002\u0010\'\u001A\u0004\u0018\u00010\u00062\u001C\u0010\u0012\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00110\u000EH\u0007\u00A2\u0006\u0004\b)\u0010*\u001Ak\u00100\u001A\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\n\b\u0002\u0010 \u001A\u0004\u0018\u00010\u001F2\n\b\u0002\u0010,\u001A\u0004\u0018\u00010+2\n\b\u0002\u0010-\u001A\u0004\u0018\u00010\u000B2\n\b\u0002\u0010.\u001A\u0004\u0018\u00010\u000B2\n\b\u0002\u0010/\u001A\u0004\u0018\u00010\u000B2\u0014\u0010\u0012\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00110\u001C\u00A2\u0006\u0004\b0\u00101\u001A7\u00103\u001A\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u001C\u0010\u0012\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u000102\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00110\u000E\u00A2\u0006\u0004\b3\u00104\u001A?\u00106\u001A\u00020\u0011*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u00105\u001A\u0002022\u001C\u0010\u0012\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u000102\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u00110\u000E\u00A2\u0006\u0004\b6\u00107\"\u0015\u0010;\u001A\u000208*\u00020\u00008F\u00A2\u0006\u0006\u001A\u0004\b9\u0010:\"\u0015\u0010?\u001A\u00020<*\u00020\u00008F\u00A2\u0006\u0006\u001A\u0004\b=\u0010>\u00A8\u0006@"}, d2 = {"Lcom/kakao/sdk/user/UserApiClient;", "Landroid/content/Context;", "context", "", "Lcom/kakao/sdk/auth/model/Prompt;", "prompts", "", "loginHint", "nonce", "channelPublicIds", "serviceTerms", "", "accountsSkipIntro", "accountsTalkLoginVisible", "Lkotlin/Function2;", "Lcom/kakao/sdk/auth/model/OAuthToken;", "", "Lkotlin/L;", "callback", "loginWithKakaoAccount", "(Lcom/kakao/sdk/user/UserApiClient;Landroid/content/Context;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;LU7/p;)V", "propertyKeys", "secureReSource", "Lcom/kakao/sdk/partner/user/model/PartnerUser;", "meForPartner", "(Lcom/kakao/sdk/user/UserApiClient;Ljava/util/List;ZLU7/p;)V", "", "properties", "Lkotlin/Function1;", "signupForPartner", "(Lcom/kakao/sdk/user/UserApiClient;Ljava/util/Map;LU7/l;)V", "", "ageLimit", "Lcom/kakao/sdk/partner/user/model/AgeCriteria;", "ageCriteria", "Lcom/kakao/sdk/partner/user/model/AgeAuthInfo;", "ageAuthInfo", "(Lcom/kakao/sdk/user/UserApiClient;Ljava/lang/Integer;Ljava/util/List;Lcom/kakao/sdk/partner/user/model/AgeCriteria;LU7/p;)V", "scopes", "guardianToken", "Lcom/kakao/sdk/user/model/ScopeInfo;", "upgradeScopes", "(Lcom/kakao/sdk/user/UserApiClient;Ljava/util/List;Ljava/lang/String;LU7/p;)V", "Lcom/kakao/sdk/partner/user/model/AgeAuthLevel;", "authLevel", "skipTerms", "adultsOnly", "underAge", "verifyAge", "(Lcom/kakao/sdk/user/UserApiClient;Landroid/content/Context;Ljava/lang/Integer;Lcom/kakao/sdk/partner/user/model/AgeAuthLevel;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;LU7/l;)V", "", "createShippingAddresses", "(Lcom/kakao/sdk/user/UserApiClient;Landroid/content/Context;LU7/p;)V", "addressId", "updateShippingAddresses", "(Lcom/kakao/sdk/user/UserApiClient;Landroid/content/Context;JLU7/p;)V", "Lcom/kakao/sdk/partner/user/PartnerUserApi;", "getPartnerApi", "(Lcom/kakao/sdk/user/UserApiClient;)Lcom/kakao/sdk/partner/user/PartnerUserApi;", "partnerApi", "Lcom/kakao/sdk/user/UserApi;", "getPartnerSignupApi", "(Lcom/kakao/sdk/user/UserApiClient;)Lcom/kakao/sdk/user/UserApi;", "partnerSignupApi", "partner-user_release"}, k = 2, mv = {1, 6, 0}, xi = 0x30)
public final class UserApiClientKt {
    public static final void ageAuthInfo(UserApiClient userApiClient0, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.ageAuthInfo$default(userApiClient0, null, null, null, p0, 7, null);
    }

    public static final void ageAuthInfo(UserApiClient userApiClient0, Integer integer0, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.ageAuthInfo$default(userApiClient0, integer0, null, null, p0, 6, null);
    }

    public static final void ageAuthInfo(UserApiClient userApiClient0, Integer integer0, List list0, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.ageAuthInfo$default(userApiClient0, integer0, list0, null, p0, 4, null);
    }

    public static final void ageAuthInfo(UserApiClient userApiClient0, Integer integer0, List list0, AgeCriteria ageCriteria0, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.getPartnerApi(userApiClient0).ageAuthInfo(integer0, (list0 == null ? null : KakaoJson.INSTANCE.toJson(list0)), ageCriteria0).enqueue(new ApiCallback(p0) {
            final p $callback;

            {
                this.$callback = p0;
                super(false, 1, null);
            }

            public void onComplete(AgeAuthInfo ageAuthInfo0, Throwable throwable0) {
                this.$callback.invoke(ageAuthInfo0, throwable0);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((AgeAuthInfo)object0), throwable0);
            }
        });
    }

    public static void ageAuthInfo$default(UserApiClient userApiClient0, Integer integer0, List list0, AgeCriteria ageCriteria0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            integer0 = null;
        }
        if((v & 2) != 0) {
            list0 = null;
        }
        if((v & 4) != 0) {
            ageCriteria0 = null;
        }
        UserApiClientKt.ageAuthInfo(userApiClient0, integer0, list0, ageCriteria0, p0);
    }

    public static final void createShippingAddresses(UserApiClient userApiClient0, Context context0, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.appsShippingAddresses$default(userApiClient0, context0, "/user/create/address", p0, null, 8, null);
    }

    public static final PartnerUserApi getPartnerApi(UserApiClient userApiClient0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        Object object0 = ApiFactoryKt.getKapiWithOAuth(ApiFactory.INSTANCE).create(PartnerUserApi.class);
        A.checkNotNullExpressionValue(object0, "ApiFactory.kapiWithOAuth…rtnerUserApi::class.java)");
        return (PartnerUserApi)object0;
    }

    public static final UserApi getPartnerSignupApi(UserApiClient userApiClient0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        Object object0 = com.kakao.sdk.partner.user.network.ApiFactoryKt.getSignupKapiWithOAuth(ApiFactory.INSTANCE).create(UserApi.class);
        A.checkNotNullExpressionValue(object0, "ApiFactory.signupKapiWit…eate(UserApi::class.java)");
        return (UserApi)object0;
    }

    public static final void loginWithKakaoAccount(UserApiClient userApiClient0, Context context0, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.loginWithKakaoAccount$default(userApiClient0, context0, null, null, null, null, null, null, null, p0, 0xFE, null);
    }

    public static final void loginWithKakaoAccount(UserApiClient userApiClient0, Context context0, List list0, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.loginWithKakaoAccount$default(userApiClient0, context0, list0, null, null, null, null, null, null, p0, 0xFC, null);
    }

    public static final void loginWithKakaoAccount(UserApiClient userApiClient0, Context context0, List list0, String s, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.loginWithKakaoAccount$default(userApiClient0, context0, list0, s, null, null, null, null, null, p0, 0xF8, null);
    }

    public static final void loginWithKakaoAccount(UserApiClient userApiClient0, Context context0, List list0, String s, String s1, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.loginWithKakaoAccount$default(userApiClient0, context0, list0, s, s1, null, null, null, null, p0, 0xF0, null);
    }

    public static final void loginWithKakaoAccount(UserApiClient userApiClient0, Context context0, List list0, String s, String s1, List list1, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.loginWithKakaoAccount$default(userApiClient0, context0, list0, s, s1, list1, null, null, null, p0, 0xE0, null);
    }

    public static final void loginWithKakaoAccount(UserApiClient userApiClient0, Context context0, List list0, String s, String s1, List list1, List list2, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.loginWithKakaoAccount$default(userApiClient0, context0, list0, s, s1, list1, list2, null, null, p0, 0xC0, null);
    }

    public static final void loginWithKakaoAccount(UserApiClient userApiClient0, Context context0, List list0, String s, String s1, List list1, List list2, Boolean boolean0, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.loginWithKakaoAccount$default(userApiClient0, context0, list0, s, s1, list1, list2, boolean0, null, p0, 0x80, null);
    }

    public static final void loginWithKakaoAccount(UserApiClient userApiClient0, Context context0, List list0, String s, String s1, List list1, List list2, Boolean boolean0, Boolean boolean1, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        String s2 = AuthCodeClient.Companion.codeVerifier();
        AuthCodeClient.authorizeWithKakaoAccount$default(AuthCodeClient.Companion.getInstance(), context0, list0, null, s1, null, list1, list2, s, s2, boolean0, boolean1, null, new p(p0, s2) {
            final p $callback;
            final String $codeVerifier;

            {
                this.$callback = p0;
                this.$codeVerifier = s;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((String)object0), ((Throwable)object1));
                return L.INSTANCE;
            }

            public final void invoke(String s, Throwable throwable0) {
                if(throwable0 != null) {
                    this.$callback.invoke(null, throwable0);
                    return;
                }
                AuthApiClient authApiClient0 = AuthApiClient.Companion.getInstance();
                A.checkNotNull(s);
                com.kakao.sdk.partner.user.UserApiClientKt.loginWithKakaoAccount.1.1 userApiClientKt$loginWithKakaoAccount$1$10 = new p() {
                    final p $callback;

                    {
                        this.$callback = p0;
                        super(2);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        this.invoke(((OAuthToken)object0), ((Throwable)object1));
                        return L.INSTANCE;
                    }

                    public final void invoke(OAuthToken oAuthToken0, Throwable throwable0) {
                        this.$callback.invoke(oAuthToken0, throwable0);
                    }
                };
                authApiClient0.issueAccessToken(s, this.$codeVerifier, userApiClientKt$loginWithKakaoAccount$1$10);
            }
        }, 2068, null);
    }

    public static void loginWithKakaoAccount$default(UserApiClient userApiClient0, Context context0, List list0, String s, String s1, List list1, List list2, Boolean boolean0, Boolean boolean1, p p0, int v, Object object0) {
        UserApiClientKt.loginWithKakaoAccount(userApiClient0, context0, ((v & 2) == 0 ? list0 : null), ((v & 4) == 0 ? s : null), ((v & 8) == 0 ? s1 : null), ((v & 16) == 0 ? list1 : null), ((v & 0x20) == 0 ? list2 : null), ((v & 0x40) == 0 ? boolean0 : null), ((v & 0x80) == 0 ? boolean1 : null), p0);
    }

    public static final void meForPartner(UserApiClient userApiClient0, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.meForPartner$default(userApiClient0, null, false, p0, 3, null);
    }

    public static final void meForPartner(UserApiClient userApiClient0, List list0, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.meForPartner$default(userApiClient0, list0, false, p0, 2, null);
    }

    public static final void meForPartner(UserApiClient userApiClient0, List list0, boolean z, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.getPartnerApi(userApiClient0).me((list0 == null ? null : KakaoJson.INSTANCE.toJson(list0)), z).enqueue(new ApiCallback(p0) {
            final p $callback;

            {
                this.$callback = p0;
                super(false, 1, null);
            }

            public void onComplete(PartnerUser partnerUser0, Throwable throwable0) {
                this.$callback.invoke(partnerUser0, throwable0);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((PartnerUser)object0), throwable0);
            }
        });
    }

    public static void meForPartner$default(UserApiClient userApiClient0, List list0, boolean z, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = null;
        }
        if((v & 2) != 0) {
            z = true;
        }
        UserApiClientKt.meForPartner(userApiClient0, list0, z, p0);
    }

    public static final void signupForPartner(UserApiClient userApiClient0, l l0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(l0, "callback");
        UserApiClientKt.signupForPartner$default(userApiClient0, null, l0, 1, null);
    }

    public static final void signupForPartner(UserApiClient userApiClient0, Map map0, l l0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(l0, "callback");
        UserApiClientKt.getPartnerSignupApi(userApiClient0).signup(map0).enqueue(new ApiCallback(l0) {
            final l $callback;

            {
                this.$callback = l0;
                super(false, 1, null);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((L)object0), throwable0);
            }

            public void onComplete(L l0, Throwable throwable0) {
                this.$callback.invoke(throwable0);
            }
        });
    }

    public static void signupForPartner$default(UserApiClient userApiClient0, Map map0, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            map0 = null;
        }
        UserApiClientKt.signupForPartner(userApiClient0, map0, l0);
    }

    public static final void updateShippingAddresses(UserApiClient userApiClient0, Context context0, long v, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        userApiClient0.appsShippingAddresses(context0, "/user/edit/address", p0, v);
    }

    public static final void upgradeScopes(UserApiClient userApiClient0, List list0, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(list0, "scopes");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.upgradeScopes$default(userApiClient0, list0, null, p0, 2, null);
    }

    public static final void upgradeScopes(UserApiClient userApiClient0, List list0, String s, p p0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(list0, "scopes");
        A.checkNotNullParameter(p0, "callback");
        UserApiClientKt.getPartnerApi(userApiClient0).upgradeScopes(KakaoJson.INSTANCE.toJson(list0), s).enqueue(new ApiCallback(p0) {
            final p $callback;

            {
                this.$callback = p0;
                super(false, 1, null);
            }

            public void onComplete(ScopeInfo scopeInfo0, Throwable throwable0) {
                this.$callback.invoke(scopeInfo0, throwable0);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((ScopeInfo)object0), throwable0);
            }
        });
    }

    public static void upgradeScopes$default(UserApiClient userApiClient0, List list0, String s, p p0, int v, Object object0) {
        if((v & 2) != 0) {
            s = null;
        }
        UserApiClientKt.upgradeScopes(userApiClient0, list0, s, p0);
    }

    public static final void verifyAge(UserApiClient userApiClient0, Context context0, Integer integer0, AgeAuthLevel ageAuthLevel0, Boolean boolean0, Boolean boolean1, Boolean boolean2, l l0) {
        A.checkNotNullParameter(userApiClient0, "<this>");
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "callback");
        AgeAuthManager.Companion.getInstance().verifyAgeWithAuthentication(context0, integer0, ageAuthLevel0, boolean0, boolean1, boolean2, l0);
    }

    public static void verifyAge$default(UserApiClient userApiClient0, Context context0, Integer integer0, AgeAuthLevel ageAuthLevel0, Boolean boolean0, Boolean boolean1, Boolean boolean2, l l0, int v, Object object0) {
        UserApiClientKt.verifyAge(userApiClient0, context0, ((v & 2) == 0 ? integer0 : null), ((v & 4) == 0 ? ageAuthLevel0 : null), ((v & 8) == 0 ? boolean0 : null), ((v & 16) == 0 ? boolean1 : null), ((v & 0x20) == 0 ? boolean2 : Boolean.FALSE), l0);
    }
}

