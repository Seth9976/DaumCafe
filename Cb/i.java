package Cb;

import Bb.v;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.RelativeLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.write.memo.view.WriteEditorImageView;
import net.daum.android.cafe.model.write.WritableData;
import zb.b;

public abstract class i extends RelativeLayout implements a, View.OnClickListener {
    public WriteEditorImageView b;
    public zb.a c;

    public i(Context context0) {
        super(context0);
        this.b(context0);
    }

    public i(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.b(context0);
    }

    public i(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b(context0);
    }

    public abstract void a(Context arg1);

    public final void b(Context context0) {
        this.a(context0);
        this.d();
        this.findViewById(T0.view_write_editor_empty_view).setOnClickListener(this);
        this.findViewById(T0.view_write_editor_upper_empty_view).setOnClickListener(this);
    }

    public abstract void c(WritableData arg1, b arg2);

    public abstract void d();

    public abstract DialogInterface.OnClickListener getOnClickListener();

    @Override  // Cb.a
    public abstract WritableData getWritableData();

    @Override  // Cb.a
    public void initWritable(WritableData writableData0, b b0) {
        if(b0 instanceof zb.a) {
            this.c = (zb.a)b0;
        }
        this.c(writableData0, b0);
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        int v = view0.getId();
        if(v == T0.view_write_editor_empty_view) {
            zb.a a0 = this.c;
            if(a0 != null) {
                ((v)a0).onEmptySpaceClick(this, false);
            }
        }
        else if(v == T0.view_write_editor_upper_empty_view) {
            zb.a a1 = this.c;
            if(a1 != null) {
                ((v)a1).onEmptySpaceClick(this, true);
            }
        }
    }

    @Override  // Cb.a
    public void setImageByVisibility(Rect rect0) {
        this.b.setImageByVisibility();
    }
}

