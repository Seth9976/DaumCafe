package r;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import k.f;

public final class M1 {
    public final ImageView mIcon1;
    public final ImageView mIcon2;
    public final ImageView mIconRefine;
    public final TextView mText1;
    public final TextView mText2;

    public M1(View view0) {
        super();
        this.mText1 = (TextView)view0.findViewById(0x1020014);
        this.mText2 = (TextView)view0.findViewById(0x1020015);
        this.mIcon1 = (ImageView)view0.findViewById(0x1020007);
        this.mIcon2 = (ImageView)view0.findViewById(0x1020008);
        this.mIconRefine = (ImageView)view0.findViewById(f.edit_query);
    }
}

