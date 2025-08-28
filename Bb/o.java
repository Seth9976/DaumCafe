package Bb;

import android.graphics.drawable.Drawable;
import java.util.function.Consumer;
import net.daum.android.cafe.activity.write.memo.view.WriteEditorImageView;

public final class o implements Consumer {
    public final int b;
    public final WriteEditorImageView c;

    public o(WriteEditorImageView writeEditorImageView0, int v) {
        this.b = v;
        this.c = writeEditorImageView0;
        super();
    }

    @Override
    public final void accept(Object object0) {
        WriteEditorImageView writeEditorImageView0 = this.c;
        switch(this.b) {
            case 0: {
                writeEditorImageView0.setImageDrawable(((Drawable)object0));
                writeEditorImageView0.setLayoutHeight(((Drawable)object0));
                return;
            }
            case 1: {
                int v1 = writeEditorImageView0.d;
                if(v1 != 0) {
                    writeEditorImageView0.setImageResource(v1);
                }
                return;
            }
            case 2: {
                writeEditorImageView0.setImageDrawable(((Drawable)object0));
                return;
            }
            default: {
                int v = writeEditorImageView0.d;
                if(v != 0) {
                    writeEditorImageView0.setImageResource(v);
                }
            }
        }
    }
}

