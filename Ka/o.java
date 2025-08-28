package Ka;

import Ib.h2;
import Qb.m;
import Qb.z;
import U7.l;
import android.text.Spanned;
import android.widget.TextView;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.favorite.FavoriteState;
import net.daum.android.cafe.image.ProfileImageType;
import net.daum.android.cafe.model.profile.Follow;

public final class o extends z1 {
    public static final int $stable;
    public static final n Companion;
    public final h2 b;
    public final l c;
    public final l d;

    static {
        o.Companion = new n(null);
        o.$stable = 8;
    }

    public o(h2 h20, l l0, l l1, s s0) {
        super(h20.getRoot());
        this.b = h20;
        this.c = l0;
        this.d = l1;
    }

    public final void bind(Follow follow0) {
        Spanned spanned1;
        A.checkNotNullParameter(follow0, "follow");
        h2 h20 = this.b;
        if(follow0.getProfileimage().length() > 0) {
            A.checkNotNullExpressionValue(h20.ivProfile, "ivProfile");
            String s = ProfileImageType.SMALL_STILL.getProfileImageUrl(follow0.getProfileimage());
            z z0 = z.Companion.getProfileCircleIcon().placeholder(ProfileImageType.SMALL_STILL.getDefaultProfileResId());
            m.loadBitmap$default(h20.ivProfile, s, z0, null, null, 12, null);
        }
        else {
            h20.ivProfile.setImageResource(S0.img_default_98_cafe_circle);
        }
        Spanned spanned0 = U.fromHtml$default(follow0.getName(), null, 1, null);
        h20.tvNickname.setText(spanned0);
        TextView textView0 = h20.tvRolename;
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
        FavoriteState favoriteState0 = follow0.getFavoriteState();
        h20.btnFavorite.setState(favoriteState0);
        Ka.m m0 = new Ka.m(this, follow0, 1);
        h20.btnFavorite.setOnClickListener(m0);
        Ka.m m1 = new Ka.m(this, follow0, 0);
        this.itemView.setOnClickListener(m1);
    }
}

