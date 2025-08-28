package net.daum.android.cafe.external.editor;

import android.content.Context;
import android.content.Intent;
import androidx.compose.animation.j0;
import com.kakao.kandinsky.history.KPhotoKey;
import com.kakao.kandinsky.launcher.KandinskyContract;
import com.kakao.kandinsky.launcher.KandinskyInput;
import com.kakao.kandinsky.launcher.KandinskyOutputItem;
import com.kakao.keditor.kfont.R.font;
import com.kakao.kphotopicker.PhotoEditor;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.t;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.v5.domain.feature.o;

public final class e implements PhotoEditor {
    public static final int $stable;
    public static final c Companion;
    public final KandinskyContract a;
    public final e0 b;

    static {
        e.Companion = new c(null);
        e.$stable = 8;
    }

    public e(V v0, o o0) {
        A.checkNotNullParameter(v0, "scope");
        A.checkNotNullParameter(o0, "signatureFeature");
        super();
        this.a = new KandinskyContract();
        this.b = j.stateIn(new d(o0.get()), v0, c0.Companion.getEagerly(), "Cafe");
    }

    @Override  // com.kakao.kphotopicker.PhotoEditor
    public Intent newIntent(Context context0, List list0, String s) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(list0, "imagePaths");
        A.checkNotNullParameter(s, "outDirPath");
        Iterable iterable0 = h0.emptyList();
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(j0.h(iterable0, 10, 16));
        for(Object object0: iterable0) {
            linkedHashMap0.put(((KPhotoKey)object0).getUri(), object0);
        }
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(j0.h(list0, 10, 16));
        for(Object object1: list0) {
            linkedHashMap1.put(object1, ((KPhotoKey)linkedHashMap0.get(((String)object1))));
        }
        KandinskyInput kandinskyInput0 = new KandinskyInput(true, 0, linkedHashMap1, ((String)this.b.getValue()), true, G0.mapOf(new Pair[]{t.to("본고딕R", font.bon_gothic_r), t.to("본고딕L", font.bon_gothic_l), t.to("나눔고딕", font.nanum_gothic), t.to("본명조", font.bon_myungjo)}), h0.emptyList(), null, 0x80, null);
        return this.a.createIntent(context0, kandinskyInput0);
    }

    @Override  // com.kakao.kphotopicker.PhotoEditor
    public Map onActivityResult(int v, Intent intent0) {
        String s1;
        Map map0 = this.a.parseResult(v, intent0).getOutput();
        Map map1 = new LinkedHashMap(F0.mapCapacity(map0.size()));
        for(Object object0: map0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            Object object1 = map$Entry0.getKey();
            KandinskyOutputItem kandinskyOutputItem0 = (KandinskyOutputItem)map$Entry0.getValue();
            if(kandinskyOutputItem0 == null) {
                s1 = (String)map$Entry0.getKey();
            }
            else {
                String s = kandinskyOutputItem0.getResultBitmap();
                if(s != null) {
                    s1 = s;
                }
            }
            map1.put(object1, s1);
        }
        return map1;
    }
}

