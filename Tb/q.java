package Tb;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlinx.serialization.a;
import kotlinx.serialization.json.H;
import kotlinx.serialization.json.j;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.n;
import net.daum.android.cafe.external.retrofit.converter.serialization.UnknownSearchTypeException;
import net.daum.android.cafe.v5.data.model.SearchedPostDTO.CafeArticle;
import net.daum.android.cafe.v5.data.model.SearchedPostDTO.TablePost;
import net.daum.android.cafe.v5.data.model.SearchedPostDTO;

public final class q extends j {
    public static final int $stable = 8;

    public q() {
        super(G.getOrCreateKotlinClass(SearchedPostDTO.class));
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
            return CafeArticle.Companion.serializer();
        }
        if(!A.areEqual(s, "TABLE")) {
            throw new UnknownSearchTypeException(s);
        }
        return TablePost.Companion.serializer();
    }
}

