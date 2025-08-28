package U6;

import B6.c;
import B6.e;
import B6.f;
import S6.b;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.emoticon.net.response.Emoticon;
import com.kakao.emoticon.util.ScreenUtils;

public final class d extends FrameLayout {
    public d(Context context0, Emoticon emoticon0, b b0) {
        super(context0, null, 0);
        View.inflate(context0, f.emoticon_grid_view, this);
        RecyclerView recyclerView0 = (RecyclerView)this.findViewById(e.emoticon_grid);
        recyclerView0.setHasFixedSize(true);
        int v = ScreenUtils.INSTANCE.getWidth(context0);
        int v1 = context0.getResources().getDimensionPixelSize(c.emoticon_width);
        int v2 = context0.getResources().getDimensionPixelSize(c.emoticon_keyboard_grid_horizontal_space);
        recyclerView0.setLayoutManager(new GridLayoutManager(context0, (v - context0.getResources().getDimensionPixelSize(c.emoticon_keyboard_side_margin) * 2) / (v1 + v2)));
        recyclerView0.setAdapter(new com.kakao.emoticon.ui.widget.c(emoticon0, b0));
    }
}

