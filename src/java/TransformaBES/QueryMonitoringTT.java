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
    name = "QueryMonitoringTT",
    propOrder = {"controlData", "queryMonitoringTT"}
)
public class QueryMonitoringTT {
    @XmlElement(
        required = true
    )
    protected ControlDataRequestHeaderType controlData;
    @XmlElement(
        required = true
    )
    protected QueryMonitoringTTPetType queryMonitoringTT;

    public QueryMonitoringTT() {
    }

    public ControlDataRequestHeaderType getControlData() {
        return this.controlData;
    }

    public void setControlData(ControlDataRequestHeaderType value) {
        this.controlData = value;
    }

    public QueryMonitoringTTPetType getQueryMonitoringTT() {
        return this.queryMonitoringTT;
    }

    public void setQueryMonitoringTT(QueryMonitoringTTPetType value) {
        this.queryMonitoringTT = value;
    }
}
