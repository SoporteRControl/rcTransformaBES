//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package TransformaBES;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(
    name = "QueryTTOperations",
    propOrder = {"controlData", "queryTTOperations"}
)
public class QueryTTOperations {
    @XmlElement(
        required = true
    )
    protected ControlDataRequestHeaderType controlData;
    @XmlElement(
        required = true
    )
    protected QueryTTOperationsPetType queryTTOperations;

    public QueryTTOperations() {
    }

    public ControlDataRequestHeaderType getControlData() {
        return this.controlData;
    }

    public void setControlData(ControlDataRequestHeaderType value) {
        this.controlData = value;
    }

    public QueryTTOperationsPetType getQueryTTOperations() {
        return this.queryTTOperations;
    }

    public void setQueryTTOperations(QueryTTOperationsPetType value) {
        this.queryTTOperations = value;
    }
}
