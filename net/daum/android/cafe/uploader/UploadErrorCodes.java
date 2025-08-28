package net.daum.android.cafe.uploader;

import net.daum.android.cafe.Z0;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class UploadErrorCodes extends Enum {
    private static final UploadErrorCodes[] $VALUES;
    public static final enum UploadErrorCodes UPLOAD_FAIL;
    public static final enum UploadErrorCodes UPLOAD_FAIL_IMAGE_IS_ILLEGAL;
    public static final enum UploadErrorCodes UPLOAD_FAIL_UPLOAD_ITEM_IS_NOT_EXIST;
    public static final enum UploadErrorCodes UPLOAD_FAIL_UPLOAD_ITEM_IS_NULL;
    public static final enum UploadErrorCodes UPLOAD_FAIL_UPLOAD_ITEM_IS_URL_PATTERN;
    private final int code;
    private final int messageRes;

    private static UploadErrorCodes[] $values() [...] // Inlined contents

    static {
        UploadErrorCodes.UPLOAD_FAIL = new UploadErrorCodes("UPLOAD_FAIL", 0, 4000, Z0.Common_message_upload_fail);
        UploadErrorCodes.UPLOAD_FAIL_UPLOAD_ITEM_IS_NOT_EXIST = new UploadErrorCodes("UPLOAD_FAIL_UPLOAD_ITEM_IS_NOT_EXIST", 1, 5001, Z0.Common_message_upload_image_invalid);
        UploadErrorCodes.UPLOAD_FAIL_UPLOAD_ITEM_IS_NULL = new UploadErrorCodes("UPLOAD_FAIL_UPLOAD_ITEM_IS_NULL", 2, 5003, Z0.Common_message_upload_image_invalid);
        UploadErrorCodes.UPLOAD_FAIL_UPLOAD_ITEM_IS_URL_PATTERN = new UploadErrorCodes("UPLOAD_FAIL_UPLOAD_ITEM_IS_URL_PATTERN", 3, 5004, Z0.Common_message_upload_fail);
        UploadErrorCodes.UPLOAD_FAIL_IMAGE_IS_ILLEGAL = new UploadErrorCodes("UPLOAD_FAIL_IMAGE_IS_ILLEGAL", 4, 5005, Z0.Common_message_upload_illegal_image);
        UploadErrorCodes.$VALUES = new UploadErrorCodes[]{UploadErrorCodes.UPLOAD_FAIL, UploadErrorCodes.UPLOAD_FAIL_UPLOAD_ITEM_IS_NOT_EXIST, UploadErrorCodes.UPLOAD_FAIL_UPLOAD_ITEM_IS_NULL, UploadErrorCodes.UPLOAD_FAIL_UPLOAD_ITEM_IS_URL_PATTERN, UploadErrorCodes.UPLOAD_FAIL_IMAGE_IS_ILLEGAL};
    }

    private UploadErrorCodes(String s, int v, int v1, int v2) {
        super(s, v);
        this.code = v1;
        this.messageRes = v2;
    }

    public int getCode() {
        return this.code;
    }

    public static int getMessage(int v) {
        UploadErrorCodes[] arr_uploadErrorCodes = UploadErrorCodes.values();
        for(int v1 = 0; v1 < arr_uploadErrorCodes.length; ++v1) {
            UploadErrorCodes uploadErrorCodes0 = arr_uploadErrorCodes[v1];
            if(uploadErrorCodes0.code == v) {
                return uploadErrorCodes0.messageRes;
            }
        }
        return UploadErrorCodes.UPLOAD_FAIL.messageRes;
    }

    public static UploadErrorCodes valueOf(String s) {
        return (UploadErrorCodes)Enum.valueOf(UploadErrorCodes.class, s);
    }

    public static UploadErrorCodes[] values() {
        return (UploadErrorCodes[])UploadErrorCodes.$VALUES.clone();
    }
}

