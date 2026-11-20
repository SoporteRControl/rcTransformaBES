//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package TransformaBES;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
    name = "QueryTTOperationsRespType",
    propOrder = {"ttOperationsList"}
)
public class QueryTTOperationsRespType {
    @XmlElement(
        name = "tTOperationsList"
    )
    protected List<TTOperationsListType> ttOperationsList;

    public QueryTTOperationsRespType() {
    }

    public List<TTOperationsListType> getTTOperationsList() {
        if (this.ttOperationsList == null) {
            this.ttOperationsList = new ArrayList();
        }

        return this.ttOperationsList;
    }
}
