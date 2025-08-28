package net.daum.android.cafe.activity.photo;

import android.content.Context;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.Z0;

public final class d {
    public d(s s0) {
        super();
    }

    public final GetPhotoDialog.Item getItem(int v) {
        return GetPhotoDialog.Item.values()[v];
    }

    public final String[] getNames(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = context0.getString(Z0.GetPhotoDialog_item_pick);
        A.checkNotNullExpressionValue(s, "getString(...)");
        String s1 = context0.getString(Z0.GetPhotoDialog_item_delete);
        A.checkNotNullExpressionValue(s1, "getString(...)");
        return new String[]{s, s1};
    }

    public final String[] getNamesWithRandom(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = context0.getString(Z0.GetPhotoDialog_item_pick);
        A.checkNotNullExpressionValue(s, "getString(...)");
        String s1 = context0.getString(Z0.GetPhotoDialog_item_random);
        A.checkNotNullExpressionValue(s1, "getString(...)");
        return new String[]{s, s1};
    }

    public final String[] getNamesWithoutDelete(Context context0) {
        A.checkNotNullParameter(context0, "context");
        String s = context0.getString(Z0.GetPhotoDialog_item_pick);
        A.checkNotNullExpressionValue(s, "getString(...)");
        return new String[]{s};
    }
}

