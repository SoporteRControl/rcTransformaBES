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
    name = "QueryTTDetail",
    propOrder = {"controlData", "queryTTDetail"}
)
public class QueryTTDetail {
    @XmlElement(
        required = true
    )
    protected ControlDataRequestHeaderType controlData;
    @XmlElement(
        required = true
    )
    protected QueryTTDetailPetType queryTTDetail;

    public QueryTTDetail() {
    }

    public ControlDataRequestHeaderType getControlData() {
        return this.controlData;
    }

    public void setControlData(ControlDataRequestHeaderType value) {
        this.controlData = value;
    }

    public QueryTTDetailPetType getQueryTTDetail() {
        return this.queryTTDetail;
    }

    public void setQueryTTDetail(QueryTTDetailPetType value) {
        this.queryTTDetail = value;
    }
}
