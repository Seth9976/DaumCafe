package com.kakao.kandinsky.crop.contract;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s0;

@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0017\u0010\u0000\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001A\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"cropRatioTypeList", "", "Lcom/kakao/kandinsky/crop/contract/CropRatioType;", "getCropRatioTypeList", "()Ljava/util/List;", "crop_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class CropRatioTypeKt {
    private static final List cropRatioTypeList;

    static {
        CropRatioTypeKt.cropRatioTypeList = s0.toList(CropRatioType.getEntries());
    }

    public static final List getCropRatioTypeList() {
        return CropRatioTypeKt.cropRatioTypeList;
    }
}

