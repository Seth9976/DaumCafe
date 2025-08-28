package com.google.firebase.crashlytics.internal.common;

import I5.g;
import android.os.Build;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
final class CommonUtils.Architecture extends Enum {
    private static final CommonUtils.Architecture[] $VALUES;
    public static final enum CommonUtils.Architecture ARM64;
    public static final enum CommonUtils.Architecture ARMV6;
    public static final enum CommonUtils.Architecture ARMV7;
    public static final enum CommonUtils.Architecture ARMV7S;
    public static final enum CommonUtils.Architecture ARM_UNKNOWN;
    public static final enum CommonUtils.Architecture PPC;
    public static final enum CommonUtils.Architecture PPC64;
    public static final enum CommonUtils.Architecture UNKNOWN;
    public static final enum CommonUtils.Architecture X86_32;
    public static final enum CommonUtils.Architecture X86_64;
    private static final Map matcher;

    static {
        CommonUtils.Architecture.X86_32 = new CommonUtils.Architecture("X86_32", 0);
        CommonUtils.Architecture.X86_64 = new CommonUtils.Architecture("X86_64", 1);
        CommonUtils.Architecture.ARM_UNKNOWN = new CommonUtils.Architecture("ARM_UNKNOWN", 2);
        CommonUtils.Architecture.PPC = new CommonUtils.Architecture("PPC", 3);
        CommonUtils.Architecture.PPC64 = new CommonUtils.Architecture("PPC64", 4);
        CommonUtils.Architecture.ARMV6 = new CommonUtils.Architecture("ARMV6", 5);
        CommonUtils.Architecture.ARMV7 = new CommonUtils.Architecture("ARMV7", 6);
        CommonUtils.Architecture.UNKNOWN = new CommonUtils.Architecture("UNKNOWN", 7);
        CommonUtils.Architecture.ARMV7S = new CommonUtils.Architecture("ARMV7S", 8);
        CommonUtils.Architecture.ARM64 = new CommonUtils.Architecture("ARM64", 9);
        CommonUtils.Architecture.$VALUES = new CommonUtils.Architecture[]{CommonUtils.Architecture.X86_32, CommonUtils.Architecture.X86_64, CommonUtils.Architecture.ARM_UNKNOWN, CommonUtils.Architecture.PPC, CommonUtils.Architecture.PPC64, CommonUtils.Architecture.ARMV6, CommonUtils.Architecture.ARMV7, CommonUtils.Architecture.UNKNOWN, CommonUtils.Architecture.ARMV7S, CommonUtils.Architecture.ARM64};
        HashMap hashMap0 = new HashMap(4);
        CommonUtils.Architecture.matcher = hashMap0;
        hashMap0.put("armeabi-v7a", CommonUtils.Architecture.ARMV7);
        hashMap0.put("armeabi", CommonUtils.Architecture.ARMV6);
        hashMap0.put("arm64-v8a", CommonUtils.Architecture.ARM64);
        hashMap0.put("x86", CommonUtils.Architecture.X86_32);
    }

    private CommonUtils.Architecture(String s, int v) {
        super(s, v);
    }

    public static CommonUtils.Architecture getValue() {
        String s = Build.CPU_ABI;
        if(TextUtils.isEmpty(s)) {
            g.getLogger().v("Architecture#getValue()::Build.CPU_ABI returned null or empty");
            return CommonUtils.Architecture.UNKNOWN;
        }
        CommonUtils.Architecture commonUtils$Architecture0 = (CommonUtils.Architecture)CommonUtils.Architecture.matcher.get(s.toLowerCase(Locale.US));
        return commonUtils$Architecture0 == null ? CommonUtils.Architecture.UNKNOWN : commonUtils$Architecture0;
    }

    public static CommonUtils.Architecture valueOf(String s) {
        return (CommonUtils.Architecture)Enum.valueOf(CommonUtils.Architecture.class, s);
    }

    public static CommonUtils.Architecture[] values() {
        return (CommonUtils.Architecture[])CommonUtils.Architecture.$VALUES.clone();
    }
}

