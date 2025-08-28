package com.kakao.common.view;

import android.os.Build.VERSION;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001A\u00020\bH\u0007R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/kakao/common/view/SoftInputInfo;", "", "()V", "typeIme", "", "getTypeIme", "()I", "useInsetListenerMethod", "", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SoftInputInfo {
    public static final SoftInputInfo INSTANCE;
    private static final int typeIme;

    static {
        SoftInputInfo.INSTANCE = new SoftInputInfo();
        SoftInputInfo.typeIme = 8;
    }

    private SoftInputInfo() {
        super();
    }

    public final int getTypeIme() {
        return SoftInputInfo.typeIme;
    }

    public final boolean useInsetListenerMethod() {
        return Build.VERSION.SDK_INT >= 30;
    }
}

