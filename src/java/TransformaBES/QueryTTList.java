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
    name = "QueryTTList",
    propOrder = {"controlData", "queryTTList"}
)
public class QueryTTList {
    @XmlElement(
        required = true
    )
    protected ControlDataRequestHeaderType controlData;
    @XmlElement(
        required = true
    )
    protected QueryTTListPetType queryTTList;

    public QueryTTList() {
    }

    public ControlDataRequestHeaderType getControlData() {
        return this.controlData;
    }

    public void setControlData(ControlDataRequestHeaderType value) {
        this.controlData = value;
    }

    public QueryTTListPetType getQueryTTList() {
        return this.queryTTList;
    }

    public void setQueryTTList(QueryTTListPetType value) {
        this.queryTTList = value;
    }
}
