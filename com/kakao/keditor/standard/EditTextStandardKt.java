package com.kakao.keditor.standard;

import U7.l;
import U7.p;
import U7.q;
import U7.r;
import Z7.B;
import Z7.n;
import android.content.Context;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.plugin.attrs.text.ParagraphStyle;
import com.kakao.keditor.plugin.attrs.text.SpanRange;
import com.kakao.keditor.plugin.attrs.text.spans.KeURLSpan;
import com.kakao.keditor.plugin.attrs.text.spans.Selection;
import com.kakao.keditor.plugin.attrs.text.spans.SpanUtil;
import com.kakao.keditor.plugin.common.LinkFormDialog.Companion;
import com.kakao.keditor.plugin.common.LinkFormDialog;
import com.kakao.keditor.plugin.itemspec.KeditorBridge;
import com.kakao.keditor.plugin.itemspec.paragraph.ParagraphItem;
import com.kakao.keditor.plugin.itemspec.paragraph.TextItem;
import com.kakao.keditor.util.SimpleTextWatcher;
import com.kakao.keditor.widget.KeditorEditText.SelectionChangeListener;
import com.kakao.keditor.widget.KeditorEditText;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.text.T;
import l.w;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001AO\u0010\t\u001A\u00020\u0006*\u00020\u00002<\u0010\t\u001A8\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004j\u0004\u0018\u0001`\u00070\u0001j\u0002`\b\u00A2\u0006\u0004\b\t\u0010\n\u001A3\u0010\u0011\u001A\u00020\u0006*\u00020\u000B2\u0006\u0010\f\u001A\u00020\u00032\u0006\u0010\r\u001A\u00020\u00032\u0006\u0010\u000F\u001A\u00020\u000E2\b\b\u0002\u0010\u0010\u001A\u00020\u0003\u00A2\u0006\u0004\b\u0011\u0010\u0012\u001A\u001C\u0010\u0015\u001A\u00020\u0006*\u00020\u000B2\u0006\u0010\u0014\u001A\u00020\u0013H\u0086\u0004\u00A2\u0006\u0004\b\u0015\u0010\u0016\u001A?\u0010\u001D\u001A\u00020\u0006*\u00020\u000B2\u0006\u0010\u0018\u001A\u00020\u00172\u0006\u0010\u001A\u001A\u00020\u00192\u001C\b\u0002\u0010\u001C\u001A\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001B\u00A2\u0006\u0004\b\u001D\u0010\u001E\u001A\u001C\u0010!\u001A\u00020\u0006*\u00020\u000B2\u0006\u0010 \u001A\u00020\u001FH\u0086\u0004\u00A2\u0006\u0004\b!\u0010\"\u001A\u001C\u0010#\u001A\u00020\u0006*\u00020\u000B2\u0006\u0010 \u001A\u00020\u001FH\u0086\u0004\u00A2\u0006\u0004\b#\u0010\"\u001A\u001C\u0010%\u001A\u00020\u0006*\u00020\u000B2\u0006\u0010 \u001A\u00020$H\u0086\u0004\u00A2\u0006\u0004\b%\u0010&\u001A\u001C\u0010\'\u001A\u00020\u0006*\u00020\u000B2\u0006\u0010 \u001A\u00020$H\u0086\u0004\u00A2\u0006\u0004\b\'\u0010&\u001A\u0011\u0010)\u001A\u00020\u0006*\u00020(\u00A2\u0006\u0004\b)\u0010*\u001A3\u0010.\u001A\u00020\u0006*\u00020\u00002\u001E\u0010-\u001A\u001A\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060+H\u0000\u00A2\u0006\u0004\b.\u0010/\u001A#\u00104\u001A\u000203*\u00020\u00002\u0006\u00101\u001A\u0002002\u0006\u00102\u001A\u00020\u0003H\u0000\u00A2\u0006\u0004\b4\u00105\u001A#\u00108\u001A\u000200*\u00020\u00002\u0006\u00106\u001A\u00020\u00032\u0006\u00107\u001A\u00020\u0003H\u0000\u00A2\u0006\u0004\b8\u00109\u001A\u0019\u0010<\u001A\u00020\u0006*\u00020:2\u0006\u0010;\u001A\u00020\u0002\u00A2\u0006\u0004\b<\u0010=\u00A8\u0006>"}, d2 = {"Landroid/widget/EditText;", "Lkotlin/Function4;", "", "", "Lkotlin/Function1;", "Landroid/text/Editable;", "Lkotlin/L;", "Lcom/kakao/keditor/delegate/AfterTextChanged;", "Lcom/kakao/keditor/delegate/OnTextChanged;", "onTextChanged", "(Landroid/widget/EditText;LU7/r;)V", "Lcom/kakao/keditor/widget/KeditorEditText;", "start", "end", "", "url", "cursorOffset", "addUrlSpan", "(Lcom/kakao/keditor/widget/KeditorEditText;IILjava/lang/String;I)V", "Lcom/kakao/keditor/plugin/attrs/text/ParagraphStyle;", "paragraphStyle", "applyParagraphStyle", "(Lcom/kakao/keditor/widget/KeditorEditText;Lcom/kakao/keditor/plugin/attrs/text/ParagraphStyle;)V", "Lcom/kakao/keditor/plugin/itemspec/KeditorBridge;", "itemSpec", "Landroid/view/View;", "root", "Lkotlin/Function2;", "additional", "applyDefaultOnSelectionChanged", "(Lcom/kakao/keditor/widget/KeditorEditText;Lcom/kakao/keditor/plugin/itemspec/KeditorBridge;Landroid/view/View;LU7/p;)V", "Lcom/kakao/keditor/plugin/itemspec/paragraph/TextItem;", "item", "restoreFocus", "(Lcom/kakao/keditor/widget/KeditorEditText;Lcom/kakao/keditor/plugin/itemspec/paragraph/TextItem;)V", "applyAlignment", "Lcom/kakao/keditor/plugin/itemspec/paragraph/ParagraphItem;", "applyText", "(Lcom/kakao/keditor/widget/KeditorEditText;Lcom/kakao/keditor/plugin/itemspec/paragraph/ParagraphItem;)V", "applyPendingStyle", "Landroid/widget/TextView;", "applyCustomFont", "(Landroid/widget/TextView;)V", "Lkotlin/Function3;", "Landroid/text/style/CharacterStyle;", "applyStyle", "openLinkDialog", "(Landroid/widget/EditText;LU7/q;)V", "Lcom/kakao/keditor/plugin/attrs/text/spans/KeURLSpan;", "urlSpan", "position", "Lcom/kakao/keditor/plugin/attrs/text/SpanRange;", "getURLSpanRange", "(Landroid/widget/EditText;Lcom/kakao/keditor/plugin/attrs/text/spans/KeURLSpan;I)Lcom/kakao/keditor/plugin/attrs/text/SpanRange;", "startIndex", "endIndex", "getURLSpan", "(Landroid/widget/EditText;II)Lcom/kakao/keditor/plugin/attrs/text/spans/KeURLSpan;", "Landroid/text/SpannableStringBuilder;", "text", "appendWithoutExpandingSpans", "(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;)V", "keditor_release"}, k = 2, mv = {1, 9, 0}, xi = 0x30)
public final class EditTextStandardKt {
    public static final void addUrlSpan(KeditorEditText keditorEditText0, int v, int v1, String s, int v2) {
        A.checkNotNullParameter(keditorEditText0, "<this>");
        A.checkNotNullParameter(s, "url");
        int v3 = keditorEditText0.getSelectionEnd();
        keditorEditText0.setSelection(v, v1);
        KeditorEditText.requestSetStyleSpan$default(keditorEditText0, new KeURLSpan(s, null, null, 6, null), null, null, 6, null);
        keditorEditText0.setSelection(v3 + v2);
    }

