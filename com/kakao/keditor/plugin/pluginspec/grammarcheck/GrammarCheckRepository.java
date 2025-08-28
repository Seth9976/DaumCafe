package com.kakao.keditor.plugin.pluginspec.grammarcheck;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import com.google.gson.e;
import com.kakao.keditor.delegate.JsonConverterKt;
import com.kakao.keditor.exception.MissingJsonConverterException;
import com.kakao.keditor.plugin.itemspec.grammarcheck.GrammarCheckResponse;
import com.squareup.moshi.e0;
import com.squareup.moshi.h0;
import f7.d;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000F\u0012\u0006\u0010\u0003\u001A\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000F\u0010\u0007\u001A\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000B\u001A\n \n*\u0004\u0018\u00010\t0\tH\u0002¢\u0006\u0004\b\u000B\u0010\fJ\u000F\u0010\u000E\u001A\u0004\u0018\u00010\r¢\u0006\u0004\b\u000E\u0010\u000FJ\u0015\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0010\u001A\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u000F\u0010\u0015\u001A\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001A\u00020\u00112\u0006\u0010\u0017\u001A\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001A\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001A¨\u0006\u001B"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/grammarcheck/GrammarCheckRepository;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/content/SharedPreferences;", "getPreference", "()Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences$Editor;", "kotlin.jvm.PlatformType", "getEditor", "()Landroid/content/SharedPreferences$Editor;", "", "getSavedCDMJson", "()Ljava/lang/String;", "cdmJson", "Lkotlin/L;", "putSavedCDMJson", "(Ljava/lang/String;)V", "Lcom/kakao/keditor/plugin/itemspec/grammarcheck/GrammarCheckResponse;", "getGrammarCheckResult", "()Lcom/kakao/keditor/plugin/itemspec/grammarcheck/GrammarCheckResponse;", "grammarCheckResponse", "putGrammarCheckResult", "(Lcom/kakao/keditor/plugin/itemspec/grammarcheck/GrammarCheckResponse;)V", "Landroid/content/Context;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class GrammarCheckRepository {
    private final Context context;

    public GrammarCheckRepository(Context context0) {
        A.checkNotNullParameter(context0, "context");
        super();
        this.context = context0;
    }

    private final SharedPreferences.Editor getEditor() {
        return this.getPreference().edit();
    }

    public final GrammarCheckResponse getGrammarCheckResult() {
        GrammarCheckResponse grammarCheckResponse0 = null;
        String s = this.getPreference().getString("grammar_check_result", null);
        if(s != null) {
            Class class0 = JsonConverterKt.jsonConverterClass();
            boolean z = A.areEqual(class0, h0.class);
            Class class1 = GrammarCheckResponse.class;
            if(z) {
                grammarCheckResponse0 = (GrammarCheckResponse)new e0().add(new d()).build().adapter(class1).fromJson(s);
            }
            else {
                if(!A.areEqual(class0, com.google.gson.d.class)) {
                    throw new MissingJsonConverterException();
                }
                grammarCheckResponse0 = (GrammarCheckResponse)new e().create().fromJson(s, class1);
            }
        }
        this.getEditor().remove("grammar_check_result").apply();
        return grammarCheckResponse0;
    }

    private final SharedPreferences getPreference() {
        SharedPreferences sharedPreferences0 = this.context.getSharedPreferences("editor_cdm_data", 0);
        A.checkNotNullExpressionValue(sharedPreferences0, "getSharedPreferences(...)");
        return sharedPreferences0;
    }

    public final String getSavedCDMJson() {
        String s = this.getPreference().getString("cdm_json", null);
        this.getEditor().remove("cdm_json").apply();
        return s;
    }

    public final void putGrammarCheckResult(GrammarCheckResponse grammarCheckResponse0) {
        String s;
        A.checkNotNullParameter(grammarCheckResponse0, "grammarCheckResponse");
        SharedPreferences.Editor sharedPreferences$Editor0 = this.getEditor();
        Class class0 = JsonConverterKt.jsonConverterClass();
        if(A.areEqual(class0, com.google.gson.d.class)) {
            s = new e().create().toJson(grammarCheckResponse0);
            A.checkNotNull(s);
        }
        else if(A.areEqual(class0, h0.class)) {
            s = new e0().add(new d()).build().adapter(GrammarCheckResponse.class).toJson(grammarCheckResponse0);
            A.checkNotNull(s);
        }
        else {
            throw new MissingJsonConverterException();
        }
        sharedPreferences$Editor0.putString("grammar_check_result", s).apply();
    }

    public final void putSavedCDMJson(String s) {
        A.checkNotNullParameter(s, "cdmJson");
        this.getEditor().putString("cdm_json", s).apply();
    }
}

