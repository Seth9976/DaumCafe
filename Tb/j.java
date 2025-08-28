package Tb;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlinx.serialization.a;
import kotlinx.serialization.json.H;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.n;
import net.daum.android.cafe.v5.data.model.LatestPostItemDTO.LatestPostDTO;
import net.daum.android.cafe.v5.data.model.LatestPostItemDTO.NativeAdDTO;
import net.daum.android.cafe.v5.data.model.LatestPostItemDTO.UnknownItemDTO;
import net.daum.android.cafe.v5.data.model.LatestPostItemDTO;

public final class j extends kotlinx.serialization.json.j {
    public static final int $stable = 8;

    public j() {
        super(G.getOrCreateKotlinClass(LatestPostItemDTO.class));
    }

    @Override  // kotlinx.serialization.json.j
    public final a a(m m0) {
        A.checkNotNullParameter(m0, "element");
        Object object0 = n.getJsonObject(m0).get("type");
        String s = null;
        H h0 = object0 instanceof H ? ((H)object0) : null;
        if(h0 != null) {
            s = h0.getContent();
        }
        if(A.areEqual(s, "LATEST_POST")) {
            return LatestPostDTO.Companion.serializer();
        }
        return A.areEqual(s, "NATIVE_AD") ? NativeAdDTO.INSTANCE.serializer() : UnknownItemDTO.INSTANCE.serializer();
    }
}

