package Q9;

import Aa.b;
import Ib.A1;
import Qb.m;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import ea.a;
import ea.c;
import g9.L;
import java.util.function.Consumer;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.cafe.search.SearchContentsFragment;
import net.daum.android.cafe.activity.cafe.search.v;
import net.daum.android.cafe.activity.profile.view.I;
import net.daum.android.cafe.activity.setting.SettingActivity;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.profile.Member;

public final class f implements Consumer {
    public final int b;
    public final Object c;
    public final Object d;

    public f(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((View)object0), "view");
                ((View)object0).setOnClickListener(new e(((k)this.c), ((Comment)this.d), 0));
                return;
            }
            case 1: {
                A.checkNotNullParameter(((Drawable)object0), "drawable");
                c c0 = (c)this.c;
                c0.getClass();
                if(((Drawable)object0) instanceof BitmapDrawable && ((BitmapDrawable)(((Drawable)object0))).getBitmap().getByteCount() > 0x6400000) {
                    Context context0 = c0.itemView.getContext();
                    A.checkNotNullExpressionValue(context0, "getContext(...)");
                    a a0 = new a(c0, 2);
                    a a1 = new a(c0, 3);
                    a a2 = new a(c0, 4);
                    m.loadFile(context0, ((String)this.d), a0, a1, a2);
                    return;
                }
                A1 a10 = c0.b;
                A.checkNotNullExpressionValue(a10.pinchImageView, "pinchImageView");
                a10.pinchImageView.setVisibility(0);
                a10.pinchImageView.setImageDrawable(((Drawable)object0));
                Animatable animatable0 = c0.c;
                if(animatable0 != null) {
                    animatable0.stop();
                }
                c0.c = null;
                if(((Drawable)object0) instanceof Animatable) {
                    c0.c = (Animatable)(((Drawable)object0));
                    if(((Animatable)(((Drawable)object0))) != null) {
                        ((Animatable)(((Drawable)object0))).start();
                    }
                }
                A.checkNotNullExpressionValue(a10.progressBar, "progressBar");
                a10.progressBar.setVisibility(8);
                return;
            }
            case 2: {
                ((L)this.c).i.setImageBitmap(((Bitmap)object0));
                ((ImageView)this.d).setVisibility(8);
                return;
            }
            case 3: {
                A.checkNotNullParameter(((String)object0), "query");
                SettingActivity.Companion.intent(((Context)this.c)).fragmentType(CafeFragmentType.KEYWORD_NOTI_SETTING).grpCode(SearchContentsFragment.access$getGrpCode(((SearchContentsFragment)this.d))).fldId(((v)SearchContentsFragment.access$getViewModel(((SearchContentsFragment)this.d)).getUiState().getValue()).getFldId()).keyword(((String)object0)).start();
                return;
            }
            default: {
                Drawable drawable0 = (Drawable)object0;
                ImageView imageView0 = ((I)this.c).b.profileImage;
                A.checkNotNullExpressionValue(imageView0, "profileImage");
                ViewKt.onClick$default(imageView0, 0L, 0, false, false, false, new b(28, ((I)this.c), ((Member)this.d)), 0x1F, null);
            }
        }
    }
}

