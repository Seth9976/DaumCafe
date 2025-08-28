package net.daum.android.cafe.activity.myhome;

import android.os.Bundle;
import kotlin.Metadata;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.a;
import ya.d;

@Metadata(d1 = {"\u0000\u001A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0002\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001A\u00020\u00052\b\u0010\u0006\u001A\u0004\u0018\u00010\u0007H\u0016J\b\u0010\b\u001A\u00020\u0005H\u0002¨\u0006\u000B"}, d2 = {"Lnet/daum/android/cafe/activity/myhome/EditMyTagActivity;", "Lnet/daum/android/cafe/activity/CafeBaseAppCompatActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "editBookmarkTag", "IntentBuilder", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class EditMyTagActivity extends a {
    public static final int $stable;
    public static final f Companion;

    static {
        EditMyTagActivity.Companion = new f(null);
        EditMyTagActivity.$stable = 8;
    }

    public EditMyTagActivity() {
        super();
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.setContentView(V0.activity_edit_tag);
        this.getSupportFragmentManager().beginTransaction().add(T0.activity_my_home_layout_for_fragments, d.newInstance(this.getIntent().getExtras()), d.TAG).commitAllowingStateLoss();
    }
}

