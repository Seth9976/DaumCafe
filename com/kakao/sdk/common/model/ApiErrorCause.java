package com.kakao.sdk.common.model;

import com.kakao.sdk.common.json.UnknownValue;
import kotlin.Metadata;
import r6.c;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b#\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000F\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\rj\u0002\b\u000Ej\u0002\b\u000Fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001Aj\u0002\b\u001Bj\u0002\b\u001Cj\u0002\b\u001Dj\u0002\b\u001Ej\u0002\b\u001Fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%¨\u0006&"}, d2 = {"Lcom/kakao/sdk/common/model/ApiErrorCause;", "", "errorCode", "", "(Ljava/lang/String;II)V", "getErrorCode", "()I", "InternalError", "IllegalParams", "UnsupportedApi", "BlockedAction", "PermissionDenied", "DeprecatedApi", "ApiLimitExceeded", "NotRegisteredUser", "AlreadyRegisteredUser", "AccountDoesNotExist", "PropertyKeyDoesNotExist", "AppDoesNotExist", "InvalidToken", "InsufficientScope", "RequiredAgeVerification", "UnderAgeLimit", "SigningIsNotCompleted", "InvalidTransaction", "TransactionHasExpired", "NotTalkUser", "NotFriend", "UserDeviceUnsupported", "TalkMessageDisabled", "TalkSendMessageMonthlyLimitExceed", "TalkSendMessageDailyLimitExceed", "ImageUploadSizeExceeded", "ServerTimeOut", "ImageMaxUploadCountExceed", "DeveloperDoesNotExist", "UnderMaintenance", "Unknown", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ApiErrorCause extends Enum {
    private static final ApiErrorCause[] $VALUES;
    @c("-103")
    public static final enum ApiErrorCause AccountDoesNotExist;
    @c("-102")
    public static final enum ApiErrorCause AlreadyRegisteredUser;
    @c("-10")
    public static final enum ApiErrorCause ApiLimitExceeded;
    @c("-301")
    public static final enum ApiErrorCause AppDoesNotExist;
    @c("-4")
    public static final enum ApiErrorCause BlockedAction;
    @c("-9")
    public static final enum ApiErrorCause DeprecatedApi;
    @c("-903")
    public static final enum ApiErrorCause DeveloperDoesNotExist;
    @c("-2")
    public static final enum ApiErrorCause IllegalParams;
    @c("-606")
    public static final enum ApiErrorCause ImageMaxUploadCountExceed;
    @c("-602")
    public static final enum ApiErrorCause ImageUploadSizeExceeded;
    @c("-402")
    public static final enum ApiErrorCause InsufficientScope;
    @c("-1")
    public static final enum ApiErrorCause InternalError;
    @c("-401")
    public static final enum ApiErrorCause InvalidToken;
    @c("-422")
    public static final enum ApiErrorCause InvalidTransaction;
    @c("-502")
    public static final enum ApiErrorCause NotFriend;
    @c("-101")
    public static final enum ApiErrorCause NotRegisteredUser;
    @c("-501")
    public static final enum ApiErrorCause NotTalkUser;
    @c("-5")
    public static final enum ApiErrorCause PermissionDenied;
    @c("-201")
    public static final enum ApiErrorCause PropertyKeyDoesNotExist;
    @c("-405")
    public static final enum ApiErrorCause RequiredAgeVerification;
    @c("-603")
    public static final enum ApiErrorCause ServerTimeOut;
    @c("-421")
    public static final enum ApiErrorCause SigningIsNotCompleted;
    @c("-530")
    public static final enum ApiErrorCause TalkMessageDisabled;
    @c("-532")
    public static final enum ApiErrorCause TalkSendMessageDailyLimitExceed;
    @c("-531")
    public static final enum ApiErrorCause TalkSendMessageMonthlyLimitExceed;
    @c("-423")
    public static final enum ApiErrorCause TransactionHasExpired;
    @c("-406")
    public static final enum ApiErrorCause UnderAgeLimit;
    @c("-9798")
    public static final enum ApiErrorCause UnderMaintenance;
    @UnknownValue
    public static final enum ApiErrorCause Unknown;
    @c("-3")
    public static final enum ApiErrorCause UnsupportedApi;
    @c("-504")
    public static final enum ApiErrorCause UserDeviceUnsupported;
    private final int errorCode;

    private static final ApiErrorCause[] $values() [...] // Inlined contents

    static {
        ApiErrorCause.InternalError = new ApiErrorCause("InternalError", 0, -1);
        ApiErrorCause.IllegalParams = new ApiErrorCause("IllegalParams", 1, -2);
        ApiErrorCause.UnsupportedApi = new ApiErrorCause("UnsupportedApi", 2, -3);
        ApiErrorCause.BlockedAction = new ApiErrorCause("BlockedAction", 3, -4);
        ApiErrorCause.PermissionDenied = new ApiErrorCause("PermissionDenied", 4, -5);
        ApiErrorCause.DeprecatedApi = new ApiErrorCause("DeprecatedApi", 5, -9);
        ApiErrorCause.ApiLimitExceeded = new ApiErrorCause("ApiLimitExceeded", 6, -10);
        ApiErrorCause.NotRegisteredUser = new ApiErrorCause("NotRegisteredUser", 7, -101);
        ApiErrorCause.AlreadyRegisteredUser = new ApiErrorCause("AlreadyRegisteredUser", 8, -102);
        ApiErrorCause.AccountDoesNotExist = new ApiErrorCause("AccountDoesNotExist", 9, -103);
        ApiErrorCause.PropertyKeyDoesNotExist = new ApiErrorCause("PropertyKeyDoesNotExist", 10, -201);
        ApiErrorCause.AppDoesNotExist = new ApiErrorCause("AppDoesNotExist", 11, -301);
        ApiErrorCause.InvalidToken = new ApiErrorCause("InvalidToken", 12, -401);
        ApiErrorCause.InsufficientScope = new ApiErrorCause("InsufficientScope", 13, -402);
        ApiErrorCause.RequiredAgeVerification = new ApiErrorCause("RequiredAgeVerification", 14, -405);
        ApiErrorCause.UnderAgeLimit = new ApiErrorCause("UnderAgeLimit", 15, -406);
        ApiErrorCause.SigningIsNotCompleted = new ApiErrorCause("SigningIsNotCompleted", 16, -421);
        ApiErrorCause.InvalidTransaction = new ApiErrorCause("InvalidTransaction", 17, -422);
        ApiErrorCause.TransactionHasExpired = new ApiErrorCause("TransactionHasExpired", 18, -423);
        ApiErrorCause.NotTalkUser = new ApiErrorCause("NotTalkUser", 19, -501);
        ApiErrorCause.NotFriend = new ApiErrorCause("NotFriend", 20, -502);
        ApiErrorCause.UserDeviceUnsupported = new ApiErrorCause("UserDeviceUnsupported", 21, -504);
        ApiErrorCause.TalkMessageDisabled = new ApiErrorCause("TalkMessageDisabled", 22, -530);
        ApiErrorCause.TalkSendMessageMonthlyLimitExceed = new ApiErrorCause("TalkSendMessageMonthlyLimitExceed", 23, -531);
        ApiErrorCause.TalkSendMessageDailyLimitExceed = new ApiErrorCause("TalkSendMessageDailyLimitExceed", 24, -532);
        ApiErrorCause.ImageUploadSizeExceeded = new ApiErrorCause("ImageUploadSizeExceeded", 25, -602);
        ApiErrorCause.ServerTimeOut = new ApiErrorCause("ServerTimeOut", 26, -603);
        ApiErrorCause.ImageMaxUploadCountExceed = new ApiErrorCause("ImageMaxUploadCountExceed", 27, -606);
        ApiErrorCause.DeveloperDoesNotExist = new ApiErrorCause("DeveloperDoesNotExist", 28, -903);
        ApiErrorCause.UnderMaintenance = new ApiErrorCause("UnderMaintenance", 29, -9798);
        ApiErrorCause.Unknown = new ApiErrorCause("Unknown", 30, 0x7FFFFFFF);
        ApiErrorCause.$VALUES = new ApiErrorCause[]{ApiErrorCause.InternalError, ApiErrorCause.IllegalParams, ApiErrorCause.UnsupportedApi, ApiErrorCause.BlockedAction, ApiErrorCause.PermissionDenied, ApiErrorCause.DeprecatedApi, ApiErrorCause.ApiLimitExceeded, ApiErrorCause.NotRegisteredUser, ApiErrorCause.AlreadyRegisteredUser, ApiErrorCause.AccountDoesNotExist, ApiErrorCause.PropertyKeyDoesNotExist, ApiErrorCause.AppDoesNotExist, ApiErrorCause.InvalidToken, ApiErrorCause.InsufficientScope, ApiErrorCause.RequiredAgeVerification, ApiErrorCause.UnderAgeLimit, ApiErrorCause.SigningIsNotCompleted, ApiErrorCause.InvalidTransaction, ApiErrorCause.TransactionHasExpired, ApiErrorCause.NotTalkUser, ApiErrorCause.NotFriend, ApiErrorCause.UserDeviceUnsupported, ApiErrorCause.TalkMessageDisabled, ApiErrorCause.TalkSendMessageMonthlyLimitExceed, ApiErrorCause.TalkSendMessageDailyLimitExceed, ApiErrorCause.ImageUploadSizeExceeded, ApiErrorCause.ServerTimeOut, ApiErrorCause.ImageMaxUploadCountExceed, ApiErrorCause.DeveloperDoesNotExist, ApiErrorCause.UnderMaintenance, ApiErrorCause.Unknown};
    }

    private ApiErrorCause(String s, int v, int v1) {
        super(s, v);
        this.errorCode = v1;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public static ApiErrorCause valueOf(String s) {
        return (ApiErrorCause)Enum.valueOf(ApiErrorCause.class, s);
    }

    public static ApiErrorCause[] values() {
        return (ApiErrorCause[])ApiErrorCause.$VALUES.clone();
    }
}

