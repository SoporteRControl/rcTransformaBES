//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package TransformaBES;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
    name = "QueryTTListRespType",
    propOrder = {"tTlist"}
)
public class QueryTTListRespType {
    protected List<TTlistType> tTlist;

    public QueryTTListRespType() {
    }

    public List<TTlistType> getTTlist() {
        if (this.tTlist == null) {
            this.tTlist = new ArrayList();
        }

        return this.tTlist;
    }
}
