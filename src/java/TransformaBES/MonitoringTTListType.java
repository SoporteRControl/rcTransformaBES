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
    name = "MonitoringTTListType",
    propOrder = {"ci", "reason", "troubleType", "nodeName", "troubleTitle", "ttDescription", "workItemHandlingrole", "workItemHandlingStaff", "workItemHandlingcomment", "workItemCreateTime", "servReqSerialNo", "acceptTime", "endAcceptTime", "acceptStaffNo", "duplicateFlag", "externalSystemCaseID", "processState", "workItemCompleteTime", "handleNodeRole", "hanldeNodeStaff", "handleNodeComment", "handleNodeCreateTime", "handleNodeCompleteTime"}
)
public class MonitoringTTListType {
    @XmlElement(
        name = "cI",
        required = true
    )
    protected String ci;
    @XmlElement(
        required = true
    )
    protected String reason;
    @XmlElement(
        required = true
    )
    protected String troubleType;
    protected String nodeName;
    protected String troubleTitle;
    @XmlElement(
        required = true
    )
    protected String ttDescription;
    protected String workItemHandlingrole;
    protected String workItemHandlingStaff;
    protected String workItemHandlingcomment;
    protected String workItemCreateTime;
    @XmlElement(
        required = true
    )
    protected String servReqSerialNo;
    @XmlElement(
        required = true
    )
    protected String acceptTime;
    @XmlElement(
        required = true
    )
    protected String endAcceptTime;
    @XmlElement(
        required = true
    )
    protected String acceptStaffNo;
    protected String duplicateFlag;
    @XmlElement(
        required = true
    )
    protected String externalSystemCaseID;
    protected String processState;
    protected String workItemCompleteTime;
    protected String handleNodeRole;
    protected String hanldeNodeStaff;
    protected String handleNodeComment;
    protected String handleNodeCreateTime;
    protected String handleNodeCompleteTime;

    public MonitoringTTListType() {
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

    public String getTroubleType() {
        return this.troubleType;
    }

    public void setTroubleType(String value) {
        this.troubleType = value;
    }

    public String getNodeName() {
        return this.nodeName;
    }

    public void setNodeName(String value) {
        this.nodeName = value;
    }

    public String getTroubleTitle() {
        return this.troubleTitle;
    }

    public void setTroubleTitle(String value) {
        this.troubleTitle = value;
    }

    public String getTtDescription() {
        return this.ttDescription;
    }

    public void setTtDescription(String value) {
        this.ttDescription = value;
    }

    public String getWorkItemHandlingrole() {
        return this.workItemHandlingrole;
    }

    public void setWorkItemHandlingrole(String value) {
        this.workItemHandlingrole = value;
    }

    public String getWorkItemHandlingStaff() {
        return this.workItemHandlingStaff;
    }

    public void setWorkItemHandlingStaff(String value) {
        this.workItemHandlingStaff = value;
    }

    public String getWorkItemHandlingcomment() {
        return this.workItemHandlingcomment;
    }

    public void setWorkItemHandlingcomment(String value) {
        this.workItemHandlingcomment = value;
    }

    public String getWorkItemCreateTime() {
        return this.workItemCreateTime;
    }

    public void setWorkItemCreateTime(String value) {
        this.workItemCreateTime = value;
    }

    public String getServReqSerialNo() {
        return this.servReqSerialNo;
    }

    public void setServReqSerialNo(String value) {
        this.servReqSerialNo = value;
    }

    public String getAcceptTime() {
        return this.acceptTime;
    }

    public void setAcceptTime(String value) {
        this.acceptTime = value;
    }

    public String getEndAcceptTime() {
        return this.endAcceptTime;
    }

    public void setEndAcceptTime(String value) {
        this.endAcceptTime = value;
    }

    public String getAcceptStaffNo() {
        return this.acceptStaffNo;
    }

    public void setAcceptStaffNo(String value) {
        this.acceptStaffNo = value;
    }

    public String getDuplicateFlag() {
        return this.duplicateFlag;
    }

    public void setDuplicateFlag(String value) {
        this.duplicateFlag = value;
    }

    public String getExternalSystemCaseID() {
        return this.externalSystemCaseID;
    }

    public void setExternalSystemCaseID(String value) {
        this.externalSystemCaseID = value;
    }

    public String getProcessState() {
        return this.processState;
    }

    public void setProcessState(String value) {
        this.processState = value;
    }

    public String getWorkItemCompleteTime() {
        return this.workItemCompleteTime;
    }

    public void setWorkItemCompleteTime(String value) {
        this.workItemCompleteTime = value;
    }

    public String getHandleNodeRole() {
        return this.handleNodeRole;
    }

    public void setHandleNodeRole(String value) {
        this.handleNodeRole = value;
    }

    public String getHanldeNodeStaff() {
        return this.hanldeNodeStaff;
    }

    public void setHanldeNodeStaff(String value) {
        this.hanldeNodeStaff = value;
    }

    public String getHandleNodeComment() {
        return this.handleNodeComment;
    }

    public void setHandleNodeComment(String value) {
        this.handleNodeComment = value;
    }

    public String getHandleNodeCreateTime() {
        return this.handleNodeCreateTime;
    }

    public void setHandleNodeCreateTime(String value) {
        this.handleNodeCreateTime = value;
    }

    public String getHandleNodeCompleteTime() {
        return this.handleNodeCompleteTime;
    }

    public void setHandleNodeCompleteTime(String value) {
        this.handleNodeCompleteTime = value;
    }
}
