package td;

import android.app.Activity;
import android.content.Intent;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.t;
import kotlin.text.T;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.dao.base.b;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.v5.presentation.model.OtableSimplified;
import qb.k;

public final class j extends k {
    public static final int $stable = 8;
    public final Activity c;
    public final OtableSimplified d;
    public final Map e;
    public final String f;
    public final String g;
    public final String h;
    public final int i;
    public final Section j;
    public final Page k;

    public j(Activity activity0, OtableSimplified otableSimplified0) {
        A.checkNotNullParameter(activity0, "hostActivity");
        A.checkNotNullParameter(otableSimplified0, "otable");
        super(activity0);
        this.c = activity0;
        this.d = otableSimplified0;
        this.e = G0.mapOf(new Pair[]{t.to("action", "tablehome"), t.to("tableid", String.valueOf(otableSimplified0.getTableId()))});
        this.f = b.INSTANCE.getTableServer().getMobileWebUrl() + "t/" + otableSimplified0.getTableId();
        String s = activity0.getString(Z0.OtableHomeFragment_share_table_invited_message, new Object[]{otableSimplified0.getName()});
        A.checkNotNullExpressionValue(s, "getString(...)");
        this.g = s;
        this.h = otableSimplified0.getDescription();
        this.i = Z0.OcafeActivity_go_to_table;
        this.j = Section.table;
        this.k = Page.table_home_tab;
    }

    @Override  // qb.k
    public final void a() {
        Intent intent0 = new Intent("android.intent.action.SEND");
        intent0.setType("text/plain");
        intent0.putExtra("android.intent.extra.TEXT", U.fromHtml$default(this.getShareTitle(), null, 1, null) + " " + this.getShareLinkUrl());
        Intent intent1 = Intent.createChooser(intent0, this.c.getResources().getString(Z0.SendShare_choose_application));
        A.checkNotNullExpressionValue(intent1, "createChooser(...)");
        A.checkNotNullParameter(intent1, "intent");
        Activity activity0 = this.a;
        if(!activity0.isFinishing()) {
            activity0.startActivity(intent1);
        }
    }

    @Override  // qb.k
    public int getButtonRes() {
        return this.i;
    }

    public final Activity getHostActivity() {
        return this.c;
    }

    @Override  // qb.k
    public String getImgUrl() {
        String s = this.d.getImage().getLargeForFeed();
        if(this.d.getDefaultImage() || T.isBlank(s)) {
            s = null;
        }
        return s == null ? "https://t1.daumcdn.net/cafe_image/table/table_open.png" : s;
    }

    public final OtableSimplified getOtable() {
        return this.d;
    }

    @Override  // qb.k
    public Page getPage() {
        return this.k;
    }

    @Override  // qb.k
    public Map getSchemeParams() {
        return this.e;
    }

    @Override  // qb.k
    public Section getSection() {
        return this.j;
    }

    @Override  // qb.k
    public String getShareDesc() {
        return this.h;
    }

    @Override  // qb.k
    public String getShareLinkUrl() {
        return this.f;
    }

    @Override  // qb.k
    public String getShareTitle() {
        return this.g;
    }
}

