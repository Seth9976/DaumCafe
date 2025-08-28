package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.domain.model.RepresentationThumbnailModel;
import net.daum.android.cafe.v5.presentation.base.a;

public final class h implements a {
    public h(s s0) {
        super();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.a
    public Object from(net.daum.android.cafe.v5.domain.base.a a0) {
        return this.from(((RepresentationThumbnailModel)a0));
    }

    public i from(RepresentationThumbnailModel representationThumbnailModel0) {
        A.checkNotNullParameter(representationThumbnailModel0, "model");
        return new i(representationThumbnailModel0.getType(), representationThumbnailModel0.getUrl());
    }
}

