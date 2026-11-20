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
    name = "TTOperationsListType",
    propOrder = {"acceptTime", "accessNumber", "handlingrole", "handlingStaffNo", "handlingTime", "nodeName", "operationType", "processState", "servReqSerialNo", "troubleType"}
)
public class TTOperationsListType {
    protected String acceptTime;
    protected String accessNumber;
    protected String handlingrole;
    protected String handlingStaffNo;
    protected String handlingTime;
    protected String nodeName;
    protected String operationType;
    protected String processState;
    protected String servReqSerialNo;
    @XmlElement(
        required = true
    )
    protected String troubleType;

    public TTOperationsListType() {
    }

    public String getAcceptTime() {
        return this.acceptTime;
    }

    public void setAcceptTime(String value) {
        this.acceptTime = value;
    }

    public String getAccessNumber() {
        return this.accessNumber;
    }

    public void setAccessNumber(String value) {
        this.accessNumber = value;
    }

    public String getHandlingrole() {
        return this.handlingrole;
    }

    public void setHandlingrole(String value) {
        this.handlingrole = value;
    }

    public String getHandlingStaffNo() {
        return this.handlingStaffNo;
    }

    public void setHandlingStaffNo(String value) {
        this.handlingStaffNo = value;
    }

    public String getHandlingTime() {
        return this.handlingTime;
    }

    public void setHandlingTime(String value) {
        this.handlingTime = value;
    }

    public String getNodeName() {
        return this.nodeName;
    }

    public void setNodeName(String value) {
        this.nodeName = value;
    }

    public String getOperationType() {
        return this.operationType;
    }

    public void setOperationType(String value) {
        this.operationType = value;
    }

    public String getProcessState() {
        return this.processState;
    }

    public void setProcessState(String value) {
        this.processState = value;
    }

    public String getServReqSerialNo() {
        return this.servReqSerialNo;
    }

    public void setServReqSerialNo(String value) {
        this.servReqSerialNo = value;
    }

    public String getTroubleType() {
        return this.troubleType;
    }

    public void setTroubleType(String value) {
        this.troubleType = value;
    }
}
