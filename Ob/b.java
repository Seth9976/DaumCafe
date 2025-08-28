package ob;

import Qb.m;
import Qb.z;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.setting.keyword.state.NotificationState;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.model.Keyword;
import vd.f;

public final class b extends LinearLayout implements f {
    public static final int $stable;
    public static final a Companion;
    public LinearLayout b;
    public ImageView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public final ImageView g;
    public int h;

    static {
        b.Companion = new a(null);
        b.$stable = 8;
    }

    public b(Context context0) {
        super(context0);
        View.inflate(this.getContext(), V0.item_keyword, this);
        View view0 = this.findViewById(T0.item_keyword_cafe_image);
        A.checkNotNull(view0, "null cannot be cast to non-null type android.widget.ImageView");
        this.c = (ImageView)view0;
        View view1 = this.findViewById(T0.item_keyword_contents);
        A.checkNotNull(view1, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.b = (LinearLayout)view1;
        View view2 = this.findViewById(T0.item_keyword_cafe);
        A.checkNotNull(view2, "null cannot be cast to non-null type android.widget.TextView");
        this.e = (TextView)view2;
        View view3 = this.findViewById(T0.item_keyword_board_name);
        A.checkNotNull(view3, "null cannot be cast to non-null type android.widget.TextView");
        this.f = (TextView)view3;
        View view4 = this.findViewById(T0.item_keyword_text_title);
        A.checkNotNull(view4, "null cannot be cast to non-null type android.widget.TextView");
        this.d = (TextView)view4;
        ImageView imageView0 = (ImageView)this.findViewById(T0.item_keyword_notification_button);
        this.g = imageView0;
        if(imageView0 != null) {
            imageView0.setOnClickListener(new l9.f(this, 28));
        }
    }

    @Override  // vd.f
    public void bind(vd.a a0, Object object0, int v) {
        this.bind(a0, ((Keyword)object0), v);
    }

    public void bind(vd.a a0, Keyword keyword0, int v) {
        if(keyword0 == null) {
            return;
        }
        this.setIcon(keyword0);
        this.setTitle(keyword0);
        this.setSubTitle(keyword0);
        String s = keyword0.getPushyn();
        A.checkNotNullExpressionValue(s, "getPushyn(...)");
        this.setNotificationButton(s);
        this.h = v;
    }

    public final TextView getBoardTitle() {
        return this.f;
    }

    public final ImageView getCafeImageView() {
        return this.c;
    }

    public final TextView getCafeTitle() {
        return this.e;
    }

    public final LinearLayout getContents() {
        return this.b;
    }

    public final TextView getTitle() {
        return this.d;
    }

    public final void setBoardTitle(TextView textView0) {
        this.f = textView0;
    }

    public final void setCafeImageView(ImageView imageView0) {
        this.c = imageView0;
    }

    public final void setCafeTitle(TextView textView0) {
        this.e = textView0;
    }

    public final void setContents(LinearLayout linearLayout0) {
        this.b = linearLayout0;
    }

    private final void setIcon(Keyword keyword0) {
        ImageView imageView0 = this.c;
        if(imageView0 != null) {
            m.loadBitmap$default(imageView0, keyword0.getIconImage(), z.Companion.getProfileCircleIcon(), null, null, 12, null);
        }
    }

    private final void setNotificationButton(String s) {
        NotificationState notificationState0 = NotificationState.Companion.from(s);
        ImageView imageView0 = this.g;
        if(imageView0 != null) {
            imageView0.setActivated(notificationState0.isYes());
        }
        ImageView imageView1 = this.g;
        if(imageView1 != null) {
            j.setContentDescriptionWith(imageView1, (notificationState0.isYes() ? Z0.KeywordNotiSettingFragment_notification_on_button : Z0.KeywordNotiSettingFragment_notification_off_button), new Object[0]);
        }
    }

    private final void setSubTitle(Keyword keyword0) {
        TextView textView0 = this.e;
        if(textView0 != null) {
            textView0.setText(net.daum.android.cafe.util.z.cutString(keyword0.getGrpname(), 24));
        }
        TextView textView1 = this.f;
        if(textView1 != null) {
            textView1.setText(keyword0.getFldname());
        }
    }

    private final void setTitle(Keyword keyword0) {
        TextView textView0 = this.d;
        if(textView0 != null) {
            textView0.setText(keyword0.getKeyword());
        }
    }

    public final void setTitle(TextView textView0) {
        this.d = textView0;
    }
}

