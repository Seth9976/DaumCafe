package net.daum.mf.login.model;

import com.kakao.sdk.partner.model.KakaoPhase;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001A\n\u0010\u0000\u001A\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toKakapPhase", "Lcom/kakao/sdk/partner/model/KakaoPhase;", "Lnet/daum/mf/login/model/DaumLoginPhase;", "daum-login-sdk-core_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginPhaseExtKt {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[DaumLoginPhase.values().length];
            try {
                arr_v[DaumLoginPhase.DEV.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[DaumLoginPhase.OMEGA.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[DaumLoginPhase.SANDBOX.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[DaumLoginPhase.CBT.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[DaumLoginPhase.PRODUCTION.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    public static final KakaoPhase toKakapPhase(DaumLoginPhase daumLoginPhase0) {
        A.checkNotNullParameter(daumLoginPhase0, "<this>");
        switch(WhenMappings.$EnumSwitchMapping$0[daumLoginPhase0.ordinal()]) {
            case 1: {
                return KakaoPhase.DEV;
            }
            case 2: {
                return KakaoPhase.OMEGA;
            }
            case 3: {
                return KakaoPhase.SANDBOX;
            }
            case 4: {
                return KakaoPhase.CBT;
            }
            case 5: {
                return KakaoPhase.PRODUCTION;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

