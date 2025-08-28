package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import android.content.Context;
import android.content.Intent;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.v5.data.repository.T;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteActivity;

public final class l implements U7.l {
    public final int b;
    public final OcafeLatestPostFragment c;

    public l(OcafeLatestPostFragment ocafeLatestPostFragment0, int v) {
        this.b = v;
        this.c = ocafeLatestPostFragment0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        OcafeLatestPostFragment ocafeLatestPostFragment0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((OcafeProfile)object0), "it");
                Context context0 = ocafeLatestPostFragment0.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                Intent intent0 = OtableWriteActivity.Companion.newIntentForWrite(context0, ((OcafeProfile)object0).getProfileId());
                ocafeLatestPostFragment0.w.launch(intent0);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((LatestPost)object0), "latestPost");
                ocafeLatestPostFragment0.onClickPost(((LatestPost)object0));
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((LatestPost)object0), "latestPost");
                this.c.getClass();
                Context context1 = this.c.requireContext();
                A.checkNotNullExpressionValue(context1, "requireContext(...)");
                Intent intent1 = OtableActivity.Companion.newIntentForHome(context1, ((LatestPost)object0).getTableId());
                this.c.startActivity(intent1);
                CafeBaseFragment.clickCode$default(this.c, Layer.recent_table_profile, null, null, null, 14, null);
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((LatestPost)object0), "latestPost");
                T.checkPublicProfile$default(this.c.getOcafeUserStatusController(), null, new u(this.c, ((LatestPost)object0)), 1, null);
                CafeBaseFragment.clickCode$default(this.c, Layer.recommend_btn, null, null, null, 14, null);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((LatestPost)object0), "latestPost");
                ocafeLatestPostFragment0.onClickCommentList(((LatestPost)object0));
                return L.INSTANCE;
            }
        }
    }
}

