package net.daum.android.cafe.external.retrofit.converter.gson;

import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.i;
import com.google.gson.k;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.notice.cafeaction.adapter.NoticeCafeItemType;
import net.daum.android.cafe.model.mynotice.NoticeCafeAction;
import net.daum.android.cafe.model.mynotice.NoticeCafeItemCompat;
import net.daum.android.cafe.model.mynotice.NoticeCafeItemUnknown;
import net.daum.android.cafe.model.mynotice.NoticeNewComment;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0006\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u000BH\u0016¨\u0006\f"}, d2 = {"Lnet/daum/android/cafe/external/retrofit/converter/gson/MyNoticeListCompatAdapter;", "Lcom/google/gson/JsonDeserializer;", "Lnet/daum/android/cafe/model/mynotice/NoticeCafeItemCompat;", "<init>", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyNoticeListCompatAdapter implements h {
    public static final int $stable;

    public MyNoticeListCompatAdapter() {
        super();
    }

    @Override  // com.google.gson.h
    public Object deserialize(i i0, Type type0, g g0) {
        return this.deserialize(i0, type0, g0);
    }

    public NoticeCafeItemCompat deserialize(i i0, Type type0, g g0) {
        A.checkNotNullParameter(i0, "json");
        A.checkNotNullParameter(type0, "typeOfT");
        A.checkNotNullParameter(g0, "context");
        k k0 = i0.getAsJsonObject();
        if(k0.has("category")) {
            String s = k0.get("category").getAsString();
            if(A.areEqual(s, NoticeCafeItemType.NEW_ARTICLE.getKey())) {
                Object object0 = ((com.google.gson.internal.bind.k)g0).deserialize(i0, NoticeNewComment.class);
                A.checkNotNullExpressionValue(object0, "deserialize(...)");
                return (NoticeCafeItemCompat)object0;
            }
            if(A.areEqual(s, NoticeCafeItemType.ACTIVITY.getKey())) {
                Object object1 = ((com.google.gson.internal.bind.k)g0).deserialize(i0, NoticeCafeAction.class);
                A.checkNotNullExpressionValue(object1, "deserialize(...)");
                return (NoticeCafeItemCompat)object1;
            }
            return new NoticeCafeItemUnknown();
        }
        return new NoticeCafeItemUnknown();
    }
}

