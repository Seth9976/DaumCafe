package com.kakao.sdk.partner.user;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\r\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0010\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0014\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/kakao/sdk/partner/user/Constants;", "", "()V", "ACCESS_TOKEN", "", "ADULTS_ONLY", "AGE_AUTH_PATH", "AGE_AUTH_SCHEME", "AGE_CRITERIA", "AGE_LIMIT", "API_TYPE", "AUTH_FROM", "AUTH_LEVEL", "CREATE_SHIPPING_ADDRESS_PATH", "GUARDIAN_TOKEN", "RETURN_URL", "SKIP_TERM", "STATUS", "TOKEN_TYPE", "UNDER_AGE", "UPDATE_SHIPPING_ADDRESS_PATH", "V2_AGE_AUTH_PATH", "V2_UPGRADE_SCOPES_PATH", "partner-user_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class Constants {
    public static final String ACCESS_TOKEN = "access_token";
    public static final String ADULTS_ONLY = "adults_only";
    public static final String AGE_AUTH_PATH = "ageauths/main.html";
    public static final String AGE_AUTH_SCHEME = "ageauth";
    public static final String AGE_CRITERIA = "age_criteria";
    public static final String AGE_LIMIT = "age_limit";
    public static final String API_TYPE = "api";
    public static final String AUTH_FROM = "auth_from";
    public static final String AUTH_LEVEL = "auth_level";
    public static final String CREATE_SHIPPING_ADDRESS_PATH = "/user/create/address";
    public static final String GUARDIAN_TOKEN = "guardian_token";
    public static final Constants INSTANCE = null;
    public static final String RETURN_URL = "return_url";
    public static final String SKIP_TERM = "skip_term";
    public static final String STATUS = "status";
    public static final String TOKEN_TYPE = "token_type";
    public static final String UNDER_AGE = "under_age";
    public static final String UPDATE_SHIPPING_ADDRESS_PATH = "/user/edit/address";
    public static final String V2_AGE_AUTH_PATH = "/v2/user/age_auth";
    public static final String V2_UPGRADE_SCOPES_PATH = "/v2/user/upgrade/scopes";

    static {
        Constants.INSTANCE = new Constants();
    }

    private Constants() {
        super();
    }
}

