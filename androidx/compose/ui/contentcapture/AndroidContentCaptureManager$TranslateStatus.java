package androidx.compose.ui.contentcapture;

import kotlin.Metadata;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/ui/contentcapture/AndroidContentCaptureManager$TranslateStatus", "", "Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager$TranslateStatus;", "<init>", "(Ljava/lang/String;I)V", "SHOW_ORIGINAL", "SHOW_TRANSLATED", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 0x30)
final class AndroidContentCaptureManager.TranslateStatus extends Enum {
    private static final AndroidContentCaptureManager.TranslateStatus[] $VALUES;
    public static final enum AndroidContentCaptureManager.TranslateStatus SHOW_ORIGINAL;
    public static final enum AndroidContentCaptureManager.TranslateStatus SHOW_TRANSLATED;

    private static final AndroidContentCaptureManager.TranslateStatus[] $values() [...] // Inlined contents

    static {
        AndroidContentCaptureManager.TranslateStatus.SHOW_ORIGINAL = new AndroidContentCaptureManager.TranslateStatus("SHOW_ORIGINAL", 0);
        AndroidContentCaptureManager.TranslateStatus.SHOW_TRANSLATED = new AndroidContentCaptureManager.TranslateStatus("SHOW_TRANSLATED", 1);
        AndroidContentCaptureManager.TranslateStatus.$VALUES = new AndroidContentCaptureManager.TranslateStatus[]{AndroidContentCaptureManager.TranslateStatus.SHOW_ORIGINAL, AndroidContentCaptureManager.TranslateStatus.SHOW_TRANSLATED};
    }

    private AndroidContentCaptureManager.TranslateStatus(String s, int v) {
        super(s, v);
    }

    public static AndroidContentCaptureManager.TranslateStatus valueOf(String s) {
        return (AndroidContentCaptureManager.TranslateStatus)Enum.valueOf(AndroidContentCaptureManager.TranslateStatus.class, s);
    }

    public static AndroidContentCaptureManager.TranslateStatus[] values() {
        return (AndroidContentCaptureManager.TranslateStatus[])AndroidContentCaptureManager.TranslateStatus.$VALUES.clone();
    }
}

