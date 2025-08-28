package com.kakao.sdk.user;

import U7.p;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.kakao.sdk.auth.AppsHandlerActivity;
import com.kakao.sdk.auth.AuthApiClient;
import com.kakao.sdk.auth.AuthCodeClient;
import com.kakao.sdk.auth.SingleResultReceiver;
import com.kakao.sdk.auth.TokenManagerProvider;
import com.kakao.sdk.auth.model.OAuthToken;
import com.kakao.sdk.auth.network.ApiFactoryKt;
import com.kakao.sdk.common.model.AppsError;
import com.kakao.sdk.common.util.KakaoJson;
import com.kakao.sdk.network.ApiCallback;
import com.kakao.sdk.network.ApiFactory;
import com.kakao.sdk.user.model.AccessTokenInfo;
import com.kakao.sdk.user.model.ScopeInfo;
import com.kakao.sdk.user.model.User;
import com.kakao.sdk.user.model.UserRevokedServiceTerms;
import com.kakao.sdk.user.model.UserServiceTerms;
import com.kakao.sdk.user.model.UserShippingAddresses;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000\u00A0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 O2\u00020\u0001:\u0001OB%\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0005\u00A2\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\t\u00A2\u0006\u0004\b\f\u0010\rJo\u0010\u001A\u001A\u00020\u00182\u0006\u0010\n\u001A\u00020\t2\b\b\u0002\u0010\u000F\u001A\u00020\u000E2\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00122\u0010\b\u0002\u0010\u0014\u001A\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00122\u001C\u0010\u0019\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0015H\u0007\u00A2\u0006\u0004\b\u001A\u0010\u001BJ\u0083\u0001\u0010\u001F\u001A\u00020\u00182\u0006\u0010\n\u001A\u00020\t2\u0010\b\u0002\u0010\u001D\u001A\n\u0012\u0004\u0012\u00020\u001C\u0018\u00010\u00122\n\b\u0002\u0010\u001E\u001A\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00122\u0010\b\u0002\u0010\u0014\u001A\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00122\u001C\u0010\u0019\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0015H\u0007\u00A2\u0006\u0004\b\u001F\u0010 JM\u0010\"\u001A\u00020\u00182\u0006\u0010\n\u001A\u00020\t2\f\u0010!\u001A\b\u0012\u0004\u0012\u00020\u00100\u00122\n\b\u0002\u0010\u0011\u001A\u0004\u0018\u00010\u00102\u001C\u0010\u0019\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0015\u00A2\u0006\u0004\b\"\u0010#JI\u0010\'\u001A\u00020\u00182\u0010\b\u0002\u0010$\u001A\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00122\b\b\u0002\u0010%\u001A\u00020\u000B2\u001C\u0010\u0019\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010&\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0015H\u0007\u00A2\u0006\u0004\b\'\u0010(J;\u0010+\u001A\u00020\u00182\u0016\b\u0002\u0010$\u001A\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010)2\u0014\u0010\u0019\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180*\u00A2\u0006\u0004\b+\u0010,J+\u0010.\u001A\u00020\u00182\u001C\u0010\u0019\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0015\u00A2\u0006\u0004\b.\u0010/J7\u00100\u001A\u00020\u00182\u0012\u0010$\u001A\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100)2\u0014\u0010\u0019\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180*\u00A2\u0006\u0004\b0\u0010,J#\u00101\u001A\u00020\u00182\u0014\u0010\u0019\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180*\u00A2\u0006\u0004\b1\u00102J#\u00103\u001A\u00020\u00182\u0014\u0010\u0019\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180*\u00A2\u0006\u0004\b3\u00102J3\u00105\u001A\u00020\u00182\u0006\u0010\n\u001A\u00020\t2\u001C\u0010\u0019\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u000104\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0015\u00A2\u0006\u0004\b5\u00106JE\u0010;\u001A\u00020\u00182\n\b\u0002\u00108\u001A\u0004\u0018\u0001072\n\b\u0002\u00109\u001A\u0004\u0018\u00010\u000E2\u001C\u0010\u0019\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010:\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0015H\u0007\u00A2\u0006\u0004\b;\u0010<J3\u0010;\u001A\u00020\u00182\u0006\u0010=\u001A\u0002042\u001C\u0010\u0019\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010:\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0015\u00A2\u0006\u0004\b;\u0010>J=\u0010!\u001A\u00020\u00182\u0010\b\u0002\u0010!\u001A\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00122\u001C\u0010\u0019\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010?\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0015\u00A2\u0006\u0004\b!\u0010@J9\u0010A\u001A\u00020\u00182\f\u0010!\u001A\b\u0012\u0004\u0012\u00020\u00100\u00122\u001C\u0010\u0019\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010?\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0015\u00A2\u0006\u0004\bA\u0010@JI\u0010\u0014\u001A\u00020\u00182\u0010\b\u0002\u0010B\u001A\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00122\n\b\u0002\u0010C\u001A\u0004\u0018\u00010\u00102\u001C\u0010\u0019\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010D\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0015\u00A2\u0006\u0004\b\u0014\u0010EJ9\u0010G\u001A\u00020\u00182\f\u0010B\u001A\b\u0012\u0004\u0012\u00020\u00100\u00122\u001C\u0010\u0019\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010F\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0015\u00A2\u0006\u0004\bG\u0010@JG\u0010I\u001A\u00020\u00182\u0006\u0010\n\u001A\u00020\t2\u0006\u0010H\u001A\u00020\u00102\u001C\u0010\u0019\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u000104\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u00152\n\b\u0002\u0010=\u001A\u0004\u0018\u000104\u00A2\u0006\u0004\bI\u0010JJ-\u0010L\u001A\u00020\u00182\u001C\u0010\u0019\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00010-\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00180\u0015H\u0000\u00A2\u0006\u0004\bK\u0010/R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0003\u0010MR\u0014\u0010\u0004\u001A\u00020\u00028\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0004\u0010MR\u0014\u0010\u0006\u001A\u00020\u00058\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0006\u0010N\u00A8\u0006P"}, d2 = {"Lcom/kakao/sdk/user/UserApiClient;", "", "Lcom/kakao/sdk/user/UserApi;", "userApi", "userApiNoLog", "Lcom/kakao/sdk/auth/TokenManagerProvider;", "tokenManagerProvider", "<init>", "(Lcom/kakao/sdk/user/UserApi;Lcom/kakao/sdk/user/UserApi;Lcom/kakao/sdk/auth/TokenManagerProvider;)V", "Landroid/content/Context;", "context", "", "isKakaoTalkLoginAvailable", "(Landroid/content/Context;)Z", "", "requestCode", "", "nonce", "", "channelPublicIds", "serviceTerms", "Lkotlin/Function2;", "Lcom/kakao/sdk/auth/model/OAuthToken;", "", "Lkotlin/L;", "callback", "loginWithKakaoTalk", "(Landroid/content/Context;ILjava/lang/String;Ljava/util/List;Ljava/util/List;LU7/p;)V", "Lcom/kakao/sdk/auth/model/Prompt;", "prompts", "loginHint", "loginWithKakaoAccount", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;LU7/p;)V", "scopes", "loginWithNewScopes", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;LU7/p;)V", "properties", "secureResource", "Lcom/kakao/sdk/user/model/User;", "me", "(Ljava/util/List;ZLU7/p;)V", "", "Lkotlin/Function1;", "signup", "(Ljava/util/Map;LU7/l;)V", "Lcom/kakao/sdk/user/model/AccessTokenInfo;", "accessTokenInfo", "(LU7/p;)V", "updateProfile", "logout", "(LU7/l;)V", "unlink", "", "selectShippingAddresses", "(Landroid/content/Context;LU7/p;)V", "Ljava/util/Date;", "fromUpdatedAt", "pageSize", "Lcom/kakao/sdk/user/model/UserShippingAddresses;", "shippingAddresses", "(Ljava/util/Date;Ljava/lang/Integer;LU7/p;)V", "addressId", "(JLU7/p;)V", "Lcom/kakao/sdk/user/model/ScopeInfo;", "(Ljava/util/List;LU7/p;)V", "revokeScopes", "tags", "result", "Lcom/kakao/sdk/user/model/UserServiceTerms;", "(Ljava/util/List;Ljava/lang/String;LU7/p;)V", "Lcom/kakao/sdk/user/model/UserRevokedServiceTerms;", "revokeServiceTerms", "path", "appsShippingAddresses", "(Landroid/content/Context;Ljava/lang/String;LU7/p;Ljava/lang/Long;)V", "checkAccessToken$user_release", "checkAccessToken", "Lcom/kakao/sdk/user/UserApi;", "Lcom/kakao/sdk/auth/TokenManagerProvider;", "Companion", "user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class UserApiClient {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001A\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001A\u0004\b\u0007\u0010\b¨\u0006\u000B"}, d2 = {"Lcom/kakao/sdk/user/UserApiClient$Companion;", "", "<init>", "()V", "Lcom/kakao/sdk/user/UserApiClient;", "instance$delegate", "Lkotlin/l;", "getInstance", "()Lcom/kakao/sdk/user/UserApiClient;", "getInstance$annotations", "instance", "user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final UserApiClient getInstance() {
            return (UserApiClient)UserApiClient.instance$delegate.getValue();
        }

        public static void getInstance$annotations() {
        }
    }

    public static final Companion Companion;
    private static final l instance$delegate;
    private final TokenManagerProvider tokenManagerProvider;
    private final UserApi userApi;
    private final UserApi userApiNoLog;

    static {
        UserApiClient.Companion = new Companion(null);
        UserApiClient.instance$delegate = n.lazy(UserApiClient.Companion.instance.2.INSTANCE);
    }

    public UserApiClient() {
        this(null, null, null, 7, null);
    }

    public UserApiClient(UserApi userApi0, UserApi userApi1, TokenManagerProvider tokenManagerProvider0) {
        A.checkNotNullParameter(userApi0, "userApi");
        A.checkNotNullParameter(userApi1, "userApiNoLog");
        A.checkNotNullParameter(tokenManagerProvider0, "tokenManagerProvider");
        super();
        this.userApi = userApi0;
        this.userApiNoLog = userApi1;
        this.tokenManagerProvider = tokenManagerProvider0;
    }

    public UserApiClient(UserApi userApi0, UserApi userApi1, TokenManagerProvider tokenManagerProvider0, int v, s s0) {
        Class class0 = UserApi.class;
        if((v & 1) != 0) {
            Object object0 = ApiFactoryKt.getKapiWithOAuth(ApiFactory.INSTANCE).create(class0);
            A.checkNotNullExpressionValue(object0, "ApiFactory.kapiWithOAuth…eate(UserApi::class.java)");
            userApi0 = (UserApi)object0;
        }
        if((v & 2) != 0) {
            Object object1 = ApiFactoryKt.getKapiWithOAuthNoLog(ApiFactory.INSTANCE).create(class0);
            A.checkNotNullExpressionValue(object1, "ApiFactory.kapiWithOAuth…eate(UserApi::class.java)");
            userApi1 = (UserApi)object1;
        }
        if((v & 4) != 0) {
            tokenManagerProvider0 = TokenManagerProvider.Companion.getInstance();
        }
        this(userApi0, userApi1, tokenManagerProvider0);
    }

    public final void accessTokenInfo(p p0) {
        A.checkNotNullParameter(p0, "callback");
        this.userApi.accessTokenInfo().enqueue(new ApiCallback() {
            final p $callback;

            {
                this.$callback = p0;
                super(false, 1, null);
            }

            public void onComplete(AccessTokenInfo accessTokenInfo0, Throwable throwable0) {
                this.$callback.invoke(accessTokenInfo0, throwable0);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((AccessTokenInfo)object0), throwable0);
            }
        });
    }

    public final void appsShippingAddresses(Context context0, String s, p p0, Long long0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(s, "path");
        A.checkNotNullParameter(p0, "callback");
        AuthApiClient.refreshToken$default(AuthApiClient.Companion.getInstance(), null, new p(s, long0, context0) {
            final Long $addressId;
            final p $callback;
            final Context $context;
            final String $path;

            {
                this.$callback = p0;
                this.$path = s;
                this.$addressId = long0;
                this.$context = context0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((OAuthToken)object0), ((Throwable)object1));
                return L.INSTANCE;
            }

            public final void invoke(OAuthToken oAuthToken0, Throwable throwable0) {
                if(throwable0 != null) {
                    this.$callback.invoke(null, throwable0);
                    return;
                }
                AuthApiClient.Companion.getInstance().agt(new p(this.$path, this.$addressId, this.$context) {
                    final Long $addressId;
                    final p $callback;
                    final Context $context;
                    final String $path;

                    {
                        this.$callback = p0;
                        this.$path = s;
                        this.$addressId = long0;
                        this.$context = context0;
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
                        UriUtility uriUtility0 = new UriUtility(null, 1, null);
                        Uri uri0 = UriUtility.shippingAddressUrl$default(uriUtility0, this.$path, this.$addressId, null, null, null, 28, null);
                        A.checkNotNull(s);
                        String s1 = uri0.toString();
                        A.checkNotNullExpressionValue(s1, "continueUrl.toString()");
                        Uri uri1 = UriUtility.kpidtUrl$default(uriUtility0, s, s1, null, 4, null);
                        SingleResultReceiver singleResultReceiver0 = SingleResultReceiver.Companion.create(this.$callback, "Apps", com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.1.INSTANCE, com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.2.INSTANCE, com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.3.INSTANCE);
                        Intent intent0 = new Intent(this.$context, AppsHandlerActivity.class);
                        Bundle bundle0 = new Bundle();
                        bundle0.putParcelable("key.result.receiver", singleResultReceiver0);
                        bundle0.putParcelable("key.full_authorize_uri", uri1);
                        Intent intent1 = intent0.putExtra("key.bundle", bundle0).addFlags(0x10000000);
                        A.checkNotNullExpressionValue(intent1, "Intent(context, T::class…t.FLAG_ACTIVITY_NEW_TASK)");
                        this.$context.startActivity(intent1);

                        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "uri", "Landroid/net/Uri;", "invoke", "(Landroid/net/Uri;)Ljava/lang/Long;"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
                        final class com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.1 extends Lambda implements U7.l {
                            public static final com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.1 INSTANCE;

                            static {
                                com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.1.INSTANCE = new com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.1();
                            }

                            public com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.1() {
                                super(1);
                            }

                            public final Long invoke(Uri uri0) {
                                A.checkNotNullParameter(uri0, "uri");
                                String s = uri0.getQueryParameter("address_id");
                                return s == null ? null : Long.parseLong(s);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((Uri)object0));
                            }
                        }


                        @Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "uri", "Landroid/net/Uri;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
                        final class com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.2 extends Lambda implements U7.l {
                            public static final com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.2 INSTANCE;

                            static {
                                com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.2.INSTANCE = new com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.2();
                            }

                            public com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.2() {
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((Uri)object0));
                            }

                            public final Throwable invoke(Uri uri0) {
                                A.checkNotNullParameter(uri0, "uri");
                                String s = uri0.getQueryParameter("error_code");
                                String s1 = uri0.getQueryParameter("error_msg");
                                return AppsError.Companion.create(302, s, s1);
                            }
                        }


                        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u00012\u0006\u0010\u0002\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "uri", "Landroid/net/Uri;", "invoke", "(Landroid/net/Uri;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 6, 0}, xi = 0x30)
                        final class com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.3 extends Lambda implements U7.l {
                            public static final com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.3 INSTANCE;

                            static {
                                com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.3.INSTANCE = new com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.3();
                            }

                            public com.kakao.sdk.user.UserApiClient.appsShippingAddresses.1.1.resultReceiver.3() {
                                super(1);
                            }

                            public final Boolean invoke(Uri uri0) {
                                A.checkNotNullParameter(uri0, "uri");
                                return Boolean.valueOf(A.areEqual(uri0.getQueryParameter("status"), "error"));
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                return this.invoke(((Uri)object0));
                            }
                        }

                    }
                });
            }
        }, 1, null);
    }

    public static void appsShippingAddresses$default(UserApiClient userApiClient0, Context context0, String s, p p0, Long long0, int v, Object object0) {
        if((v & 8) != 0) {
            long0 = null;
        }
        userApiClient0.appsShippingAddresses(context0, s, p0, long0);
    }

    public final void checkAccessToken$user_release(p p0) {
        A.checkNotNullParameter(p0, "callback");
        this.userApiNoLog.checkAccessToken().enqueue(new ApiCallback() {
            final p $callback;

            {
                this.$callback = p0;
                super(false);
            }

            public void onComplete(AccessTokenInfo accessTokenInfo0, Throwable throwable0) {
                this.$callback.invoke(accessTokenInfo0, throwable0);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((AccessTokenInfo)object0), throwable0);
            }
        });
    }

    public static final UserApiClient getInstance() {
        return UserApiClient.Companion.getInstance();
    }

    public final boolean isKakaoTalkLoginAvailable(Context context0) {
        A.checkNotNullParameter(context0, "context");
        return AuthCodeClient.Companion.getInstance().isKakaoTalkLoginAvailable(context0);
    }

    public final void loginWithKakaoAccount(Context context0, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.loginWithKakaoAccount$default(this, context0, null, null, null, null, null, p0, 62, null);
    }

    public final void loginWithKakaoAccount(Context context0, List list0, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.loginWithKakaoAccount$default(this, context0, list0, null, null, null, null, p0, 60, null);
    }

    public final void loginWithKakaoAccount(Context context0, List list0, String s, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.loginWithKakaoAccount$default(this, context0, list0, s, null, null, null, p0, 56, null);
    }

    public final void loginWithKakaoAccount(Context context0, List list0, String s, String s1, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.loginWithKakaoAccount$default(this, context0, list0, s, s1, null, null, p0, 0x30, null);
    }

    public final void loginWithKakaoAccount(Context context0, List list0, String s, String s1, List list1, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.loginWithKakaoAccount$default(this, context0, list0, s, s1, list1, null, p0, 0x20, null);
    }

    public final void loginWithKakaoAccount(Context context0, List list0, String s, String s1, List list1, List list2, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        String s2 = AuthCodeClient.Companion.codeVerifier();
        AuthCodeClient.authorizeWithKakaoAccount$default(AuthCodeClient.Companion.getInstance(), context0, list0, null, s1, null, list1, list2, s, s2, null, null, null, new p(s2) {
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
                com.kakao.sdk.user.UserApiClient.loginWithKakaoAccount.1.1 userApiClient$loginWithKakaoAccount$1$10 = new p() {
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
                authApiClient0.issueAccessToken(s, this.$codeVerifier, userApiClient$loginWithKakaoAccount$1$10);
            }
        }, 3604, null);
    }

    public static void loginWithKakaoAccount$default(UserApiClient userApiClient0, Context context0, List list0, String s, String s1, List list1, List list2, p p0, int v, Object object0) {
        userApiClient0.loginWithKakaoAccount(context0, ((v & 2) == 0 ? list0 : null), ((v & 4) == 0 ? s : null), ((v & 8) == 0 ? s1 : null), ((v & 16) == 0 ? list1 : null), ((v & 0x20) == 0 ? list2 : null), p0);
    }

    public final void loginWithKakaoTalk(Context context0, int v, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.loginWithKakaoTalk$default(this, context0, v, null, null, null, p0, 28, null);
    }

    public final void loginWithKakaoTalk(Context context0, int v, String s, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.loginWithKakaoTalk$default(this, context0, v, s, null, null, p0, 24, null);
    }

    public final void loginWithKakaoTalk(Context context0, int v, String s, List list0, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.loginWithKakaoTalk$default(this, context0, v, s, list0, null, p0, 16, null);
    }

    public final void loginWithKakaoTalk(Context context0, int v, String s, List list0, List list1, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        String s1 = AuthCodeClient.Companion.codeVerifier();
        AuthCodeClient.authorizeWithKakaoTalk$default(AuthCodeClient.Companion.getInstance(), context0, null, v, s, list0, list1, s1, null, new p(s1) {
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
                com.kakao.sdk.user.UserApiClient.loginWithKakaoTalk.1.1 userApiClient$loginWithKakaoTalk$1$10 = new p() {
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
                authApiClient0.issueAccessToken(s, this.$codeVerifier, userApiClient$loginWithKakaoTalk$1$10);
            }
        }, 0x80, null);
    }

    public final void loginWithKakaoTalk(Context context0, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.loginWithKakaoTalk$default(this, context0, 0, null, null, null, p0, 30, null);
    }

    public static void loginWithKakaoTalk$default(UserApiClient userApiClient0, Context context0, int v, String s, List list0, List list1, p p0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 10012;
        }
        userApiClient0.loginWithKakaoTalk(context0, v, ((v1 & 4) == 0 ? s : null), ((v1 & 8) == 0 ? list0 : null), ((v1 & 16) == 0 ? list1 : null), p0);
    }

    public final void loginWithNewScopes(Context context0, List list0, String s, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(list0, "scopes");
        A.checkNotNullParameter(p0, "callback");
        AuthApiClient.Companion.getInstance().agt(new p(context0, list0, s) {
            final p $callback;
            final Context $context;
            final String $nonce;
            final List $scopes;

            {
                this.$callback = p0;
                this.$context = context0;
                this.$scopes = list0;
                this.$nonce = s;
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
                String s1 = AuthCodeClient.Companion.codeVerifier();
                AuthCodeClient authCodeClient0 = AuthCodeClient.Companion.getInstance();
                com.kakao.sdk.user.UserApiClient.loginWithNewScopes.1.1 userApiClient$loginWithNewScopes$1$10 = new p(s1) {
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
                        com.kakao.sdk.user.UserApiClient.loginWithNewScopes.1.1.1 userApiClient$loginWithNewScopes$1$1$10 = new p() {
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
                        authApiClient0.issueAccessToken(s, this.$codeVerifier, userApiClient$loginWithNewScopes$1$1$10);
                    }
                };
                AuthCodeClient.authorizeWithKakaoAccount$default(authCodeClient0, this.$context, null, this.$scopes, this.$nonce, s, null, null, null, s1, null, null, null, userApiClient$loginWithNewScopes$1$10, 3810, null);
            }
        });
    }

    public static void loginWithNewScopes$default(UserApiClient userApiClient0, Context context0, List list0, String s, p p0, int v, Object object0) {
        if((v & 4) != 0) {
            s = null;
        }
        userApiClient0.loginWithNewScopes(context0, list0, s, p0);
    }

    public final void logout(U7.l l0) {
        A.checkNotNullParameter(l0, "callback");
        this.userApi.logout().enqueue(new ApiCallback(l0) {
            final U7.l $callback;

            {
                UserApiClient.this = userApiClient0;
                this.$callback = l0;
                super(false, 1, null);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((L)object0), throwable0);
            }

            public void onComplete(L l0, Throwable throwable0) {
                UserApiClient.this.tokenManagerProvider.getManager().clear();
                this.$callback.invoke(throwable0);
            }
        });
    }

    public final void me(p p0) {
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.me$default(this, null, false, p0, 3, null);
    }

    public final void me(List list0, p p0) {
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.me$default(this, list0, false, p0, 2, null);
    }

    public final void me(List list0, boolean z, p p0) {
        A.checkNotNullParameter(p0, "callback");
        String s = list0 == null ? null : KakaoJson.INSTANCE.toJson(list0);
        this.userApi.me(z, s).enqueue(new ApiCallback() {
            final p $callback;

            {
                this.$callback = p0;
                super(false, 1, null);
            }

            public void onComplete(User user0, Throwable throwable0) {
                this.$callback.invoke(user0, throwable0);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((User)object0), throwable0);
            }
        });
    }

    public static void me$default(UserApiClient userApiClient0, List list0, boolean z, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = null;
        }
        if((v & 2) != 0) {
            z = true;
        }
        userApiClient0.me(list0, z, p0);
    }

    public final void revokeScopes(List list0, p p0) {
        A.checkNotNullParameter(list0, "scopes");
        A.checkNotNullParameter(p0, "callback");
        String s = KakaoJson.INSTANCE.toJson(list0);
        this.userApi.revokeScopes(s).enqueue(new ApiCallback() {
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

    public final void revokeServiceTerms(List list0, p p0) {
        A.checkNotNullParameter(list0, "tags");
        A.checkNotNullParameter(p0, "callback");
        String s = s0.joinToString$default(list0, ",", null, null, 0, null, null, 62, null);
        this.userApi.revokeServiceTerms(s).enqueue(new ApiCallback() {
            final p $callback;

            {
                this.$callback = p0;
                super(false, 1, null);
            }

            public void onComplete(UserRevokedServiceTerms userRevokedServiceTerms0, Throwable throwable0) {
                this.$callback.invoke(userRevokedServiceTerms0, throwable0);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((UserRevokedServiceTerms)object0), throwable0);
            }
        });
    }

    public final void scopes(List list0, p p0) {
        A.checkNotNullParameter(p0, "callback");
        String s = list0 == null ? null : KakaoJson.INSTANCE.toJson(list0);
        this.userApi.scopes(s).enqueue(new ApiCallback() {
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

    public static void scopes$default(UserApiClient userApiClient0, List list0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = null;
        }
        userApiClient0.scopes(list0, p0);
    }

    public final void selectShippingAddresses(Context context0, p p0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.appsShippingAddresses$default(this, context0, "/user/address", p0, null, 8, null);
    }

    public final void serviceTerms(List list0, String s, p p0) {
        A.checkNotNullParameter(p0, "callback");
        String s1 = list0 == null ? null : s0.joinToString$default(list0, ",", null, null, 0, null, null, 62, null);
        this.userApi.serviceTerms(s1, s).enqueue(new ApiCallback() {
            final p $callback;

            {
                this.$callback = p0;
                super(false, 1, null);
            }

            public void onComplete(UserServiceTerms userServiceTerms0, Throwable throwable0) {
                this.$callback.invoke(userServiceTerms0, throwable0);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((UserServiceTerms)object0), throwable0);
            }
        });
    }

    public static void serviceTerms$default(UserApiClient userApiClient0, List list0, String s, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            list0 = null;
        }
        if((v & 2) != 0) {
            s = null;
        }
        userApiClient0.serviceTerms(list0, s, p0);
    }

    public final void shippingAddresses(long v, p p0) {
        A.checkNotNullParameter(p0, "callback");
        DefaultImpls.shippingAddresses$default(this.userApi, v, null, null, 6, null).enqueue(new ApiCallback() {
            final p $callback;

            {
                this.$callback = p0;
                super(false, 1, null);
            }

            public void onComplete(UserShippingAddresses userShippingAddresses0, Throwable throwable0) {
                this.$callback.invoke(userShippingAddresses0, throwable0);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((UserShippingAddresses)object0), throwable0);
            }
        });
    }

    public final void shippingAddresses(p p0) {
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.shippingAddresses$default(this, null, null, p0, 3, null);
    }

    public final void shippingAddresses(Date date0, p p0) {
        A.checkNotNullParameter(p0, "callback");
        UserApiClient.shippingAddresses$default(this, date0, null, p0, 2, null);
    }

    public final void shippingAddresses(Date date0, Integer integer0, p p0) {
        A.checkNotNullParameter(p0, "callback");
        DefaultImpls.shippingAddresses$default(this.userApi, null, date0, integer0, 1, null).enqueue(new ApiCallback() {
            final p $callback;

            {
                this.$callback = p0;
                super(false, 1, null);
            }

            public void onComplete(UserShippingAddresses userShippingAddresses0, Throwable throwable0) {
                this.$callback.invoke(userShippingAddresses0, throwable0);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((UserShippingAddresses)object0), throwable0);
            }
        });
    }

    public static void shippingAddresses$default(UserApiClient userApiClient0, Date date0, Integer integer0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            date0 = null;
        }
        if((v & 2) != 0) {
            integer0 = null;
        }
        userApiClient0.shippingAddresses(date0, integer0, p0);
    }

    public final void signup(Map map0, U7.l l0) {
        A.checkNotNullParameter(l0, "callback");
        this.userApi.signup(map0).enqueue(new ApiCallback() {
            final U7.l $callback;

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

    public static void signup$default(UserApiClient userApiClient0, Map map0, U7.l l0, int v, Object object0) {
        if((v & 1) != 0) {
            map0 = null;
        }
        userApiClient0.signup(map0, l0);
    }

    public final void unlink(U7.l l0) {
        A.checkNotNullParameter(l0, "callback");
        this.userApi.unlink().enqueue(new ApiCallback(l0) {
            final U7.l $callback;

            {
                UserApiClient.this = userApiClient0;
                this.$callback = l0;
                super(false, 1, null);
            }

            @Override  // com.kakao.sdk.network.ApiCallback
            public void onComplete(Object object0, Throwable throwable0) {
                this.onComplete(((L)object0), throwable0);
            }

            public void onComplete(L l0, Throwable throwable0) {
                if(throwable0 == null) {
                    UserApiClient.this.tokenManagerProvider.getManager().clear();
                }
                this.$callback.invoke(throwable0);
            }
        });
    }

    public final void updateProfile(Map map0, U7.l l0) {
        A.checkNotNullParameter(map0, "properties");
        A.checkNotNullParameter(l0, "callback");
        this.userApi.updateProfile(map0).enqueue(new ApiCallback() {
            final U7.l $callback;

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
}

