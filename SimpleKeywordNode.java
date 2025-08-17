package ch.qos.logback.core.pattern.parser;

import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import java.util.List;

/* loaded from: classes2.dex */
public class SimpleKeywordNode extends FormattingNode {
    List<String> optionList;

    protected SimpleKeywordNode(int i, Object obj) {
        super(i, obj);
    }

    SimpleKeywordNode(Object obj) {
        super(1, obj);
    }

    @Override // ch.qos.logback.core.pattern.parser.FormattingNode, ch.qos.logback.core.pattern.parser.Node
    public boolean equals(Object obj) {
        if (!super.equals(obj) || !(obj instanceof SimpleKeywordNode)) {
            return false;
        }
        SimpleKeywordNode simpleKeywordNode = (SimpleKeywordNode) obj;
        List<String> list = this.optionList;
        return list != null ? list.equals(simpleKeywordNode.optionList) : simpleKeywordNode.optionList == null;
    }

    public List<String> getOptions() {
        return this.optionList;
    }

    @Override // ch.qos.logback.core.pattern.parser.FormattingNode, ch.qos.logback.core.pattern.parser.Node
    public int hashCode() {
        return super.hashCode();
    }

    public void setOptions(List<String> list) {
        this.optionList = list;
    }

    @Override // ch.qos.logback.core.pattern.parser.Node
    public String toString() {
        StringBuilder sbAppend;
        Object obj;
        StringBuilder sb = new StringBuilder();
        if (this.optionList == null) {
            sbAppend = new StringBuilder("KeyWord(").append(this.value).append(LogWriteConstants.SPLIT);
            obj = this.formatInfo;
        } else {
            sbAppend = new StringBuilder("KeyWord(").append(this.value).append(", ").append(this.formatInfo).append(LogWriteConstants.SPLIT);
            obj = this.optionList;
        }
        sb.append(sbAppend.append(obj).append(")").toString());
        sb.append(printNext());
        return sb.toString();
    }
}
