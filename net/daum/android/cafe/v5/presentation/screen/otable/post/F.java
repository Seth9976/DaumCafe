package net.daum.android.cafe.v5.presentation.screen.otable.post;

import Ib.F0;
import U7.p;
import android.os.Bundle;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import java.util.ArrayList;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlinx.serialization.internal.I0;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.v5.presentation.model.Shot.Normal;
import net.daum.android.cafe.v5.presentation.model.Shot.User;
import net.daum.android.cafe.v5.presentation.model.Shots;

public final class f implements p {
    public final int b;
    public final Object c;

    public f(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        Object object2 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((String)object0), "<unused var>");
            A.checkNotNullParameter(((Bundle)object1), "bundle");
            Shots shots0 = (Shots)y.getParcelableCompat(((Bundle)object1), "SHOTS", Shots.class);
            if(shots0 != null) {
                ((OtablePostFragment)object2).getClass();
                a a0 = b.Default;
                Iterable iterable0 = shots0.getShots();
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
                for(Object object3: iterable0) {
                    arrayList0.add(((Normal)object3).getName());
                }
                a0.getSerializersModule();
                String s = a0.encodeToString(new kotlinx.serialization.internal.f(I0.INSTANCE), arrayList0);
                a a1 = b.Default;
                Iterable iterable1 = shots0.getUserShots();
                ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
                for(Object object4: iterable1) {
                    arrayList1.add(((User)object4).getName());
                }
                a1.getSerializersModule();
                String s1 = a1.encodeToString(new kotlinx.serialization.internal.f(I0.INSTANCE), arrayList1);
                F0 f00 = ((OtablePostFragment)object2).v;
                if(f00 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                    f00 = null;
                }
                f00.wvPost.loadScript("shotListRenderer.renderShotList(" + s + ", " + s1 + ")");
            }
            return L.INSTANCE;
        }
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        String s2 = ((OcafePostFavoriteGuidePopupComposeView)object2).getTableName();
        boolean z = ((s)(((o)object0))).changedInstance(((OcafePostFavoriteGuidePopupComposeView)object2));
        Object object5 = ((s)(((o)object0))).rememberedValue();
        if(z || object5 == o.Companion.getEmpty()) {
            object5 = new g(((OcafePostFavoriteGuidePopupComposeView)object2), 0);
            ((s)(((o)object0))).updateRememberedValue(object5);
        }
        boolean z1 = ((s)(((o)object0))).changedInstance(((OcafePostFavoriteGuidePopupComposeView)object2));
        Object object6 = ((s)(((o)object0))).rememberedValue();
        if(z1 || object6 == o.Companion.getEmpty()) {
            object6 = new g(((OcafePostFavoriteGuidePopupComposeView)object2), 1);
            ((s)(((o)object0))).updateRememberedValue(object6);
        }
        w.OcafePostFavoriteGuidePopupScreen(null, s2, ((U7.a)object5), ((U7.a)object6), ((s)(((o)object0))), 0, 1);
        return L.INSTANCE;
    }
}

