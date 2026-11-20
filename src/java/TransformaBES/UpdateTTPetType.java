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
    name = "UpdateTTPetType",
    propOrder = {"servReqSerialNo", "externalSystem", "ci", "reason", "ttDescription", "externalSystemCaseID", "operation", "handlingrole"}
)
public class UpdateTTPetType {
    @XmlElement(
        required = true
    )
    protected String servReqSerialNo;
    @XmlElement(
        required = true
    )
    protected String externalSystem;
    @XmlElement(
        name = "cI"
    )
    protected String ci;
    protected String reason;
    protected String ttDescription;
    protected String externalSystemCaseID;
    protected String operation;
    protected String handlingrole;

    public UpdateTTPetType() {
    }

    public String getServReqSerialNo() {
        return this.servReqSerialNo;
    }

    public void setServReqSerialNo(String value) {
        this.servReqSerialNo = value;
    }

    public String getExternalSystem() {
        return this.externalSystem;
    }

    public void setExternalSystem(String value) {
        this.externalSystem = value;
    }

    public String getCI() {
        return this.ci;
    }

    public void setCI(String value) {
        this.ci = value;
    }

    public String getReason() {
        return this.reason;
    }

    public void setReason(String value) {
        this.reason = value;
    }

    public String getTtDescription() {
        return this.ttDescription;
    }

    public void setTtDescription(String value) {
        this.ttDescription = value;
    }

    public String getExternalSystemCaseID() {
        return this.externalSystemCaseID;
    }

    public void setExternalSystemCaseID(String value) {
        this.externalSystemCaseID = value;
    }

    public String getOperation() {
        return this.operation;
    }

    public void setOperation(String value) {
        this.operation = value;
    }

    public String getHandlingrole() {
        return this.handlingrole;
    }

    public void setHandlingrole(String value) {
        this.handlingrole = value;
    }
}
