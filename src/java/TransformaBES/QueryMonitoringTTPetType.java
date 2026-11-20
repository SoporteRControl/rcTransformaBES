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
    name = "QueryMonitoringTTPetType",
    propOrder = {"externalSystem", "node", "startTime", "endTime"}
)
public class QueryMonitoringTTPetType {
    @XmlElement(
        required = true
    )
    protected String externalSystem;
    protected String node;
    @XmlElement(
        required = true
    )
    protected String startTime;
    @XmlElement(
        required = true
    )
    protected String endTime;

    public QueryMonitoringTTPetType() {
    }

    public String getExternalSystem() {
        return this.externalSystem;
    }

    public void setExternalSystem(String value) {
        this.externalSystem = value;
    }

    public String getNode() {
        return this.node;
    }

    public void setNode(String value) {
        this.node = value;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String value) {
        this.startTime = value;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String value) {
        this.endTime = value;
    }
}
