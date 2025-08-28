package com.kakao.keditor.plugin.pluginspec.codeblock.editor.view;

import Z7.B;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.Spanned;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup.LayoutParams;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.kakao.keditor.plugin.R.color;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;
import kotlin.text.Regex;
import kotlin.text.T;
import kotlin.text.x;
import r.G;
import w0.t;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001EB\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\u000F\u0010\u000B\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\r\u001A\u00020\nH\u0002\u00A2\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001A\u00020\n2\u0006\u0010\u000F\u001A\u00020\u000EH\u0014\u00A2\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001A\u00020\u00142\b\u0010\u0013\u001A\u0004\u0018\u00010\u0012H\u0016\u00A2\u0006\u0004\b\u0015\u0010\u0016R*\u0010\u0018\u001A\u00020\u00062\u0006\u0010\u0017\u001A\u00020\u00068\u0006@FX\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001A\u0004\b\u001A\u0010\u001B\"\u0004\b\u001C\u0010\u001DR*\u0010\u001E\u001A\u00020\u00062\u0006\u0010\u0017\u001A\u00020\u00068\u0006@FX\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\u001E\u0010\u0019\u001A\u0004\b\u001F\u0010\u001B\"\u0004\b \u0010\u001DR\"\u0010\"\u001A\u00020!8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b\"\u0010#\u001A\u0004\b$\u0010%\"\u0004\b&\u0010\'R*\u0010(\u001A\u00020\u00062\u0006\u0010\u0017\u001A\u00020\u00068\u0006@FX\u0086\u000E\u00A2\u0006\u0012\n\u0004\b(\u0010\u0019\u001A\u0004\b)\u0010\u001B\"\u0004\b*\u0010\u001DR*\u0010+\u001A\u00020!2\u0006\u0010\u0017\u001A\u00020!8\u0006@FX\u0086\u000E\u00A2\u0006\u0012\n\u0004\b+\u0010#\u001A\u0004\b,\u0010%\"\u0004\b-\u0010\'R*\u0010.\u001A\u00020!2\u0006\u0010\u0017\u001A\u00020!8\u0006@FX\u0086\u000E\u00A2\u0006\u0012\n\u0004\b.\u0010#\u001A\u0004\b/\u0010%\"\u0004\b0\u0010\'R\u0016\u00102\u001A\u0002018\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001A\u0002048\u0002@\u0002X\u0082.\u00A2\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001A\u0002078\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010;\u001A\u00020:8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010=\u001A\u00020\u00068\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b=\u0010\u0019R\u0014\u0010?\u001A\u00020>8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b?\u0010@R\u0011\u0010D\u001A\u00020A8F\u00A2\u0006\u0006\u001A\u0004\bB\u0010C\u00A8\u0006F"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/view/CodeEditScrollView;", "Landroid/widget/ScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "createChildViews", "()V", "addChildViews", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "value", "lineNumberPaddingLeft", "I", "getLineNumberPaddingLeft", "()I", "setLineNumberPaddingLeft", "(I)V", "lineNumberPaddingRight", "getLineNumberPaddingRight", "setLineNumberPaddingRight", "", "lineNumberOpacity", "F", "getLineNumberOpacity", "()F", "setLineNumberOpacity", "(F)V", "textColor", "getTextColor", "setTextColor", "textSize", "getTextSize", "setTextSize", "lineSpacingExtra", "getLineSpacingExtra", "setLineSpacingExtra", "Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/view/CodeEditScrollView$CodeEditText;", "_codeEditText", "Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/view/CodeEditScrollView$CodeEditText;", "Landroid/widget/HorizontalScrollView;", "_horizontalScrollView", "Landroid/widget/HorizontalScrollView;", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Paint;", "Landroid/graphics/Rect;", "lineBoundRect", "Landroid/graphics/Rect;", "tempScrollY", "Lkotlin/text/Regex;", "startSpaceRegex", "Lkotlin/text/Regex;", "Landroid/widget/EditText;", "getEditText", "()Landroid/widget/EditText;", "editText", "CodeEditText", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class CodeEditScrollView extends ScrollView {
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB!\b\u0016\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0007\u001A\u00020\u0006\u0012\u0006\u0010\n\u001A\u00020\t¢\u0006\u0004\b\u0004\u0010\u000BJ\u0019\u0010\u000F\u001A\u00020\u000E2\b\u0010\r\u001A\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000F\u0010\u0010J\u0017\u0010\u0012\u001A\u00020\u000E2\u0006\u0010\u0011\u001A\u00020\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/codeblock/editor/view/CodeEditScrollView$CodeEditText;", "Lr/G;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/text/Editable;", "editable", "", "paste", "(Landroid/text/Editable;)Z", "id", "onTextContextMenuItem", "(I)Z", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    static final class CodeEditText extends G {
        public CodeEditText(Context context0) {
            A.checkNotNullParameter(context0, "context");
            super(context0);
        }

        public CodeEditText(Context context0, AttributeSet attributeSet0) {
            A.checkNotNullParameter(context0, "context");
            A.checkNotNullParameter(attributeSet0, "attrs");
            super(context0, attributeSet0);
        }

        public CodeEditText(Context context0, AttributeSet attributeSet0, int v) {
            A.checkNotNullParameter(context0, "context");
            A.checkNotNullParameter(attributeSet0, "attrs");
            super(context0, attributeSet0, v);
        }

        @Override  // r.G
        public boolean onTextContextMenuItem(int v) {
            return v != 0x1020022 || !this.paste(this.getText()) ? super.onTextContextMenuItem(v) : true;
        }

        private final boolean paste(Editable editable0) {
            int v3;
            if(editable0 == null) {
                return false;
            }
            Object object0 = this.getContext().getSystemService("clipboard");
            A.checkNotNull(object0, "null cannot be cast to non-null type android.content.ClipboardManager");
            int v = editable0.length();
            if(this.isFocused()) {
                int v1 = this.getSelectionStart();
                int v2 = this.getSelectionEnd();
                v3 = Math.max(0, Math.min(v1, v2));
                v = Math.max(0, Math.max(v1, v2));
            }
            else {
                v3 = 0;
            }
            ClipData clipData0 = ((ClipboardManager)object0).getPrimaryClip();
            if(clipData0 != null && clipData0.getItemCount() > 0) {
                CharSequence charSequence0 = clipData0.getItemAt(0).coerceToText(this.getContext());
                Spanned spanned0 = charSequence0 instanceof Spanned ? ((Spanned)charSequence0) : null;
                if(spanned0 == null) {
                    A.checkNotNull(charSequence0);
                }
                else {
                    String s = spanned0.toString();
                    if(s == null) {
                        A.checkNotNull(charSequence0);
                    }
                    else {
                        charSequence0 = s;
                    }
                }
                editable0.replace(v3, v, charSequence0);
                return true;
            }
            return false;
        }
    }

    private CodeEditText _codeEditText;
    private HorizontalScrollView _horizontalScrollView;
    private final Rect lineBoundRect;
    private float lineNumberOpacity;
    private int lineNumberPaddingLeft;
    private int lineNumberPaddingRight;
    private float lineSpacingExtra;
    private final Paint paint;
    private final Regex startSpaceRegex;
    private int tempScrollY;
    private int textColor;
    private float textSize;

    public CodeEditScrollView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public CodeEditScrollView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public CodeEditScrollView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.lineNumberOpacity = 0.3f;
        this.textColor = 0xFF000000;
        this.textSize = 14.0f;
        this.paint = new Paint();
        this.lineBoundRect = new Rect();
        this.startSpaceRegex = new Regex("^(\\s+)");
        this.createChildViews();
        this.addChildViews();
        this.setFillViewport(true);
    }

    public CodeEditScrollView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    private final void addChildViews() {
        HorizontalScrollView horizontalScrollView0 = this._horizontalScrollView;
        CodeEditText codeEditScrollView$CodeEditText0 = null;
        if(horizontalScrollView0 == null) {
            A.throwUninitializedPropertyAccessException("_horizontalScrollView");
            horizontalScrollView0 = null;
        }
        this.addView(horizontalScrollView0);
        HorizontalScrollView horizontalScrollView1 = this._horizontalScrollView;
        if(horizontalScrollView1 == null) {
            A.throwUninitializedPropertyAccessException("_horizontalScrollView");
            horizontalScrollView1 = null;
        }
        CodeEditText codeEditScrollView$CodeEditText1 = this._codeEditText;
        if(codeEditScrollView$CodeEditText1 == null) {
            A.throwUninitializedPropertyAccessException("_codeEditText");
        }
        else {
            codeEditScrollView$CodeEditText0 = codeEditScrollView$CodeEditText1;
        }
        horizontalScrollView1.addView(codeEditScrollView$CodeEditText0);
    }

    private final void createChildViews() {
        Context context0 = this.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        CodeEditText codeEditScrollView$CodeEditText0 = new CodeEditText(context0);
        codeEditScrollView$CodeEditText0.setTypeface(Typeface.MONOSPACE);
        codeEditScrollView$CodeEditText0.setIncludeFontPadding(false);
        codeEditScrollView$CodeEditText0.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        codeEditScrollView$CodeEditText0.setGravity(0x30);
        codeEditScrollView$CodeEditText0.setMinEms(1);
        codeEditScrollView$CodeEditText0.setBackground(null);
        codeEditScrollView$CodeEditText0.setTextSize(this.textSize);
        codeEditScrollView$CodeEditText0.setPadding(0, codeEditScrollView$CodeEditText0.getPaddingBottom(), codeEditScrollView$CodeEditText0.getPaddingRight(), codeEditScrollView$CodeEditText0.getPaddingTop());
        codeEditScrollView$CodeEditText0.setTextColor(this.textColor);
        codeEditScrollView$CodeEditText0.setLineSpacing(this.lineSpacingExtra, 1.0f);
        codeEditScrollView$CodeEditText0.addTextChangedListener(new TextWatcher(codeEditScrollView$CodeEditText0) {
            final CodeEditText $it;
            private int addIndent;
            private int lineNumDiff;
            private String originalString;
            private int removeIndent;

            {
                CodeEditScrollView.this = codeEditScrollView0;
                this.$it = codeEditScrollView$CodeEditText0;
                super();
                this.originalString = "";
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
                int v5;
                this.originalString = "";
                int v = this.lineNumDiff;
                int v1 = this.addIndent;
                int v2 = this.removeIndent;
                int v3 = 0;
                this.lineNumDiff = 0;
                this.addIndent = 0;
                this.removeIndent = 0;
                if(v != 0) {
                    if(v > 0) {
                        int v4 = this.$it.getSelectionStart();
                        if(editable0 == null) {
                            v5 = 0;
                        }
                        else {
                            String s = editable0.subSequence(0, v4).toString();
                            v5 = s == null ? 0 : T.lastIndexOf$default(s, '\n', 0, false, 6, null);
                        }
                        if(v5 >= 0) {
                            v3 = v5;
                        }
                        Editable editable1 = this.$it.getText();
                        if(editable1 != null) {
                            editable1.delete(v4, v2 + v4);
                        }
                        Editable editable2 = this.$it.getText();
                        if(editable2 != null) {
                            editable2.insert(v3 + 1, N.repeat(" ", v1));
                        }
                    }
                    CodeEditScrollView.this.invalidate();
                }
                CodeEditScrollView.this.getEditText().setHint("");
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
                int v6;
                A.checkNotNullParameter(charSequence0, "s");
                this.originalString = charSequence0.toString();
                if(v1 < v2) {
                    int v3 = 0;
                    int v4 = T.lastIndexOf$default(charSequence0.subSequence(0, v).toString(), '\n', 0, false, 6, null);
                    int v5 = T.indexOf$default(charSequence0, '\n', v, false, 4, null);
                    if(v5 < 0) {
                        v5 = charSequence0.length();
                    }
                    String s = charSequence0.subSequence((v4 >= 0 ? v4 + 1 : 0), v).toString();
                    String s1 = charSequence0.subSequence(v, v5).toString();
                    x x0 = Regex.find$default(CodeEditScrollView.this.startSpaceRegex, s, 0, 2, null);
                    if(x0 == null) {
                        v6 = 0;
                    }
                    else {
                        String s2 = ((kotlin.text.A)x0).getValue();
                        v6 = s2 == null ? 0 : s2.length();
                    }
                    this.addIndent = v6;
                    x x1 = Regex.find$default(CodeEditScrollView.this.startSpaceRegex, s1, 0, 2, null);
                    if(x1 != null) {
                        String s3 = ((kotlin.text.A)x1).getValue();
                        if(s3 != null) {
                            v3 = s3.length();
                        }
                    }
                    this.removeIndent = v3;
                }
            }

            public final int getAddIndent() {
                return this.addIndent;
            }

            public final int getLineNumDiff() {
                return this.lineNumDiff;
            }

            public final String getOriginalString() {
                return this.originalString;
            }

            public final int getRemoveIndent() {
                return this.removeIndent;
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
                String s;
                A.checkNotNullParameter(charSequence0, "s");
                if(v2 > v1) {
                    s = charSequence0.subSequence(v, v2 - v1 + v).toString();
                }
                else {
                    s = this.originalString.substring(v, v1 - v2 + v);
                    A.checkNotNullExpressionValue(s, "substring(...)");
                }
                int v4 = 0;
                for(int v3 = 0; v3 < s.length(); ++v3) {
                    if(s.charAt(v3) == 10) {
                        ++v4;
                    }
                }
                if(v2 <= v1) {
                    v4 = -v4;
                }
                this.lineNumDiff = v4;
            }

            public final void setAddIndent(int v) {
                this.addIndent = v;
            }

            public final void setLineNumDiff(int v) {
                this.lineNumDiff = v;
            }

            public final void setOriginalString(String s) {
                A.checkNotNullParameter(s, "<set-?>");
                this.originalString = s;
            }

            public final void setRemoveIndent(int v) {
                this.removeIndent = v;
            }
        });
        this._codeEditText = codeEditScrollView$CodeEditText0;
        HorizontalScrollView horizontalScrollView0 = new HorizontalScrollView(this.getContext());
        horizontalScrollView0.setLayoutParams(new ViewGroup.LayoutParams(-2, -1));
        this._horizontalScrollView = horizontalScrollView0;
    }

    public final EditText getEditText() {
        EditText editText0 = this._codeEditText;
        if(editText0 == null) {
            A.throwUninitializedPropertyAccessException("_codeEditText");
            return null;
        }
        return editText0;
    }

    public final float getLineNumberOpacity() {
        return this.lineNumberOpacity;
    }

    public final int getLineNumberPaddingLeft() {
        return this.lineNumberPaddingLeft;
    }

    public final int getLineNumberPaddingRight() {
        return this.lineNumberPaddingRight;
    }

    public final float getLineSpacingExtra() {
        return this.lineSpacingExtra;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    @Override  // android.view.View
    public void onDraw(Canvas canvas0) {
        A.checkNotNullParameter(canvas0, "canvas");
        Paint paint0 = this.paint;
        CodeEditText codeEditScrollView$CodeEditText0 = this._codeEditText;
        if(codeEditScrollView$CodeEditText0 == null) {
            A.throwUninitializedPropertyAccessException("_codeEditText");
            codeEditScrollView$CodeEditText0 = null;
        }
        paint0.setTextSize(codeEditScrollView$CodeEditText0.getTextSize());
        Paint paint1 = this.paint;
        CodeEditText codeEditScrollView$CodeEditText1 = this._codeEditText;
        if(codeEditScrollView$CodeEditText1 == null) {
            A.throwUninitializedPropertyAccessException("_codeEditText");
            codeEditScrollView$CodeEditText1 = null;
        }
        paint1.setTypeface(codeEditScrollView$CodeEditText1.getTypeface());
        int v = t.getColor(this.getResources(), color.ke_color_text_code_line_number, this.getContext().getTheme());
        this.paint.setColor(v);
        Paint paint2 = this.paint;
        CodeEditText codeEditScrollView$CodeEditText2 = this._codeEditText;
        if(codeEditScrollView$CodeEditText2 == null) {
            A.throwUninitializedPropertyAccessException("_codeEditText");
            codeEditScrollView$CodeEditText2 = null;
        }
        float f = paint2.measureText(String.valueOf(codeEditScrollView$CodeEditText2.getLineCount()));
        float f1 = ((float)this.lineNumberPaddingLeft) + f;
        this.setPadding(((int)(((float)this.lineNumberPaddingRight) + f1)), this.getPaddingTop(), this.getPaddingRight(), this.getPaddingBottom());
        float f2 = this.paint.measureText("1");
        CodeEditText codeEditScrollView$CodeEditText3 = this._codeEditText;
        if(codeEditScrollView$CodeEditText3 == null) {
            A.throwUninitializedPropertyAccessException("_codeEditText");
            codeEditScrollView$CodeEditText3 = null;
        }
        float f3 = ((float)codeEditScrollView$CodeEditText3.getBaseline()) + ((float)this.getPaddingTop());
        canvas0.drawText("1", f1 - f2, f3, this.paint);
        int v1 = 1;
        while(true) {
            CodeEditText codeEditScrollView$CodeEditText4 = this._codeEditText;
            if(codeEditScrollView$CodeEditText4 == null) {
                A.throwUninitializedPropertyAccessException("_codeEditText");
                codeEditScrollView$CodeEditText4 = null;
            }
            if(v1 >= codeEditScrollView$CodeEditText4.getLineCount()) {
                break;
            }
            CodeEditText codeEditScrollView$CodeEditText5 = this._codeEditText;
            if(codeEditScrollView$CodeEditText5 == null) {
                A.throwUninitializedPropertyAccessException("_codeEditText");
                codeEditScrollView$CodeEditText5 = null;
            }
            codeEditScrollView$CodeEditText5.getLineBounds(v1, this.lineBoundRect);
            f3 += (float)this.lineBoundRect.height();
            CodeEditText codeEditScrollView$CodeEditText6 = this._codeEditText;
            if(codeEditScrollView$CodeEditText6 == null) {
                A.throwUninitializedPropertyAccessException("_codeEditText");
                codeEditScrollView$CodeEditText6 = null;
            }
            if(v1 == codeEditScrollView$CodeEditText6.getLineCount() - 1) {
                CodeEditText codeEditScrollView$CodeEditText7 = this._codeEditText;
                if(codeEditScrollView$CodeEditText7 == null) {
                    A.throwUninitializedPropertyAccessException("_codeEditText");
                    codeEditScrollView$CodeEditText7 = null;
                }
                f3 = codeEditScrollView$CodeEditText7.getLineSpacingExtra() + f3;
            }
            ++v1;
            canvas0.drawText(String.valueOf(v1), f1 - this.paint.measureText(String.valueOf(v1)), f3, this.paint);
        }
        super.onDraw(canvas0);
    }

    @Override  // android.widget.ScrollView
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        CodeEditText codeEditScrollView$CodeEditText0 = null;
        Integer integer0 = motionEvent0 == null ? null : motionEvent0.getAction();
        if(integer0 != null && ((int)integer0) == 0) {
            this.tempScrollY = this.getScrollY();
            return super.onTouchEvent(motionEvent0);
        }
        if(integer0 != null && ((int)integer0) == 1 && this.getScrollY() == this.tempScrollY) {
            CodeEditText codeEditScrollView$CodeEditText1 = this._codeEditText;
            if(codeEditScrollView$CodeEditText1 == null) {
                A.throwUninitializedPropertyAccessException("_codeEditText");
            }
            else {
                codeEditScrollView$CodeEditText0 = codeEditScrollView$CodeEditText1;
            }
            motionEvent0.setLocation(B.coerceAtLeast(motionEvent0.getX() - ((float)this.getPaddingLeft()), 0.0f), B.coerceAtLeast(motionEvent0.getY() + ((float)this.getScrollY()), 0.0f));
            codeEditScrollView$CodeEditText0.onTouchEvent(motionEvent0);
        }
        return super.onTouchEvent(motionEvent0);
    }

    public final void setLineNumberOpacity(float f) {
        this.lineNumberOpacity = f;
    }

    public final void setLineNumberPaddingLeft(int v) {
        this.lineNumberPaddingLeft = v;
        this.invalidate();
    }

    public final void setLineNumberPaddingRight(int v) {
        this.lineNumberPaddingRight = v;
        this.invalidate();
    }

    public final void setLineSpacingExtra(float f) {
        this.lineSpacingExtra = f;
        CodeEditText codeEditScrollView$CodeEditText0 = this._codeEditText;
        if(codeEditScrollView$CodeEditText0 == null) {
            A.throwUninitializedPropertyAccessException("_codeEditText");
            codeEditScrollView$CodeEditText0 = null;
        }
        codeEditScrollView$CodeEditText0.setLineSpacing(f, 1.0f);
    }

    public final void setTextColor(int v) {
        this.textColor = v;
        CodeEditText codeEditScrollView$CodeEditText0 = this._codeEditText;
        if(codeEditScrollView$CodeEditText0 == null) {
            A.throwUninitializedPropertyAccessException("_codeEditText");
            codeEditScrollView$CodeEditText0 = null;
        }
        codeEditScrollView$CodeEditText0.setTextColor(v);
    }

    public final void setTextSize(float f) {
        this.textSize = f;
        CodeEditText codeEditScrollView$CodeEditText0 = this._codeEditText;
        if(codeEditScrollView$CodeEditText0 == null) {
            A.throwUninitializedPropertyAccessException("_codeEditText");
            codeEditScrollView$CodeEditText0 = null;
        }
        codeEditScrollView$CodeEditText0.setTextSize(f);
    }
}

