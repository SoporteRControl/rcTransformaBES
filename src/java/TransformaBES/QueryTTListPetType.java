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
    name = "QueryTTListPetType",
    propOrder = {"externalSystem", "handlingStaff", "servReqSerialNo", "startTime", "endTime"}
)
public class QueryTTListPetType {
    @XmlElement(
        required = true
    )
    protected String externalSystem;
    protected String handlingStaff;
    protected String servReqSerialNo;
    @XmlElement(
        required = true
    )
    protected String startTime;
    @XmlElement(
        required = true
    )
    protected String endTime;

    public QueryTTListPetType() {
    }

    public String getExternalSystem() {
        return this.externalSystem;
    }

    public void setExternalSystem(String value) {
        this.externalSystem = value;
    }

    public String getHandlingStaff() {
        return this.handlingStaff;
    }

    public void setHandlingStaff(String value) {
        this.handlingStaff = value;
    }

    public String getServReqSerialNo() {
        return this.servReqSerialNo;
    }

    public void setServReqSerialNo(String value) {
        this.servReqSerialNo = value;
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