    public static void addUrlSpan$default(KeditorEditText keditorEditText0, int v, int v1, String s, int v2, int v3, Object object0) {
        if((v3 & 8) != 0) {
            v2 = 0;
        }
        EditTextStandardKt.addUrlSpan(keditorEditText0, v, v1, s, v2);
    }

    public static final void appendWithoutExpandingSpans(SpannableStringBuilder spannableStringBuilder0, CharSequence charSequence0) {
        A.checkNotNullParameter(spannableStringBuilder0, "<this>");
        A.checkNotNullParameter(charSequence0, "text");
        Selection selection0 = new Selection(spannableStringBuilder0.length() - 1, spannableStringBuilder0.length());
        for(Object object0: SpanUtil.INSTANCE.getSpans(spannableStringBuilder0, selection0)) {
            CharacterStyle characterStyle0 = SpanUtil.INSTANCE.newSpan(((CharacterStyle)object0));
            int v = spannableStringBuilder0.getSpanStart(((CharacterStyle)object0));
            int v1 = spannableStringBuilder0.getSpanEnd(((CharacterStyle)object0));
            spannableStringBuilder0.removeSpan(((CharacterStyle)object0));
            spannableStringBuilder0.setSpan(characterStyle0, v, v1, 33);
        }
        spannableStringBuilder0.append(charSequence0);
        SpanUtil.INSTANCE.updateRangeFlag(spannableStringBuilder0);
    }

