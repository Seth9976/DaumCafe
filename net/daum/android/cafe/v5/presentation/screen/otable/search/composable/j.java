package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import U7.a;
import U7.l;
import android.content.Context;
import androidx.compose.ui.text.input.Y;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.myhome.t;
import net.daum.android.cafe.extension.c;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.v5.presentation.model.Shot;
import net.daum.android.cafe.v5.presentation.screen.otable.search.f;
import net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteActivity;
import net.daum.android.cafe.v5.presentation.screen.view.OcafeSearchInputKeywordView;
import pa.x;
import va.h;
import xd.m;

public final class j implements a {
    public final int b;
    public final Object c;
    public final Object d;

    public j(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        Object object0 = this.d;
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                ((l)object1).invoke(new e(((f)object0).getSortOrder()));
                return L.INSTANCE;
            }
            case 1: {
                ((l)object1).invoke(((Y)object0).getText());
                return L.INSTANCE;
            }
            case 2: {
                ((l)object1).invoke(((Shot)object0));
                return L.INSTANCE;
            }
            case 3: {
                String s = ((OtableWriteActivity)object1).h().exportToJson();
                ((OtableWriteActivity)object1).i().write(((String)object0), s);
                return L.INSTANCE;
            }
            case 4: {
                ((l)object1).invoke(((OcafeSearchInputKeywordView)object0).getKeyword());
                return L.INSTANCE;
            }
            case 5: {
                c.compareAndSet(((String[])object0), 0, "", ((x)object1).e);
                Context context0 = ((x)object1).itemView.getContext();
                A.checkNotNullExpressionValue(context0, "getContext(...)");
                new m(context0, 0, 2, null).setTitle(Z0.subscribe_keyword_select).setItems(((String[])object0), new Bb.m(28, ((String[])object0), ((x)object1))).show();
                return L.INSTANCE;
            }
            default: {
                ((t)((h)object1).b).onToggleFavorite(((Cafe)object0));
                net.daum.android.cafe.external.tiara.t.click$default(Section.top, Page.my_cafe, Layer.cafe_favorite_btn, null, null, null, 56, null);
                return L.INSTANCE;
            }
        }
    }
}

