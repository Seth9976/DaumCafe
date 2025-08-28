package Tb;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlinx.serialization.a;
import kotlinx.serialization.json.H;
import kotlinx.serialization.json.j;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.n;
import net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeBoardQuickIcon;
import net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.CafeQuickIcon;
import net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.QuickIcon;
import net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.TableQuickIcon;
import net.daum.android.cafe.v5.data.model.home.HomeQuickIconsItemDTO.UnknownQuickIcon;

public final class i extends j {
    public static final int $stable = 8;

    public i() {
        super(G.getOrCreateKotlinClass(QuickIcon.class));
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
        if(s != null) {
            switch(s) {
                case "CAFE": {
                    return CafeQuickIcon.Companion.serializer();
                }
                case "CAFE_FOLDER": {
                    return CafeBoardQuickIcon.Companion.serializer();
                }
                case "TABLE": {
                    return TableQuickIcon.Companion.serializer();
                }
                default: {
                    return UnknownQuickIcon.INSTANCE.serializer();
                }
            }
        }
        return UnknownQuickIcon.INSTANCE.serializer();
    }
}

