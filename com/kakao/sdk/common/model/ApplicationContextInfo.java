package com.kakao.sdk.common.model;

import A6.a;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build.VERSION;
import com.google.gson.k;
import com.kakao.sdk.common.KakaoSdk.Type;
import com.kakao.sdk.common.util.Utility;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u001C\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0006\u0010\u0007\u001A\u00020\u0005\u0012\u0006\u0010\t\u001A\u00020\b\u0012\u0006\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000E\u001A\u00020\u00058\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u000E\u0010\u000FR\u0014\u0010\u0010\u001A\u00020\u00058\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0010\u0010\u000FR\u0014\u0010\u0011\u001A\u00020\u00058\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0011\u0010\u000FR\u0014\u0010\u0012\u001A\u00020\u00058\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0012\u0010\u000FR\u0014\u0010\u0014\u001A\u00020\u00138\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001A\u00020\u00168\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001A\u00020\u00058\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0019\u0010\u000FR\u0014\u0010\u001B\u001A\u00020\u001A8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u001B\u0010\u001CR\u0014\u0010\u001D\u001A\u00020\u00038\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u001D\u0010\u001ER\u0014\u0010\u0006\u001A\u00020\u00058VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b\u001F\u0010 R\u0014\u0010\u0007\u001A\u00020\u00058VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b!\u0010 R\u0014\u0010#\u001A\u00020\u00058VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b\"\u0010 R\u0014\u0010%\u001A\u00020\u00058VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b$\u0010 R\u0014\u0010\'\u001A\u00020\u00058VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b&\u0010 R\u0014\u0010*\u001A\u00020\u00138VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b(\u0010)R\u0014\u0010,\u001A\u00020\u00058VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b+\u0010 R\u0014\u0010/\u001A\u00020\u001A8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b-\u0010.R\u0011\u00102\u001A\u00020\u00168F\u00A2\u0006\u0006\u001A\u0004\b0\u00101R\u0011\u00105\u001A\u00020\u00038F\u00A2\u0006\u0006\u001A\u0004\b3\u00104\u00A8\u00066"}, d2 = {"Lcom/kakao/sdk/common/model/ApplicationContextInfo;", "Lcom/kakao/sdk/common/model/ApplicationInfo;", "Lcom/kakao/sdk/common/model/ContextInfo;", "Landroid/content/Context;", "context", "", "appKey", "customScheme", "Lcom/kakao/sdk/common/KakaoSdk$Type;", "sdkType", "Lcom/kakao/sdk/common/model/SdkIdentifier;", "sdkIdentifier", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/sdk/common/KakaoSdk$Type;Lcom/kakao/sdk/common/model/SdkIdentifier;)V", "mClientId", "Ljava/lang/String;", "mCustomScheme", "mKaHeader", "mKeyHash", "Lcom/google/gson/k;", "mExtras", "Lcom/google/gson/k;", "Landroid/content/SharedPreferences;", "mSharedPreferences", "Landroid/content/SharedPreferences;", "mAppVer", "", "mSalt", "[B", "mApplicationContext", "Landroid/content/Context;", "getAppKey", "()Ljava/lang/String;", "getCustomScheme", "getRedirectUri", "redirectUri", "getKaHeader", "kaHeader", "getSigningKeyHash", "signingKeyHash", "getExtras", "()Lcom/google/gson/k;", "extras", "getAppVer", "appVer", "getSalt", "()[B", "salt", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "sharedPreferences", "getApplicationContext", "()Landroid/content/Context;", "applicationContext", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ApplicationContextInfo implements ApplicationInfo, ContextInfo {
    private final String mAppVer;
    private final Context mApplicationContext;
    private final String mClientId;
    private final String mCustomScheme;
    private final k mExtras;
    private final String mKaHeader;
    private final String mKeyHash;
    private final byte[] mSalt;
    private final SharedPreferences mSharedPreferences;

    public ApplicationContextInfo(Context context0, String s, String s1, Type kakaoSdk$Type0, SdkIdentifier sdkIdentifier0) {
        A.checkNotNullParameter(context0, "context");
        String s2;
        A.checkNotNullParameter(s, "appKey");
        A.checkNotNullParameter(s1, "customScheme");
        A.checkNotNullParameter(kakaoSdk$Type0, "sdkType");
        A.checkNotNullParameter(sdkIdentifier0, "sdkIdentifier");
        super();
        this.mClientId = s;
        this.mCustomScheme = s1;
        Utility utility0 = Utility.INSTANCE;
        this.mKaHeader = utility0.getKAHeader(context0, kakaoSdk$Type0, sdkIdentifier0);
        this.mKeyHash = utility0.getKeyHash(context0);
        this.mExtras = utility0.getExtras(context0, kakaoSdk$Type0);
        SharedPreferences sharedPreferences0 = context0.getSharedPreferences(s, 0);
        A.checkNotNullExpressionValue(sharedPreferences0, "context.getSharedPrefere…ey, Context.MODE_PRIVATE)");
        this.mSharedPreferences = sharedPreferences0;
        if(Build.VERSION.SDK_INT >= 33) {
            s2 = context0.getPackageManager().getPackageInfo(context0.getPackageName(), a.e()).versionName;
            A.checkNotNullExpressionValue(s2, "{\n        context.packag…      ).versionName\n    }");
        }
        else {
            s2 = context0.getPackageManager().getPackageInfo(context0.getPackageName(), 0).versionName;
            A.checkNotNullExpressionValue(s2, "{\n        @Suppress(\"DEP…ame, 0).versionName\n    }");
        }
        this.mAppVer = s2;
        this.mSalt = utility0.androidId(context0);
        Context context1 = context0.getApplicationContext();
        A.checkNotNullExpressionValue(context1, "context.applicationContext");
        this.mApplicationContext = context1;
    }

    @Override  // com.kakao.sdk.common.model.ApplicationInfo
    public String getAppKey() {
        return this.mClientId;
    }

    @Override  // com.kakao.sdk.common.model.ContextInfo
    public String getAppVer() {
        return this.mAppVer;
    }

    public final Context getApplicationContext() {
        return this.mApplicationContext;
    }

    @Override  // com.kakao.sdk.common.model.ApplicationInfo
    public String getCustomScheme() {
        return this.mCustomScheme;
    }

    @Override  // com.kakao.sdk.common.model.ContextInfo
    public k getExtras() {
        return this.mExtras;
    }

    @Override  // com.kakao.sdk.common.model.ContextInfo
    public String getKaHeader() {
        return this.mKaHeader;
    }

    @Override  // com.kakao.sdk.common.model.ApplicationInfo
    public String getRedirectUri() {
        return this.mCustomScheme + "://oauth";
    }

    @Override  // com.kakao.sdk.common.model.ContextInfo
    public byte[] getSalt() {
        return this.mSalt;
    }

    public final SharedPreferences getSharedPreferences() {
        return this.mSharedPreferences;
    }

    @Override  // com.kakao.sdk.common.model.ContextInfo
    public String getSigningKeyHash() {
        return this.mKeyHash;
    }
}

