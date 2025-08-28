package net.daum.android.cafe.image;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000B2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000BB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/image/TenthPhase;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "Beta", "Sandbox", "Production", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class TenthPhase extends Enum {
    private static final a $ENTRIES;
    private static final TenthPhase[] $VALUES;
    public static final enum TenthPhase Beta;
    public static final e Companion;
    public static final enum TenthPhase Production;
    public static final enum TenthPhase Sandbox;
    private final String key;

    private static final TenthPhase[] $values() [...] // Inlined contents

    static {
        TenthPhase.Beta = new TenthPhase("Beta", 0, "-beta");
        TenthPhase.Sandbox = new TenthPhase("Sandbox", 1, "-sandbox");
        TenthPhase.Production = new TenthPhase("Production", 2, "");
        TenthPhase[] arr_tenthPhase = {TenthPhase.Beta, TenthPhase.Sandbox, TenthPhase.Production};
        TenthPhase.$VALUES = arr_tenthPhase;
        A.checkNotNullParameter(arr_tenthPhase, "entries");
        TenthPhase.$ENTRIES = new EnumEntriesList(arr_tenthPhase);
        TenthPhase.Companion = new e(null);
    }

    private TenthPhase(String s, int v, String s1) {
        super(s, v);
        this.key = s1;
    }

    public static a getEntries() {
        return TenthPhase.$ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public static TenthPhase valueOf(String s) {
        return (TenthPhase)Enum.valueOf(TenthPhase.class, s);
    }

    public static TenthPhase[] values() {
        return (TenthPhase[])TenthPhase.$VALUES.clone();
    }
}

