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
    name = "QueryTTOperationsPetType",
    propOrder = {"endTime", "externalSystem", "handlingStaffNo", "startTime", "troubleType"}
)
public class QueryTTOperationsPetType {
    @XmlElement(
        required = true
    )
    protected String endTime;
    @XmlElement(
        required = true
    )
    protected String externalSystem;
    protected String handlingStaffNo;
    @XmlElement(
        required = true
    )
    protected String startTime;
    protected String troubleType;

    public QueryTTOperationsPetType() {
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String value) {
        this.endTime = value;
    }

    public String getExternalSystem() {
        return this.externalSystem;
    }

    public void setExternalSystem(String value) {
        this.externalSystem = value;
    }

    public String getHandlingStaffNo() {
        return this.handlingStaffNo;
    }

    public void setHandlingStaffNo(String value) {
        this.handlingStaffNo = value;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String value) {
        this.startTime = value;
    }

    public String getTroubleType() {
        return this.troubleType;
    }

    public void setTroubleType(String value) {
        this.troubleType = value;
    }
}