    public static final void applyAlignment(KeditorEditText keditorEditText0, TextItem textItem0) {
        A.checkNotNullParameter(keditorEditText0, "<this>");
        A.checkNotNullParameter(textItem0, "item");
        textItem0.getAlignment().into(keditorEditText0);
    }

    public static final void applyCustomFont(TextView textView0) {
        A.checkNotNullParameter(textView0, "<this>");
        textView0.setTypeface(Keditor.INSTANCE.getCustomFont());
    }

    public static final void applyDefaultOnSelectionChanged(KeditorEditText keditorEditText0, KeditorBridge keditorBridge0, View view0, p p0) {
        A.checkNotNullParameter(keditorEditText0, "<this>");
        A.checkNotNullParameter(keditorBridge0, "itemSpec");
        A.checkNotNullParameter(view0, "root");
        keditorEditText0.setOnSelectionChanged(new SelectionChangeListener(keditorBridge0, view0, p0) {
            final p $additional;
            final KeditorBridge $itemSpec;
            final View $root;

            {
                this.$itemSpec = keditorBridge0;
                this.$root = view0;
                this.$additional = p0;
                super();
            }

            @Override  // com.kakao.keditor.widget.KeditorEditText$SelectionChangeListener
            public void selectedChanged(KeditorEditText keditorEditText0, int v, int v1) {
                A.checkNotNullParameter(keditorEditText0, "editText");
                com.kakao.keditor.standard.EditTextStandardKt.applyDefaultOnSelectionChanged.1.selectedChanged.1 editTextStandardKt$applyDefaultOnSelectionChanged$1$selectedChanged$10 = new l(v1) {
                    final int $end;
                    final int $start;

                    {
                        this.$start = v;
                        this.$end = v1;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((TextItem)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(TextItem textItem0) {
                        A.checkNotNullParameter(textItem0, "it");
                        if(!textItem0.getHasPendingFocus()) {
                            textItem0.setSelectionStart(this.$start);
                            textItem0.setSelectionEnd(this.$end);
                        }
                    }
                };
                this.$itemSpec.ifFoundItem(this.$root, editTextStandardKt$applyDefaultOnSelectionChanged$1$selectedChanged$10);
                p p0 = this.$additional;
                if(p0 != null) {
                    p0.invoke(v, v1);
                }
            }
        });
    }

    public static void applyDefaultOnSelectionChanged$default(KeditorEditText keditorEditText0, KeditorBridge keditorBridge0, View view0, p p0, int v, Object object0) {
        if((v & 4) != 0) {
            p0 = null;
        }
        EditTextStandardKt.applyDefaultOnSelectionChanged(keditorEditText0, keditorBridge0, view0, p0);
    }

    public static final void applyParagraphStyle(KeditorEditText keditorEditText0, ParagraphStyle paragraphStyle0) {
        A.checkNotNullParameter(keditorEditText0, "<this>");
        A.checkNotNullParameter(paragraphStyle0, "paragraphStyle");
        keditorEditText0.setTextSize(2, ((float)paragraphStyle0.getFontSize()));
        keditorEditText0.setLineSpacing(paragraphStyle0.getLineHeight(), 1.0f);
    }

    public static final void applyPendingStyle(KeditorEditText keditorEditText0, ParagraphItem paragraphItem0) {
        A.checkNotNullParameter(keditorEditText0, "<this>");
        A.checkNotNullParameter(paragraphItem0, "item");
        CharacterStyle characterStyle0 = paragraphItem0.getPendingStyle();
        if(characterStyle0 != null) {
            KeditorEditText.requestSetStyleSpan$default(keditorEditText0, characterStyle0, null, null, 6, null);
            paragraphItem0.consumePendingStyle();
        }
    }

    public static final void applyText(KeditorEditText keditorEditText0, ParagraphItem paragraphItem0) {
        A.checkNotNullParameter(keditorEditText0, "<this>");
        A.checkNotNullParameter(paragraphItem0, "item");
        keditorEditText0.setText(paragraphItem0.getText());
        keditorEditText0.setSelection(B.coerceIn(paragraphItem0.getSelectionStart(), 0, paragraphItem0.getText().length()), B.coerceIn(paragraphItem0.getSelectionEnd(), 0, paragraphItem0.getText().length()));
    }

    public static final KeURLSpan getURLSpan(EditText editText0, int v, int v1) {
        A.checkNotNullParameter(editText0, "<this>");
        Editable editable0 = editText0.getText();
        A.checkNotNullExpressionValue(editable0, "getText(...)");
        Selection selection0 = new Selection(v, v1);
        for(Object object0: SpanUtil.INSTANCE.getSpans(editable0, selection0)) {
            if(((CharacterStyle)object0) instanceof KeURLSpan) {
                return ((CharacterStyle)object0) == null ? new KeURLSpan("", null, null, 6, null) : ((KeURLSpan)(((CharacterStyle)object0)));
            }
            if(false) {
                break;
            }
        }
        return new KeURLSpan("", null, null, 6, null);
    }

    public static final SpanRange getURLSpanRange(EditText editText0, KeURLSpan keURLSpan0, int v) {
        A.checkNotNullParameter(editText0, "<this>");
        A.checkNotNullParameter(keURLSpan0, "urlSpan");
        int v1 = v;
        if(v >= 0) {
            int v2 = v1;
            while(true) {
                if(!A.areEqual(EditTextStandardKt.getURLSpan(editText0, v1, v1).getUrl(), keURLSpan0.getUrl())) {
                    v1 = v2;
                    break;
                }
                if(v1 - 1 < 0) {
                    break;
                }
                v2 = v1;
                --v1;
            }
        }
        n n0 = B.step(B.until(v, editText0.length() + 1), 1);
        int v3 = n0.getFirst();
        int v4 = n0.getLast();
        int v5 = n0.getStep();
        if(v5 > 0 && v3 <= v4 || v5 < 0 && v4 <= v3) {
            while(true) {
                int v6 = v;
                v = v3;
                if(!A.areEqual(EditTextStandardKt.getURLSpan(editText0, v, v).getUrl(), keURLSpan0.getUrl())) {
                    v = v6;
                    break;
                }
                if(v == v4) {
                    break;
                }
                v3 = v + v5;
            }
        }
        return new SpanRange(v1, v);
    }

    public static final void onTextChanged(EditText editText0, r r0) {
        A.checkNotNullParameter(editText0, "<this>");
        A.checkNotNullParameter(r0, "onTextChanged");
        editText0.addTextChangedListener(new SimpleTextWatcher(r0) {
            final r $onTextChanged;
            private l pendingAfterTextChanged;

            {
                this.$onTextChanged = r0;
                super();
            }

            @Override  // com.kakao.keditor.util.SimpleTextWatcher
            public void afterTextChanged(Editable editable0) {
                A.checkNotNullParameter(editable0, "s");
                l l0 = this.pendingAfterTextChanged;
                if(l0 != null) {
                    l0.invoke(editable0);
                    this.pendingAfterTextChanged = null;
                }
            }

            public final l getPendingAfterTextChanged() {
                return this.pendingAfterTextChanged;
            }

            @Override  // com.kakao.keditor.util.SimpleTextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
                A.checkNotNullParameter(charSequence0, "text");
                this.pendingAfterTextChanged = (l)this.$onTextChanged.invoke(charSequence0, v, v1, v2);
            }

            public final void setPendingAfterTextChanged(l l0) {
                this.pendingAfterTextChanged = l0;
            }
        });
    }

    public static final void openLinkDialog(EditText editText0, q q0) {
        A.checkNotNullParameter(editText0, "<this>");
        A.checkNotNullParameter(q0, "applyStyle");
        if(!(editText0.getContext() instanceof w)) {
            return;
        }
        Ref.IntRef ref$IntRef0 = new Ref.IntRef();
        ref$IntRef0.element = editText0.getSelectionStart();
        Ref.IntRef ref$IntRef1 = new Ref.IntRef();
        int v = editText0.getSelectionEnd();
        ref$IntRef1.element = v;
        int v1 = ref$IntRef0.element;
        if(v1 > v) {
            ref$IntRef1.element = v1;
            ref$IntRef0.element = v;
        }
        KeURLSpan keURLSpan0 = EditTextStandardKt.getURLSpan(editText0, ref$IntRef0.element, ref$IntRef1.element);
        Editable editable0 = editText0.getText();
        A.checkNotNullExpressionValue(editable0, "getText(...)");
        String s = editable0.subSequence(ref$IntRef0.element, ref$IntRef1.element).toString();
        if(keURLSpan0.getUrl().length() > 0) {
            int v2 = ref$IntRef0.element;
            if(v2 == ref$IntRef1.element) {
                SpanRange spanRange0 = EditTextStandardKt.getURLSpanRange(editText0, keURLSpan0, v2);
                Editable editable1 = editText0.getText();
                A.checkNotNullExpressionValue(editable1, "getText(...)");
                s = editable1.subSequence(spanRange0.getStartIndex(), spanRange0.getEndIndex()).toString();
            }
        }
        String s1 = T.trim(s).toString();
        com.kakao.keditor.standard.EditTextStandardKt.openLinkDialog.2 editTextStandardKt$openLinkDialog$20 = new p(editText0, ref$IntRef0, ref$IntRef1, keURLSpan0, q0) {
            final q $applyStyle;
            final Ref.IntRef $endIndex;
            final Ref.IntRef $startIndex;
            final EditText $this_openLinkDialog;
            final KeURLSpan $urlSpan;

            {
                this.$this_openLinkDialog = editText0;
                this.$startIndex = ref$IntRef0;
                this.$endIndex = ref$IntRef1;
                this.$urlSpan = keURLSpan0;
                this.$applyStyle = q0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((String)object0), ((String)object1));
                return L.INSTANCE;
            }

            public final void invoke(String s, String s1) {
                KeURLSpan keURLSpan0;
                A.checkNotNullParameter(s1, "linkTitle");
                this.$this_openLinkDialog.requestFocus();
                if(this.$startIndex.element != this.$endIndex.element) {
                    this.$this_openLinkDialog.getText().replace(this.$startIndex.element, this.$endIndex.element, s1);
                    int v1 = this.$startIndex.element;
                    this.$this_openLinkDialog.setSelection(v1, s1.length() + v1);
                }
                else if(this.$urlSpan.getUrl().length() > 0) {
                    SpanRange spanRange0 = EditTextStandardKt.getURLSpanRange(this.$this_openLinkDialog, this.$urlSpan, this.$startIndex.element);
                    this.$this_openLinkDialog.getText().replace(spanRange0.getStartIndex(), s1.length() + spanRange0.getStartIndex(), s1);
                    this.$this_openLinkDialog.setSelection(spanRange0.getStartIndex(), spanRange0.getEndIndex());
                }
                else {
                    this.$this_openLinkDialog.getText().replace(this.$startIndex.element, this.$endIndex.element, s1);
                    int v = this.$startIndex.element;
                    this.$this_openLinkDialog.setSelection(v, s1.length() + v);
                }
                if(s == null) {
                    keURLSpan0 = new KeURLSpan(null, null, null, 6, null);
                }
                else {
                    keURLSpan0 = s.length() != 0 || this.$urlSpan.getUrl().length() <= 0 ? new KeURLSpan(s, this.$urlSpan.isLinkNewWindow(), this.$urlSpan.getLinkTitle()) : this.$urlSpan;
                }
                Integer integer0 = this.$this_openLinkDialog.getSelectionStart();
                Integer integer1 = this.$this_openLinkDialog.getSelectionEnd();
                this.$applyStyle.invoke(keURLSpan0, integer0, integer1);
            }
        };
        LinkFormDialog linkFormDialog0 = Companion.newInstance$default(LinkFormDialog.Companion, s1, keURLSpan0.getUrl(), false, editTextStandardKt$openLinkDialog$20, 4, null);
        Context context0 = editText0.getContext();
        A.checkNotNull(context0, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        linkFormDialog0.show(((w)context0).getSupportFragmentManager(), "LinkFormDialog");
    }

    public static final void restoreFocus(KeditorEditText keditorEditText0, TextItem textItem0) {
        A.checkNotNullParameter(keditorEditText0, "<this>");
        A.checkNotNullParameter(textItem0, "item");
        if(textItem0.getHasPendingFocus()) {
            keditorEditText0.requestPendingFocusAndSelection(textItem0.getSelectionStart(), textItem0.getSelectionEnd());
            textItem0.consumeFocus();
            return;
        }
        keditorEditText0.setSelection(textItem0.getSelectionStart(), textItem0.getSelectionEnd());
    }
}

