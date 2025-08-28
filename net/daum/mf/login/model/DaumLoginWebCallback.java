package net.daum.mf.login.model;

import java.util.Map;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u0011J1\u0010\u0007\u001A\u00020\u00062\b\u0010\u0003\u001A\u0004\u0018\u00010\u00022\u0016\b\u0002\u0010\u0005\u001A\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001F\u0010\u000F\u001A\u00020\u00062\u0006\u0010\f\u001A\u00020\u000B2\u0006\u0010\u000E\u001A\u00020\rH\u0016¢\u0006\u0004\b\u000F\u0010\u0010¨\u0006\u0012"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginWebCallback;", "", "", "url", "", "headers", "Lkotlin/L;", "onLoginSuccess", "(Ljava/lang/String;Ljava/util/Map;)V", "onLoginUiCancel", "()V", "Lnet/daum/mf/login/model/DaumLoginWebCallback$GlueType;", "type", "", "success", "onGlueResult", "(Lnet/daum/mf/login/model/DaumLoginWebCallback$GlueType;Z)V", "GlueType", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface DaumLoginWebCallback {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void onGlueResult(DaumLoginWebCallback daumLoginWebCallback0, GlueType daumLoginWebCallback$GlueType0, boolean z) {
            A.checkNotNullParameter(daumLoginWebCallback$GlueType0, "type");
        }

        public static void onLoginSuccess$default(DaumLoginWebCallback daumLoginWebCallback0, String s, Map map0, int v, Object object0) {
            if(object0 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onLoginSuccess");
            }
            if((v & 2) != 0) {
                map0 = null;
            }
            daumLoginWebCallback0.onLoginSuccess(s, map0);
        }

        public static void onLoginUiCancel(DaumLoginWebCallback daumLoginWebCallback0) {
        }
    }

    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lnet/daum/mf/login/model/DaumLoginWebCallback$GlueType;", "", "(Ljava/lang/String;I)V", "MAIL_CREATION", "WITH_DRAW", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class GlueType extends Enum {
        private static final a $ENTRIES;
        private static final GlueType[] $VALUES;
        public static final enum GlueType MAIL_CREATION;
        public static final enum GlueType WITH_DRAW;

        private static final GlueType[] $values() [...] // Inlined contents

        static {
            GlueType.MAIL_CREATION = new GlueType("MAIL_CREATION", 0);
            GlueType.WITH_DRAW = new GlueType("WITH_DRAW", 1);
            GlueType[] arr_daumLoginWebCallback$GlueType = {GlueType.MAIL_CREATION, GlueType.WITH_DRAW};
            GlueType.$VALUES = arr_daumLoginWebCallback$GlueType;
            A.checkNotNullParameter(arr_daumLoginWebCallback$GlueType, "entries");
            GlueType.$ENTRIES = new EnumEntriesList(arr_daumLoginWebCallback$GlueType);
        }

        private GlueType(String s, int v) {
            super(s, v);
        }

        public static a getEntries() {
            return GlueType.$ENTRIES;
        }

        public static GlueType valueOf(String s) {
            return (GlueType)Enum.valueOf(GlueType.class, s);
        }

        public static GlueType[] values() {
            return (GlueType[])GlueType.$VALUES.clone();
        }
    }

    void onGlueResult(GlueType arg1, boolean arg2);

    void onLoginSuccess(String arg1, Map arg2);

    void onLoginUiCancel();
}

