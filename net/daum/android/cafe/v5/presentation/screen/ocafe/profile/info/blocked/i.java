package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked;

import java.util.ArrayList;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.BlockedProfilesResponseModel;
import net.daum.android.cafe.v5.domain.model.BlockedUserModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class i implements a {
    public i(s s0) {
        super();
    }

    public final j empty() {
        return new j(h0.emptyList(), 0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((BlockedProfilesResponseModel)a0));
    }

    public j from(BlockedProfilesResponseModel blockedProfilesResponseModel0) {
        A.checkNotNullParameter(blockedProfilesResponseModel0, "model");
        Iterable iterable0 = blockedProfilesResponseModel0.getBlockProfiles();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(l.Companion.from(((BlockedUserModel)object0)));
        }
        return new j(arrayList0, blockedProfilesResponseModel0.getBlockProfileMaxCount());
    }
}

