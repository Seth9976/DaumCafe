package Ka;

import Ib.g2;
import Qb.m;
import Qb.z;
import android.text.Spanned;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.image.ProfileImageType;
import net.daum.android.cafe.model.profile.Follow;

public final class l extends z1 {
    public static final int $stable;
    public static final k Companion;
    public final g2 b;
    public final U7.l c;
    public final U7.l d;

    static {
        l.Companion = new k(null);
        l.$stable = 8;
    }

    public l(g2 g20, U7.l l0, U7.l l1, s s0) {
        super(g20.getRoot());
        this.b = g20;
        this.c = l0;
        this.d = l1;
    }

    public final void bind(Follow follow0) {
        Spanned spanned1;
        A.checkNotNullParameter(follow0, "follow");
        g2 g20 = this.b;
        if(follow0.getProfileimage().length() > 0) {
            A.checkNotNullExpressionValue(g20.ivProfile, "ivProfile");
            String s = ProfileImageType.SMALL_STILL.getProfileImageUrl(follow0.getProfileimage());
            z z0 = z.Companion.getProfileCircleIcon().placeholder(ProfileImageType.SMALL_STILL.getDefaultProfileResId());
            m.loadBitmap$default(g20.ivProfile, s, z0, null, null, 12, null);
        }
        else {
            g20.ivProfile.setImageResource(S0.img_default_98_cafe_circle);
        }
        Spanned spanned0 = U.fromHtml$default(follow0.getName(), null, 1, null);
        g20.tvNickname.setText(spanned0);
        TextView textView0 = g20.tvRolename;
        String s1 = follow0.getRoleName();
        if(s1 == null) {
            spanned1 = "";
        }
        else {
            spanned1 = U.fromHtml$default(s1, null, 1, null);
            if(spanned1 == null) {
                spanned1 = "";
            }
        }
        textView0.setText(spanned1);
        j j0 = new j(this, follow0, 0);
        g20.btnDelete.setOnClickListener(j0);
        j j1 = new j(this, follow0, 1);
        this.itemView.setOnClickListener(j1);
    }
}

