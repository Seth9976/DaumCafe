package Tb;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlinx.serialization.a;
import kotlinx.serialization.json.H;
import kotlinx.serialization.json.j;
import kotlinx.serialization.json.n;
import net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.BannerDTO;
import net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.GuidanceDTO;
import net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LabelItemDTO;
import net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.LatestPostDTO;
import net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.NativeAdDTO;
import net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.PopularTableDTO;
import net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.RecommendTablesItemDTO;
import net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO.UnknownTableItemDTO;
import net.daum.android.cafe.v5.data.model.OcafeMainHomeItemDTO;

public final class m extends j {
    public static final int $stable = 8;

    public m() {
        super(G.getOrCreateKotlinClass(OcafeMainHomeItemDTO.class));
    }

    @Override  // kotlinx.serialization.json.j
    public final a a(kotlinx.serialization.json.m m0) {
        A.checkNotNullParameter(m0, "element");
        Object object0 = n.getJsonObject(m0).get("type");
        String s = null;
        H h0 = object0 instanceof H ? ((H)object0) : null;
        if(h0 != null) {
            s = h0.getContent();
        }
        if(s != null) {
            switch(s) {
                case "BANNER": {
                    return BannerDTO.Companion.serializer();
                }
                case "GUIDANCE": {
                    return GuidanceDTO.Companion.serializer();
                }
                case "LABEL": {
                    return LabelItemDTO.Companion.serializer();
                }
                case "LATEST_POST": {
                    return LatestPostDTO.Companion.serializer();
                }
                case "NATIVE_AD": {
                    return NativeAdDTO.INSTANCE.serializer();
                }
                case "POPULAR_TABLE": {
                    return PopularTableDTO.Companion.serializer();
                }
                case "RECOMMENDED_TABLES": {
                    return RecommendTablesItemDTO.Companion.serializer();
                }
                default: {
                    return UnknownTableItemDTO.INSTANCE.serializer();
                }
            }
        }
        return UnknownTableItemDTO.INSTANCE.serializer();
    }
}

