package net.daum.android.cafe.activity.write.memo.widget;

import Ab.w;
import Bb.v;
import Cb.b;
import Cb.c;
import Cb.d;
import android.content.Context;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.EditText;
import android.widget.RelativeLayout;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.write.WritableContent;
import net.daum.android.cafe.model.write.WritableData;
import net.daum.android.cafe.util.z;

public class WriteEditorContentLayout extends RelativeLayout implements b, TextWatcher {
    public WriteEditorEditText b;
    public WritableContent c;
    public d d;
    public static final int e;

    public WriteEditorContentLayout(Context context0) {
        super(context0);
        this.a(context0);
    }

    public WriteEditorContentLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.a(context0);
        this.b.setHint(Z0.WriteFragment_content_edit_hint_short);
    }

    public WriteEditorContentLayout(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.a(context0);
        this.b.setHint(Z0.WriteFragment_content_edit_hint_short);
    }

    public final void a(Context context0) {
        LayoutInflater.from(context0).inflate(V0.view_write_editor_content, this, true);
        WriteEditorEditText writeEditorEditText0 = (WriteEditorEditText)this.findViewById(T0.view_write_editor_content);
        this.b = writeEditorEditText0;
        writeEditorEditText0.addTextChangedListener(this);
        this.b.setOnKeyListener(new c(this, 0));
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        d d0 = this.d;
        if(d0 != null) {
            ((v)d0).afterTextChanged(this.b);
        }
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    public EditText getContentEditText() {
        return this.b;
    }

    @Override  // Cb.b
    public WritableData getWritableData() {
        this.c.setContent(this.b.getText().toString());
        return this.c;
    }

    @Override  // Cb.b
    public void initWritable(WritableData writableData0, zb.b b0) {
        this.c = (WritableContent)writableData0;
        String s = ((WritableContent)writableData0).getContent();
        if(z.isNotEmpty(s)) {
            this.b.setText(Html.fromHtml(w.replaceNewLineCharToTag(s)));
            if(this.b.length() > 0) {
                this.b.setSelection(this.b.length() - 1);
            }
        }
        if(b0 instanceof d) {
            this.d = (d)b0;
            this.b.setOnEditTextCallback(((d)b0));
        }
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

