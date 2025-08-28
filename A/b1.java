package a;

import U7.a;
import U7.l;
import a2.b;
import com.kakao.kandinsky.KandinskyActivity;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.selector.SelectorEvent.SingleSelector;
import com.kakao.kandinsky.selector.SelectorImageDate;
import com.kakao.kdtracker.KDTracker;
import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.Lambda;

public final class b1 extends Lambda implements a {
    public final KandinskyActivity a;
    public final l b;
    public final b c;

    public b1(KandinskyActivity kandinskyActivity0, l l0, b b0) {
        this.a = kandinskyActivity0;
        this.b = l0;
        this.c = b0;
        super(0);
    }

    @Override  // U7.a
    public final Object invoke() {
        this.a.k = null;
        KDTracker.clickEvent$default(KDTracker.INSTANCE, "imagelist", null, null, null, 14, null);
        l l0 = this.b;
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this.c.f, 10));
        int v = 0;
        for(Object object0: this.c.f) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            arrayList0.add(new SelectorImageDate(v, ((KDPhoto)object0).getOriginalUri(), ((KDPhoto)object0).isEdited()));
            ++v;
        }
        a1 a10 = new a1(this.c);
        l0.invoke(new SingleSelector(arrayList0, this.c.g, a10));
        return L.INSTANCE;
    }
}

