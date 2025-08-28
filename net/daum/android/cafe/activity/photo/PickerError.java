package net.daum.android.cafe.activity.photo;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u0000 \u000E2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000EB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000Bj\u0002\b\fj\u0002\b\r¨\u0006\u000F"}, d2 = {"Lnet/daum/android/cafe/activity/photo/PickerError;", "", "code", "", "messageRes", "<init>", "(Ljava/lang/String;III)V", "getCode", "()I", "getMessageRes", "PICKER_CANCEL", "PICKER_ATTACH_ERROR", "PICKER_ATTACH_NOT_EXIST", "PICKER_UPLOAD_ERROR", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PickerError extends Enum {
    private static final a $ENTRIES;
    private static final PickerError[] $VALUES;
    public static final C Companion;
    public static final enum PickerError PICKER_ATTACH_ERROR;
    public static final enum PickerError PICKER_ATTACH_NOT_EXIST;
    public static final enum PickerError PICKER_CANCEL;
    public static final enum PickerError PICKER_UPLOAD_ERROR;
    private final int code;
    private final int messageRes;

    private static final PickerError[] $values() [...] // Inlined contents

    static {
        PickerError.PICKER_CANCEL = new PickerError("PICKER_CANCEL", 0, 0, 0);
        PickerError.PICKER_ATTACH_ERROR = new PickerError("PICKER_ATTACH_ERROR", 1, 10000, Z0.ResizePhotoException_attach_fail);
        PickerError.PICKER_ATTACH_NOT_EXIST = new PickerError("PICKER_ATTACH_NOT_EXIST", 2, 10001, Z0.Common_message_upload_image_invalid);
        PickerError.PICKER_UPLOAD_ERROR = new PickerError("PICKER_UPLOAD_ERROR", 3, 10002, 0);
        PickerError[] arr_pickerError = {PickerError.PICKER_CANCEL, PickerError.PICKER_ATTACH_ERROR, PickerError.PICKER_ATTACH_NOT_EXIST, PickerError.PICKER_UPLOAD_ERROR};
        PickerError.$VALUES = arr_pickerError;
        A.checkNotNullParameter(arr_pickerError, "entries");
        PickerError.$ENTRIES = new EnumEntriesList(arr_pickerError);
        PickerError.Companion = new C(null);
    }

    private PickerError(String s, int v, int v1, int v2) {
        super(s, v);
        this.code = v1;
        this.messageRes = v2;
    }

    public final int getCode() {
        return this.code;
    }

    public static a getEntries() {
        return PickerError.$ENTRIES;
    }

    public final int getMessageRes() {
        return this.messageRes;
    }

    public static PickerError valueOf(String s) {
        return (PickerError)Enum.valueOf(PickerError.class, s);
    }

    public static PickerError[] values() {
        return (PickerError[])PickerError.$VALUES.clone();
    }
}

