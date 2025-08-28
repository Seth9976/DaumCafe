package ld;

import U7.l;
import U7.p;
import U7.q;
import Vc.j;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.recyclerview.widget.s;
import java.util.List;
import ka.b;
import ka.c;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import net.daum.android.cafe.activity.cafe.home.n;
import net.daum.android.cafe.activity.cafe.home.o;
import net.daum.android.cafe.activity.myfeed.subscribe.k;
import net.daum.android.cafe.activity.profile.ProfileActivityViewModel;
import net.daum.android.cafe.activity.profile.ProfileArticleFragment;
import net.daum.android.cafe.activity.profile.entity.ProfileTab;
import net.daum.android.cafe.extension.d;
import net.daum.android.cafe.extension.f;
import net.daum.android.cafe.extension.g;
import net.daum.android.cafe.extension.h;
import net.daum.android.cafe.model.bookmark.TagBookmark;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.OtablePopularPost;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class e implements l {
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public e(int v, Object object0, Object object1, Object object2, Object object3) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        this.e = object2;
        this.f = object3;
        super();
    }

    public e(l l0, Object object0, l l1, l l2, int v) {
        this.b = v;
        this.c = l0;
        this.f = object0;
        this.d = l1;
        this.e = l2;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        String s1;
        Object object1 = this.f;
        Object object2 = this.e;
        Object object3 = this.d;
        Object object4 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((h)object0), "it");
                if(((h)object0) instanceof net.daum.android.cafe.extension.e) {
                    ((l)object4).invoke(((LatestPost)object1));
                    return L.INSTANCE;
                }
                if(((h)object0) instanceof d) {
                    ((l)object3).invoke(((LatestPost)object1));
                    return L.INSTANCE;
                }
                if(((h)object0) instanceof f) {
                    ((l)object2).invoke(((LatestPost)object1));
                }
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((h)object0), "it");
                if(((h)object0) instanceof g) {
                    ((l)object4).invoke(((OtablePopularPost)object1).getPostId());
                    return L.INSTANCE;
                }
                if(((h)object0) instanceof d) {
                    ((l)object3).invoke(((OtablePopularPost)object1));
                    return L.INSTANCE;
                }
                if(((h)object0) instanceof f) {
                    ((l)object2).invoke(((OtablePopularPost)object1));
                }
                return L.INSTANCE;
            }
            case 2: {
                switch(o.$EnumSwitchMapping$0[((n)object4).getType().ordinal()]) {
                    case 1: {
                        ((Ref.ObjectRef)object3).element = (String)object0;
                        break;
                    }
                    case 2: {
                        ((Ref.ObjectRef)object2).element = (String)object0;
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                ((p)object1).invoke(((Ref.ObjectRef)object3).element, ((Ref.ObjectRef)object2).element);
                return L.INSTANCE;
            }
            case 3: {
                ((c)object4).submitTagString((((TagBookmark)object0) == null ? null : ((TagBookmark)object0).getTagString()));
                String s = "";
                if(((TagBookmark)object0) == null) {
                    s1 = "";
                }
                else {
                    s1 = ((TagBookmark)object0).getTagString();
                    if(s1 == null) {
                        s1 = "";
                    }
                }
                ((b)object3).setTagString(s1);
                if(((TagBookmark)object0) != null) {
                    String s2 = ((TagBookmark)object0).getTagString();
                    if(s2 != null) {
                        s = s2;
                    }
                }
                ((ka.f)object2).setTagString(s);
                ((s)object1).notifyDataSetChanged();
                return L.INSTANCE;
            }
            case 4: {
                int v = ((ProfileArticleFragment)object4).l().getTotalSize();
                boolean z = ((List)object0).size() < v;
                if(z) {
                    ((Md.c)object3).setIgnorePosition(h0.mutableListOf(new Integer[]{((List)object0).size()}));
                }
                else {
                    ((Md.c)object3).clearIgnorePosition();
                }
                ((Ja.c)object2).submitList(((List)object0), new k(((Ld.e)object1), z, 1));
                ((ProfileActivityViewModel)((ProfileArticleFragment)object4).h.getValue()).updateTabCount(ProfileTab.ARTICLE, v);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((LazyListScope)object0), "$this$LazyColumn");
                if(((q)object4) != null) {
                    LazyListScope.item$default(((LazyListScope)object0), null, null, androidx.compose.runtime.internal.b.composableLambdaInstance(0x2B4A02F, true, new j(((q)object4), 1)), 3, null);
                }
                if(((ErrorLayoutType)object3) == null) {
                    Object object5 = ((CafeAsyncState)object2).getData();
                    if(object5 != null) {
                        ((p)object1).invoke(((LazyListScope)object0), object5);
                    }
                }
                return L.INSTANCE;
            }
        }
    }
}

