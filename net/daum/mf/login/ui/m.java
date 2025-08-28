package net.daum.mf.login.ui;

import androidx.lifecycle.r0;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public abstract class m {
    public static DaumLoginBridgeUiMode asRestored(DaumLoginBridgeUiMode daumLoginBridgeUiMode0) {
        if(daumLoginBridgeUiMode0 instanceof ShowLoginInfo) {
            return ((ShowLoginInfo)daumLoginBridgeUiMode0).copy(true);
        }
        if(daumLoginBridgeUiMode0 instanceof TryLogin) {
            return ((TryLogin)daumLoginBridgeUiMode0).copy(true);
        }
        if(daumLoginBridgeUiMode0 instanceof IntegrateAccount) {
            return ((IntegrateAccount)daumLoginBridgeUiMode0).copy(true);
        }
        if(!(daumLoginBridgeUiMode0 instanceof CreateMail)) {
            throw new NoWhenBranchMatchedException();
        }
        return ((CreateMail)daumLoginBridgeUiMode0).copy(true);
    }

    public static void put(DaumLoginBridgeUiMode daumLoginBridgeUiMode0, r0 r00) {
        A.checkNotNullParameter(r00, "savedStateHandle");
        r00.set("bridge_ui_mode", daumLoginBridgeUiMode0);
    }
}

