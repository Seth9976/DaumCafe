package Tb;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlinx.serialization.a;
import kotlinx.serialization.json.H;
import kotlinx.serialization.json.j;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.n;
import net.daum.android.cafe.external.retrofit.converter.serialization.UnknownSearchTypeException;
import net.daum.android.cafe.v5.data.model.SearchedNameDTO.CafeName;
import net.daum.android.cafe.v5.data.model.SearchedNameDTO.TableName;
import net.daum.android.cafe.v5.data.model.SearchedNameDTO;

public final class p extends j {
    public static final int $stable = 8;

    public p() {
        super(G.getOrCreateKotlinClass(SearchedNameDTO.class));
    }

    @Override  // kotlinx.serialization.json.j
    public final a a(m m0) {
        A.checkNotNullParameter(m0, "element");
        Object object0 = n.getJsonObject(m0).get("serviceType");
        String s = null;
        H h0 = object0 instanceof H ? ((H)object0) : null;
        if(h0 != null) {
            s = h0.getContent();
        }
        if(A.areEqual(s, "CAFE")) {
            return CafeName.Companion.serializer();
        }
        if(!A.areEqual(s, "TABLE")) {
            throw new UnknownSearchTypeException(s);
        }
        return TableName.Companion.serializer();
    }
}

