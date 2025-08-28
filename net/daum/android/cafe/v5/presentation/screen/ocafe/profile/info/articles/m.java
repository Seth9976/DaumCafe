package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import U7.a;
import net.daum.android.cafe.v5.domain.model.OcafeProfileLookupModel;

public final class m implements a {
    public final OcafeProfilePostsViewModel b;
    public final OcafeProfileLookupModel c;
    public final String d;
    public final boolean e;

    public m(OcafeProfilePostsViewModel ocafeProfilePostsViewModel0, OcafeProfileLookupModel ocafeProfileLookupModel0, String s, boolean z) {
        super();
        this.b = ocafeProfilePostsViewModel0;
        this.c = ocafeProfileLookupModel0;
        this.d = s;
        this.e = z;
    }

    @Override  // U7.a
    public final Object invoke() {
        return net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.OcafeProfilePostsViewModel.fetchPosts.1.invokeSuspend$lambda$2(this.b, this.c, this.d, this.e);
    }
}

