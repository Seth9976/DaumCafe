package net.daum.android.cafe.external.editor.plugin.attach;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BI\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0005\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0003\u0012\u0006\u0010\u0007\u001A\u00020\u0003\u0012\u0006\u0010\b\u001A\u00020\t\u0012\u0006\u0010\n\u001A\u00020\t\u0012\u0006\u0010\u000B\u001A\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000FR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u000FR\u0011\u0010\u0005\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0011\u0010\u000FR\u0011\u0010\u0006\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u000FR\u0011\u0010\u0007\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u000FR\u0011\u0010\b\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0016\u0010\u0015R\u0011\u0010\u000B\u001A\u00020\t¢\u0006\b\n\u0000\u001A\u0004\b\u0017\u0010\u0015j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001A"}, d2 = {"Lnet/daum/android/cafe/external/editor/plugin/attach/KeditorAttachConst;", "", "maxAttachImageCount", "", "maxAttachVideoCount", "maxAttachFileCount", "maxAttachFileSize", "maxAttachPollCount", "maxAttachImageBytes", "", "maxAttachVideoBytes", "maxAttachFileBytes", "<init>", "(Ljava/lang/String;IIIIIIJJJ)V", "getMaxAttachImageCount", "()I", "getMaxAttachVideoCount", "getMaxAttachFileCount", "getMaxAttachFileSize", "getMaxAttachPollCount", "getMaxAttachImageBytes", "()J", "getMaxAttachVideoBytes", "getMaxAttachFileBytes", "CAFE", "TABLE", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class KeditorAttachConst extends Enum {
    private static final a $ENTRIES;
    private static final KeditorAttachConst[] $VALUES;
    public static final enum KeditorAttachConst CAFE;
    public static final enum KeditorAttachConst TABLE;
    private final long maxAttachFileBytes;
    private final int maxAttachFileCount;
    private final int maxAttachFileSize;
    private final long maxAttachImageBytes;
    private final int maxAttachImageCount;
    private final int maxAttachPollCount;
    private final long maxAttachVideoBytes;
    private final int maxAttachVideoCount;

    private static final KeditorAttachConst[] $values() [...] // Inlined contents

    static {
        KeditorAttachConst.CAFE = new KeditorAttachConst("CAFE", 0, 100, 5, 100, 20, 10, 0x1400000L, 0x1F400000L, 0x1400000L);
        KeditorAttachConst.TABLE = new KeditorAttachConst("TABLE", 1, 50, 5, 50, 20, 10, 0x1400000L, 0x100000000L, 0x1400000L);
        KeditorAttachConst[] arr_keditorAttachConst = {KeditorAttachConst.CAFE, KeditorAttachConst.TABLE};
        KeditorAttachConst.$VALUES = arr_keditorAttachConst;
        A.checkNotNullParameter(arr_keditorAttachConst, "entries");
        KeditorAttachConst.$ENTRIES = new EnumEntriesList(arr_keditorAttachConst);
    }

    private KeditorAttachConst(String s, int v, int v1, int v2, int v3, int v4, int v5, long v6, long v7, long v8) {
        super(s, v);
        this.maxAttachImageCount = v1;
        this.maxAttachVideoCount = v2;
        this.maxAttachFileCount = v3;
        this.maxAttachFileSize = v4;
        this.maxAttachPollCount = v5;
        this.maxAttachImageBytes = v6;
        this.maxAttachVideoBytes = v7;
        this.maxAttachFileBytes = v8;
    }

    public static a getEntries() {
        return KeditorAttachConst.$ENTRIES;
    }

    public final long getMaxAttachFileBytes() {
        return this.maxAttachFileBytes;
    }

    public final int getMaxAttachFileCount() {
        return this.maxAttachFileCount;
    }

    public final int getMaxAttachFileSize() {
        return this.maxAttachFileSize;
    }

    public final long getMaxAttachImageBytes() {
        return this.maxAttachImageBytes;
    }

    public final int getMaxAttachImageCount() {
        return this.maxAttachImageCount;
    }

    public final int getMaxAttachPollCount() {
        return this.maxAttachPollCount;
    }

    public final long getMaxAttachVideoBytes() {
        return this.maxAttachVideoBytes;
    }

    public final int getMaxAttachVideoCount() {
        return this.maxAttachVideoCount;
    }

    public static KeditorAttachConst valueOf(String s) {
        return (KeditorAttachConst)Enum.valueOf(KeditorAttachConst.class, s);
    }

    public static KeditorAttachConst[] values() {
        return (KeditorAttachConst[])KeditorAttachConst.$VALUES.clone();
    }
}

