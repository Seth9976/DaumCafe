package Tb;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlinx.serialization.a;
import kotlinx.serialization.json.H;
import kotlinx.serialization.json.j;
import kotlinx.serialization.json.m;
import net.daum.android.cafe.v5.data.model.OcafeImageThumbnailDTO;
import net.daum.android.cafe.v5.data.model.OcafeOpenGraphThumbnailDTO;
import net.daum.android.cafe.v5.data.model.OcafeOpenGraphVideoThumbnailDTO;
import net.daum.android.cafe.v5.data.model.OcafePollThumbnailDTO;
import net.daum.android.cafe.v5.data.model.OcafePostThumbnailDTO;
import net.daum.android.cafe.v5.data.model.OcafeUnknownThumbnailDTO;
import net.daum.android.cafe.v5.data.model.OcafeVideoThumbnailDTO;

public final class n extends j {
    public static final int $stable = 8;

    public n() {
        super(G.getOrCreateKotlinClass(OcafePostThumbnailDTO.class));
    }

    @Override  // kotlinx.serialization.json.j
    public final a a(m m0) {
        A.checkNotNullParameter(m0, "element");
        Object object0 = kotlinx.serialization.json.n.getJsonObject(m0).get("type");
        String s = null;
        H h0 = object0 instanceof H ? ((H)object0) : null;
        if(h0 != null) {
            s = h0.getContent();
        }
        if(s != null) {
            switch(s) {
                case "IMAGE": {
                    return OcafeImageThumbnailDTO.Companion.serializer();
                }
                case "OG": {
                    return OcafeOpenGraphThumbnailDTO.Companion.serializer();
                }
                case "OG_VIDEO": {
                    return OcafeOpenGraphVideoThumbnailDTO.Companion.serializer();
                }
                case "POLL": {
                    return OcafePollThumbnailDTO.Companion.serializer();
                }
                case "VIDEO": {
                    return OcafeVideoThumbnailDTO.Companion.serializer();
                }
                default: {
                    return OcafeUnknownThumbnailDTO.INSTANCE.serializer();
                }
            }
        }
        return OcafeUnknownThumbnailDTO.INSTANCE.serializer();
    }
}

