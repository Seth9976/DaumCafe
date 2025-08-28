package net.daum.android.cafe.activity.write.article.draftlist;

import A7.g;
import com.google.gson.d;
import java.util.Set;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.write.article.data.dto.DeleteDraftsRequest;
import net.daum.android.cafe.external.retrofit.RetrofitManager;
import net.daum.android.cafe.external.retrofit.v;
import okhttp3.B0;
import okhttp3.j0;
import ub.a;
import v7.N;

public final class i {
    public static final int $stable = 8;
    public final String a;
    public final RetrofitManager b;
    public final a c;

    public i(String s) {
        A.checkNotNullParameter(s, "grpId");
        super();
        this.a = s;
        this.b = new RetrofitManager();
        this.c = v.INSTANCE.getArticleDraftApi();
    }

    public final void delete(Set set0, g g0, g g1) {
        A.checkNotNullParameter(set0, "draftIds");
        A.checkNotNullParameter(g0, "requestResult");
        A.checkNotNullParameter(g1, "onError");
        String s = new d().toJson(new DeleteDraftsRequest(s0.toList(set0)));
        A.checkNotNull(s);
        j0 j00 = j0.Companion.parse("application/json");
        B0 b00 = B0.Companion.create(s, j00);
        N n0 = this.c.deleteDrafts(this.a, b00);
        this.b.subscribe(n0, g0, g1);
    }

    public final String getGrpId() {
        return this.a;
    }

    public final void loadDraft(long v, g g0, g g1) {
        A.checkNotNullParameter(g0, "resultLoad");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.c.loadDraft(this.a, v);
        this.b.subscribe(n0, g0, g1);
    }

    public final void loadDraftList(g g0, g g1) {
        A.checkNotNullParameter(g0, "listResultLoad");
        A.checkNotNullParameter(g1, "onError");
        N n0 = this.c.loadDraftList(this.a);
        this.b.subscribe(n0, g0, g1);
    }
}

