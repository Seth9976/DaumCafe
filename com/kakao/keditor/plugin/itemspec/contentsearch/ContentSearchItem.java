package com.kakao.keditor.plugin.itemspec.contentsearch;

import U7.a;
import com.kakao.keditor.KeditorItem;
import com.kakao.keditor.plugin.KeditorItemType;
import com.kakao.keditor.plugin.attrs.Alignment;
import com.kakao.keditor.plugin.attrs.item.Aligned;
import com.kakao.keditor.plugin.itemspec.contentsearch.attrs.DataParser;
import com.kakao.keditor.plugin.itemspec.contentsearch.attrs.Kind;
import com.kakao.keditor.plugin.itemspec.contentsearch.entity.ContentItem;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

@KeditorItemType(type = "contentSearch")
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000E\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B+\u0012\u0006\u0010\u0004\u001A\u00020\u0003\u0012\u0006\u0010\u0006\u001A\u00020\u0005\u0012\u0012\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000B\u0010\fJ\u0010\u0010\r\u001A\u00020\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000EJ\u0010\u0010\u000F\u001A\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000F\u0010\u0010J\u001C\u0010\u0011\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J:\u0010\u0013\u001A\u00020\u00002\b\b\u0002\u0010\u0004\u001A\u00020\u00032\b\b\u0002\u0010\u0006\u001A\u00020\u00052\u0014\b\u0002\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001A\u00020\bHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001A\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001A\u0010\u001C\u001A\u00020\u001B2\b\u0010\u001A\u001A\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u001C\u0010\u001DR\u0017\u0010\u0004\u001A\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001E\u001A\u0004\b\u001F\u0010\u000ER\"\u0010\u0006\u001A\u00020\u00058\u0016@\u0016X\u0096\u000E¢\u0006\u0012\n\u0004\b\u0006\u0010 \u001A\u0004\b!\u0010\u0010\"\u0004\b\"\u0010#R#\u0010\n\u001A\u000E\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010$\u001A\u0004\b%\u0010\u0012R\u001B\u0010+\u001A\u00020&8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\'\u0010(\u001A\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/contentsearch/ContentSearchItem;", "Lcom/kakao/keditor/KeditorItem;", "Lcom/kakao/keditor/plugin/attrs/item/Aligned;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;", "kind", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "alignment", "", "", "", "data", "<init>", "(Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;Lcom/kakao/keditor/plugin/attrs/Alignment;Ljava/util/Map;)V", "component1", "()Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;", "component2", "()Lcom/kakao/keditor/plugin/attrs/Alignment;", "component3", "()Ljava/util/Map;", "copy", "(Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;Lcom/kakao/keditor/plugin/attrs/Alignment;Ljava/util/Map;)Lcom/kakao/keditor/plugin/itemspec/contentsearch/ContentSearchItem;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;", "getKind", "Lcom/kakao/keditor/plugin/attrs/Alignment;", "getAlignment", "setAlignment", "(Lcom/kakao/keditor/plugin/attrs/Alignment;)V", "Ljava/util/Map;", "getData", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/entity/ContentItem;", "contentItem$delegate", "Lkotlin/l;", "getContentItem", "()Lcom/kakao/keditor/plugin/itemspec/contentsearch/entity/ContentItem;", "contentItem", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ContentSearchItem extends KeditorItem implements Aligned {
    private Alignment alignment;
    private final l contentItem$delegate;
    private final Map data;
    private final Kind kind;

    public ContentSearchItem(Kind kind0, Alignment alignment0, Map map0) {
        A.checkNotNullParameter(kind0, "kind");
        A.checkNotNullParameter(alignment0, "alignment");
        A.checkNotNullParameter(map0, "data");
        super();
        this.kind = kind0;
        this.alignment = alignment0;
        this.data = map0;
        this.contentItem$delegate = n.lazy(new a() {
            {
                ContentSearchItem.this = contentSearchItem0;
                super(0);
            }

            public final ContentItem invoke() {
                Kind kind0 = ContentSearchItem.this.getKind();
                Map map0 = ContentSearchItem.this.getData();
                return DataParser.INSTANCE.parseBy(kind0, map0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public final Kind component1() {
        return this.kind;
    }

    public final Alignment component2() {
        return this.alignment;
    }

    public final Map component3() {
        return this.data;
    }

    public final ContentSearchItem copy(Kind kind0, Alignment alignment0, Map map0) {
        A.checkNotNullParameter(kind0, "kind");
        A.checkNotNullParameter(alignment0, "alignment");
        A.checkNotNullParameter(map0, "data");
        return new ContentSearchItem(kind0, alignment0, map0);
    }

    public static ContentSearchItem copy$default(ContentSearchItem contentSearchItem0, Kind kind0, Alignment alignment0, Map map0, int v, Object object0) {
        if((v & 1) != 0) {
            kind0 = contentSearchItem0.kind;
        }
        if((v & 2) != 0) {
            alignment0 = contentSearchItem0.alignment;
        }
        if((v & 4) != 0) {
            map0 = contentSearchItem0.data;
        }
        return contentSearchItem0.copy(kind0, alignment0, map0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ContentSearchItem)) {
            return false;
        }
        if(!A.areEqual(this.kind, ((ContentSearchItem)object0).kind)) {
            return false;
        }
        return A.areEqual(this.alignment, ((ContentSearchItem)object0).alignment) ? A.areEqual(this.data, ((ContentSearchItem)object0).data) : false;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Aligned
    public Alignment getAlignment() {
        return this.alignment;
    }

    public final ContentItem getContentItem() {
        return (ContentItem)this.contentItem$delegate.getValue();
    }

    public final Map getData() {
        return this.data;
    }

    public final Kind getKind() {
        return this.kind;
    }

    @Override
    public int hashCode() {
        return this.data.hashCode() + (this.alignment.hashCode() + this.kind.hashCode() * 0x1F) * 0x1F;
    }

    @Override  // com.kakao.keditor.plugin.attrs.item.Aligned
    public void setAlignment(Alignment alignment0) {
        A.checkNotNullParameter(alignment0, "<set-?>");
        this.alignment = alignment0;
    }

    @Override
    public String toString() {
        return "ContentSearchItem(kind=" + this.kind + ", alignment=" + this.alignment + ", data=" + this.data + ")";
    }
}

