package com.kakao.kphotopicker.util;

import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001A\u00020\u0004J\u0006\u0010\u0005\u001A\u00020\u0004J\u0006\u0010\u0006\u001A\u00020\u0004j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/kakao/kphotopicker/util/MediaPermissionState;", "", "(Ljava/lang/String;I)V", "isDenied", "", "isGranted", "isPartiallyGranted", "GRANTED", "PARTIALLY_GRANTED", "DENIED", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class MediaPermissionState extends Enum {
    private static final a $ENTRIES;
    private static final MediaPermissionState[] $VALUES;
    public static final enum MediaPermissionState DENIED;
    public static final enum MediaPermissionState GRANTED;
    public static final enum MediaPermissionState PARTIALLY_GRANTED;

    private static final MediaPermissionState[] $values() [...] // Inlined contents

    static {
        MediaPermissionState.GRANTED = new MediaPermissionState("GRANTED", 0);
        MediaPermissionState.PARTIALLY_GRANTED = new MediaPermissionState("PARTIALLY_GRANTED", 1);
        MediaPermissionState.DENIED = new MediaPermissionState("DENIED", 2);
        MediaPermissionState[] arr_mediaPermissionState = {MediaPermissionState.GRANTED, MediaPermissionState.PARTIALLY_GRANTED, MediaPermissionState.DENIED};
        MediaPermissionState.$VALUES = arr_mediaPermissionState;
        A.checkNotNullParameter(arr_mediaPermissionState, "entries");
        MediaPermissionState.$ENTRIES = new EnumEntriesList(arr_mediaPermissionState);
    }

    private MediaPermissionState(String s, int v) {
        super(s, v);
    }

    public static a getEntries() {
        return MediaPermissionState.$ENTRIES;
    }

    public final boolean isDenied() {
        return this == MediaPermissionState.DENIED;
    }

    public final boolean isGranted() {
        return this == MediaPermissionState.GRANTED || this == MediaPermissionState.PARTIALLY_GRANTED;
    }

    public final boolean isPartiallyGranted() {
        return this == MediaPermissionState.PARTIALLY_GRANTED;
    }

    public static MediaPermissionState valueOf(String s) {
        return (MediaPermissionState)Enum.valueOf(MediaPermissionState.class, s);
    }

    public static MediaPermissionState[] values() {
        return (MediaPermissionState[])MediaPermissionState.$VALUES.clone();
    }
}

