package com.kakao.tv.ad;

import com.kakao.tv.ad.model.TrackingEventType;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
public final class KTVAdTrackerImpl.WhenMappings {
    public static final int[] $EnumSwitchMapping$0;

    static {
        int[] arr_v = new int[TrackingEventType.values().length];
        KTVAdTrackerImpl.WhenMappings.$EnumSwitchMapping$0 = arr_v;
        arr_v[TrackingEventType.START.ordinal()] = 1;
        arr_v[TrackingEventType.RESUME.ordinal()] = 2;
        arr_v[TrackingEventType.PAUSE.ordinal()] = 3;
        arr_v[TrackingEventType.SKIP.ordinal()] = 4;
        arr_v[TrackingEventType.COMPLETE.ordinal()] = 5;
        arr_v[TrackingEventType.FIRST_QUARTILE.ordinal()] = 6;
        arr_v[TrackingEventType.MIDPOINT.ordinal()] = 7;
        arr_v[TrackingEventType.THIRD_QUARTILE.ordinal()] = 8;
        arr_v[TrackingEventType.THIRTY_SECONDS.ordinal()] = 9;
        arr_v[TrackingEventType.PROGRESS.ordinal()] = 10;
        arr_v[TrackingEventType.UN_MUTE.ordinal()] = 11;
    }
}

